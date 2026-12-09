package com.ss.Misty_Screen_Recoder_lite;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;

import com.hbisoft.hbrecorder.ScreenRecordService;

/**
 * Quick Settings tile: start/stop a recording from the notification shade.
 *
 * Start: Android requires the system screen-capture consent dialog for every
 * MediaProjection session, and that needs an Activity. The tile launches
 * MainActivity with {@link #ACTION_START_FROM_TILE}; MainActivity (the sole
 * owner of the HBRecorder) asks for consent, starts recording with the saved
 * quality and moves itself to the back so the user lands in their game again.
 *
 * Stop: stops ScreenRecordService directly, exactly like the Stop button in
 * the recording notification. MainActivity's HBRecorder callbacks still fire.
 */
public class RecordTileService extends TileService {

    public static final String ACTION_START_FROM_TILE =
            "com.ss.Misty_Screen_Recoder_lite.action.START_FROM_TILE";

    // The bound instance while SystemUI is listening; requestListeningState is a
    // no-op in that window, so updates must go straight to the live tile.
    private static RecordTileService listeningInstance;

    /** Refresh the tile from the live service state (main thread). */
    public static void requestUpdate(Context context) {
        requestUpdate(context, null);
    }

    /**
     * Refresh the tile (main thread). Pass the known state from recorder callbacks:
     * on completion the service may still be listed as running for a moment.
     */
    public static void requestUpdate(Context context, Boolean recording) {
        RecordTileService live = listeningInstance;
        if (live != null) {
            if (recording != null) live.updateTile(recording);
            else live.updateTile();
            return;
        }
        try {
            TileService.requestListeningState(context,
                    new ComponentName(context, RecordTileService.class));
        } catch (Exception e) {
            LogUtils.e("RecordTileService", "requestListeningState failed: " + e.getMessage());
        }
    }

    static boolean isRecording(Context context) {
        ActivityManager manager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        if (manager == null) return false;
        // getRunningServices still reports the caller's own services.
        for (ActivityManager.RunningServiceInfo info : manager.getRunningServices(Integer.MAX_VALUE)) {
            if (ScreenRecordService.class.getName().equals(info.service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void onTileAdded() {
        super.onTileAdded();
        updateTile();
    }

    @Override
    public void onStartListening() {
        super.onStartListening();
        listeningInstance = this;
        updateTile();
    }

    @Override
    public void onStopListening() {
        if (listeningInstance == this) listeningInstance = null;
        super.onStopListening();
    }

    @Override
    public void onDestroy() {
        if (listeningInstance == this) listeningInstance = null;
        super.onDestroy();
    }

    @Override
    public void onClick() {
        super.onClick();
        if (isRecording(this)) {
            stopService(new Intent(this, ScreenRecordService.class));
            updateTile(false);
            return;
        }
        if (isLocked()) {
            unlockAndRun(this::launchRecorder);
        } else {
            launchRecorder();
        }
    }

    private void launchRecorder() {
        Intent intent = new Intent(this, MainActivity.class)
                .setAction(ACTION_START_FROM_TILE)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TOP
                        | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            PendingIntent pi = PendingIntent.getActivity(this, 0, intent,
                    PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
            startActivityAndCollapse(pi);
        } else {
            startActivityAndCollapseLegacy(intent);
        }
    }

    @SuppressWarnings("deprecation")
    private void startActivityAndCollapseLegacy(Intent intent) {
        startActivityAndCollapse(intent);
    }

    private void updateTile() {
        updateTile(isRecording(this));
    }

    private void updateTile(boolean recording) {
        Tile tile = getQsTile();
        if (tile == null) return;
        tile.setState(recording ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
        tile.setIcon(Icon.createWithResource(this,
                recording ? R.drawable.ic_tile_stop : R.drawable.ic_tile_record));
        tile.setLabel(getString(R.string.tile_label));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            tile.setSubtitle(getString(recording ? R.string.tile_subtitle_recording
                    : R.string.tile_subtitle_idle));
        }
        tile.setContentDescription(getString(recording ? R.string.tile_desc_stop
                : R.string.tile_desc_start));
        tile.updateTile();
    }
}
