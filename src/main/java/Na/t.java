package Na;

import Za.AbstractC0685y;
import Za.B;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends o {
    public t(long j) {
        super(Long.valueOf(j));
    }

    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        Intrinsics.checkNotNullParameter(module, "module");
        ha.i iVarC = module.c();
        iVarC.getClass();
        B bS = iVarC.s(ha.k.f32848l);
        Intrinsics.checkNotNullExpressionValue(bS, "getLongType(...)");
        return bS;
    }

    @Override // Na.g
    public final String toString() {
        return ((Number) this.f5978a).longValue() + ".toLong()";
    }
}
