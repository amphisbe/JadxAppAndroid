package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaeo {
    private static final String[] zza = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int[] zzb = {44100, 48000, 32000};
    private static final int[] zzc = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    private static final int[] zzd = {32000, 48000, 56000, 64000, DataLoaderHelper.DATALOADER_KEY_MDL_OPTION_START, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    private static final int[] zze = {32000, 48000, 56000, 64000, DataLoaderHelper.DATALOADER_KEY_MDL_OPTION_START, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    private static final int[] zzf = {32000, TTVideoEngineInterface.GLOBAL_PLAYER_OPTION_MIN, 48000, 56000, 64000, DataLoaderHelper.DATALOADER_KEY_MDL_OPTION_START, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    private static final int[] zzg = {8000, 16000, 24000, 32000, TTVideoEngineInterface.GLOBAL_PLAYER_OPTION_MIN, 48000, 56000, 64000, DataLoaderHelper.DATALOADER_KEY_MDL_OPTION_START, 96000, 112000, 128000, 144000, 160000};

    public static int zzb(int i7) {
        int i9;
        int i10;
        int i11;
        int i12;
        if (!zzm(i7) || (i9 = (i7 >>> 19) & 3) == 1 || (i10 = (i7 >>> 17) & 3) == 0 || (i11 = (i7 >>> 12) & 15) == 0 || i11 == 15 || (i12 = (i7 >>> 10) & 3) == 3) {
            return -1;
        }
        int i13 = i11 - 1;
        int i14 = zzb[i12];
        if (i9 == 2) {
            i14 /= 2;
        } else if (i9 == 0) {
            i14 /= 4;
        }
        int i15 = (i7 >>> 9) & 1;
        if (i10 == 3) {
            return ((((i9 == 3 ? zzc[i13] : zzd[i13]) * 12) / i14) + i15) * 4;
        }
        int i16 = i9 == 3 ? i10 == 2 ? zze[i13] : zzf[i13] : zzg[i13];
        if (i9 == 3) {
            return Z1.a.A(i16, 144, i14, i15);
        }
        return Z1.a.A(i10 == 1 ? 72 : 144, i16, i14, i15);
    }

    public static int zzc(int i7) {
        int i9;
        int i10;
        if (!zzm(i7) || (i9 = (i7 >>> 19) & 3) == 1 || (i10 = (i7 >>> 17) & 3) == 0) {
            return -1;
        }
        int i11 = i7 >>> 12;
        int i12 = (i7 >>> 10) & 3;
        int i13 = i11 & 15;
        if (i13 == 0 || i13 == 15 || i12 == 3) {
            return -1;
        }
        return zzl(i9, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzl(int i7, int i9) {
        if (i9 == 1) {
            return i7 == 3 ? 1152 : 576;
        }
        if (i9 != 2) {
            return MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500;
        }
        return 1152;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzm(int i7) {
        return (i7 & (-2097152)) == -2097152;
    }
}
