package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
final class zzxf {
    private int zza;
    private final SparseArray zzb;
    private final zzdn zzc;

    public zzxf() {
        this(new zzdn() { // from class: com.google.android.gms.internal.ads.zzxe
            @Override // com.google.android.gms.internal.ads.zzdn
            public final void zza(Object obj) {
            }
        });
    }

    public final Object zza(int i7) {
        SparseArray sparseArray;
        if (this.zza == -1) {
            this.zza = 0;
        }
        while (true) {
            int i9 = this.zza;
            if (i9 <= 0 || i7 >= this.zzb.keyAt(i9)) {
                break;
            }
            this.zza--;
        }
        while (true) {
            int i10 = this.zza;
            sparseArray = this.zzb;
            if (i10 >= sparseArray.size() - 1 || i7 < sparseArray.keyAt(this.zza + 1)) {
                break;
            }
            this.zza++;
        }
        return sparseArray.valueAt(this.zza);
    }

    public final Object zzb() {
        return this.zzb.valueAt(r0.size() - 1);
    }

    public final void zzc(int i7, Object obj) {
        if (this.zza == -1) {
            zzdd.zzf(this.zzb.size() == 0);
            this.zza = 0;
        }
        SparseArray sparseArray = this.zzb;
        if (sparseArray.size() > 0) {
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            zzdd.zzd(i7 >= iKeyAt);
            if (iKeyAt == i7) {
                this.zzc.zza(sparseArray.valueAt(sparseArray.size() - 1));
            }
        }
        sparseArray.append(i7, obj);
    }

    public final void zzd() {
        int i7 = 0;
        while (true) {
            SparseArray sparseArray = this.zzb;
            if (i7 >= sparseArray.size()) {
                this.zza = -1;
                sparseArray.clear();
                return;
            } else {
                this.zzc.zza(sparseArray.valueAt(i7));
                i7++;
            }
        }
    }

    public final void zze(int i7) {
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.zzb;
            if (i9 >= sparseArray.size() - 1) {
                return;
            }
            int i10 = i9 + 1;
            if (i7 < sparseArray.keyAt(i10)) {
                return;
            }
            this.zzc.zza(sparseArray.valueAt(i9));
            sparseArray.removeAt(i9);
            int i11 = this.zza;
            if (i11 > 0) {
                this.zza = i11 - 1;
            }
            i9 = i10;
        }
    }

    public final boolean zzf() {
        return this.zzb.size() == 0;
    }

    public zzxf(zzdn zzdnVar) {
        this.zzb = new SparseArray();
        this.zzc = zzdnVar;
        this.zza = -1;
    }
}
