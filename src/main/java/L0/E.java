package L0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import y0.Y;
import y0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class E implements InterfaceC0548u, InterfaceC0547t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0548u[] f5011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IdentityHashMap f5012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z5.e f5013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f5014d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC0547t f5015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z f5016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC0548u[] f5017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public R1.q f5018h;

    public E(Z5.e eVar, long[] jArr, InterfaceC0548u... interfaceC0548uArr) {
        this.f5013c = eVar;
        this.f5011a = interfaceC0548uArr;
        eVar.getClass();
        this.f5018h = new R1.q(new U[0], 23);
        this.f5012b = new IdentityHashMap();
        this.f5017g = new InterfaceC0548u[0];
        for (int i7 = 0; i7 < interfaceC0548uArr.length; i7++) {
            long j = jArr[i7];
            if (j != 0) {
                this.f5011a[i7] = new C(interfaceC0548uArr[i7], j);
            }
        }
    }

    @Override // L0.InterfaceC0547t
    public final void a(U u10) {
        InterfaceC0547t interfaceC0547t = this.f5015e;
        interfaceC0547t.getClass();
        interfaceC0547t.a(this);
    }

    @Override // L0.InterfaceC0548u
    public final void b(InterfaceC0547t interfaceC0547t, long j) {
        this.f5015e = interfaceC0547t;
        ArrayList arrayList = this.f5014d;
        InterfaceC0548u[] interfaceC0548uArr = this.f5011a;
        Collections.addAll(arrayList, interfaceC0548uArr);
        for (InterfaceC0548u interfaceC0548u : interfaceC0548uArr) {
            interfaceC0548u.b(this, j);
        }
    }

    @Override // L0.InterfaceC0547t
    public final void c(InterfaceC0548u interfaceC0548u) {
        ArrayList arrayList = this.f5014d;
        arrayList.remove(interfaceC0548u);
        if (arrayList.isEmpty()) {
            InterfaceC0548u[] interfaceC0548uArr = this.f5011a;
            int i7 = 0;
            for (InterfaceC0548u interfaceC0548u2 : interfaceC0548uArr) {
                i7 += interfaceC0548u2.getTrackGroups().f39031a;
            }
            Y[] yArr = new Y[i7];
            int i9 = 0;
            for (InterfaceC0548u interfaceC0548u3 : interfaceC0548uArr) {
                Z trackGroups = interfaceC0548u3.getTrackGroups();
                int i10 = trackGroups.f39031a;
                int i11 = 0;
                while (i11 < i10) {
                    yArr[i9] = trackGroups.f39032b[i11];
                    i11++;
                    i9++;
                }
            }
            this.f5016f = new Z(yArr);
            InterfaceC0547t interfaceC0547t = this.f5015e;
            interfaceC0547t.getClass();
            interfaceC0547t.c(this);
        }
    }

    @Override // L0.U
    public final boolean continueLoading(long j) {
        ArrayList arrayList = this.f5014d;
        if (arrayList.isEmpty()) {
            return this.f5018h.continueLoading(j);
        }
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC0548u) arrayList.get(i7)).continueLoading(j);
        }
        return false;
    }

    @Override // L0.InterfaceC0548u
    public final long d(long j, F0.S s3) {
        InterfaceC0548u[] interfaceC0548uArr = this.f5017g;
        return (interfaceC0548uArr.length > 0 ? interfaceC0548uArr[0] : this.f5011a[0]).d(j, s3);
    }

    @Override // L0.U
    public final long getBufferedPositionUs() {
        return this.f5018h.getBufferedPositionUs();
    }

    @Override // L0.U
    public final long getNextLoadPositionUs() {
        return this.f5018h.getNextLoadPositionUs();
    }

    @Override // L0.InterfaceC0548u
    public final Z getTrackGroups() {
        Z z3 = this.f5016f;
        z3.getClass();
        return z3;
    }

    @Override // L0.U
    public final boolean isLoading() {
        return this.f5018h.isLoading();
    }

    @Override // L0.InterfaceC0548u
    public final void maybeThrowPrepareError() {
        for (InterfaceC0548u interfaceC0548u : this.f5011a) {
            interfaceC0548u.maybeThrowPrepareError();
        }
    }

    @Override // L0.InterfaceC0548u
    public final void n(long j) {
        for (InterfaceC0548u interfaceC0548u : this.f5017g) {
            interfaceC0548u.n(j);
        }
    }

    @Override // L0.InterfaceC0548u
    public final long p(N0.b[] bVarArr, boolean[] zArr, T[] tArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        InterfaceC0548u[] interfaceC0548uArr;
        int[] iArr = new int[bVarArr.length];
        int[] iArr2 = new int[bVarArr.length];
        int i7 = 0;
        while (true) {
            int length = bVarArr.length;
            identityHashMap = this.f5012b;
            interfaceC0548uArr = this.f5011a;
            if (i7 >= length) {
                break;
            }
            T t10 = tArr[i7];
            Integer num = t10 == null ? null : (Integer) identityHashMap.get(t10);
            iArr[i7] = num == null ? -1 : num.intValue();
            iArr2[i7] = -1;
            N0.b bVar = bVarArr[i7];
            if (bVar != null) {
                int i9 = 0;
                while (true) {
                    if (i9 >= interfaceC0548uArr.length) {
                        break;
                    }
                    if (interfaceC0548uArr[i9].getTrackGroups().a(bVar.f5849a) != -1) {
                        iArr2[i7] = i9;
                        break;
                    }
                    i9++;
                }
            }
            i7++;
        }
        identityHashMap.clear();
        int length2 = bVarArr.length;
        T[] tArr2 = new T[length2];
        T[] tArr3 = new T[bVarArr.length];
        N0.b[] bVarArr2 = new N0.b[bVarArr.length];
        ArrayList arrayList = new ArrayList(interfaceC0548uArr.length);
        long j9 = j;
        int i10 = 0;
        while (i10 < interfaceC0548uArr.length) {
            for (int i11 = 0; i11 < bVarArr.length; i11++) {
                tArr3[i11] = iArr[i11] == i10 ? tArr[i11] : null;
                bVarArr2[i11] = iArr2[i11] == i10 ? bVarArr[i11] : null;
            }
            int i12 = i10;
            ArrayList arrayList2 = arrayList;
            N0.b[] bVarArr3 = bVarArr2;
            long jP = interfaceC0548uArr[i10].p(bVarArr2, zArr, tArr3, zArr2, j9);
            if (i12 == 0) {
                j9 = jP;
            } else if (jP != j9) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z3 = false;
            for (int i13 = 0; i13 < bVarArr.length; i13++) {
                if (iArr2[i13] == i12) {
                    T t11 = tArr3[i13];
                    t11.getClass();
                    tArr2[i13] = tArr3[i13];
                    identityHashMap.put(t11, Integer.valueOf(i12));
                    z3 = true;
                } else if (iArr[i13] == i12) {
                    A0.b.g(tArr3[i13] == null);
                }
            }
            if (z3) {
                arrayList2.add(interfaceC0548uArr[i12]);
            }
            i10 = i12 + 1;
            arrayList = arrayList2;
            bVarArr2 = bVarArr3;
        }
        System.arraycopy(tArr2, 0, tArr, 0, length2);
        InterfaceC0548u[] interfaceC0548uArr2 = (InterfaceC0548u[]) arrayList.toArray(new InterfaceC0548u[0]);
        this.f5017g = interfaceC0548uArr2;
        this.f5013c.getClass();
        this.f5018h = new R1.q(interfaceC0548uArr2, 23);
        return j9;
    }

    @Override // L0.InterfaceC0548u
    public final long readDiscontinuity() {
        long j = -9223372036854775807L;
        for (InterfaceC0548u interfaceC0548u : this.f5017g) {
            long discontinuity = interfaceC0548u.readDiscontinuity();
            if (discontinuity == -9223372036854775807L) {
                if (j != -9223372036854775807L && interfaceC0548u.seekToUs(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (InterfaceC0548u interfaceC0548u2 : this.f5017g) {
                    if (interfaceC0548u2 == interfaceC0548u) {
                        break;
                    }
                    if (interfaceC0548u2.seekToUs(discontinuity) != discontinuity) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = discontinuity;
            } else if (discontinuity != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    @Override // L0.U
    public final void reevaluateBuffer(long j) {
        this.f5018h.reevaluateBuffer(j);
    }

    @Override // L0.InterfaceC0548u
    public final long seekToUs(long j) {
        long jSeekToUs = this.f5017g[0].seekToUs(j);
        int i7 = 1;
        while (true) {
            InterfaceC0548u[] interfaceC0548uArr = this.f5017g;
            if (i7 >= interfaceC0548uArr.length) {
                return jSeekToUs;
            }
            if (interfaceC0548uArr[i7].seekToUs(jSeekToUs) != jSeekToUs) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i7++;
        }
    }
}
