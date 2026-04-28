package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import java.util.Locale;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk {
    public static final zzk zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;

    @Nullable
    public final byte[] zze;
    public final int zzf;
    public final int zzg;
    private int zzh;

    static {
        zzi zziVar = new zzi();
        zziVar.zzc(1);
        zziVar.zzb(2);
        zziVar.zzd(3);
        zza = zziVar.zzg();
        zzi zziVar2 = new zzi();
        zziVar2.zzc(1);
        zziVar2.zzb(1);
        zziVar2.zzd(2);
        zziVar2.zzg();
        String str = zzex.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ zzk(int i7, int i9, int i10, byte[] bArr, int i11, int i12, zzj zzjVar) {
        this.zzb = i7;
        this.zzc = i9;
        this.zzd = i10;
        this.zze = bArr;
        this.zzf = i11;
        this.zzg = i12;
    }

    public static int zza(int i7) {
        if (i7 == 1) {
            return 1;
        }
        if (i7 != 9) {
            return (i7 == 4 || i7 == 5 || i7 == 6 || i7 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int zzb(int i7) {
        if (i7 == 1) {
            return 3;
        }
        if (i7 == 4) {
            return 10;
        }
        if (i7 == 13) {
            return 2;
        }
        if (i7 == 16) {
            return 6;
        }
        if (i7 != 18) {
            return (i7 == 6 || i7 == 7) ? 3 : -1;
        }
        return 7;
    }

    public static boolean zzg(@Nullable zzk zzkVar) {
        int i7;
        int i9;
        int i10;
        int i11;
        if (zzkVar == null) {
            return true;
        }
        int i12 = zzkVar.zzb;
        return (i12 == -1 || i12 == 1 || i12 == 2) && ((i7 = zzkVar.zzc) == -1 || i7 == 2) && (((i9 = zzkVar.zzd) == -1 || i9 == 3) && zzkVar.zze == null && (((i10 = zzkVar.zzg) == -1 || i10 == 8) && ((i11 = zzkVar.zzf) == -1 || i11 == 8)));
    }

    private static String zzh(int i7) {
        return i7 != -1 ? i7 != 1 ? i7 != 2 ? AbstractC3879d.k(i7, "Undefined color range ") : "Limited range" : "Full range" : "Unset color range";
    }

    private static String zzi(int i7) {
        return i7 != -1 ? i7 != 6 ? i7 != 1 ? i7 != 2 ? AbstractC3879d.k(i7, "Undefined color space ") : "BT601" : "BT709" : "BT2020" : "Unset color space";
    }

    private static String zzj(int i7) {
        return i7 != -1 ? i7 != 10 ? i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 6 ? i7 != 7 ? AbstractC3879d.k(i7, "Undefined color transfer ") : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzk.class == obj.getClass()) {
            zzk zzkVar = (zzk) obj;
            if (this.zzb == zzkVar.zzb && this.zzc == zzkVar.zzc && this.zzd == zzkVar.zzd && Arrays.equals(this.zze, zzkVar.zze) && this.zzf == zzkVar.zzf && this.zzg == zzkVar.zzg) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = this.zzh;
        if (i7 != 0) {
            return i7;
        }
        int iHashCode = ((((Arrays.hashCode(this.zze) + ((((((this.zzb + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + this.zzc) * 31) + this.zzd) * 31)) * 31) + this.zzf) * 31) + this.zzg;
        this.zzh = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        int i7 = this.zzf;
        int i9 = this.zzd;
        int i10 = this.zzc;
        String strZzi = zzi(this.zzb);
        String strZzh = zzh(i10);
        String strZzj = zzj(i9);
        String strI = i7 != -1 ? N.i(i7, "bit Luma") : "NA";
        int i11 = this.zzg;
        String strI2 = i11 != -1 ? N.i(i11, "bit Chroma") : "NA";
        boolean z3 = this.zze != null;
        StringBuilder sbQ = Z1.a.q("ColorInfo(", strZzi, ", ", strZzh, ", ");
        sbQ.append(strZzj);
        sbQ.append(", ");
        sbQ.append(z3);
        sbQ.append(", ");
        return com.mbridge.msdk.video.bt.component.e.j(sbQ, strI, ", ", strI2, ")");
    }

    public final zzi zzc() {
        return new zzi(this, null);
    }

    public final String zzd() {
        String str;
        String str2;
        if (zzf()) {
            String strZzi = zzi(this.zzb);
            String strZzh = zzh(this.zzc);
            String strZzj = zzj(this.zzd);
            String str3 = zzex.zza;
            Locale locale = Locale.US;
            str = strZzi + "/" + strZzh + "/" + strZzj;
        } else {
            str = "NA/NA/NA";
        }
        if (zze()) {
            str2 = this.zzf + "/" + this.zzg;
        } else {
            str2 = "NA/NA";
        }
        return AbstractC3879d.n(str, "/", str2);
    }

    public final boolean zze() {
        return (this.zzf == -1 || this.zzg == -1) ? false : true;
    }

    public final boolean zzf() {
        return (this.zzb == -1 || this.zzc == -1 || this.zzd == -1) ? false : true;
    }
}
