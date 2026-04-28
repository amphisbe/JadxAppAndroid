package ab;

import Za.e0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends s {
    public r() {
        super("UNKNOWN", 2);
    }

    @Override // ab.s
    public final s a(e0 nextType) {
        Intrinsics.checkNotNullParameter(nextType, "nextType");
        s sVarB = s.b(nextType);
        return sVarB == s.f9160b ? this : sVarB;
    }
}
