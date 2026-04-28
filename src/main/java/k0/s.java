package k0;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileOutputStream f33643a;

    public s(FileOutputStream fileOutputStream) {
        Intrinsics.checkNotNullParameter(fileOutputStream, "fileOutputStream");
        this.f33643a = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.f33643a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i7) throws IOException {
        this.f33643a.write(i7);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] b8) throws IOException {
        Intrinsics.checkNotNullParameter(b8, "b");
        this.f33643a.write(b8);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bytes, int i7, int i9) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f33643a.write(bytes, i7, i9);
    }
}
