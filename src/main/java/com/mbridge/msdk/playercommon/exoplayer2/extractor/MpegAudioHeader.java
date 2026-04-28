package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import Z1.a;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttm.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public final class MpegAudioHeader {
    public static final int MAX_FRAME_SIZE_BYTES = 4096;
    public int bitrate;
    public int channels;
    public int frameSize;
    public String mimeType;
    public int sampleRate;
    public int samplesPerFrame;
    public int version;
    private static final String[] MIME_TYPE_BY_LAYER = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int[] SAMPLING_RATE_V1 = {44100, 48000, 32000};
    private static final int[] BITRATE_V1_L1 = {32, 64, 96, 128, 160, 192, 224, 256, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, 320, 352, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500, 416, 448};
    private static final int[] BITRATE_V2_L1 = {32, 48, 56, 64, 80, 96, 112, 128, 144, 160, 176, 192, 224, 256};
    private static final int[] BITRATE_V1_L2 = {32, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500};
    private static final int[] BITRATE_V1_L3 = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320};
    private static final int[] BITRATE_V2 = {8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160};

    public static int getFrameSize(int i7) {
        int i9;
        int i10;
        int i11;
        int i12;
        if ((i7 & (-2097152)) != -2097152 || (i9 = (i7 >>> 19) & 3) == 1 || (i10 = (i7 >>> 17) & 3) == 0 || (i11 = (i7 >>> 12) & 15) == 0 || i11 == 15 || (i12 = (i7 >>> 10) & 3) == 3) {
            return -1;
        }
        int i13 = SAMPLING_RATE_V1[i12];
        if (i9 == 2) {
            i13 /= 2;
        } else if (i9 == 0) {
            i13 /= 4;
        }
        int i14 = (i7 >>> 9) & 1;
        if (i10 == 3) {
            return ((((i9 == 3 ? BITRATE_V1_L1[i11 - 1] : BITRATE_V2_L1[i11 - 1]) * 12000) / i13) + i14) * 4;
        }
        int i15 = i9 == 3 ? i10 == 2 ? BITRATE_V1_L2[i11 - 1] : BITRATE_V1_L3[i11 - 1] : BITRATE_V2[i11 - 1];
        if (i9 == 3) {
            return a.A(i15, 144000, i13, i14);
        }
        return a.A(i10 == 1 ? DefaultOggSeeker.MATCH_RANGE : 144000, i15, i13, i14);
    }

    public static boolean populateHeader(int i7, MpegAudioHeader mpegAudioHeader) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iA;
        int i14;
        if ((i7 & (-2097152)) != -2097152 || (i9 = (i7 >>> 19) & 3) == 1 || (i10 = (i7 >>> 17) & 3) == 0 || (i11 = (i7 >>> 12) & 15) == 0 || i11 == 15 || (i12 = (i7 >>> 10) & 3) == 3) {
            return false;
        }
        int i15 = SAMPLING_RATE_V1[i12];
        if (i9 == 2) {
            i15 /= 2;
        } else if (i9 == 0) {
            i15 /= 4;
        }
        int i16 = i15;
        int i17 = (i7 >>> 9) & 1;
        if (i10 == 3) {
            i13 = i9 == 3 ? BITRATE_V1_L1[i11 - 1] : BITRATE_V2_L1[i11 - 1];
            i14 = 384;
            iA = (((i13 * 12000) / i16) + i17) * 4;
        } else {
            if (i9 == 3) {
                i13 = i10 == 2 ? BITRATE_V1_L2[i11 - 1] : BITRATE_V1_L3[i11 - 1];
                iA = a.A(i13, 144000, i16, i17);
            } else {
                i13 = BITRATE_V2[i11 - 1];
                i = i10 == 1 ? 576 : 1152;
                iA = a.A(i10 == 1 ? DefaultOggSeeker.MATCH_RANGE : 144000, i13, i16, i17);
            }
            i14 = i;
        }
        mpegAudioHeader.setValues(i9, MIME_TYPE_BY_LAYER[3 - i10], iA, i16, ((i7 >> 6) & 3) == 3 ? 1 : 2, i13 * 1000, i14);
        return true;
    }

    private void setValues(int i7, String str, int i9, int i10, int i11, int i12, int i13) {
        this.version = i7;
        this.mimeType = str;
        this.frameSize = i9;
        this.sampleRate = i10;
        this.channels = i11;
        this.bitrate = i12;
        this.samplesPerFrame = i13;
    }
}
