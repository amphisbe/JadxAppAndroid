package ob;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import tb.AbstractC4469g;
import tb.C4468f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class K extends vb.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35583c;

    public K(int i7) {
        super(0L, false);
        this.f35583c = i7;
    }

    public void a(CancellationException cancellationException) {
    }

    public abstract N9.d d();

    public Throwable e(Object obj) {
        C4164t c4164t = obj instanceof C4164t ? (C4164t) obj : null;
        if (c4164t != null) {
            return c4164t.f35658a;
        }
        return null;
    }

    public Object f(Object obj) {
        return obj;
    }

    public final void g(Throwable th) {
        AbstractC4133C.s(d().getContext(), new V9.a("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            N9.d dVarD = d();
            Intrinsics.checkNotNull(dVarD, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C4468f c4468f = (C4468f) dVarD;
            N9.d dVar = c4468f.f37654e;
            Object obj = c4468f.f37656g;
            N9.i context = dVar.getContext();
            Object objM = AbstractC4469g.m(context, obj);
            InterfaceC4150h0 interfaceC4150h0 = null;
            H0 h0C = objM != AbstractC4469g.f37659c ? AbstractC4165u.c(dVar, context, objM) : null;
            try {
                N9.i context2 = dVar.getContext();
                Object objH = h();
                Throwable thE = e(objH);
                if (thE == null && AbstractC4133C.v(this.f35583c)) {
                    interfaceC4150h0 = (InterfaceC4150h0) context2.get(C4148g0.f35625a);
                }
                if (interfaceC4150h0 != null && !interfaceC4150h0.isActive()) {
                    CancellationException cancellationExceptionH = interfaceC4150h0.h();
                    a(cancellationExceptionH);
                    dVar.resumeWith(I4.d.e(cancellationExceptionH));
                } else if (thE != null) {
                    dVar.resumeWith(I4.d.e(thE));
                } else {
                    dVar.resumeWith(f(objH));
                }
                if (h0C == null || h0C.c0()) {
                    AbstractC4469g.h(context, objM);
                }
            } catch (Throwable th) {
                if (h0C == null || h0C.c0()) {
                    AbstractC4469g.h(context, objM);
                }
                throw th;
            }
        } catch (Throwable th2) {
            g(th2);
        }
    }
}
