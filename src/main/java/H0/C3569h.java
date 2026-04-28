package h0;

import java.util.ArrayList;

/* JADX INFO: renamed from: h0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3569h implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final N6.e f32502f = new N6.e(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f32503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f32504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f32505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N6.e f32507e;

    public C3569h() {
        N6.e eVar = f32502f;
        this.f32503a = new ArrayList();
        this.f32504b = 0L;
        this.f32507e = eVar;
    }

    public final boolean a(int i7) {
        int i9;
        if (i7 < 64) {
            return ((1 << i7) & this.f32504b) != 0;
        }
        long[] jArr = this.f32505c;
        if (jArr != null && (i9 = (i7 / 64) - 1) < jArr.length) {
            return ((1 << (i7 % 64)) & jArr[i9]) != 0;
        }
        return false;
    }

    public final synchronized void b(int i7, AbstractC3562a abstractC3562a) {
        try {
            this.f32506d++;
            int size = this.f32503a.size();
            int length = this.f32505c == null ? -1 : r0.length - 1;
            d(abstractC3562a, i7, length);
            c(abstractC3562a, i7, (length + 2) * 64, size, 0L);
            int i9 = this.f32506d - 1;
            this.f32506d = i9;
            if (i9 == 0) {
                long[] jArr = this.f32505c;
                if (jArr != null) {
                    for (int length2 = jArr.length - 1; length2 >= 0; length2--) {
                        long j = this.f32505c[length2];
                        if (j != 0) {
                            e((length2 + 1) * 64, j);
                            this.f32505c[length2] = 0;
                        }
                    }
                }
                long j9 = this.f32504b;
                if (j9 != 0) {
                    e(0, j9);
                    this.f32504b = 0L;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(AbstractC3562a abstractC3562a, int i7, int i9, int i10, long j) {
        long j9 = 1;
        while (i9 < i10) {
            if ((j & j9) == 0) {
                Object obj = this.f32503a.get(i9);
                this.f32507e.getClass();
                C3575n c3575n = ((C3573l) ((AbstractC3567f) obj)).f32513a;
                AbstractC3574m abstractC3574m = (AbstractC3574m) c3575n.get();
                if (abstractC3574m == null) {
                    c3575n.a();
                }
                if (abstractC3574m != null && ((AbstractC3562a) c3575n.f32531c) == abstractC3562a && !abstractC3574m.k && abstractC3574m.g(c3575n.f32530b, i7, abstractC3562a)) {
                    abstractC3574m.i();
                }
            }
            j9 <<= 1;
            i9++;
        }
    }

    public final Object clone() {
        C3569h c3569h;
        CloneNotSupportedException e2;
        synchronized (this) {
            try {
                c3569h = (C3569h) super.clone();
                try {
                    c3569h.f32504b = 0L;
                    c3569h.f32505c = null;
                    c3569h.f32506d = 0;
                    c3569h.f32503a = new ArrayList();
                    int size = this.f32503a.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        if (!a(i7)) {
                            c3569h.f32503a.add(this.f32503a.get(i7));
                        }
                    }
                } catch (CloneNotSupportedException e10) {
                    e2 = e10;
                    e2.printStackTrace();
                }
            } catch (CloneNotSupportedException e11) {
                c3569h = null;
                e2 = e11;
            }
        }
        return c3569h;
    }

    public final void d(AbstractC3562a abstractC3562a, int i7, int i9) {
        if (i9 < 0) {
            c(abstractC3562a, i7, 0, Math.min(64, this.f32503a.size()), this.f32504b);
            return;
        }
        long j = this.f32505c[i9];
        int i10 = (i9 + 1) * 64;
        int iMin = Math.min(this.f32503a.size(), i10 + 64);
        d(abstractC3562a, i7, i9 - 1);
        c(abstractC3562a, i7, i10, iMin, j);
    }

    public final void e(int i7, long j) {
        long j9 = Long.MIN_VALUE;
        for (int i9 = i7 + 63; i9 >= i7; i9--) {
            if ((j & j9) != 0) {
                this.f32503a.remove(i9);
            }
            j9 >>>= 1;
        }
    }

    public final void f(int i7) {
        if (i7 < 64) {
            this.f32504b = (1 << i7) | this.f32504b;
            return;
        }
        int i9 = (i7 / 64) - 1;
        long[] jArr = this.f32505c;
        if (jArr == null) {
            this.f32505c = new long[this.f32503a.size() / 64];
        } else if (jArr.length <= i9) {
            long[] jArr2 = new long[this.f32503a.size() / 64];
            long[] jArr3 = this.f32505c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f32505c = jArr2;
        }
        long j = 1 << (i7 % 64);
        long[] jArr4 = this.f32505c;
        jArr4[i9] = j | jArr4[i9];
    }
}
