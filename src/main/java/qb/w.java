package qb;

import E4.C0408f;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ob.AbstractC4133C;
import ob.AbstractC4135a;
import ob.C4152i0;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends AbstractC4135a implements x, n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f36522d;

    public w(N9.i iVar, j jVar) {
        super(iVar, true);
        this.f36522d = jVar;
    }

    @Override // ob.AbstractC4135a
    public final void Z(boolean z3, Throwable th) {
        if (this.f36522d.j(false, th) || z3) {
            return;
        }
        AbstractC4133C.s(this.f35606c, th);
    }

    @Override // ob.p0, ob.InterfaceC4150h0
    public final void a(CancellationException cancellationException) {
        if (o()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C4152i0(w(), null, this);
        }
        u(cancellationException);
    }

    @Override // ob.AbstractC4135a
    public final void a0(Object obj) {
        this.f36522d.i(null);
    }

    public final boolean c0(Throwable th) {
        return this.f36522d.j(false, th);
    }

    public final void d0(C0408f c0408f) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        j jVar = this.f36522d;
        jVar.getClass();
        do {
            atomicReferenceFieldUpdater = j.f36484l;
            if (atomicReferenceFieldUpdater.compareAndSet(jVar, null, c0408f)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(jVar) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(jVar);
            G1.a aVar = l.f36503q;
            if (obj != aVar) {
                if (obj == l.f36504r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            G1.a aVar2 = l.f36504r;
            while (!atomicReferenceFieldUpdater.compareAndSet(jVar, aVar, aVar2)) {
                if (atomicReferenceFieldUpdater.get(jVar) != aVar) {
                    break;
                }
            }
            c0408f.invoke(jVar.q());
            return;
        }
    }

    @Override // qb.InterfaceC4288A
    public final Object e(N9.d dVar, Object obj) {
        return this.f36522d.e(dVar, obj);
    }

    public final C4294d e0() {
        j jVar = this.f36522d;
        jVar.getClass();
        return new C4294d(jVar);
    }

    @Override // qb.InterfaceC4288A
    public final Object f(Object obj) {
        return this.f36522d.f(obj);
    }

    @Override // qb.z
    public final Y1.h g() {
        return this.f36522d.g();
    }

    @Override // qb.z
    public final Object l() {
        return this.f36522d.l();
    }

    @Override // qb.z
    public final Object m(sb.l lVar) {
        j jVar = this.f36522d;
        jVar.getClass();
        Object objC = j.C(jVar, lVar);
        O9.a aVar = O9.a.f6161a;
        return objC;
    }

    @Override // ob.p0
    public final void u(CancellationException cancellationException) {
        this.f36522d.j(true, cancellationException);
        t(cancellationException);
    }
}
