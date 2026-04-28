package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbm {
    public final int zza;
    public final String zzb;
    public final int zzc;
    private final zzz[] zzd;
    private int zze;

    static {
        String str = zzex.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public zzbm(String str, zzz... zzzVarArr) {
        int length = zzzVarArr.length;
        int i7 = 1;
        zzdd.zzd(length > 0);
        this.zzb = str;
        this.zzd = zzzVarArr;
        this.zza = length;
        int iZzb = zzay.zzb(zzzVarArr[0].zzo);
        this.zzc = iZzb == -1 ? zzay.zzb(zzzVarArr[0].zzn) : iZzb;
        String strZzc = zzc(zzzVarArr[0].zzd);
        int i9 = zzzVarArr[0].zzf | 16384;
        while (true) {
            zzz[] zzzVarArr2 = this.zzd;
            if (i7 >= zzzVarArr2.length) {
                return;
            }
            if (!strZzc.equals(zzc(zzzVarArr2[i7].zzd))) {
                zzz[] zzzVarArr3 = this.zzd;
                zzd("languages", zzzVarArr3[0].zzd, zzzVarArr3[i7].zzd, i7);
                return;
            } else {
                zzz[] zzzVarArr4 = this.zzd;
                if (i9 != (zzzVarArr4[i7].zzf | 16384)) {
                    zzd("role flags", Integer.toBinaryString(zzzVarArr4[0].zzf), Integer.toBinaryString(this.zzd[i7].zzf), i7);
                    return;
                }
                i7++;
            }
        }
    }

    private static String zzc(@Nullable String str) {
        return (str == null || str.equals(C.LANGUAGE_UNDETERMINED)) ? "" : str;
    }

    private static void zzd(String str, @Nullable String str2, @Nullable String str3, int i7) {
        StringBuilder sbQ = Z1.a.q("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbQ.append(str3);
        sbQ.append("' (track ");
        sbQ.append(i7);
        sbQ.append(")");
        zzea.zzd("TrackGroup", "", new IllegalStateException(sbQ.toString()));
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbm.class == obj.getClass()) {
            zzbm zzbmVar = (zzbm) obj;
            if (this.zzb.equals(zzbmVar.zzb) && Arrays.equals(this.zzd, zzbmVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = this.zze;
        if (i7 != 0) {
            return i7;
        }
        int iHashCode = this.zzb.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER;
        int iHashCode2 = Arrays.hashCode(this.zzd) + (iHashCode * 31);
        this.zze = iHashCode2;
        return iHashCode2;
    }

    public final String toString() {
        return Z1.a.m(new StringBuilder(), this.zzb, ": ", Arrays.toString(this.zzd));
    }

    public final int zza(zzz zzzVar) {
        int i7 = 0;
        while (true) {
            zzz[] zzzVarArr = this.zzd;
            if (i7 >= zzzVarArr.length) {
                return -1;
            }
            if (zzzVar == zzzVarArr[i7]) {
                return i7;
            }
            i7++;
        }
    }

    public final zzz zzb(int i7) {
        return this.zzd[i7];
    }
}
