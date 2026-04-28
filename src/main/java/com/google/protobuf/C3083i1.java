package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;

/* JADX INFO: renamed from: com.google.protobuf.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3083i1 extends InputStream {
    private final ByteBuffer buf;
    final /* synthetic */ C3086j1 this$0;

    public C3083i1(C3086j1 c3086j1) {
        this.this$0 = c3086j1;
        this.buf = c3086j1.buffer.slice();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.buf.remaining();
    }

    @Override // java.io.InputStream
    public void mark(int i7) {
        C0.mark(this.buf);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.buf.hasRemaining()) {
            return this.buf.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        try {
            C0.reset(this.buf);
        } catch (InvalidMarkException e2) {
            throw new IOException(e2);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i9) throws IOException {
        if (!this.buf.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i9, this.buf.remaining());
        this.buf.get(bArr, i7, iMin);
        return iMin;
    }
}
