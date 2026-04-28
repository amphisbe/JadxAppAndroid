package Na;

import Za.AbstractC0685y;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3855b;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(InterfaceC3855b value) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return ((InterfaceC3855b) this.f5978a).getType();
    }
}
