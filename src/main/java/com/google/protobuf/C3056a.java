package com.google.protobuf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.google.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3056a extends FilterInputStream {
    private int limit;

    public C3056a(InputStream inputStream, int i7) {
        super(inputStream);
        this.limit = i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        return Math.min(super.available(), this.limit);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.limit <= 0) {
            return -1;
        }
        int i7 = super.read();
        if (i7 >= 0) {
            this.limit--;
        }
        return i7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        int iSkip = (int) super.skip(Math.min(j, this.limit));
        if (iSkip >= 0) {
            this.limit -= iSkip;
        }
        return iSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i7, int i9) throws IOException {
        int i10 = this.limit;
        if (i10 <= 0) {
            return -1;
        }
        int i11 = super.read(bArr, i7, Math.min(i9, i10));
        if (i11 >= 0) {
            this.limit -= i11;
        }
        return i11;
    }
}
