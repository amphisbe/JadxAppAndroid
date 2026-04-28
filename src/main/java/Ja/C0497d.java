package Ja;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Ja.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0497d extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f4538f = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4541c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4543e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4539a = 128;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4540b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f4542d = new byte[128];

    public final void a(int i7) {
        this.f4540b.add(new u(this.f4542d));
        int length = this.f4541c + this.f4542d.length;
        this.f4541c = length;
        this.f4542d = new byte[Math.max(this.f4539a, Math.max(i7, length >>> 1))];
        this.f4543e = 0;
    }

    public final void d() {
        int i7 = this.f4543e;
        byte[] bArr = this.f4542d;
        int length = bArr.length;
        ArrayList arrayList = this.f4540b;
        if (i7 >= length) {
            arrayList.add(new u(this.f4542d));
            this.f4542d = f4538f;
        } else if (i7 > 0) {
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i7));
            arrayList.add(new u(bArr2));
        }
        this.f4541c += this.f4543e;
        this.f4543e = 0;
    }

    public final synchronized AbstractC0498e h() {
        ArrayList arrayList;
        d();
        arrayList = this.f4540b;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((AbstractC0498e) it.next());
            }
            arrayList = arrayList2;
        }
        return arrayList.isEmpty() ? AbstractC0498e.f4544a : AbstractC0498e.b(arrayList.iterator(), arrayList.size());
    }

    public final String toString() {
        int i7;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i7 = this.f4541c + this.f4543e;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i7));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i7) {
        try {
            if (this.f4543e == this.f4542d.length) {
                a(1);
            }
            byte[] bArr = this.f4542d;
            int i9 = this.f4543e;
            this.f4543e = i9 + 1;
            bArr[i9] = (byte) i7;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i7, int i9) {
        try {
            byte[] bArr2 = this.f4542d;
            int length = bArr2.length;
            int i10 = this.f4543e;
            if (i9 <= length - i10) {
                System.arraycopy(bArr, i7, bArr2, i10, i9);
                this.f4543e += i9;
            } else {
                int length2 = bArr2.length - i10;
                System.arraycopy(bArr, i7, bArr2, i10, length2);
                int i11 = i9 - length2;
                a(i11);
                System.arraycopy(bArr, i7 + length2, this.f4542d, 0, i11);
                this.f4543e = i11;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
