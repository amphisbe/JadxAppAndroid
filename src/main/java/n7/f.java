package n7;

import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.VideoRef;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f35017a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[][] f35018b = {new int[]{VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266, 48, 15, 111, 62}, new int[]{23, 68, 144, 134, 240, 92, 254}, new int[]{28, 24, 185, 166, 223, 248, 116, 255, 110, 61}, new int[]{175, 138, 205, 12, MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY, IVideoEventLogger.LOGGER_OPTION_ENGINE_CODE_OPTIMIZATION, 39, 245, 60, 97, 120}, new int[]{41, 153, 158, 91, 61, 42, 142, 213, 97, 178, 100, 242}, new int[]{156, 97, 192, 252, 95, 9, 157, 119, 138, 45, 18, 186, 83, 185}, new int[]{83, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, 100, 39, MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION, 75, 66, 61, 241, 213, 109, 129, 94, 254, 225, 48, 90, MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION}, new int[]{15, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, 244, 9, VideoRef.VALUE_VIDEO_REF_FIRST_SUB_VID, 71, IVideoEventLogger.LOGGER_OPTION_ENGINE_CODE_OPTIMIZATION, 2, MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION, 160, 153, 145, 253, 79, 108, 82, 27, 174, 186, 172}, new int[]{52, 190, 88, 205, 109, 39, 176, 21, 155, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, 251, 223, 155, 21, 5, 172, 254, 124, 12, 181, 184, 96, 50, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_COUNT}, new int[]{211, 231, 43, 97, 71, 96, 103, 174, 37, 151, 170, 53, 75, 34, 249, 121, 17, 138, 110, 213, 141, 136, 120, 151, VideoRef.VALUE_VIDEO_REF_FIRST_SUB_VID, IVideoEventLogger.LOGGER_OPTION_ENGINE_CODE_OPTIMIZATION, 93, 255}, new int[]{245, 127, 242, 218, 130, 250, 162, 181, 102, 120, 84, 179, 220, 251, 80, 182, VideoRef.VALUE_VIDEO_REF_HAS_EMBEDED_SUBTITLE, 18, 2, 4, 68, 33, 101, 137, 95, 119, 115, 44, 175, 184, 59, 25, 225, 98, 81, 112}, new int[]{77, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_COUNT, 137, 31, 19, 38, 22, 153, 247, 105, 122, 2, 245, 133, 242, 8, 175, 95, 100, 9, 167, 105, 214, 111, 57, 121, 21, 1, 253, 57, 54, 101, 248, 202, 69, 50, 150, 177, 226, 5, 9, 5}, new int[]{245, 132, 172, 223, 96, 32, 117, 22, 238, 133, 238, 231, 205, MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION, VideoRef.VALUE_VIDEO_REF_PALLAS_VID_LABELS, 87, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 106, 16, 147, 118, 23, 37, 90, 170, 205, 131, 88, 120, 100, 66, 138, 186, 240, 82, 44, 176, 87, 187, 147, 160, 175, 69, 213, 92, 253, 225, 19}, new int[]{175, 9, 223, 238, 12, 17, 220, 208, 100, 29, 175, 170, 230, 192, 215, VideoRef.VALUE_VIDEO_REF_AI_BARRAGE_URL, 150, 159, 36, 223, 38, 200, 132, 54, VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266, 146, 218, VideoRef.VALUE_VIDEO_REF_ORIGINAL_AUDIO_INFO_LIST, 117, 203, 29, VideoRef.VALUE_VIDEO_REF_CATEGORY, 144, 238, 22, 150, 201, 117, 62, 207, 164, 13, 137, 245, 127, 67, 247, 28, 155, 43, 203, 107, VideoRef.VALUE_VIDEO_REF_FIRST_SUB_VID, 53, 143, 46}, new int[]{242, 93, 169, 50, 144, 210, 39, 118, 202, MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION, 201, 189, 143, 108, MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, 37, 185, 112, 134, 230, 245, 63, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, 190, 250, 106, 185, 221, 175, 64, 114, 71, 161, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, 130, MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION, 17, 163, 31, 176, 170, 4, 107, VideoRef.VALUE_VIDEO_REF_CATEGORY, 7, 94, 166, 224, 124, 86, 47, 11, 204}, new int[]{220, VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266, 173, 89, 251, 149, 159, 56, 89, 33, 147, 244, 154, 36, 73, 127, 213, 136, 248, 180, VideoRef.VALUE_VIDEO_REF_ORIGINAL_AUDIO_INFO_LIST, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, 158, 177, 68, 122, 93, 213, 15, 160, VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, VideoRef.VALUE_VIDEO_REF_CONST_DEPTH, 66, 139, 153, 185, 202, 167, 179, 25, 220, VideoRef.VALUE_VIDEO_REF_CATEGORY, 96, 210, 231, 136, 223, VideoRef.VALUE_VIDEO_REF_SUBTITLE_POSITION_X, 181, 241, 59, 52, 172, 25, 49, VideoRef.VALUE_VIDEO_REF_CATEGORY, 211, 189, 64, 54, 108, 153, 132, 63, 96, 103, 82, 186}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f35019c = new int[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f35020d = new int[255];

    static {
        int i7 = 1;
        for (int i9 = 0; i9 < 255; i9++) {
            f35020d[i9] = i7;
            f35019c[i7] = i9;
            i7 <<= 1;
            if (i7 >= 256) {
                i7 ^= 301;
            }
        }
    }

    public static String a(int i7, String str) {
        int[] iArr;
        int[] iArr2;
        int i9;
        int i10;
        int length = str.length();
        int i11 = 0;
        while (true) {
            if (i11 >= 16) {
                i11 = -1;
                break;
            }
            if (f35017a[i11] == i7) {
                break;
            }
            i11++;
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("Illegal number of error correction codewords specified: ".concat(String.valueOf(i7)));
        }
        int[] iArr3 = f35018b[i11];
        char[] cArr = new char[i7];
        for (int i12 = 0; i12 < i7; i12++) {
            cArr[i12] = 0;
        }
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = i7 - 1;
            int iCharAt = cArr[i14] ^ str.charAt(i13);
            while (true) {
                iArr = f35019c;
                iArr2 = f35020d;
                if (i14 <= 0) {
                    break;
                }
                if (iCharAt == 0 || (i10 = iArr3[i14]) == 0) {
                    cArr[i14] = cArr[i14 - 1];
                } else {
                    cArr[i14] = (char) (iArr2[(iArr[iCharAt] + iArr[i10]) % 255] ^ cArr[i14 - 1]);
                }
                i14--;
            }
            if (iCharAt == 0 || (i9 = iArr3[0]) == 0) {
                cArr[0] = 0;
            } else {
                cArr[0] = (char) iArr2[(iArr[iCharAt] + iArr[i9]) % 255];
            }
        }
        char[] cArr2 = new char[i7];
        for (int i15 = 0; i15 < i7; i15++) {
            cArr2[i15] = cArr[(i7 - i15) - 1];
        }
        return String.valueOf(cArr2);
    }
}
