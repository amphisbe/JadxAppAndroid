package x6;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: x6.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4600i extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4602k f38764c;

    public C4600i(C4602k c4602k, C4599h c4599h) {
        this.f38764c = c4602k;
        this.f38762a = c4602k.o(c4599h.f38760a + 4);
        this.f38763b = c4599h.f38761b;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i9) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        if ((i7 | i9) < 0 || i9 > bArr.length - i7) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i10 = this.f38763b;
        if (i10 <= 0) {
            return -1;
        }
        if (i9 > i10) {
            i9 = i10;
        }
        int i11 = this.f38762a;
        C4602k c4602k = this.f38764c;
        c4602k.l(i11, i7, i9, bArr);
        this.f38762a = c4602k.o(this.f38762a + i9);
        this.f38763b -= i9;
        return i9;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f38763b == 0) {
            return -1;
        }
        C4602k c4602k = this.f38764c;
        c4602k.f38766a.seek(this.f38762a);
        int i7 = c4602k.f38766a.read();
        this.f38762a = c4602k.o(this.f38762a + 1);
        this.f38763b--;
        return i7;
    }
}
