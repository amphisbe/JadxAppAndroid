package Ja;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends AbstractC0498e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f4579h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0498e f4581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0498e f4582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4585g = 0;

    static {
        ArrayList arrayList = new ArrayList();
        int i7 = 1;
        int i9 = 1;
        while (i7 > 0) {
            arrayList.add(Integer.valueOf(i7));
            int i10 = i9 + i7;
            i9 = i7;
            i7 = i10;
        }
        arrayList.add(Integer.MAX_VALUE);
        f4579h = new int[arrayList.size()];
        int i11 = 0;
        while (true) {
            int[] iArr = f4579h;
            if (i11 >= iArr.length) {
                return;
            }
            iArr[i11] = ((Integer) arrayList.get(i11)).intValue();
            i11++;
        }
    }

    public z(AbstractC0498e abstractC0498e, AbstractC0498e abstractC0498e2) {
        this.f4581c = abstractC0498e;
        this.f4582d = abstractC0498e2;
        int size = abstractC0498e.size();
        this.f4583e = size;
        this.f4580b = abstractC0498e2.size() + size;
        this.f4584f = Math.max(abstractC0498e.i(), abstractC0498e2.i()) + 1;
    }

    public final boolean equals(Object obj) {
        int iO;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0498e)) {
            return false;
        }
        AbstractC0498e abstractC0498e = (AbstractC0498e) obj;
        int size = abstractC0498e.size();
        int i7 = this.f4580b;
        if (i7 != size) {
            return false;
        }
        if (i7 == 0) {
            return true;
        }
        if (this.f4585g != 0 && (iO = abstractC0498e.o()) != 0 && this.f4585g != iO) {
            return false;
        }
        x xVar = new x(this);
        u uVarA = xVar.next();
        x xVar2 = new x(abstractC0498e);
        u uVarA2 = xVar2.next();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int length = uVarA.f4572b.length - i9;
            int length2 = uVarA2.f4572b.length - i10;
            int iMin = Math.min(length, length2);
            if (!(i9 == 0 ? uVarA.s(uVarA2, i10, iMin) : uVarA2.s(uVarA, i9, iMin))) {
                return false;
            }
            i11 += iMin;
            if (i11 >= i7) {
                if (i11 == i7) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == length) {
                uVarA = xVar.next();
                i9 = 0;
            } else {
                i9 += iMin;
            }
            if (iMin == length2) {
                uVarA2 = xVar2.next();
                i10 = 0;
            } else {
                i10 += iMin;
            }
        }
    }

    @Override // Ja.AbstractC0498e
    public final void h(byte[] bArr, int i7, int i9, int i10) {
        int i11 = i7 + i10;
        AbstractC0498e abstractC0498e = this.f4581c;
        int i12 = this.f4583e;
        if (i11 <= i12) {
            abstractC0498e.h(bArr, i7, i9, i10);
            return;
        }
        AbstractC0498e abstractC0498e2 = this.f4582d;
        if (i7 >= i12) {
            abstractC0498e2.h(bArr, i7 - i12, i9, i10);
            return;
        }
        int i13 = i12 - i7;
        abstractC0498e.h(bArr, i7, i9, i13);
        abstractC0498e2.h(bArr, 0, i9 + i13, i10 - i13);
    }

    public final int hashCode() {
        int iM = this.f4585g;
        if (iM == 0) {
            int i7 = this.f4580b;
            iM = m(i7, 0, i7);
            if (iM == 0) {
                iM = 1;
            }
            this.f4585g = iM;
        }
        return iM;
    }

    @Override // Ja.AbstractC0498e
    public final int i() {
        return this.f4584f;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new y(this);
    }

    @Override // Ja.AbstractC0498e
    public final boolean j() {
        return this.f4580b >= f4579h[this.f4584f];
    }

    @Override // Ja.AbstractC0498e
    public final boolean k() {
        int iN = this.f4581c.n(0, 0, this.f4583e);
        AbstractC0498e abstractC0498e = this.f4582d;
        return abstractC0498e.n(iN, 0, abstractC0498e.size()) == 0;
    }

    @Override // Ja.AbstractC0498e
    public final int m(int i7, int i9, int i10) {
        int i11 = i9 + i10;
        AbstractC0498e abstractC0498e = this.f4581c;
        int i12 = this.f4583e;
        if (i11 <= i12) {
            return abstractC0498e.m(i7, i9, i10);
        }
        AbstractC0498e abstractC0498e2 = this.f4582d;
        if (i9 >= i12) {
            return abstractC0498e2.m(i7, i9 - i12, i10);
        }
        int i13 = i12 - i9;
        return abstractC0498e2.m(abstractC0498e.m(i7, i9, i13), 0, i10 - i13);
    }

    @Override // Ja.AbstractC0498e
    public final int n(int i7, int i9, int i10) {
        int i11 = i9 + i10;
        AbstractC0498e abstractC0498e = this.f4581c;
        int i12 = this.f4583e;
        if (i11 <= i12) {
            return abstractC0498e.n(i7, i9, i10);
        }
        AbstractC0498e abstractC0498e2 = this.f4582d;
        if (i9 >= i12) {
            return abstractC0498e2.n(i7, i9 - i12, i10);
        }
        int i13 = i12 - i9;
        return abstractC0498e2.n(abstractC0498e.n(i7, i9, i13), 0, i10 - i13);
    }

    @Override // Ja.AbstractC0498e
    public final int o() {
        return this.f4585g;
    }

    @Override // Ja.AbstractC0498e
    public final String p() {
        byte[] bArr;
        int i7 = this.f4580b;
        if (i7 == 0) {
            bArr = AbstractC0509p.f4564a;
        } else {
            byte[] bArr2 = new byte[i7];
            h(bArr2, 0, 0, i7);
            bArr = bArr2;
        }
        return new String(bArr, "UTF-8");
    }

    @Override // Ja.AbstractC0498e
    public final void r(OutputStream outputStream, int i7, int i9) {
        int i10 = i7 + i9;
        AbstractC0498e abstractC0498e = this.f4581c;
        int i11 = this.f4583e;
        if (i10 <= i11) {
            abstractC0498e.r(outputStream, i7, i9);
            return;
        }
        AbstractC0498e abstractC0498e2 = this.f4582d;
        if (i7 >= i11) {
            abstractC0498e2.r(outputStream, i7 - i11, i9);
            return;
        }
        int i12 = i11 - i7;
        abstractC0498e.r(outputStream, i7, i12);
        abstractC0498e2.r(outputStream, 0, i9 - i12);
    }

    @Override // Ja.AbstractC0498e
    public final int size() {
        return this.f4580b;
    }
}
