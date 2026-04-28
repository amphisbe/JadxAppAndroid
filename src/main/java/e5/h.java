package E5;

import M.AbstractC0561e0;
import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import androidx.datastore.preferences.protobuf.AbstractC0727d;
import androidx.datastore.preferences.protobuf.AbstractC0733j;
import androidx.datastore.preferences.protobuf.AbstractC0740q;
import androidx.datastore.preferences.protobuf.AbstractC0744v;
import androidx.datastore.preferences.protobuf.AbstractC0746x;
import androidx.datastore.preferences.protobuf.C;
import androidx.datastore.preferences.protobuf.C0729f;
import androidx.datastore.preferences.protobuf.C0730g;
import androidx.datastore.preferences.protobuf.C0735l;
import androidx.datastore.preferences.protobuf.C0747y;
import androidx.datastore.preferences.protobuf.C0748z;
import androidx.datastore.preferences.protobuf.G;
import androidx.datastore.preferences.protobuf.X;
import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.t0;
import androidx.datastore.preferences.protobuf.y0;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2366d;

    public h(int i7, int i9) {
        E9.a[] aVarArr = new E9.a[i7];
        this.f2366d = aVarArr;
        int length = aVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            E9.a[] aVarArr2 = (E9.a[]) this.f2366d;
            E9.a aVar = new E9.a();
            aVar.f2375a = new byte[((i9 + 4) * 17) + 1];
            aVar.f2376b = 0;
            aVarArr2[i10] = aVar;
        }
        this.f2365c = i9 * 17;
        this.f2364b = i7;
        this.f2363a = -1;
    }

    public static void U(int i7) throws C0748z {
        if ((i7 & 3) != 0) {
            throw C0748z.e();
        }
    }

    public static void V(int i7) throws C0748z {
        if ((i7 & 7) != 0) {
            throw C0748z.e();
        }
    }

    public Object A(a0 a0Var, C0735l c0735l) throws C0748z {
        C0730g c0730g = (C0730g) this.f2366d;
        int iA = c0730g.A();
        if (c0730g.f9806a >= 100) {
            throw new C0748z("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iE = c0730g.e(iA);
        Object objNewInstance = a0Var.newInstance();
        c0730g.f9806a++;
        a0Var.c(objNewInstance, this, c0735l);
        a0Var.makeImmutable(objNewInstance);
        c0730g.a(0);
        c0730g.f9806a--;
        c0730g.d(iE);
        return objNewInstance;
    }

    public Object B(a0 a0Var, C0735l c0735l) throws C0747y {
        S(2);
        return A(a0Var, c0735l);
    }

    public int C() throws C0747y {
        S(5);
        return ((C0730g) this.f2366d).v();
    }

    public void D(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof AbstractC0744v;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 2) {
                U(c0730g.A());
                c0730g.v();
                throw null;
            }
            if (i7 != 5) {
                throw C0748z.b();
            }
            c0730g.v();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 2) {
            int iA = c0730g.A();
            U(iA);
            int iB = c0730g.b() + iA;
            do {
                list.add(Integer.valueOf(c0730g.v()));
            } while (c0730g.b() < iB);
            return;
        }
        if (i9 != 5) {
            throw C0748z.b();
        }
        do {
            list.add(Integer.valueOf(c0730g.v()));
            if (c0730g.c()) {
                return;
            } else {
                iZ = c0730g.z();
            }
        } while (iZ == this.f2363a);
        this.f2365c = iZ;
    }

    public long E() throws C0747y {
        S(1);
        return ((C0730g) this.f2366d).w();
    }

    public void F(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof G;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 1) {
                c0730g.w();
                throw null;
            }
            if (i7 != 2) {
                throw C0748z.b();
            }
            V(c0730g.A());
            c0730g.w();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 1) {
            do {
                list.add(Long.valueOf(c0730g.w()));
                if (c0730g.c()) {
                    return;
                } else {
                    iZ = c0730g.z();
                }
            } while (iZ == this.f2363a);
            this.f2365c = iZ;
            return;
        }
        if (i9 != 2) {
            throw C0748z.b();
        }
        int iA = c0730g.A();
        V(iA);
        int iB = c0730g.b() + iA;
        do {
            list.add(Long.valueOf(c0730g.w()));
        } while (c0730g.b() < iB);
    }

    public int G() throws C0747y {
        S(0);
        return ((C0730g) this.f2366d).x();
    }

    public void H(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof AbstractC0744v;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 0) {
                c0730g.x();
                throw null;
            }
            if (i7 != 2) {
                throw C0748z.b();
            }
            c0730g.A();
            c0730g.x();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 0) {
            do {
                list.add(Integer.valueOf(c0730g.x()));
                if (c0730g.c()) {
                    return;
                } else {
                    iZ = c0730g.z();
                }
            } while (iZ == this.f2363a);
            this.f2365c = iZ;
            return;
        }
        if (i9 != 2) {
            throw C0748z.b();
        }
        int iB = c0730g.b() + c0730g.A();
        do {
            list.add(Integer.valueOf(c0730g.x()));
        } while (c0730g.b() < iB);
        R(iB);
    }

    public long I() throws C0747y {
        S(0);
        return ((C0730g) this.f2366d).y();
    }

    public void J(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof G;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 0) {
                c0730g.y();
                throw null;
            }
            if (i7 != 2) {
                throw C0748z.b();
            }
            c0730g.A();
            c0730g.y();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 0) {
            do {
                list.add(Long.valueOf(c0730g.y()));
                if (c0730g.c()) {
                    return;
                } else {
                    iZ = c0730g.z();
                }
            } while (iZ == this.f2363a);
            this.f2365c = iZ;
            return;
        }
        if (i9 != 2) {
            throw C0748z.b();
        }
        int iB = c0730g.b() + c0730g.A();
        do {
            list.add(Long.valueOf(c0730g.y()));
        } while (c0730g.b() < iB);
        R(iB);
    }

    public String K() throws C0747y {
        S(2);
        C0730g c0730g = (C0730g) this.f2366d;
        int iS = c0730g.s();
        byte[] bArr = c0730g.f9809d;
        if (iS > 0) {
            int i7 = c0730g.f9810e;
            int i9 = c0730g.f9812g;
            if (iS <= i7 - i9) {
                String str = new String(bArr, i9, iS, AbstractC0746x.f9860a);
                c0730g.f9812g += iS;
                return str;
            }
        }
        if (iS == 0) {
            return "";
        }
        if (iS > c0730g.f9810e) {
            return new String(c0730g.n(iS), AbstractC0746x.f9860a);
        }
        c0730g.D(iS);
        String str2 = new String(bArr, c0730g.f9812g, iS, AbstractC0746x.f9860a);
        c0730g.f9812g += iS;
        return str2;
    }

    public void L(List list, boolean z3) throws C0747y {
        int iZ;
        int iZ2;
        if ((this.f2363a & 7) != 2) {
            throw C0748z.b();
        }
        boolean z7 = list instanceof C;
        C0730g c0730g = (C0730g) this.f2366d;
        if (!z7 || z3) {
            do {
                list.add(z3 ? M() : K());
                if (c0730g.c()) {
                    return;
                } else {
                    iZ = c0730g.z();
                }
            } while (iZ == this.f2363a);
            this.f2365c = iZ;
            return;
        }
        C c5 = (C) list;
        do {
            c5.e(h());
            if (c0730g.c()) {
                return;
            } else {
                iZ2 = c0730g.z();
            }
        } while (iZ2 == this.f2363a);
        this.f2365c = iZ2;
    }

    public String M() throws C0747y {
        S(2);
        C0730g c0730g = (C0730g) this.f2366d;
        int iS = c0730g.s();
        int i7 = c0730g.f9812g;
        int i9 = c0730g.f9810e;
        int i10 = i9 - i7;
        byte[] bArrN = c0730g.f9809d;
        if (iS <= i10 && iS > 0) {
            c0730g.f9812g = i7 + iS;
        } else {
            if (iS == 0) {
                return "";
            }
            i7 = 0;
            if (iS <= i9) {
                c0730g.D(iS);
                c0730g.f9812g = iS;
            } else {
                bArrN = c0730g.n(iS);
            }
        }
        return t0.f9859a.f(bArrN, i7, iS);
    }

    public int N() throws C0747y {
        S(0);
        return ((C0730g) this.f2366d).A();
    }

    public void O(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof AbstractC0744v;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 0) {
                c0730g.A();
                throw null;
            }
            if (i7 != 2) {
                throw C0748z.b();
            }
            c0730g.A();
            c0730g.A();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 0) {
            do {
                list.add(Integer.valueOf(c0730g.A()));
                if (c0730g.c()) {
                    return;
                } else {
                    iZ = c0730g.z();
                }
            } while (iZ == this.f2363a);
            this.f2365c = iZ;
            return;
        }
        if (i9 != 2) {
            throw C0748z.b();
        }
        int iB = c0730g.b() + c0730g.A();
        do {
            list.add(Integer.valueOf(c0730g.A()));
        } while (c0730g.b() < iB);
        R(iB);
    }

    public long P() throws C0747y {
        S(0);
        return ((C0730g) this.f2366d).B();
    }

    public void Q(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof G;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 0) {
                c0730g.B();
                throw null;
            }
            if (i7 != 2) {
                throw C0748z.b();
            }
            c0730g.A();
            c0730g.B();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 0) {
            do {
                list.add(Long.valueOf(c0730g.B()));
                if (c0730g.c()) {
                    return;
                } else {
                    iZ = c0730g.z();
                }
            } while (iZ == this.f2363a);
            this.f2365c = iZ;
            return;
        }
        if (i9 != 2) {
            throw C0748z.b();
        }
        int iB = c0730g.b() + c0730g.A();
        do {
            list.add(Long.valueOf(c0730g.B()));
        } while (c0730g.b() < iB);
        R(iB);
    }

    public void R(int i7) throws C0748z {
        if (((C0730g) this.f2366d).b() != i7) {
            throw C0748z.f();
        }
    }

    public void S(int i7) throws C0747y {
        if ((this.f2363a & 7) != i7) {
            throw C0748z.b();
        }
    }

    public boolean T() {
        int i7;
        C0730g c0730g = (C0730g) this.f2366d;
        if (c0730g.c() || (i7 = this.f2363a) == this.f2364b) {
            return false;
        }
        return c0730g.E(i7);
    }

    public void a() {
        int i7 = this.f2365c;
        View view = (View) this.f2366d;
        int top = i7 - (view.getTop() - this.f2363a);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f2364b));
    }

    public E9.a b() {
        return ((E9.a[]) this.f2366d)[this.f2363a];
    }

    public int c() {
        int i7 = this.f2365c;
        if (i7 != 0) {
            this.f2363a = i7;
            this.f2365c = 0;
        } else {
            this.f2363a = ((C0730g) this.f2366d).z();
        }
        int i9 = this.f2363a;
        if (i9 == 0 || i9 == this.f2364b) {
            return Integer.MAX_VALUE;
        }
        return i9 >>> 3;
    }

    public byte[][] d(int i7, int i9) {
        int i10 = this.f2364b;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i10 * i9, this.f2365c * i7);
        int i11 = i10 * i9;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (i11 - i12) - 1;
            byte[] bArr2 = ((E9.a[]) this.f2366d)[i12 / i9].f2375a;
            int length = bArr2.length * i7;
            byte[] bArr3 = new byte[length];
            for (int i14 = 0; i14 < length; i14++) {
                bArr3[i14] = bArr2[i14 / i7];
            }
            bArr[i13] = bArr3;
        }
        return bArr;
    }

    public int e() {
        return this.f2363a;
    }

    public boolean f() throws C0747y {
        S(0);
        return ((C0730g) this.f2366d).f();
    }

    public void g(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof AbstractC0727d;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 0) {
                c0730g.f();
                throw null;
            }
            if (i7 != 2) {
                throw C0748z.b();
            }
            c0730g.A();
            c0730g.f();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 0) {
            do {
                list.add(Boolean.valueOf(c0730g.f()));
                if (c0730g.c()) {
                    return;
                } else {
                    iZ = c0730g.z();
                }
            } while (iZ == this.f2363a);
            this.f2365c = iZ;
            return;
        }
        if (i9 != 2) {
            throw C0748z.b();
        }
        int iB = c0730g.b() + c0730g.A();
        do {
            list.add(Boolean.valueOf(c0730g.f()));
        } while (c0730g.b() < iB);
        R(iB);
    }

    public C0729f h() throws C0747y {
        C0729f c0729f;
        S(2);
        C0730g c0730g = (C0730g) this.f2366d;
        int iS = c0730g.s();
        int i7 = c0730g.f9810e;
        int i9 = c0730g.f9812g;
        int i10 = i7 - i9;
        byte[] bArr = c0730g.f9809d;
        if (iS <= i10 && iS > 0) {
            C0729f c0729fB = C0729f.b(i9, iS, bArr);
            c0730g.f9812g += iS;
            return c0729fB;
        }
        if (iS == 0) {
            return C0729f.f9799c;
        }
        byte[] bArrO = c0730g.o(iS);
        if (bArrO != null) {
            c0729f = C0729f.b(0, bArrO.length, bArrO);
        } else {
            int i11 = c0730g.f9812g;
            int i12 = c0730g.f9810e;
            int length = i12 - i11;
            c0730g.f9814i += i12;
            c0730g.f9812g = 0;
            c0730g.f9810e = 0;
            ArrayList<byte[]> arrayListP = c0730g.p(iS - length);
            byte[] bArr2 = new byte[iS];
            System.arraycopy(bArr, i11, bArr2, 0, length);
            for (byte[] bArr3 : arrayListP) {
                System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
                length += bArr3.length;
            }
            C0729f c0729f2 = C0729f.f9799c;
            c0729f = new C0729f(bArr2);
        }
        return c0729f;
    }

    public void i(List list) throws C0747y {
        int iZ;
        if ((this.f2363a & 7) != 2) {
            throw C0748z.b();
        }
        do {
            list.add(h());
            C0730g c0730g = (C0730g) this.f2366d;
            if (c0730g.c()) {
                return;
            } else {
                iZ = c0730g.z();
            }
        } while (iZ == this.f2363a);
        this.f2365c = iZ;
    }

    public double j() throws C0747y {
        S(1);
        return ((C0730g) this.f2366d).g();
    }

    public void k(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof AbstractC0733j;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 1) {
                c0730g.g();
                throw null;
            }
            if (i7 != 2) {
                throw C0748z.b();
            }
            V(c0730g.A());
            c0730g.g();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 1) {
            do {
                list.add(Double.valueOf(c0730g.g()));
                if (c0730g.c()) {
                    return;
                } else {
                    iZ = c0730g.z();
                }
            } while (iZ == this.f2363a);
            this.f2365c = iZ;
            return;
        }
        if (i9 != 2) {
            throw C0748z.b();
        }
        int iA = c0730g.A();
        V(iA);
        int iB = c0730g.b() + iA;
        do {
            list.add(Double.valueOf(c0730g.g()));
        } while (c0730g.b() < iB);
    }

    public int l() throws C0747y {
        S(0);
        return ((C0730g) this.f2366d).h();
    }

    public void m(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof AbstractC0744v;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 0) {
                c0730g.h();
                throw null;
            }
            if (i7 != 2) {
                throw C0748z.b();
            }
            c0730g.A();
            c0730g.h();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 0) {
            do {
                list.add(Integer.valueOf(c0730g.h()));
                if (c0730g.c()) {
                    return;
                } else {
                    iZ = c0730g.z();
                }
            } while (iZ == this.f2363a);
            this.f2365c = iZ;
            return;
        }
        if (i9 != 2) {
            throw C0748z.b();
        }
        int iB = c0730g.b() + c0730g.A();
        do {
            list.add(Integer.valueOf(c0730g.h()));
        } while (c0730g.b() < iB);
        R(iB);
    }

    public Object n(y0 y0Var, Class cls, C0735l c0735l) throws C0747y {
        switch (y0Var.ordinal()) {
            case 0:
                return Double.valueOf(j());
            case 1:
                return Float.valueOf(s());
            case 2:
                return Long.valueOf(y());
            case 3:
                return Long.valueOf(P());
            case 4:
                return Integer.valueOf(w());
            case 5:
                return Long.valueOf(q());
            case 6:
                return Integer.valueOf(o());
            case 7:
                return Boolean.valueOf(f());
            case 8:
                return M();
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                S(2);
                return A(X.f9774c.a(cls), c0735l);
            case 11:
                return h();
            case 12:
                return Integer.valueOf(N());
            case 13:
                return Integer.valueOf(l());
            case 14:
                return Integer.valueOf(C());
            case 15:
                return Long.valueOf(E());
            case 16:
                return Integer.valueOf(G());
            case 17:
                return Long.valueOf(I());
        }
    }

    public int o() throws C0747y {
        S(5);
        return ((C0730g) this.f2366d).i();
    }

    public void p(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof AbstractC0744v;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 2) {
                U(c0730g.A());
                c0730g.i();
                throw null;
            }
            if (i7 != 5) {
                throw C0748z.b();
            }
            c0730g.i();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 2) {
            int iA = c0730g.A();
            U(iA);
            int iB = c0730g.b() + iA;
            do {
                list.add(Integer.valueOf(c0730g.i()));
            } while (c0730g.b() < iB);
            return;
        }
        if (i9 != 5) {
            throw C0748z.b();
        }
        do {
            list.add(Integer.valueOf(c0730g.i()));
            if (c0730g.c()) {
                return;
            } else {
                iZ = c0730g.z();
            }
        } while (iZ == this.f2363a);
        this.f2365c = iZ;
    }

    public long q() throws C0747y {
        S(1);
        return ((C0730g) this.f2366d).j();
    }

    public void r(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof G;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 1) {
                c0730g.j();
                throw null;
            }
            if (i7 != 2) {
                throw C0748z.b();
            }
            V(c0730g.A());
            c0730g.j();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 1) {
            do {
                list.add(Long.valueOf(c0730g.j()));
                if (c0730g.c()) {
                    return;
                } else {
                    iZ = c0730g.z();
                }
            } while (iZ == this.f2363a);
            this.f2365c = iZ;
            return;
        }
        if (i9 != 2) {
            throw C0748z.b();
        }
        int iA = c0730g.A();
        V(iA);
        int iB = c0730g.b() + iA;
        do {
            list.add(Long.valueOf(c0730g.j()));
        } while (c0730g.b() < iB);
    }

    public float s() throws C0747y {
        S(5);
        return ((C0730g) this.f2366d).k();
    }

    public void t(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof AbstractC0740q;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 2) {
                U(c0730g.A());
                c0730g.k();
                throw null;
            }
            if (i7 != 5) {
                throw C0748z.b();
            }
            c0730g.k();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 2) {
            int iA = c0730g.A();
            U(iA);
            int iB = c0730g.b() + iA;
            do {
                list.add(Float.valueOf(c0730g.k()));
            } while (c0730g.b() < iB);
            return;
        }
        if (i9 != 5) {
            throw C0748z.b();
        }
        do {
            list.add(Float.valueOf(c0730g.k()));
            if (c0730g.c()) {
                return;
            } else {
                iZ = c0730g.z();
            }
        } while (iZ == this.f2363a);
        this.f2365c = iZ;
    }

    public Object u(a0 a0Var, C0735l c0735l) {
        int i7 = this.f2364b;
        this.f2364b = ((this.f2363a >>> 3) << 3) | 4;
        try {
            Object objNewInstance = a0Var.newInstance();
            a0Var.c(objNewInstance, this, c0735l);
            a0Var.makeImmutable(objNewInstance);
            if (this.f2363a == this.f2364b) {
                return objNewInstance;
            }
            throw C0748z.e();
        } finally {
            this.f2364b = i7;
        }
    }

    public Object v(a0 a0Var, C0735l c0735l) throws C0747y {
        S(3);
        return u(a0Var, c0735l);
    }

    public int w() throws C0747y {
        S(0);
        return ((C0730g) this.f2366d).l();
    }

    public void x(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof AbstractC0744v;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 0) {
                c0730g.l();
                throw null;
            }
            if (i7 != 2) {
                throw C0748z.b();
            }
            c0730g.A();
            c0730g.l();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 0) {
            do {
                list.add(Integer.valueOf(c0730g.l()));
                if (c0730g.c()) {
                    return;
                } else {
                    iZ = c0730g.z();
                }
            } while (iZ == this.f2363a);
            this.f2365c = iZ;
            return;
        }
        if (i9 != 2) {
            throw C0748z.b();
        }
        int iB = c0730g.b() + c0730g.A();
        do {
            list.add(Integer.valueOf(c0730g.l()));
        } while (c0730g.b() < iB);
        R(iB);
    }

    public long y() throws C0747y {
        S(0);
        return ((C0730g) this.f2366d).m();
    }

    public void z(List list) throws C0748z {
        int iZ;
        boolean z3 = list instanceof G;
        C0730g c0730g = (C0730g) this.f2366d;
        if (z3) {
            if (list != null) {
                throw new ClassCastException();
            }
            int i7 = this.f2363a & 7;
            if (i7 == 0) {
                c0730g.m();
                throw null;
            }
            if (i7 != 2) {
                throw C0748z.b();
            }
            c0730g.A();
            c0730g.m();
            throw null;
        }
        int i9 = this.f2363a & 7;
        if (i9 == 0) {
            do {
                list.add(Long.valueOf(c0730g.m()));
                if (c0730g.c()) {
                    return;
                } else {
                    iZ = c0730g.z();
                }
            } while (iZ == this.f2363a);
            this.f2365c = iZ;
            return;
        }
        if (i9 != 2) {
            throw C0748z.b();
        }
        int iB = c0730g.b() + c0730g.A();
        do {
            list.add(Long.valueOf(c0730g.m()));
        } while (c0730g.b() < iB);
        R(iB);
    }

    public h(F2.f fVar) {
        Context context = (Context) fVar.f2916c;
        this.f2366d = context;
        ActivityManager activityManager = (ActivityManager) fVar.f2917d;
        int i7 = activityManager.isLowRamDevice() ? 2097152 : 4194304;
        this.f2365c = i7;
        int iRound = Math.round(activityManager.getMemoryClass() * 1048576 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = (DisplayMetrics) ((V6.c) fVar.f2918e).f7952b;
        float f5 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        float f10 = fVar.f2915b;
        int iRound2 = Math.round(f5 * f10);
        int iRound3 = Math.round(f5 * 2.0f);
        int i9 = iRound - i7;
        int i10 = iRound3 + iRound2;
        if (i10 <= i9) {
            this.f2364b = iRound3;
            this.f2363a = iRound2;
        } else {
            float f11 = i9 / (f10 + 2.0f);
            this.f2364b = Math.round(2.0f * f11);
            this.f2363a = Math.round(f11 * f10);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder("Calculation complete, Calculated memory cache size: ");
            sb2.append(Formatter.formatFileSize(context, this.f2364b));
            sb2.append(", pool size: ");
            sb2.append(Formatter.formatFileSize(context, this.f2363a));
            sb2.append(", byte array size: ");
            sb2.append(Formatter.formatFileSize(context, i7));
            sb2.append(", memory class limited? ");
            sb2.append(i10 > iRound);
            sb2.append(", max size: ");
            sb2.append(Formatter.formatFileSize(context, iRound));
            sb2.append(", memoryClass: ");
            sb2.append(activityManager.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(activityManager.isLowRamDevice());
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }

    public h(View view) {
        this.f2366d = view;
    }

    public h(C0730g c0730g) {
        this.f2365c = 0;
        Charset charset = AbstractC0746x.f9860a;
        this.f2366d = c0730g;
        c0730g.f9807b = this;
    }
}
