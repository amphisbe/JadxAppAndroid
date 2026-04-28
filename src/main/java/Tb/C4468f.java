package tb;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ob.A0;
import ob.AbstractC4133C;
import ob.AbstractC4167w;
import ob.C4164t;
import ob.K;
import ob.W;

/* JADX INFO: renamed from: tb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4468f extends K implements P9.d, N9.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f37652h = AtomicReferenceFieldUpdater.newUpdater(C4468f.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC4167w f37653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N9.d f37654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f37655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f37656g;

    public C4468f(AbstractC4167w abstractC4167w, N9.d dVar) {
        super(-1);
        this.f37653d = abstractC4167w;
        this.f37654e = dVar;
        this.f37655f = AbstractC4469g.f37657a;
        this.f37656g = AbstractC4469g.l(dVar.getContext());
    }

    @Override // ob.K
    public final N9.d d() {
        return this;
    }

    @Override // P9.d
    public final P9.d getCallerFrame() {
        N9.d dVar = this.f37654e;
        if (dVar instanceof P9.d) {
            return (P9.d) dVar;
        }
        return null;
    }

    @Override // N9.d
    public final N9.i getContext() {
        return this.f37654e.getContext();
    }

    @Override // ob.K
    public final Object h() {
        Object obj = this.f37655f;
        this.f37655f = AbstractC4469g.f37657a;
        return obj;
    }

    @Override // N9.d
    public final void resumeWith(Object obj) {
        Throwable thA = J9.l.a(obj);
        Object c4164t = thA == null ? obj : new C4164t(false, thA);
        N9.d dVar = this.f37654e;
        N9.i context = dVar.getContext();
        AbstractC4167w abstractC4167w = this.f37653d;
        if (abstractC4167w.isDispatchNeeded(context)) {
            this.f37655f = c4164t;
            this.f35583c = 0;
            abstractC4167w.dispatch(dVar.getContext(), this);
            return;
        }
        W wA = A0.a();
        if (wA.q()) {
            this.f37655f = c4164t;
            this.f35583c = 0;
            wA.m(this);
            return;
        }
        wA.p(true);
        try {
            N9.i context2 = dVar.getContext();
            Object objM = AbstractC4469g.m(context2, this.f37656g);
            try {
                dVar.resumeWith(obj);
                while (wA.u()) {
                }
            } finally {
                AbstractC4469g.h(context2, objM);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f37653d + ", " + AbstractC4133C.D(this.f37654e) + ']';
    }
}
