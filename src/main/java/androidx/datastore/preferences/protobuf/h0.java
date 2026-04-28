package androidx.datastore.preferences.protobuf;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h0 f9815f = new h0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f9817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f9818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9819d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9820e;

    public h0(int i7, int[] iArr, Object[] objArr, boolean z3) {
        this.f9816a = i7;
        this.f9817b = iArr;
        this.f9818c = objArr;
        this.f9820e = z3;
    }

    public static h0 b() {
        return new h0(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iN;
        int i7 = this.f9819d;
        if (i7 != -1) {
            return i7;
        }
        int iA = 0;
        for (int i9 = 0; i9 < this.f9816a; i9++) {
            int i10 = this.f9817b[i9];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            if (i12 == 0) {
                iN = C0732i.N(i11, ((Long) this.f9818c[i9]).longValue());
            } else if (i12 == 1) {
                ((Long) this.f9818c[i9]).getClass();
                iN = C0732i.y(i11);
            } else if (i12 == 2) {
                iN = C0732i.t(i11, (C0729f) this.f9818c[i9]);
            } else if (i12 == 3) {
                iA = ((h0) this.f9818c[i9]).a() + (C0732i.K(i11) * 2) + iA;
            } else {
                if (i12 != 5) {
                    throw new IllegalStateException(C0748z.b());
                }
                ((Integer) this.f9818c[i9]).getClass();
                iN = C0732i.x(i11);
            }
            iA = iN + iA;
        }
        this.f9819d = iA;
        return iA;
    }

    public final void c(int i7, Object obj) {
        if (!this.f9820e) {
            throw new UnsupportedOperationException();
        }
        int i9 = this.f9816a;
        int[] iArr = this.f9817b;
        if (i9 == iArr.length) {
            int i10 = i9 + (i9 < 4 ? 8 : i9 >> 1);
            this.f9817b = Arrays.copyOf(iArr, i10);
            this.f9818c = Arrays.copyOf(this.f9818c, i10);
        }
        int[] iArr2 = this.f9817b;
        int i11 = this.f9816a;
        iArr2[i11] = i7;
        this.f9818c[i11] = obj;
        this.f9816a = i11 + 1;
    }

    public final void d(I i7) {
        if (this.f9816a == 0) {
            return;
        }
        i7.getClass();
        for (int i9 = 0; i9 < this.f9816a; i9++) {
            int i10 = this.f9817b[i9];
            Object obj = this.f9818c[i9];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            if (i12 == 0) {
                i7.j(i11, ((Long) obj).longValue());
            } else if (i12 == 1) {
                i7.f(i11, ((Long) obj).longValue());
            } else if (i12 == 2) {
                i7.b(i11, (C0729f) obj);
            } else if (i12 == 3) {
                C0732i c0732i = (C0732i) i7.f9744a;
                c0732i.e0(i11, 3);
                ((h0) obj).d(i7);
                c0732i.e0(i11, 4);
            } else {
                if (i12 != 5) {
                    throw new RuntimeException(C0748z.b());
                }
                i7.e(i11, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        int i7 = this.f9816a;
        if (i7 == h0Var.f9816a) {
            int[] iArr = this.f9817b;
            int[] iArr2 = h0Var.f9817b;
            int i9 = 0;
            while (true) {
                if (i9 >= i7) {
                    Object[] objArr = this.f9818c;
                    Object[] objArr2 = h0Var.f9818c;
                    int i10 = this.f9816a;
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (objArr[i11].equals(objArr2[i11])) {
                        }
                    }
                    return true;
                }
                if (iArr[i9] != iArr2[i9]) {
                    break;
                }
                i9++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = this.f9816a;
        int i9 = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + i7) * 31;
        int[] iArr = this.f9817b;
        int iHashCode = 17;
        int i10 = 17;
        for (int i11 = 0; i11 < i7; i11++) {
            i10 = (i10 * 31) + iArr[i11];
        }
        int i12 = (i9 + i10) * 31;
        Object[] objArr = this.f9818c;
        int i13 = this.f9816a;
        for (int i14 = 0; i14 < i13; i14++) {
            iHashCode = (iHashCode * 31) + objArr[i14].hashCode();
        }
        return i12 + iHashCode;
    }
}
