package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgli extends zzglj {
    public zzgli(byte[] bArr) throws GeneralSecurityException {
        super(bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzglj
    public final zzglh zza(byte[] bArr, int i7) throws InvalidKeyException {
        return new zzglg(bArr, i7);
    }
}
