package I0;

import A0.A;
import F0.F;
import L0.C0542n;
import L0.C0546s;
import L0.C0549v;
import L0.RunnableC0551x;
import L0.z;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import y0.AbstractC4645g;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0549v f3884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f3885c;

    public /* synthetic */ d(CopyOnWriteArrayList copyOnWriteArrayList, int i7, C0549v c0549v) {
        this.f3885c = copyOnWriteArrayList;
        this.f3883a = i7;
        this.f3884b = c0549v;
    }

    public long a(long j) {
        long jC = AbstractC4645g.c(j);
        if (jC == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jC;
    }

    public void b(C0546s c0546s) {
        for (z zVar : this.f3885c) {
            A.y(zVar.f5230a, new F(2, this, zVar.f5231b, c0546s));
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [L0.A, java.lang.Object] */
    public void c(C0542n c0542n, C0546s c0546s) {
        for (z zVar : this.f3885c) {
            A.y(zVar.f5230a, new RunnableC0551x(this, zVar.f5231b, c0542n, c0546s, 2));
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [L0.A, java.lang.Object] */
    public void d(C0542n c0542n, C0546s c0546s) {
        for (z zVar : this.f3885c) {
            A.y(zVar.f5230a, new RunnableC0551x(this, zVar.f5231b, c0542n, c0546s, 1));
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [L0.A, java.lang.Object] */
    public void e(final C0542n c0542n, final C0546s c0546s, final IOException iOException, final boolean z3) {
        for (z zVar : this.f3885c) {
            final ?? r42 = zVar.f5231b;
            A.y(zVar.f5230a, new Runnable() { // from class: L0.y
                /* JADX WARN: Type inference failed for: r1v0, types: [L0.A, java.lang.Object] */
                @Override // java.lang.Runnable
                public final void run() {
                    I0.d dVar = this.f5224a;
                    int i7 = dVar.f3883a;
                    r42.onLoadError(i7, dVar.f3884b, c0542n, c0546s, iOException, z3);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [L0.A, java.lang.Object] */
    public void f(C0542n c0542n, C0546s c0546s) {
        for (z zVar : this.f3885c) {
            A.y(zVar.f5230a, new RunnableC0551x(this, zVar.f5231b, c0542n, c0546s, 0));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(int i7) {
        this(new CopyOnWriteArrayList(), 0, null);
        switch (i7) {
            case 1:
                this(new CopyOnWriteArrayList(), 0, null);
                break;
            default:
                break;
        }
    }
}
