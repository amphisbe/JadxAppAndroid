package A0;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: A0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0323a extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileOutputStream f18a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19b = false;

    public C0323a(File file) {
        this.f18a = new FileOutputStream(file);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.f18a;
        if (this.f19b) {
            return;
        }
        this.f19b = true;
        flush();
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException e2) {
            b.s("AtomicFile", "Failed to sync file descriptor:", e2);
        }
        fileOutputStream.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.f18a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i7) throws IOException {
        this.f18a.write(i7);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.f18a.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i7, int i9) throws IOException {
        this.f18a.write(bArr, i7, i9);
    }
}
