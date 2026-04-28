package Na;

import Za.AbstractC0685y;
import Za.B;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends o {
    public v(short s3) {
        super(Short.valueOf(s3));
    }

    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        Intrinsics.checkNotNullParameter(module, "module");
        ha.i iVarC = module.c();
        iVarC.getClass();
        B bS = iVarC.s(ha.k.f32847i);
        Intrinsics.checkNotNullExpressionValue(bS, "getShortType(...)");
        return bS;
    }

    @Override // Na.g
    public final String toString() {
        return ((Number) this.f5978a).intValue() + ".toShort()";
    }
}
