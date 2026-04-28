package rb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import ob.C4149h;
import ob.C4155k;
import qb.EnumC4291a;
import sb.AbstractC4421b;
import sb.AbstractC4422c;

/* JADX INFO: loaded from: classes4.dex */
public class V extends AbstractC4421b implements O, InterfaceC4368e, sb.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EnumC4291a f37041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f37042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f37043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f37044i;
    public int j;
    public int k;

    public V(int i7, int i9, EnumC4291a enumC4291a) {
        this.f37039d = i7;
        this.f37040e = i9;
        this.f37041f = enumC4291a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(rb.V r8, rb.InterfaceC4369f r9, N9.d r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.V.h(rb.V, rb.f, N9.d):void");
    }

    @Override // sb.AbstractC4421b
    public final sb.d b() {
        X x3 = new X();
        x3.f37048a = -1L;
        return x3;
    }

    @Override // sb.AbstractC4421b
    public final sb.d[] c() {
        return new X[2];
    }

    @Override // rb.InterfaceC4368e
    public final Object collect(InterfaceC4369f interfaceC4369f, N9.d dVar) throws Throwable {
        h(this, interfaceC4369f, dVar);
        return O9.a.f6161a;
    }

    @Override // rb.O
    public final boolean e(Object obj) {
        int i7;
        boolean z3;
        N9.d[] dVarArrL = AbstractC4422c.f37300a;
        synchronized (this) {
            if (o(obj)) {
                dVarArrL = l(dVarArrL);
                z3 = true;
            } else {
                z3 = false;
            }
        }
        for (N9.d dVar : dVarArrL) {
            if (dVar != null) {
                dVar.resumeWith(J9.A.f4453a);
            }
        }
        return z3;
    }

    @Override // rb.O, rb.InterfaceC4369f
    public final Object emit(Object obj, N9.d frame) {
        N9.d[] dVarArrL;
        T t10;
        if (e(obj)) {
            return J9.A.f4453a;
        }
        C4155k c4155k = new C4155k(1, fc.a.t(frame));
        c4155k.s();
        N9.d[] dVarArrL2 = AbstractC4422c.f37300a;
        synchronized (this) {
            try {
                if (o(obj)) {
                    c4155k.resumeWith(J9.A.f4453a);
                    dVarArrL = l(dVarArrL2);
                    t10 = null;
                } else {
                    T t11 = new T(this, ((long) (this.j + this.k)) + m(), obj, c4155k);
                    k(t11);
                    this.k++;
                    if (this.f37040e == 0) {
                        dVarArrL2 = l(dVarArrL2);
                    }
                    dVarArrL = dVarArrL2;
                    t10 = t11;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (t10 != null) {
            c4155k.v(new C4149h(t10, 2));
        }
        for (N9.d dVar : dVarArrL) {
            if (dVar != null) {
                dVar.resumeWith(J9.A.f4453a);
            }
        }
        Object objR = c4155k.r();
        O9.a aVar = O9.a.f6161a;
        if (objR == aVar) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        if (objR != aVar) {
            objR = J9.A.f4453a;
        }
        return objR == aVar ? objR : J9.A.f4453a;
    }

    public final Object f(X x3, U frame) {
        C4155k c4155k = new C4155k(1, fc.a.t(frame));
        c4155k.s();
        synchronized (this) {
            if (p(x3) < 0) {
                x3.f37049b = c4155k;
            } else {
                c4155k.resumeWith(J9.A.f4453a);
            }
        }
        Object objR = c4155k.r();
        O9.a aVar = O9.a.f6161a;
        if (objR == aVar) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR == aVar ? objR : J9.A.f4453a;
    }

    public final void g() {
        if (this.f37040e != 0 || this.k > 1) {
            Object[] objArr = this.f37042g;
            Intrinsics.checkNotNull(objArr);
            while (this.k > 0 && W.d(objArr, (m() + ((long) (this.j + this.k))) - 1) == W.f37045a) {
                this.k--;
                W.e(objArr, m() + ((long) (this.j + this.k)), null);
            }
        }
    }

    public final void i() {
        sb.d[] dVarArr;
        Object[] objArr = this.f37042g;
        Intrinsics.checkNotNull(objArr);
        W.e(objArr, m(), null);
        this.j--;
        long jM = m() + 1;
        if (this.f37043h < jM) {
            this.f37043h = jM;
        }
        if (this.f37044i < jM) {
            if (this.f37298b != 0 && (dVarArr = this.f37297a) != null) {
                for (sb.d dVar : dVarArr) {
                    if (dVar != null) {
                        X x3 = (X) dVar;
                        long j = x3.f37048a;
                        if (j >= 0 && j < jM) {
                            x3.f37048a = jM;
                        }
                    }
                }
            }
            this.f37044i = jM;
        }
    }

    @Override // sb.p
    public final InterfaceC4368e j(N9.i iVar, int i7, EnumC4291a enumC4291a) {
        return W.k(this, iVar, i7, enumC4291a);
    }

    public final void k(Object obj) {
        int i7 = this.j + this.k;
        Object[] objArrN = this.f37042g;
        if (objArrN == null) {
            objArrN = n(null, 0, 2);
        } else if (i7 >= objArrN.length) {
            objArrN = n(objArrN, i7, objArrN.length * 2);
        }
        W.e(objArrN, m() + ((long) i7), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [N9.d[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final N9.d[] l(N9.d[] dVarArr) {
        sb.d[] dVarArr2;
        X x3;
        C4155k c4155k;
        int length = dVarArr.length;
        if (this.f37298b != 0 && (dVarArr2 = this.f37297a) != null) {
            int length2 = dVarArr2.length;
            int i7 = 0;
            dVarArr = dVarArr;
            while (i7 < length2) {
                sb.d dVar = dVarArr2[i7];
                if (dVar != null && (c4155k = (x3 = (X) dVar).f37049b) != null && p(x3) >= 0) {
                    int length3 = dVarArr.length;
                    dVarArr = dVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) dVarArr, Math.max(2, dVarArr.length * 2));
                        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                        dVarArr = objArrCopyOf;
                    }
                    ((N9.d[]) dVarArr)[length] = c4155k;
                    x3.f37049b = null;
                    length++;
                }
                i7++;
                dVarArr = dVarArr;
            }
        }
        return (N9.d[]) dVarArr;
    }

    public final long m() {
        return Math.min(this.f37044i, this.f37043h);
    }

    public final Object[] n(Object[] objArr, int i7, int i9) {
        if (i9 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i9];
        this.f37042g = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jM = m();
        for (int i10 = 0; i10 < i7; i10++) {
            long j = ((long) i10) + jM;
            W.e(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean o(Object obj) {
        int i7 = this.f37298b;
        int i9 = this.f37039d;
        if (i7 == 0) {
            if (i9 != 0) {
                k(obj);
                int i10 = this.j + 1;
                this.j = i10;
                if (i10 > i9) {
                    i();
                }
                this.f37044i = m() + ((long) this.j);
            }
            return true;
        }
        int i11 = this.j;
        int i12 = this.f37040e;
        if (i11 >= i12 && this.f37044i <= this.f37043h) {
            int iOrdinal = this.f37041f.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return true;
                }
                throw new A0.f();
            }
        }
        k(obj);
        int i13 = this.j + 1;
        this.j = i13;
        if (i13 > i12) {
            i();
        }
        long jM = m() + ((long) this.j);
        long j = this.f37043h;
        if (((int) (jM - j)) > i9) {
            r(j + 1, this.f37044i, m() + ((long) this.j), m() + ((long) this.j) + ((long) this.k));
        }
        return true;
    }

    public final long p(X x3) {
        long j = x3.f37048a;
        if (j < m() + ((long) this.j)) {
            return j;
        }
        if (this.f37040e <= 0 && j <= m() && this.k != 0) {
            return j;
        }
        return -1L;
    }

    public final Object q(X x3) {
        Object obj;
        N9.d[] dVarArrS = AbstractC4422c.f37300a;
        synchronized (this) {
            try {
                long jP = p(x3);
                if (jP < 0) {
                    obj = W.f37045a;
                } else {
                    long j = x3.f37048a;
                    Object[] objArr = this.f37042g;
                    Intrinsics.checkNotNull(objArr);
                    Object objD = W.d(objArr, jP);
                    if (objD instanceof T) {
                        objD = ((T) objD).f37030c;
                    }
                    x3.f37048a = jP + 1;
                    Object obj2 = objD;
                    dVarArrS = s(j);
                    obj = obj2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (N9.d dVar : dVarArrS) {
            if (dVar != null) {
                dVar.resumeWith(J9.A.f4453a);
            }
        }
        return obj;
    }

    public final void r(long j, long j9, long j10, long j11) {
        long jMin = Math.min(j9, j);
        for (long jM = m(); jM < jMin; jM++) {
            Object[] objArr = this.f37042g;
            Intrinsics.checkNotNull(objArr);
            W.e(objArr, jM, null);
        }
        this.f37043h = j;
        this.f37044i = j9;
        this.j = (int) (j10 - jMin);
        this.k = (int) (j11 - j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final N9.d[] s(long r23) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.V.s(long):N9.d[]");
    }
}
