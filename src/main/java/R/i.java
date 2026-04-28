package r;

import com.applovin.impl.sdk.utils.JsonUtils;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f36562e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f36564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f36565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36566d;

    public i() {
        this(10);
    }

    public final void a() {
        int i7 = this.f36566d;
        Object[] objArr = this.f36565c;
        for (int i9 = 0; i9 < i7; i9++) {
            objArr[i9] = null;
        }
        this.f36566d = 0;
        this.f36563a = false;
    }

    public final void b() {
        int i7 = this.f36566d;
        long[] jArr = this.f36564b;
        Object[] objArr = this.f36565c;
        int i9 = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            Object obj = objArr[i10];
            if (obj != f36562e) {
                if (i10 != i9) {
                    jArr[i9] = jArr[i10];
                    objArr[i9] = obj;
                    objArr[i10] = null;
                }
                i9++;
            }
        }
        this.f36563a = false;
        this.f36566d = i9;
    }

    public final Object c(Long l9, long j) {
        Object obj;
        int iB = h.b(this.f36564b, this.f36566d, j);
        return (iB < 0 || (obj = this.f36565c[iB]) == f36562e) ? l9 : obj;
    }

    public final Object clone() {
        try {
            i iVar = (i) super.clone();
            iVar.f36564b = (long[]) this.f36564b.clone();
            iVar.f36565c = (Object[]) this.f36565c.clone();
            return iVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public final long d(int i7) {
        if (this.f36563a) {
            b();
        }
        return this.f36564b[i7];
    }

    public final void e(long j, Object obj) {
        int iB = h.b(this.f36564b, this.f36566d, j);
        if (iB >= 0) {
            this.f36565c[iB] = obj;
            return;
        }
        int i7 = ~iB;
        int i9 = this.f36566d;
        if (i7 < i9) {
            Object[] objArr = this.f36565c;
            if (objArr[i7] == f36562e) {
                this.f36564b[i7] = j;
                objArr[i7] = obj;
                return;
            }
        }
        if (this.f36563a && i9 >= this.f36564b.length) {
            b();
            i7 = ~h.b(this.f36564b, this.f36566d, j);
        }
        int i10 = this.f36566d;
        if (i10 >= this.f36564b.length) {
            int i11 = (i10 + 1) * 8;
            int i12 = 4;
            while (true) {
                if (i12 >= 32) {
                    break;
                }
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
                i12++;
            }
            int i14 = i11 / 8;
            long[] jArr = new long[i14];
            Object[] objArr2 = new Object[i14];
            long[] jArr2 = this.f36564b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f36565c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f36564b = jArr;
            this.f36565c = objArr2;
        }
        int i15 = this.f36566d - i7;
        if (i15 != 0) {
            long[] jArr3 = this.f36564b;
            int i16 = i7 + 1;
            System.arraycopy(jArr3, i7, jArr3, i16, i15);
            Object[] objArr4 = this.f36565c;
            System.arraycopy(objArr4, i7, objArr4, i16, this.f36566d - i7);
        }
        this.f36564b[i7] = j;
        this.f36565c[i7] = obj;
        this.f36566d++;
    }

    public final void f(long j) {
        int iB = h.b(this.f36564b, this.f36566d, j);
        if (iB >= 0) {
            Object[] objArr = this.f36565c;
            Object obj = objArr[iB];
            Object obj2 = f36562e;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f36563a = true;
            }
        }
    }

    public final int g() {
        if (this.f36563a) {
            b();
        }
        return this.f36566d;
    }

    public final Object h(int i7) {
        if (this.f36563a) {
            b();
        }
        return this.f36565c[i7];
    }

    public final String toString() {
        if (g() <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb2 = new StringBuilder(this.f36566d * 28);
        sb2.append('{');
        for (int i7 = 0; i7 < this.f36566d; i7++) {
            if (i7 > 0) {
                sb2.append(", ");
            }
            sb2.append(d(i7));
            sb2.append('=');
            Object objH = h(i7);
            if (objH != this) {
                sb2.append(objH);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public i(int i7) {
        this.f36563a = false;
        if (i7 == 0) {
            this.f36564b = h.f36560b;
            this.f36565c = h.f36561c;
            return;
        }
        int i9 = i7 * 8;
        int i10 = 4;
        while (true) {
            if (i10 >= 32) {
                break;
            }
            int i11 = (1 << i10) - 12;
            if (i9 <= i11) {
                i9 = i11;
                break;
            }
            i10++;
        }
        int i12 = i9 / 8;
        this.f36564b = new long[i12];
        this.f36565c = new Object[i12];
    }
}
