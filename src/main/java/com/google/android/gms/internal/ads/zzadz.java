package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzadz {
    public static int zza(int i7) {
        if (i7 == 20) {
            return 63750;
        }
        if (i7 == 30) {
            return 2250000;
        }
        switch (i7) {
            case 5:
                return DataLoaderHelper.DATALOADER_KEY_MDL_OPTION_START;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return TTVideoEngineInterface.GLOBAL_PLAYER_OPTION_MIN;
            case 10:
                return DefaultOggSeeker.MATCH_BYTE_RANGE;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i7) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static int zzb(zzadw zzadwVar, byte[] bArr, int i7, int i9) throws IOException {
        int i10 = 0;
        while (i10 < i9) {
            int iZzb = zzadwVar.zzb(bArr, i7 + i10, i9 - i10);
            if (iZzb == -1) {
                break;
            }
            i10 += iZzb;
        }
        return i10;
    }

    public static void zzc(boolean z3, @Nullable String str) throws zzaz {
        if (!z3) {
            throw zzaz.zza(str, null);
        }
    }

    public static boolean zzd(zzadw zzadwVar, byte[] bArr, int i7, int i9, boolean z3) throws IOException {
        try {
            return zzadwVar.zzm(bArr, 0, i9, z3);
        } catch (EOFException e2) {
            if (z3) {
                return false;
            }
            throw e2;
        }
    }

    public static boolean zze(zzadw zzadwVar, byte[] bArr, int i7, int i9) throws IOException {
        try {
            zzadwVar.zzi(bArr, i7, i9);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean zzf(zzadw zzadwVar, int i7) throws IOException {
        try {
            zzadwVar.zzk(i7);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
