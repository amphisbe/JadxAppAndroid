package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes2.dex */
public final class zzazs {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final boolean zzd;
    private final zzbah zze;
    private final zzbap zzf;
    private int zzn;
    private final Object zzg = new Object();
    private final ArrayList zzh = new ArrayList();
    private final ArrayList zzi = new ArrayList();
    private final ArrayList zzj = new ArrayList();
    private int zzk = 0;
    private int zzl = 0;
    private int zzm = 0;
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";

    public zzazs(int i7, int i9, int i10, int i11, int i12, int i13, int i14, boolean z3) {
        this.zza = i7;
        this.zzb = i9;
        this.zzc = i10;
        this.zzd = z3;
        this.zze = new zzbah(i11);
        this.zzf = new zzbap(i12, i13, i14);
    }

    private final void zzm(@Nullable String str, boolean z3, float f5, float f10, float f11, float f12) {
        if (str != null) {
            if (str.length() < this.zzc) {
                return;
            }
            synchronized (this.zzg) {
                try {
                    this.zzh.add(str);
                    this.zzk += str.length();
                    if (z3) {
                        this.zzi.add(str);
                        this.zzj.add(new zzbad(f5, f10, f11, f12, r10.size() - 1));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static final String zzn(ArrayList arrayList, int i7) {
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            sb2.append((String) arrayList.get(i9));
            sb2.append(' ');
            i9++;
            if (sb2.length() > 100) {
                break;
            }
        }
        sb2.deleteCharAt(sb2.length() - 1);
        String string = sb2.toString();
        return string.length() < 100 ? string : string.substring(0, 100);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzazs)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        String str = ((zzazs) obj).zzo;
        return str != null && str.equals(this.zzo);
    }

    public final int hashCode() {
        return this.zzo.hashCode();
    }

    public final String toString() {
        ArrayList arrayList = this.zzh;
        int i7 = this.zzl;
        int i9 = this.zzn;
        int i10 = this.zzk;
        String strZzn = zzn(arrayList, 100);
        String strZzn2 = zzn(this.zzi, 100);
        String str = this.zzo;
        String str2 = this.zzp;
        String str3 = this.zzq;
        StringBuilder sbS = AbstractC3879d.s("ActivityContent fetchId: ", i7, " score:", i9, " total_length:");
        AbstractC4653o.c(i10, "\n text: ", strZzn, "\n viewableText", sbS);
        AbstractC3879d.w(sbS, strZzn2, "\n signture: ", str, "\n viewableSignture: ");
        return Z1.a.m(sbS, str2, "\n viewableSignatureForVertical: ", str3);
    }

    public final int zza(int i7, int i9) {
        if (this.zzd) {
            return this.zzb;
        }
        return (i9 * this.zzb) + (i7 * this.zza);
    }

    public final int zzb() {
        return this.zzk;
    }

    public final String zzc() {
        return this.zzo;
    }

    public final String zzd() {
        return this.zzq;
    }

    public final void zze() {
        synchronized (this.zzg) {
            this.zzm--;
        }
    }

    public final void zzf() {
        synchronized (this.zzg) {
            this.zzm++;
        }
    }

    public final void zzg(int i7) {
        this.zzl = i7;
    }

    public final void zzh(String str, boolean z3, float f5, float f10, float f11, float f12) {
        zzm(str, z3, f5, f10, f11, f12);
    }

    public final void zzi(String str, boolean z3, float f5, float f10, float f11, float f12) {
        zzm(str, z3, f5, f10, f11, f12);
        synchronized (this.zzg) {
            try {
                if (this.zzm < 0) {
                    int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zze("ActivityContent: negative number of WebViews.");
                }
                zzj();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzj() {
        synchronized (this.zzg) {
            try {
                int iZza = zza(this.zzk, this.zzl);
                if (iZza > this.zzn) {
                    this.zzn = iZza;
                    if (!com.google.android.gms.ads.internal.zzv.zzp().zzi().zzK()) {
                        zzbah zzbahVar = this.zze;
                        this.zzo = zzbahVar.zza(this.zzh);
                        this.zzp = zzbahVar.zza(this.zzi);
                    }
                    if (!com.google.android.gms.ads.internal.zzv.zzp().zzi().zzL()) {
                        this.zzq = this.zzf.zza(this.zzi, this.zzj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzk() {
        synchronized (this.zzg) {
            try {
                int iZza = zza(this.zzk, this.zzl);
                if (iZza > this.zzn) {
                    this.zzn = iZza;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzl() {
        boolean z3;
        synchronized (this.zzg) {
            z3 = this.zzm == 0;
        }
        return z3;
    }
}
