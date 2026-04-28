package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0729f implements Iterable, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0729f f9799c = new C0729f(AbstractC0746x.f9861b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0728e f9800d;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9801a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9802b;

    static {
        f9800d = AbstractC0726c.a() ? new C0728e(1) : new C0728e(0);
    }

    public C0729f(byte[] bArr) {
        bArr.getClass();
        this.f9802b = bArr;
    }

    public static C0729f b(int i7, int i9, byte[] bArr) {
        byte[] bArrCopyOfRange;
        int i10 = i7 + i9;
        int length = bArr.length;
        if (((i10 - i7) | i7 | i10 | (length - i10)) < 0) {
            if (i7 < 0) {
                throw new IndexOutOfBoundsException(AbstractC4549a.e(i7, "Beginning index: ", " < 0"));
            }
            if (i10 < i7) {
                throw new IndexOutOfBoundsException(Z1.a.e(i7, i10, "Beginning index larger than ending index: ", ", "));
            }
            throw new IndexOutOfBoundsException(Z1.a.e(i10, length, "End index: ", " >= "));
        }
        switch (f9800d.f9798a) {
            case 0:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i7, i9 + i7);
                break;
            default:
                bArrCopyOfRange = new byte[i9];
                System.arraycopy(bArr, i7, bArrCopyOfRange, 0, i9);
                break;
        }
        return new C0729f(bArrCopyOfRange);
    }

    public int c() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0729f) || size() != ((C0729f) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0729f)) {
            return obj.equals(this);
        }
        C0729f c0729f = (C0729f) obj;
        int i7 = this.f9801a;
        int i9 = c0729f.f9801a;
        if (i7 != 0 && i9 != 0 && i7 != i9) {
            return false;
        }
        int size = size();
        if (size > c0729f.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0729f.size()) {
            StringBuilder sbQ = AbstractC3879d.q(size, "Ran off end of other: 0, ", ", ");
            sbQ.append(c0729f.size());
            throw new IllegalArgumentException(sbQ.toString());
        }
        int iC = c() + size;
        int iC2 = c();
        int iC3 = c0729f.c();
        while (iC2 < iC) {
            if (this.f9802b[iC2] != c0729f.f9802b[iC3]) {
                return false;
            }
            iC2++;
            iC3++;
        }
        return true;
    }

    public final int hashCode() {
        int i7 = this.f9801a;
        if (i7 == 0) {
            int size = size();
            int iC = c();
            int i9 = size;
            for (int i10 = iC; i10 < iC + size; i10++) {
                i9 = (i9 * 31) + this.f9802b[i10];
            }
            i7 = i9 == 0 ? 1 : i9;
            this.f9801a = i7;
        }
        return i7;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new Ja.t(this);
    }

    public int size() {
        return this.f9802b.length;
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
