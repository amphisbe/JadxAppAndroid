package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3520d;
import g7.EnumC3518b;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.gson.internal.bind.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3037f extends C3517a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C3036e f20583t = new C3036e();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Object f20584u = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object[] f20585p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f20586q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String[] f20587r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f20588s;

    @Override // g7.C3517a
    public final boolean G() {
        j0(EnumC3518b.f32369h);
        boolean zL = ((com.google.gson.x) o0()).l();
        int i7 = this.f20586q;
        if (i7 > 0) {
            int[] iArr = this.f20588s;
            int i9 = i7 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return zL;
    }

    @Override // g7.C3517a
    public final double I() throws C3520d {
        EnumC3518b enumC3518bZ = Z();
        EnumC3518b enumC3518b = EnumC3518b.f32368g;
        if (enumC3518bZ != enumC3518b && enumC3518bZ != EnumC3518b.f32367f) {
            throw new IllegalStateException("Expected " + enumC3518b + " but was " + enumC3518bZ + l0());
        }
        double dB = ((com.google.gson.x) n0()).b();
        if (this.f32361o != 1 && (Double.isNaN(dB) || Double.isInfinite(dB))) {
            throw new C3520d("JSON forbids NaN and infinities: " + dB);
        }
        o0();
        int i7 = this.f20586q;
        if (i7 > 0) {
            int[] iArr = this.f20588s;
            int i9 = i7 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return dB;
    }

    @Override // g7.C3517a
    public final int K() {
        EnumC3518b enumC3518bZ = Z();
        EnumC3518b enumC3518b = EnumC3518b.f32368g;
        if (enumC3518bZ != enumC3518b && enumC3518bZ != EnumC3518b.f32367f) {
            throw new IllegalStateException("Expected " + enumC3518b + " but was " + enumC3518bZ + l0());
        }
        int iG = ((com.google.gson.x) n0()).g();
        o0();
        int i7 = this.f20586q;
        if (i7 > 0) {
            int[] iArr = this.f20588s;
            int i9 = i7 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return iG;
    }

    @Override // g7.C3517a
    public final long P() {
        EnumC3518b enumC3518bZ = Z();
        EnumC3518b enumC3518b = EnumC3518b.f32368g;
        if (enumC3518bZ != enumC3518b && enumC3518bZ != EnumC3518b.f32367f) {
            throw new IllegalStateException("Expected " + enumC3518b + " but was " + enumC3518bZ + l0());
        }
        long jI = ((com.google.gson.x) n0()).i();
        o0();
        int i7 = this.f20586q;
        if (i7 > 0) {
            int[] iArr = this.f20588s;
            int i9 = i7 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return jI;
    }

    @Override // g7.C3517a
    public final String Q() {
        return m0(false);
    }

    @Override // g7.C3517a
    public final void U() {
        j0(EnumC3518b.f32370i);
        o0();
        int i7 = this.f20586q;
        if (i7 > 0) {
            int[] iArr = this.f20588s;
            int i9 = i7 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    @Override // g7.C3517a
    public final String X() {
        EnumC3518b enumC3518bZ = Z();
        EnumC3518b enumC3518b = EnumC3518b.f32367f;
        if (enumC3518bZ != enumC3518b && enumC3518bZ != EnumC3518b.f32368g) {
            throw new IllegalStateException("Expected " + enumC3518b + " but was " + enumC3518bZ + l0());
        }
        String strJ = ((com.google.gson.x) o0()).j();
        int i7 = this.f20586q;
        if (i7 > 0) {
            int[] iArr = this.f20588s;
            int i9 = i7 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return strJ;
    }

    @Override // g7.C3517a
    public final EnumC3518b Z() {
        if (this.f20586q == 0) {
            return EnumC3518b.j;
        }
        Object objN0 = n0();
        if (objN0 instanceof Iterator) {
            boolean z3 = this.f20585p[this.f20586q - 2] instanceof com.google.gson.v;
            Iterator it = (Iterator) objN0;
            if (!it.hasNext()) {
                return z3 ? EnumC3518b.f32365d : EnumC3518b.f32363b;
            }
            if (z3) {
                return EnumC3518b.f32366e;
            }
            p0(it.next());
            return Z();
        }
        if (objN0 instanceof com.google.gson.v) {
            return EnumC3518b.f32364c;
        }
        if (objN0 instanceof com.google.gson.r) {
            return EnumC3518b.f32362a;
        }
        if (objN0 instanceof com.google.gson.x) {
            Serializable serializable = ((com.google.gson.x) objN0).f20691a;
            if (serializable instanceof String) {
                return EnumC3518b.f32367f;
            }
            if (serializable instanceof Boolean) {
                return EnumC3518b.f32369h;
            }
            if (serializable instanceof Number) {
                return EnumC3518b.f32368g;
            }
            throw new AssertionError();
        }
        if (objN0 instanceof com.google.gson.u) {
            return EnumC3518b.f32370i;
        }
        if (objN0 == f20584u) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new C3520d("Custom JsonElement subclass " + objN0.getClass().getName() + " is not supported");
    }

    @Override // g7.C3517a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f20585p = new Object[]{f20584u};
        this.f20586q = 1;
    }

    @Override // g7.C3517a
    public final void d() {
        j0(EnumC3518b.f32362a);
        p0(((com.google.gson.r) n0()).f20688a.iterator());
        this.f20588s[this.f20586q - 1] = 0;
    }

    @Override // g7.C3517a
    public final void g0() {
        int iOrdinal = Z().ordinal();
        if (iOrdinal == 1) {
            m();
            return;
        }
        if (iOrdinal != 9) {
            if (iOrdinal == 3) {
                n();
                return;
            }
            if (iOrdinal == 4) {
                m0(true);
                return;
            }
            o0();
            int i7 = this.f20586q;
            if (i7 > 0) {
                int[] iArr = this.f20588s;
                int i9 = i7 - 1;
                iArr[i9] = iArr[i9] + 1;
            }
        }
    }

    @Override // g7.C3517a
    public final void h() {
        j0(EnumC3518b.f32364c);
        p0(((c7.j) ((com.google.gson.v) n0()).f20690a.entrySet()).iterator());
    }

    public final void j0(EnumC3518b enumC3518b) {
        if (Z() == enumC3518b) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC3518b + " but was " + Z() + l0());
    }

    public final String k0(boolean z3) {
        StringBuilder sb2 = new StringBuilder("$");
        int i7 = 0;
        while (true) {
            int i9 = this.f20586q;
            if (i7 >= i9) {
                return sb2.toString();
            }
            Object[] objArr = this.f20585p;
            Object obj = objArr[i7];
            if (obj instanceof com.google.gson.r) {
                i7++;
                if (i7 < i9 && (objArr[i7] instanceof Iterator)) {
                    int i10 = this.f20588s[i7];
                    if (z3 && i10 > 0 && (i7 == i9 - 1 || i7 == i9 - 2)) {
                        i10--;
                    }
                    sb2.append('[');
                    sb2.append(i10);
                    sb2.append(']');
                }
            } else if ((obj instanceof com.google.gson.v) && (i7 = i7 + 1) < i9 && (objArr[i7] instanceof Iterator)) {
                sb2.append('.');
                String str = this.f20587r[i7];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i7++;
        }
    }

    public final String l0() {
        return " at path " + k0(false);
    }

    @Override // g7.C3517a
    public final void m() {
        j0(EnumC3518b.f32363b);
        o0();
        o0();
        int i7 = this.f20586q;
        if (i7 > 0) {
            int[] iArr = this.f20588s;
            int i9 = i7 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    public final String m0(boolean z3) {
        j0(EnumC3518b.f32366e);
        Map.Entry entry = (Map.Entry) ((Iterator) n0()).next();
        String str = (String) entry.getKey();
        this.f20587r[this.f20586q - 1] = z3 ? "<skipped>" : str;
        p0(entry.getValue());
        return str;
    }

    @Override // g7.C3517a
    public final void n() {
        j0(EnumC3518b.f32365d);
        this.f20587r[this.f20586q - 1] = null;
        o0();
        o0();
        int i7 = this.f20586q;
        if (i7 > 0) {
            int[] iArr = this.f20588s;
            int i9 = i7 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    public final Object n0() {
        return this.f20585p[this.f20586q - 1];
    }

    public final Object o0() {
        Object[] objArr = this.f20585p;
        int i7 = this.f20586q - 1;
        this.f20586q = i7;
        Object obj = objArr[i7];
        objArr[i7] = null;
        return obj;
    }

    @Override // g7.C3517a
    public final String p() {
        return k0(false);
    }

    public final void p0(Object obj) {
        int i7 = this.f20586q;
        Object[] objArr = this.f20585p;
        if (i7 == objArr.length) {
            int i9 = i7 * 2;
            this.f20585p = Arrays.copyOf(objArr, i9);
            this.f20588s = Arrays.copyOf(this.f20588s, i9);
            this.f20587r = (String[]) Arrays.copyOf(this.f20587r, i9);
        }
        Object[] objArr2 = this.f20585p;
        int i10 = this.f20586q;
        this.f20586q = i10 + 1;
        objArr2[i10] = obj;
    }

    @Override // g7.C3517a
    public final String s() {
        return k0(true);
    }

    @Override // g7.C3517a
    public final String toString() {
        return C3037f.class.getSimpleName() + l0();
    }

    @Override // g7.C3517a
    public final boolean u() {
        EnumC3518b enumC3518bZ = Z();
        return (enumC3518bZ == EnumC3518b.f32365d || enumC3518bZ == EnumC3518b.f32363b || enumC3518bZ == EnumC3518b.j) ? false : true;
    }
}
