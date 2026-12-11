package com.ss.Misty_Screen_Recoder_lite;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;

import androidx.preference.PreferenceManager;

import com.hbisoft.hbrecorder.HBRecorder;

/**
 * Single source of truth for the user's saved recording quality.
 *
 * Both the in-app START button and the Quick Settings tile read the persisted
 * choices from here, so a recording started from either place uses the same
 * quality without the user having to pick it again.
 *
 * All values live in the default SharedPreferences. The Advanced keys
 * ("saved_*") are the ones AdvancedSettingsFragment already writes.
 */
public final class RecordingSettings {

    public static final String MODE_QUICK = "quick";
    public static final String MODE_ADVANCED = "advanced";

    static final String KEY_MODE = "record_settings_mode";
    static final String KEY_QUICK_HD = "quick_quality_hd";
    static final String KEY_AUDIO_ENABLED = "audio_enabled";

    static final String KEY_ADV_ENCODER = "saved_encoder";
    static final String KEY_ADV_RESOLUTION = "saved_resolution";
    static final String KEY_ADV_FRAMERATE = "saved_framerate";
    static final String KEY_ADV_BITRATE = "saved_bitrate";
    static final String KEY_ADV_OUTPUT_FORMAT = "saved_output_format";
    static final String KEY_ADV_AUDIO_SOURCE = "saved_audio_source";

    private static final String KEY_SCHEMA = "record_settings_schema";
    private static final int SCHEMA_VERSION = 2;

    private RecordingSettings() {}

    /**
     * One-time cleanup for upgrades. Before v2 the Advanced fragment wrote every
     * dropdown whenever the encoder or audio source changed, but never restored
     * them, so saved resolution/fps/bitrate/format were usually just the first
     * list entries (e.g. 480p / 2 Mbps) and were ignored at record time anyway.
     * Now that they are honored, drop them rather than silently downgrade quality.
     */
    public static void migrate(Context context) {
        SharedPreferences p = prefs(context);
        if (p.getInt(KEY_SCHEMA, 1) >= SCHEMA_VERSION) return;
        p.edit()
                .remove(KEY_ADV_RESOLUTION)
                .remove(KEY_ADV_FRAMERATE)
                .remove(KEY_ADV_BITRATE)
                .remove(KEY_ADV_OUTPUT_FORMAT)
                .putInt(KEY_SCHEMA, SCHEMA_VERSION)
                .apply();
    }

    private static SharedPreferences prefs(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static String getMode(Context context) {
        return MODE_ADVANCED.equals(prefs(context).getString(KEY_MODE, MODE_QUICK))
                ? MODE_ADVANCED : MODE_QUICK;
    }

    public static void setMode(Context context, String mode) {
        prefs(context).edit().putString(KEY_MODE, mode).apply();
    }

    /** HD is the default because that is what the recorder produced before this was saved. */
    public static boolean isQuickHd(Context context) {
        return prefs(context).getBoolean(KEY_QUICK_HD, true);
    }

    public static void setQuickHd(Context context, boolean hd) {
        prefs(context).edit().putBoolean(KEY_QUICK_HD, hd).apply();
    }

    /**
     * Applies every saved setting to the recorder. Call right before
     * {@code hbRecorder.startScreenRecording(...)}.
     *
     * @return the MIME type of the output, for the MediaStore entry.
     */
    public static String applyTo(Context context, HBRecorder recorder) {
        SharedPreferences p = prefs(context);
        boolean portrait = context.getResources().getConfiguration().orientation
                != Configuration.ORIENTATION_LANDSCAPE;

        recorder.isAudioEnabled(p.getBoolean(KEY_AUDIO_ENABLED, true));
        recorder.setAudioSource(MainActivity.mapAudioSourceName(
                p.getString(KEY_ADV_AUDIO_SOURCE, "Microphone")));
        recorder.setAudioBitrate(128000);
        recorder.setAudioSamplingRate(44100);
        // Explicit bitrate/fps for both modes; without this HBRecorder ignores them.
        recorder.enableCustomSettings();

        if (MODE_ADVANCED.equals(getMode(context))) {
            String format = toTechnicalFormat(p.getString(KEY_ADV_OUTPUT_FORMAT, "MP4"));
            recorder.setVideoEncoder(toTechnicalEncoder(p.getString(KEY_ADV_ENCODER, "H.264")));
            recorder.setOutputFormat(format);
            int shortSide = resolutionShortSide(p.getString(KEY_ADV_RESOLUTION, "720p"));
            setDimensions(recorder, shortSide, portrait);
            recorder.recordHDVideo(shortSide >= 720);
            recorder.setVideoFrameRate(parseLeadingInt(p.getString(KEY_ADV_FRAMERATE, "30"), 30));
            recorder.setVideoBitrate(parseLeadingInt(p.getString(KEY_ADV_BITRATE, "4 Mbps"), 4) * 1_000_000);
            return mimeFor(format);
        }

        // Quick mode: same values the recorder used before custom settings were enabled.
        boolean hd = isQuickHd(context);
        recorder.setVideoEncoder("H264");
        recorder.setOutputFormat("MPEG_4");
        recorder.recordHDVideo(hd);
        int shortSide = hd ? 720 : 360;
        setDimensions(recorder, shortSide, portrait);
        int[] wh = orientedSize(shortSide, portrait);
        recorder.setVideoFrameRate(hd ? 60 : 30);
        recorder.setVideoBitrate(hd ? 5 * wh[0] * wh[1] : 12_000_000);
        return "video/mp4";
    }

    private static void setDimensions(HBRecorder recorder, int shortSide, boolean portrait) {
        int[] wh = orientedSize(shortSide, portrait);
        // HBRecorder.setScreenDimensions takes (height, width).
        recorder.setScreenDimensions(wh[1], wh[0]);
    }

    /** Returns {width, height} for a 16:9 frame matching the screen orientation. */
    static int[] orientedSize(int shortSide, boolean portrait) {
        int longSide = shortSide == 480 ? 854 : Math.round(shortSide * 16f / 9f);
        return portrait ? new int[]{shortSide, longSide} : new int[]{longSide, shortSide};
    }

    static int resolutionShortSide(String label) {
        int value = parseLeadingInt(label, 720);
        switch (value) {
            case 480: case 720: case 1080: case 1440: case 2160:
                return value;
            default:
                return 720;
        }
    }

    static int parseLeadingInt(String s, int fallback) {
        if (s == null) return fallback;
        StringBuilder digits = new StringBuilder();
        for (char c : s.trim().toCharArray()) {
            if (Character.isDigit(c)) digits.append(c);
            else break;
        }
        try {
            return digits.length() == 0 ? fallback : Integer.parseInt(digits.toString());
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    static String toTechnicalEncoder(String label) {
        if (label == null) return "H264";
        if (label.contains("H.265") || label.contains("H265") || label.contains("HEVC")) return "HEVC";
        if (label.contains("VP8")) return "VP8";
        if (label.contains("H.263") || label.contains("H263")) return "H263";
        return "H264";
    }

    static String toTechnicalFormat(String label) {
        if (label == null) return "MPEG_4";
        if (label.contains("WebM") || label.contains("WEBM")) return "WEBM";
        if (label.contains("3GP") || label.contains("THREE_GPP")) return "THREE_GPP";
        return "MPEG_4";
    }

    static String mimeFor(String technicalFormat) {
        switch (technicalFormat) {
            case "WEBM": return "video/webm";
            case "THREE_GPP": return "video/3gpp";
            default: return "video/mp4";
        }
    }
}
