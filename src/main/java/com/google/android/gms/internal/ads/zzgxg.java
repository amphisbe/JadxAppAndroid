package com.google.android.gms.internal.ads;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
final class zzgxg extends FilterInputStream {
    private int zza;

    public zzgxg(InputStream inputStream, int i7) {
        super(inputStream);
        this.zza = i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        return Math.min(super.available(), this.zza);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (this.zza <= 0) {
            return -1;
        }
        int i7 = super.read();
        if (i7 >= 0) {
            this.zza--;
        }
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        int iSkip = (int) super.skip(Math.min(j, this.zza));
        if (iSkip >= 0) {
            this.zza -= iSkip;
        }
        return iSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i9) throws IOException {
        int i10 = this.zza;
        if (i10 <= 0) {
            return -1;
        }
        int i11 = super.read(bArr, i7, Math.min(i9, i10));
        if (i11 >= 0) {
            this.zza -= i11;
        }
        return i11;
    }
}
