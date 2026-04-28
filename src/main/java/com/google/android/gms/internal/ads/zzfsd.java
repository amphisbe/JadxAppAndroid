package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import m.AbstractC3879d;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes2.dex */
class zzfsd {
    static final String zza = new UUID(0, 0).toString();
    final zzfsc zzb;
    final zzfsb zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;

    public zzfsd(Context context, String str, String str2, String str3) {
        this.zzb = zzfsc.zzb(context);
        this.zzc = zzfsb.zza(context);
        this.zzd = str;
        this.zze = str.concat("_3p");
        this.zzf = str2;
        this.zzg = str2.concat("_3p");
        this.zzh = str3;
    }

    private final String zzh(String str, String str2, String str3) {
        if (str2 != null && str3 != null) {
            return UUID.nameUUIDFromBytes(AbstractC3879d.n(str, str2, str3).getBytes(StandardCharsets.UTF_8)).toString();
        }
        StringBuilder sbC = AbstractC4428f.c(this.zzh, ": Invalid argument to generate PAIDv1 on 3p traffic, Ad ID is not null, package name is ");
        sbC.append(str2 == null ? "null" : "not null");
        sbC.append(", hashKey is ");
        sbC.append(str3 == null ? "null" : "not null");
        throw new IllegalArgumentException(sbC.toString());
    }

    public final long zza(boolean z3) {
        return this.zzb.zza(z3 ? this.zzg : this.zzf, -1L);
    }

    public final zzfsa zzb(@Nullable String str, @Nullable String str2, long j, boolean z3) throws IOException {
        if (str != null) {
            try {
                UUID.fromString(str);
                if (!str.equals(zza)) {
                    String strZze = zze(true);
                    String strZzc = this.zzb.zzc("paid_3p_hash_key", null);
                    if (strZze != null && strZzc != null && !strZze.equals(zzh(str, str2, strZzc))) {
                        return zzc(str, str2);
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            return new zzfsa();
        }
        boolean z7 = str != null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            throw new IllegalStateException(this.zzh.concat(": Invalid negative current timestamp. Updating PAID failed"));
        }
        long jZza = zza(z7);
        if (jZza != -1) {
            if (jCurrentTimeMillis < jZza) {
                this.zzb.zzd(z7 ? this.zzg : this.zzf, Long.valueOf(jCurrentTimeMillis));
            } else if (jCurrentTimeMillis >= jZza + j) {
                return zzc(str, str2);
            }
        }
        String strZze2 = zze(z7);
        return (strZze2 != null || z3) ? new zzfsa(strZze2, zza(z7)) : zzc(str, str2);
    }

    public final zzfsa zzc(String str, String str2) throws IOException {
        if (str == null) {
            return zzd(UUID.randomUUID().toString(), false);
        }
        String string = UUID.randomUUID().toString();
        this.zzb.zzd("paid_3p_hash_key", string);
        return zzd(zzh(str, str2, string), true);
    }

    public final zzfsa zzd(String str, boolean z3) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            throw new IllegalStateException(this.zzh.concat(": Invalid negative current timestamp. Updating PAID failed"));
        }
        zzfsc zzfscVar = this.zzb;
        zzfscVar.zzd(z3 ? this.zzg : this.zzf, Long.valueOf(jCurrentTimeMillis));
        zzfscVar.zzd(z3 ? this.zze : this.zzd, str);
        return new zzfsa(str, jCurrentTimeMillis);
    }

    public final String zze(boolean z3) {
        return this.zzb.zzc(z3 ? this.zze : this.zzd, null);
    }

    public final void zzf(boolean z3) throws IOException {
        String str = z3 ? this.zzg : this.zzf;
        zzfsc zzfscVar = this.zzb;
        zzfscVar.zze(str);
        zzfscVar.zze(z3 ? this.zze : this.zzd);
    }

    public final boolean zzg(boolean z3) {
        return this.zzb.zzg(this.zzd);
    }
}
