package com.google.android.gms.internal.ads;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
final class zzaqx extends FilterInputStream {
    private final long zza;
    private long zzb;

    public zzaqx(InputStream inputStream, long j) {
        super(inputStream);
        this.zza = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i7 = super.read();
        if (i7 != -1) {
            this.zzb++;
        }
        return i7;
    }

    public final long zza() {
        return this.zza - this.zzb;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i9) throws IOException {
        int i10 = super.read(bArr, i7, i9);
        if (i10 != -1) {
            this.zzb += (long) i10;
        }
        return i10;
    }
}
