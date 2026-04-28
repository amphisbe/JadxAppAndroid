package com.google.android.gms.internal.auth;

import Z1.a;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzdz extends zzec {
    private final int zzc;

    public zzdz(byte[] bArr, int i7, int i9) {
        super(bArr);
        zzef.zzi(0, i9, bArr.length);
        this.zzc = i9;
    }

    @Override // com.google.android.gms.internal.auth.zzec, com.google.android.gms.internal.auth.zzef
    public final byte zza(int i7) {
        int i9 = this.zzc;
        if (((i9 - (i7 + 1)) | i7) >= 0) {
            return this.zza[i7];
        }
        if (i7 < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC3879d.k(i7, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(a.e(i7, i9, "Index > length: ", ", "));
    }

    @Override // com.google.android.gms.internal.auth.zzec, com.google.android.gms.internal.auth.zzef
    public final byte zzb(int i7) {
        return this.zza[i7];
    }

    @Override // com.google.android.gms.internal.auth.zzec
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.auth.zzec, com.google.android.gms.internal.auth.zzef
    public final int zzd() {
        return this.zzc;
    }
}
