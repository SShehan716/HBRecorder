package com.ss.Misty_Screen_Recoder_lite;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Pure-JVM checks for the label parsing that feeds the recorder. */
public class RecordingSettingsTest {

    @Test
    public void parseLeadingInt_readsNumberPrefix() {
        assertEquals(8, RecordingSettings.parseLeadingInt("8 Mbps", 4));
        assertEquals(1080, RecordingSettings.parseLeadingInt("1080p", 720));
        assertEquals(60, RecordingSettings.parseLeadingInt("60", 30));
        assertEquals(4, RecordingSettings.parseLeadingInt("Auto", 4));
        assertEquals(30, RecordingSettings.parseLeadingInt(null, 30));
    }

    @Test
    public void resolutionShortSide_rejectsUnknownLabels() {
        assertEquals(1080, RecordingSettings.resolutionShortSide("1080p"));
        assertEquals(480, RecordingSettings.resolutionShortSide("480p"));
        assertEquals(720, RecordingSettings.resolutionShortSide("999p"));
        assertEquals(720, RecordingSettings.resolutionShortSide("1280x720 legacy"));
    }

    @Test
    public void orientedSize_matchesScreenOrientation() {
        assertArrayEquals(new int[]{1080, 1920}, RecordingSettings.orientedSize(1080, true));
        assertArrayEquals(new int[]{1920, 1080}, RecordingSettings.orientedSize(1080, false));
        assertArrayEquals(new int[]{360, 640}, RecordingSettings.orientedSize(360, true));
        assertArrayEquals(new int[]{480, 854}, RecordingSettings.orientedSize(480, true));
    }

    @Test
    public void encoderAndFormatLabels_mapToRecorderValues() {
        assertEquals("H264", RecordingSettings.toTechnicalEncoder("H.264 (Best Compatibility)"));
        assertEquals("VP8", RecordingSettings.toTechnicalEncoder("VP8 (Web Optimized)"));
        assertEquals("H263", RecordingSettings.toTechnicalEncoder("H.263 (Legacy Support)"));
        assertEquals("HEVC", RecordingSettings.toTechnicalEncoder("H.265 (Better Compression)"));

        assertEquals("MPEG_4", RecordingSettings.toTechnicalFormat("MP4 (Best Quality)"));
        assertEquals("WEBM", RecordingSettings.toTechnicalFormat("WebM (Web Optimized)"));
        assertEquals("THREE_GPP", RecordingSettings.toTechnicalFormat("3GP (Small File Size)"));
        // Raw formats the recorder can't put in the gallery fall back to MP4
        assertEquals("MPEG_4", RecordingSettings.toTechnicalFormat("MPEG_2_TS"));
        assertEquals("video/webm", RecordingSettings.mimeFor("WEBM"));
    }
}
