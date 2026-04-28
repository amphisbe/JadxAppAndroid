package p2;

import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import java.util.concurrent.CancellationException;
import ob.AbstractC4133C;
import ob.C4136a0;
import ob.InterfaceC4150h0;
import ob.M;
import ob.x0;
import vb.C4545e;

/* JADX INFO: loaded from: classes.dex */
public final class q implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f2.k f35918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f35919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r2.a f35920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lifecycle f35921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC4150h0 f35922e;

    public q(f2.k kVar, h hVar, r2.a aVar, Lifecycle lifecycle, InterfaceC4150h0 interfaceC4150h0) {
        this.f35918a = kVar;
        this.f35919b = hVar;
        this.f35920c = aVar;
        this.f35921d = lifecycle;
        this.f35922e = interfaceC4150h0;
    }

    @Override // p2.n
    public final void d() {
        r2.a aVar = this.f35920c;
        if (aVar.f36874b.isAttachedToWindow()) {
            return;
        }
        s sVarC = u2.g.c(aVar.f36874b);
        q qVar = sVarC.f35927d;
        if (qVar != null) {
            qVar.f35922e.a(null);
            Lifecycle lifecycle = qVar.f35921d;
            r2.a aVar2 = qVar.f35920c;
            if (aVar2 != null) {
                lifecycle.removeObserver(aVar2);
            }
            lifecycle.removeObserver(qVar);
        }
        sVarC.f35927d = this;
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        s sVarC = u2.g.c(this.f35920c.f36874b);
        synchronized (sVarC) {
            x0 x0Var = sVarC.f35926c;
            if (x0Var != null) {
                x0Var.a(null);
            }
            C4136a0 c4136a0 = C4136a0.f35607a;
            C4545e c4545e = M.f35587a;
            sVarC.f35926c = AbstractC4133C.w(c4136a0, tb.r.f37683a.l(), null, new r(sVarC, null), 2);
            sVarC.f35925b = null;
        }
    }

    @Override // p2.n
    public final void start() {
        Lifecycle lifecycle = this.f35921d;
        lifecycle.addObserver(this);
        r2.a aVar = this.f35920c;
        if (aVar != null) {
            lifecycle.removeObserver(aVar);
            lifecycle.addObserver(aVar);
        }
        s sVarC = u2.g.c(aVar.f36874b);
        q qVar = sVarC.f35927d;
        if (qVar != null) {
            qVar.f35922e.a(null);
            Lifecycle lifecycle2 = qVar.f35921d;
            r2.a aVar2 = qVar.f35920c;
            if (aVar2 != null) {
                lifecycle2.removeObserver(aVar2);
            }
            lifecycle2.removeObserver(qVar);
        }
        sVarC.f35927d = this;
    }
}
