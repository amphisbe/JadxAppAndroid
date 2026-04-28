package com.google.android.gms.internal.play_billing;

import Z1.a;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
final class zzgf extends zzgi {
    private final int zzc;

    public zzgf(byte[] bArr, int i7, int i9) {
        super(bArr);
        zzgk.zzh(0, i9, bArr.length);
        this.zzc = i9;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgi, com.google.android.gms.internal.play_billing.zzgk
    public final byte zza(int i7) {
        int i9 = this.zzc;
        if (((i9 - (i7 + 1)) | i7) >= 0) {
            return ((zzgi) this).zza[i7];
        }
        if (i7 < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC3879d.k(i7, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(a.e(i7, i9, "Index > length: ", ", "));
    }

    @Override // com.google.android.gms.internal.play_billing.zzgi, com.google.android.gms.internal.play_billing.zzgk
    public final byte zzb(int i7) {
        return ((zzgi) this).zza[i7];
    }

    @Override // com.google.android.gms.internal.play_billing.zzgi
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgi, com.google.android.gms.internal.play_billing.zzgk
    public final int zzd() {
        return this.zzc;
    }
}
