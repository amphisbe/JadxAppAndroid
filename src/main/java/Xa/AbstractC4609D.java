package xa;

import Za.AbstractC0685y;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import na.C4082t;

/* JADX INFO: renamed from: xa.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4609D extends z {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4609D(A5.e c5) {
        super(c5, null);
        Intrinsics.checkNotNullParameter(c5, "c");
    }

    @Override // xa.z
    public void n(Ia.f name, ArrayList result) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // xa.z
    public final C4082t p() {
        return null;
    }

    @Override // xa.z
    public final C4635y s(qa.w method, ArrayList methodTypeParameters, AbstractC0685y returnType, List valueParameters) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(methodTypeParameters, "methodTypeParameters");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
        return new C4635y(returnType, valueParameters, methodTypeParameters, K9.w.f4882a);
    }
}
