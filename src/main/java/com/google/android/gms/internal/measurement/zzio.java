package com.google.android.gms.internal.measurement;

import Z1.a;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
final class zzio extends zziv {
    private final int zzc;
    private final int zzd;

    public zzio(byte[] bArr, int i7, int i9) {
        super(bArr);
        zzik.zza(i7, i7 + i9, bArr.length);
        this.zzc = i7;
        this.zzd = i9;
    }

    @Override // com.google.android.gms.internal.measurement.zziv, com.google.android.gms.internal.measurement.zzik
    public final byte zza(int i7) {
        int iZzb = zzb();
        if (((iZzb - (i7 + 1)) | i7) >= 0) {
            return this.zzb[this.zzc + i7];
        }
        if (i7 < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC3879d.k(i7, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(a.e(i7, iZzb, "Index > length: ", ", "));
    }

    @Override // com.google.android.gms.internal.measurement.zziv, com.google.android.gms.internal.measurement.zzik
    public final byte zzb(int i7) {
        return this.zzb[this.zzc + i7];
    }

    @Override // com.google.android.gms.internal.measurement.zziv
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zziv, com.google.android.gms.internal.measurement.zzik
    public final int zzb() {
        return this.zzd;
    }
}
