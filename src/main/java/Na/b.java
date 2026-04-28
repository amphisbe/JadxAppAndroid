package Na;

import Za.AbstractC0685y;
import java.util.List;
import ka.InterfaceC3787B;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class b extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W9.l f5974b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(List value, W9.l computeType) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(computeType, "computeType");
        this.f5974b = computeType;
    }

    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        InterfaceC3814i interfaceC3814iD;
        Intrinsics.checkNotNullParameter(module, "module");
        AbstractC0685y abstractC0685y = (AbstractC0685y) this.f5974b.invoke(module);
        if (!ha.i.y(abstractC0685y) && (((interfaceC3814iD = abstractC0685y.h0().d()) == null || ha.i.r(interfaceC3814iD) == null) && !ha.i.B(abstractC0685y, ha.o.f32883W.i()) && !ha.i.B(abstractC0685y, ha.o.f32884X.i()) && !ha.i.B(abstractC0685y, ha.o.f32885Y.i()))) {
            ha.i.B(abstractC0685y, ha.o.f32886Z.i());
        }
        return abstractC0685y;
    }
}
