package L6;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f5341a;

    @Override // java.io.OutputStream
    public final void write(int i7) {
        this.f5341a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f5341a += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i7, int i9) {
        int i10;
        if (i7 >= 0 && i7 <= bArr.length && i9 >= 0 && (i10 = i7 + i9) <= bArr.length && i10 >= 0) {
            this.f5341a += (long) i9;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
