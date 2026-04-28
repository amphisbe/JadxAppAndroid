package Na;

import Za.AbstractC0685y;
import Za.B;
import com.applovin.impl.N;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String value) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        Intrinsics.checkNotNullParameter(module, "module");
        B bU = module.c().u();
        Intrinsics.checkNotNullExpressionValue(bU, "getStringType(...)");
        return bU;
    }

    @Override // Na.g
    public final String toString() {
        return N.n(new StringBuilder("\""), (String) this.f5978a, '\"');
    }
}
