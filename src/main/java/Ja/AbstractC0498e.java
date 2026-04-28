package Ja;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Stack;
import y0.AbstractC4653o;

/* JADX INFO: renamed from: Ja.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0498e implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f4544a = new u(new byte[0]);

    public static AbstractC0498e b(Iterator it, int i7) {
        if (i7 == 1) {
            return (AbstractC0498e) it.next();
        }
        int i9 = i7 >>> 1;
        return b(it, i9).c(b(it, i7 - i9));
    }

    public static C0497d l() {
        return new C0497d();
    }

    public final AbstractC0498e c(AbstractC0498e abstractC0498e) {
        AbstractC0498e zVar;
        int size = size();
        int size2 = abstractC0498e.size();
        if (((long) size) + ((long) size2) >= 2147483647L) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("ByteString would be too long: ");
            sb2.append(size);
            sb2.append("+");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int[] iArr = z.f4579h;
        z zVar2 = this instanceof z ? (z) this : null;
        if (abstractC0498e.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return abstractC0498e;
        }
        int size3 = abstractC0498e.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = abstractC0498e.size();
            byte[] bArr = new byte[size4 + size5];
            g(bArr, 0, 0, size4);
            abstractC0498e.g(bArr, 0, size4, size5);
            return new u(bArr);
        }
        if (zVar2 != null) {
            AbstractC0498e abstractC0498e2 = zVar2.f4582d;
            if (abstractC0498e.size() + abstractC0498e2.size() < 128) {
                int size6 = abstractC0498e2.size();
                int size7 = abstractC0498e.size();
                byte[] bArr2 = new byte[size6 + size7];
                abstractC0498e2.g(bArr2, 0, 0, size6);
                abstractC0498e.g(bArr2, 0, size6, size7);
                return new z(zVar2.f4581c, new u(bArr2));
            }
        }
        if (zVar2 != null) {
            AbstractC0498e abstractC0498e3 = zVar2.f4581c;
            int i7 = abstractC0498e3.i();
            AbstractC0498e abstractC0498e4 = zVar2.f4582d;
            if (i7 > abstractC0498e4.i()) {
                if (zVar2.f4584f > abstractC0498e.i()) {
                    return new z(abstractC0498e3, new z(abstractC0498e4, abstractC0498e));
                }
            }
        }
        if (size3 >= z.f4579h[Math.max(i(), abstractC0498e.i()) + 1]) {
            zVar = new z(this, abstractC0498e);
        } else {
            R1.q qVar = new R1.q(20);
            qVar.A(this);
            qVar.A(abstractC0498e);
            Stack stack = (Stack) qVar.f6940b;
            zVar = (AbstractC0498e) stack.pop();
            while (!stack.isEmpty()) {
                zVar = new z((AbstractC0498e) stack.pop(), zVar);
            }
        }
        return zVar;
    }

    public final void g(byte[] bArr, int i7, int i9, int i10) {
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(AbstractC4653o.a(30, i7, "Source offset < 0: "));
        }
        if (i9 < 0) {
            throw new IndexOutOfBoundsException(AbstractC4653o.a(30, i9, "Target offset < 0: "));
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(AbstractC4653o.a(23, i10, "Length < 0: "));
        }
        int i11 = i7 + i10;
        if (i11 > size()) {
            throw new IndexOutOfBoundsException(AbstractC4653o.a(34, i11, "Source end offset < 0: "));
        }
        int i12 = i9 + i10;
        if (i12 > bArr.length) {
            throw new IndexOutOfBoundsException(AbstractC4653o.a(34, i12, "Target end offset < 0: "));
        }
        if (i10 > 0) {
            h(bArr, i7, i9, i10);
        }
    }

    public abstract void h(byte[] bArr, int i7, int i9, int i10);

    public abstract int i();

    public abstract boolean j();

    public abstract boolean k();

    public abstract int m(int i7, int i9, int i10);

    public abstract int n(int i7, int i9, int i10);

    public abstract int o();

    public abstract String p();

    public final String q() {
        try {
            return p();
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("UTF-8 not supported?", e2);
        }
    }

    public abstract void r(OutputStream outputStream, int i7, int i9);

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
