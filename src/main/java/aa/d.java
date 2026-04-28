package Aa;

import Za.AbstractC0685y;
import java.util.Map;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import la.InterfaceC3855b;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements InterfaceC3855b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f271a = new d();

    @Override // la.InterfaceC3855b
    public final Map a() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // la.InterfaceC3855b
    public final Ia.c b() {
        InterfaceC3811f interfaceC3811fD = Pa.e.d(this);
        if (interfaceC3811fD == null) {
            return null;
        }
        if (bb.l.f(interfaceC3811fD)) {
            interfaceC3811fD = null;
        }
        if (interfaceC3811fD != null) {
            return Pa.e.c(interfaceC3811fD);
        }
        return null;
    }

    @Override // la.InterfaceC3855b
    public final InterfaceC3803S getSource() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // la.InterfaceC3855b
    public final AbstractC0685y getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    public final String toString() {
        return "[EnhancedType]";
    }
}
