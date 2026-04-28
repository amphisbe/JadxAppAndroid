package com.google.android.gms.internal.fido;

import Z1.a;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzgr extends zzgu {
    private final int zzc;
    private final int zzd;

    public zzgr(byte[] bArr, int i7, int i9) {
        super(bArr);
        zzgx.zzj(i7, i7 + i9, bArr.length);
        this.zzc = i7;
        this.zzd = i9;
    }

    @Override // com.google.android.gms.internal.fido.zzgu, com.google.android.gms.internal.fido.zzgx
    public final byte zza(int i7) {
        int i9 = this.zzd;
        if (((i9 - (i7 + 1)) | i7) >= 0) {
            return this.zza[this.zzc + i7];
        }
        if (i7 < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC3879d.k(i7, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(a.e(i7, i9, "Index > length: ", ", "));
    }

    @Override // com.google.android.gms.internal.fido.zzgu, com.google.android.gms.internal.fido.zzgx
    public final byte zzb(int i7) {
        return this.zza[this.zzc + i7];
    }

    @Override // com.google.android.gms.internal.fido.zzgu
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.zzgu, com.google.android.gms.internal.fido.zzgx
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.fido.zzgu, com.google.android.gms.internal.fido.zzgx
    public final void zze(byte[] bArr, int i7, int i9, int i10) {
        System.arraycopy(this.zza, this.zzc, bArr, 0, i10);
    }
}
