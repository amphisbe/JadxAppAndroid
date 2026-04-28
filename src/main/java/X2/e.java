package X2;

import K2.x;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class e extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayDeque f8291c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f8292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IOException f8293b;

    static {
        char[] cArr = m.f8308a;
        f8291c = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f8292a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f8292a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i7) {
        this.f8292a.mark(i7);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f8292a.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.f8292a.read();
        } catch (IOException e2) {
            this.f8293b = e2;
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f8292a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        try {
            return this.f8292a.skip(j);
        } catch (IOException e2) {
            this.f8293b = e2;
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f8292a.read(bArr);
        } catch (IOException e2) {
            this.f8293b = e2;
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i9) throws IOException {
        try {
            return this.f8292a.read(bArr, i7, i9);
        } catch (IOException e2) {
            this.f8293b = e2;
            throw e2;
        }
    }
}
