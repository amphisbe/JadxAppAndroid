package com.google.android.gms.internal.measurement;

import com.ss.ttm.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
final class zzmo {
    private static boolean zza(byte b8) {
        return b8 > -65;
    }

    public static /* synthetic */ void zza(byte b8, byte b10, byte b11, byte b12, char[] cArr, int i7) throws zzkb {
        if (!zza(b10)) {
            if ((((b10 + 112) + (b8 << 28)) >> 30) == 0 && !zza(b11) && !zza(b12)) {
                int i9 = ((b8 & 7) << 18) | ((b10 & 63) << 12) | ((b11 & 63) << 6) | (b12 & 63);
                cArr[i7] = (char) ((i9 >>> 10) + 55232);
                cArr[i7 + 1] = (char) ((i9 & MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SWITCH_DOWN_BUFFER_THRESHOLD) + 56320);
                return;
            }
        }
        throw zzkb.zzd();
    }

    public static /* synthetic */ void zza(byte b8, char[] cArr, int i7) {
        cArr[i7] = (char) b8;
    }

    public static /* synthetic */ void zza(byte b8, byte b10, byte b11, char[] cArr, int i7) throws zzkb {
        if (!zza(b10) && ((b8 != -32 || b10 >= -96) && ((b8 != -19 || b10 < -96) && !zza(b11)))) {
            cArr[i7] = (char) (((b8 & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
            return;
        }
        throw zzkb.zzd();
    }

    public static /* synthetic */ void zza(byte b8, byte b10, char[] cArr, int i7) throws zzkb {
        if (b8 >= -62 && !zza(b10)) {
            cArr[i7] = (char) (((b8 & 31) << 6) | (b10 & 63));
            return;
        }
        throw zzkb.zzd();
    }
}
