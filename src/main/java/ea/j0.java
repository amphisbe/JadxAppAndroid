package ea;

import ba.InterfaceC1002g;
import ba.InterfaceC1013r;
import fa.InterfaceC3487g;
import ka.InterfaceC3799N;
import na.AbstractC4050F;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j0 extends r implements InterfaceC1002g, InterfaceC1013r {
    @Override // ea.r
    public final G d() {
        return k().f31584g;
    }

    @Override // ea.r
    public final InterfaceC3487g e() {
        return null;
    }

    @Override // ea.r
    public final boolean i() {
        return k().i();
    }

    @Override // ba.InterfaceC1002g
    public final boolean isExternal() {
        return ((AbstractC4050F) j()).f35052f;
    }

    @Override // ba.InterfaceC1002g
    public final boolean isInfix() {
        j().getClass();
        return false;
    }

    @Override // ba.InterfaceC1002g
    public final boolean isInline() {
        return ((AbstractC4050F) j()).f35055i;
    }

    @Override // ba.InterfaceC1002g
    public final boolean isOperator() {
        j().getClass();
        return false;
    }

    @Override // ba.InterfaceC0998c
    public final boolean isSuspend() {
        j().getClass();
        return false;
    }

    public abstract InterfaceC3799N j();

    public abstract o0 k();
}
