package Na;

import Za.AbstractC0685y;
import Za.B;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends g {
    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        Intrinsics.checkNotNullParameter(module, "module");
        B bU0 = module.c().n().u0(true);
        if (bU0 != null) {
            Intrinsics.checkNotNullExpressionValue(bU0, "getNullableNothingType(...)");
            return bU0;
        }
        ha.i.a(50);
        throw null;
    }
}
