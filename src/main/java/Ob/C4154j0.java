package ob;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: ob.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4154j0 extends p0 implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35629c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4154j0(InterfaceC4150h0 interfaceC4150h0) {
        p0 p0VarH;
        super(true);
        boolean z3 = true;
        I(interfaceC4150h0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p0.f35650b;
        InterfaceC4159n interfaceC4159n = (InterfaceC4159n) atomicReferenceFieldUpdater.get(this);
        C4160o c4160o = interfaceC4159n instanceof C4160o ? (C4160o) interfaceC4159n : null;
        if (c4160o == null || (p0VarH = c4160o.h()) == null) {
            z3 = false;
            break;
        }
        while (!p0VarH.D()) {
            InterfaceC4159n interfaceC4159n2 = (InterfaceC4159n) atomicReferenceFieldUpdater.get(p0VarH);
            C4160o c4160o2 = interfaceC4159n2 instanceof C4160o ? (C4160o) interfaceC4159n2 : null;
            if (c4160o2 == null || (p0VarH = c4160o2.h()) == null) {
                z3 = false;
                break;
            }
        }
        this.f35629c = z3;
    }

    @Override // ob.p0
    public final boolean D() {
        return this.f35629c;
    }

    @Override // ob.p0
    public final boolean E() {
        return true;
    }
}
