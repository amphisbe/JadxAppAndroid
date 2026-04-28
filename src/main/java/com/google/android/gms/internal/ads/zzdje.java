package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import r.k;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdje {
    public static final zzdje zza = new zzdje(new zzdjc());

    @Nullable
    private final zzbhq zzb;

    @Nullable
    private final zzbhn zzc;

    @Nullable
    private final zzbid zzd;

    @Nullable
    private final zzbia zze;

    @Nullable
    private final zzbmy zzf;
    private final k zzg;
    private final k zzh;

    @Nullable
    public final zzbhn zza() {
        return this.zzc;
    }

    @Nullable
    public final zzbhq zzb() {
        return this.zzb;
    }

    @Nullable
    public final zzbht zzc(String str) {
        return (zzbht) this.zzh.getOrDefault(str, null);
    }

    @Nullable
    public final zzbhw zzd(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return (zzbhw) this.zzg.getOrDefault(str, null);
    }

    @Nullable
    public final zzbia zze() {
        return this.zze;
    }

    @Nullable
    public final zzbid zzf() {
        return this.zzd;
    }

    @Nullable
    public final zzbmy zzg() {
        return this.zzf;
    }

    public final ArrayList zzh() {
        k kVar = this.zzg;
        ArrayList arrayList = new ArrayList(kVar.f36573c);
        for (int i7 = 0; i7 < kVar.f36573c; i7++) {
            arrayList.add((String) kVar.i(i7));
        }
        return arrayList;
    }

    public final ArrayList zzi() {
        ArrayList arrayList = new ArrayList();
        if (this.zzd != null) {
            arrayList.add(Integer.toString(6));
        }
        if (this.zzb != null) {
            arrayList.add(Integer.toString(1));
        }
        if (this.zzc != null) {
            arrayList.add(Integer.toString(2));
        }
        if (!this.zzg.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (this.zzf != null) {
            arrayList.add(Integer.toString(7));
        }
        return arrayList;
    }

    private zzdje(zzdjc zzdjcVar) {
        this.zzb = zzdjcVar.zza;
        this.zzc = zzdjcVar.zzb;
        this.zzd = zzdjcVar.zzc;
        this.zzg = new k(zzdjcVar.zzf);
        this.zzh = new k(zzdjcVar.zzg);
        this.zze = zzdjcVar.zzd;
        this.zzf = zzdjcVar.zze;
    }
}
