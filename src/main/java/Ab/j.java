package Ab;

import W9.p;
import ba.InterfaceC0999d;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends Lambda implements p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j f333f = new j(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f334g = new j(2, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f335e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i7, int i9) {
        super(i7);
        this.f335e = i9;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f335e) {
            case 0:
                InterfaceC0999d clazz = (InterfaceC0999d) obj;
                List types = (List) obj2;
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                Intrinsics.checkNotNullParameter(types, "types");
                ArrayList arrayListE = M4.l.E(Hb.a.f3866a, types, true);
                Intrinsics.checkNotNull(arrayListE);
                return M4.l.w(clazz, types, arrayListE);
            default:
                InterfaceC0999d clazz2 = (InterfaceC0999d) obj;
                List types2 = (List) obj2;
                Intrinsics.checkNotNullParameter(clazz2, "clazz");
                Intrinsics.checkNotNullParameter(types2, "types");
                ArrayList arrayListE2 = M4.l.E(Hb.a.f3866a, types2, true);
                Intrinsics.checkNotNull(arrayListE2);
                c cVarW = M4.l.w(clazz2, types2, arrayListE2);
                if (cVarW != null) {
                    return AbstractC4550a.u(cVarW);
                }
                return null;
        }
    }
}
