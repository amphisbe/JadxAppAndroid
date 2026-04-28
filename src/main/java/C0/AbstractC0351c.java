package C0;

import android.os.SystemClock;
import h6.N;
import java.util.ArrayList;

/* JADX INFO: renamed from: C0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0351c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f664b = new ArrayList(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f666d;

    public AbstractC0351c(boolean z3) {
        this.f663a = z3;
    }

    @Override // C0.j
    public final void b(E e2) {
        e2.getClass();
        ArrayList arrayList = this.f664b;
        if (arrayList.contains(e2)) {
            return;
        }
        arrayList.add(e2);
        this.f665c++;
    }

    public final void c(int i7) {
        boolean z3;
        m mVar = this.f666d;
        int i9 = A0.A.f7a;
        for (int i10 = 0; i10 < this.f665c; i10++) {
            E e2 = (E) this.f664b.get(i10);
            boolean z7 = this.f663a;
            O0.e eVar = (O0.e) e2;
            synchronized (eVar) {
                N n10 = O0.e.f6009n;
                if (z7) {
                    int i11 = mVar.f695i;
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    eVar.f6024h += (long) i7;
                }
            }
        }
    }

    public final void d() {
        boolean z3;
        m mVar = this.f666d;
        int i7 = A0.A.f7a;
        for (int i9 = 0; i9 < this.f665c; i9++) {
            E e2 = (E) this.f664b.get(i9);
            boolean z7 = this.f663a;
            O0.e eVar = (O0.e) e2;
            synchronized (eVar) {
                try {
                    N n10 = O0.e.f6009n;
                    if (z7) {
                        int i10 = mVar.f695i;
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        A0.b.g(eVar.f6022f > 0);
                        eVar.f6020d.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i11 = (int) (jElapsedRealtime - eVar.f6023g);
                        eVar.j += (long) i11;
                        long j = eVar.k;
                        long j9 = eVar.f6024h;
                        eVar.k = j + j9;
                        if (i11 > 0) {
                            eVar.f6019c.a((int) Math.sqrt(j9), (j9 * 8000.0f) / i11);
                            if (eVar.j >= 2000 || eVar.k >= 524288) {
                                eVar.f6026l = (long) eVar.f6019c.b();
                            }
                            eVar.b(i11, eVar.f6024h, eVar.f6026l);
                            eVar.f6023g = jElapsedRealtime;
                            eVar.f6024h = 0L;
                        }
                        eVar.f6022f--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f666d = null;
    }

    public final void e() {
        for (int i7 = 0; i7 < this.f665c; i7++) {
            ((E) this.f664b.get(i7)).getClass();
        }
    }

    public final void f(m mVar) {
        boolean z3;
        this.f666d = mVar;
        for (int i7 = 0; i7 < this.f665c; i7++) {
            E e2 = (E) this.f664b.get(i7);
            boolean z7 = this.f663a;
            O0.e eVar = (O0.e) e2;
            synchronized (eVar) {
                try {
                    N n10 = O0.e.f6009n;
                    if (z7) {
                        int i9 = mVar.f695i;
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        if (eVar.f6022f == 0) {
                            eVar.f6020d.getClass();
                            eVar.f6023g = SystemClock.elapsedRealtime();
                        }
                        eVar.f6022f++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
