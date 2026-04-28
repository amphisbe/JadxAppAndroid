package x6;

import D2.F;
import com.kuaishou.weapon.p0.bg;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: x6.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4602k implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Logger f38765g = Logger.getLogger(C4602k.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RandomAccessFile f38766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C4599h f38769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C4599h f38770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f38771f;

    public C4602k(File file) throws IOException {
        byte[] bArr = new byte[16];
        this.f38771f = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + bg.k);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                byte[] bArr2 = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i7 = 0;
                for (int i9 = 0; i9 < 4; i9++) {
                    q(i7, iArr[i9], bArr2);
                    i7 += 4;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.f38766a = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int iJ = j(0, bArr);
        this.f38767b = iJ;
        if (iJ > randomAccessFile2.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f38767b + ", Actual length: " + randomAccessFile2.length());
        }
        this.f38768c = j(4, bArr);
        int iJ2 = j(8, bArr);
        int iJ3 = j(12, bArr);
        this.f38769d = i(iJ2);
        this.f38770e = i(iJ3);
    }

    public static int j(int i7, byte[] bArr) {
        return ((bArr[i7] & 255) << 24) + ((bArr[i7 + 1] & 255) << 16) + ((bArr[i7 + 2] & 255) << 8) + (bArr[i7 + 3] & 255);
    }

    public static void q(int i7, int i9, byte[] bArr) {
        bArr[i7] = (byte) (i9 >> 24);
        bArr[i7 + 1] = (byte) (i9 >> 16);
        bArr[i7 + 2] = (byte) (i9 >> 8);
        bArr[i7 + 3] = (byte) i9;
    }

    public final void a(byte[] bArr) {
        int iO;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (length <= bArr.length) {
                    c(length);
                    boolean zH = h();
                    if (zH) {
                        iO = 16;
                    } else {
                        C4599h c4599h = this.f38770e;
                        iO = o(c4599h.f38760a + 4 + c4599h.f38761b);
                    }
                    C4599h c4599h2 = new C4599h(iO, length);
                    q(0, length, this.f38771f);
                    m(iO, 4, this.f38771f);
                    m(iO + 4, length, bArr);
                    p(this.f38767b, this.f38768c + 1, zH ? iO : this.f38769d.f38760a, iO);
                    this.f38770e = c4599h2;
                    this.f38768c++;
                    if (zH) {
                        this.f38769d = c4599h2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public final void c(int i7) throws IOException {
        int i9 = i7 + 4;
        int iN = this.f38767b - n();
        if (iN >= i9) {
            return;
        }
        int i10 = this.f38767b;
        do {
            iN += i10;
            i10 <<= 1;
        } while (iN < i9);
        RandomAccessFile randomAccessFile = this.f38766a;
        randomAccessFile.setLength(i10);
        randomAccessFile.getChannel().force(true);
        C4599h c4599h = this.f38770e;
        int iO = o(c4599h.f38760a + 4 + c4599h.f38761b);
        if (iO < this.f38769d.f38760a) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.f38767b);
            long j = iO - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i11 = this.f38770e.f38760a;
        int i12 = this.f38769d.f38760a;
        if (i11 < i12) {
            int i13 = (this.f38767b + i11) - 16;
            p(i10, this.f38768c, i12, i13);
            this.f38770e = new C4599h(i13, this.f38770e.f38761b);
        } else {
            p(i10, this.f38768c, i12, i11);
        }
        this.f38767b = i10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f38766a.close();
    }

    public final synchronized void d(InterfaceC4601j interfaceC4601j) {
        int iO = this.f38769d.f38760a;
        for (int i7 = 0; i7 < this.f38768c; i7++) {
            C4599h c4599hI = i(iO);
            interfaceC4601j.b(new C4600i(this, c4599hI), c4599hI.f38761b);
            iO = o(c4599hI.f38760a + 4 + c4599hI.f38761b);
        }
    }

    public final synchronized boolean h() {
        return this.f38768c == 0;
    }

    public final C4599h i(int i7) throws IOException {
        if (i7 == 0) {
            return C4599h.f38759c;
        }
        RandomAccessFile randomAccessFile = this.f38766a;
        randomAccessFile.seek(i7);
        return new C4599h(i7, randomAccessFile.readInt());
    }

    public final synchronized void k() {
        if (h()) {
            throw new NoSuchElementException();
        }
        if (this.f38768c == 1) {
            synchronized (this) {
                p(4096, 0, 0, 0);
                this.f38768c = 0;
                C4599h c4599h = C4599h.f38759c;
                this.f38769d = c4599h;
                this.f38770e = c4599h;
                if (this.f38767b > 4096) {
                    RandomAccessFile randomAccessFile = this.f38766a;
                    randomAccessFile.setLength(4096);
                    randomAccessFile.getChannel().force(true);
                }
                this.f38767b = 4096;
            }
        } else {
            C4599h c4599h2 = this.f38769d;
            int iO = o(c4599h2.f38760a + 4 + c4599h2.f38761b);
            l(iO, 0, 4, this.f38771f);
            int iJ = j(0, this.f38771f);
            p(this.f38767b, this.f38768c - 1, iO, this.f38770e.f38760a);
            this.f38768c--;
            this.f38769d = new C4599h(iO, iJ);
        }
    }

    public final void l(int i7, int i9, int i10, byte[] bArr) throws IOException {
        int iO = o(i7);
        int i11 = iO + i10;
        int i12 = this.f38767b;
        RandomAccessFile randomAccessFile = this.f38766a;
        if (i11 <= i12) {
            randomAccessFile.seek(iO);
            randomAccessFile.readFully(bArr, i9, i10);
            return;
        }
        int i13 = i12 - iO;
        randomAccessFile.seek(iO);
        randomAccessFile.readFully(bArr, i9, i13);
        randomAccessFile.seek(16L);
        randomAccessFile.readFully(bArr, i9 + i13, i10 - i13);
    }

    public final void m(int i7, int i9, byte[] bArr) throws IOException {
        int iO = o(i7);
        int i10 = iO + i9;
        int i11 = this.f38767b;
        RandomAccessFile randomAccessFile = this.f38766a;
        if (i10 <= i11) {
            randomAccessFile.seek(iO);
            randomAccessFile.write(bArr, 0, i9);
            return;
        }
        int i12 = i11 - iO;
        randomAccessFile.seek(iO);
        randomAccessFile.write(bArr, 0, i12);
        randomAccessFile.seek(16L);
        randomAccessFile.write(bArr, i12, i9 - i12);
    }

    public final int n() {
        if (this.f38768c == 0) {
            return 16;
        }
        C4599h c4599h = this.f38770e;
        int i7 = c4599h.f38760a;
        int i9 = this.f38769d.f38760a;
        return i7 >= i9 ? (i7 - i9) + 4 + c4599h.f38761b + 16 : (((i7 + 4) + c4599h.f38761b) + this.f38767b) - i9;
    }

    public final int o(int i7) {
        int i9 = this.f38767b;
        return i7 < i9 ? i7 : (i7 + 16) - i9;
    }

    public final void p(int i7, int i9, int i10, int i11) throws IOException {
        int[] iArr = {i7, i9, i10, i11};
        byte[] bArr = this.f38771f;
        int i12 = 0;
        for (int i13 = 0; i13 < 4; i13++) {
            q(i12, iArr[i13], bArr);
            i12 += 4;
        }
        RandomAccessFile randomAccessFile = this.f38766a;
        randomAccessFile.seek(0L);
        randomAccessFile.write(bArr);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C4602k.class.getSimpleName());
        sb2.append("[fileLength=");
        sb2.append(this.f38767b);
        sb2.append(", size=");
        sb2.append(this.f38768c);
        sb2.append(", first=");
        sb2.append(this.f38769d);
        sb2.append(", last=");
        sb2.append(this.f38770e);
        sb2.append(", element lengths=[");
        try {
            d(new F(sb2));
        } catch (IOException e2) {
            f38765g.log(Level.WARNING, "read error", (Throwable) e2);
        }
        sb2.append("]]");
        return sb2.toString();
    }
}
