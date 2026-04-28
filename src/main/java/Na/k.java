package Na;

import Za.AbstractC0685y;
import Za.B;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends o {
    public k(int i7) {
        super(Integer.valueOf(i7));
    }

    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        Intrinsics.checkNotNullParameter(module, "module");
        ha.i iVarC = module.c();
        iVarC.getClass();
        B bS = iVarC.s(ha.k.j);
        Intrinsics.checkNotNullExpressionValue(bS, "getIntType(...)");
        return bS;
    }
}
