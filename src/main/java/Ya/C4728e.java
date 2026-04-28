package ya;

import Za.AbstractC0685y;
import Za.G;
import Za.U;
import Za.c0;
import Za.f0;
import java.util.List;
import ka.W;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ya.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4728e {
    public static U a(W parameter, C4724a typeAttr, com.facebook.applinks.a typeParameterUpperBoundEraser, AbstractC0685y erasedUpperBound) {
        U g10;
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        Intrinsics.checkNotNullParameter(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        Intrinsics.checkNotNullParameter(erasedUpperBound, "erasedUpperBound");
        if (typeAttr == null) {
            Intrinsics.checkNotNullParameter(parameter, "parameter");
            Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
            Intrinsics.checkNotNullParameter(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
            Intrinsics.checkNotNullParameter(erasedUpperBound, "erasedUpperBound");
            return new G(erasedUpperBound, f0.f8986e);
        }
        if (!typeAttr.f39809c) {
            typeAttr = typeAttr.b(EnumC4725b.f39813a);
        }
        int iOrdinal = typeAttr.f39808b.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                return new G(erasedUpperBound, f0.f8984c);
            }
            throw new A0.f();
        }
        if (parameter.getVariance().f8989b) {
            List parameters = erasedUpperBound.h0().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            g10 = !parameters.isEmpty() ? new G(erasedUpperBound, f0.f8986e) : c0.k(parameter, typeAttr);
        } else {
            g10 = new G(Pa.e.e(parameter).n(), f0.f8984c);
        }
        Intrinsics.checkNotNull(g10);
        return g10;
    }
}
