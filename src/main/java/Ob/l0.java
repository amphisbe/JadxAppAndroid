package ob;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import tb.C4475m;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l0 extends C4475m implements O, InterfaceC4140c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p0 f35636d;

    @Override // ob.InterfaceC4140c0
    public final s0 b() {
        return null;
    }

    @Override // ob.O
    public final void dispose() {
        p0 p0VarH = h();
        p0VarH.getClass();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p0.f35649a;
            Object obj = atomicReferenceFieldUpdater.get(p0VarH);
            if (obj instanceof l0) {
                if (obj != this) {
                    return;
                }
                P p7 = AbstractC4133C.j;
                while (!atomicReferenceFieldUpdater.compareAndSet(p0VarH, obj, p7)) {
                    if (atomicReferenceFieldUpdater.get(p0VarH) != obj) {
                        break;
                    }
                }
                return;
            }
            if (!(obj instanceof InterfaceC4140c0) || ((InterfaceC4140c0) obj).b() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C4475m.f37671a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof tb.v) {
                    C4475m c4475m = ((tb.v) obj2).f37688a;
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                C4475m c4475m2 = (C4475m) obj2;
                c4475m2.getClass();
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = C4475m.f37673c;
                tb.v vVar = (tb.v) atomicReferenceFieldUpdater3.get(c4475m2);
                if (vVar == null) {
                    vVar = new tb.v(c4475m2);
                    atomicReferenceFieldUpdater3.set(c4475m2, vVar);
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, vVar)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        break;
                    }
                }
                c4475m2.d();
                return;
            }
        }
    }

    public InterfaceC4150h0 getParent() {
        return h();
    }

    public final p0 h() {
        p0 p0Var = this.f35636d;
        if (p0Var != null) {
            return p0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("job");
        return null;
    }

    public abstract boolean i();

    @Override // ob.InterfaceC4140c0
    public final boolean isActive() {
        return true;
    }

    public abstract void j(Throwable th);

    @Override // tb.C4475m
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC4133C.p(this) + "[job@" + AbstractC4133C.p(h()) + ']';
    }
}
