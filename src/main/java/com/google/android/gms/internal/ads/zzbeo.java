package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public class zzbeo {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    public zzbeo(String str, Object obj, int i7) {
        this.zza = str;
        this.zzb = obj;
        this.zzc = i7;
    }

    public static zzbeo zza(String str, double d9) {
        return new zzbeo(str, Double.valueOf(d9), 3);
    }

    public static zzbeo zzb(String str, long j) {
        return new zzbeo(str, Long.valueOf(j), 2);
    }

    public static zzbeo zzc(String str, String str2) {
        return new zzbeo("gad:dynamite_module:experiment_id", "", 4);
    }

    public static zzbeo zzd(String str, boolean z3) {
        return new zzbeo(str, Boolean.valueOf(z3), 1);
    }

    public final Object zze() {
        zzbft zzbftVarZza = zzbfv.zza();
        if (zzbftVarZza != null) {
            int i7 = this.zzc - 1;
            return i7 != 0 ? i7 != 1 ? i7 != 2 ? zzbftVarZza.zzd(this.zza, (String) this.zzb) : zzbftVarZza.zzb(this.zza, ((Double) this.zzb).doubleValue()) : zzbftVarZza.zzc(this.zza, ((Long) this.zzb).longValue()) : zzbftVarZza.zza(this.zza, ((Boolean) this.zzb).booleanValue());
        }
        if (zzbfv.zzb() != null) {
            zzbfv.zzb().zza();
        }
        return this.zzb;
    }
}
