package Ab;

import ba.InterfaceC0999d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends Lambda implements W9.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f336f = new k(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f337g = new k(1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f338e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i7, int i9) {
        super(i7);
        this.f338e = i9;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f338e) {
            case 0:
                InterfaceC0999d it = (InterfaceC0999d) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return M4.l.D(it);
            default:
                InterfaceC0999d it2 = (InterfaceC0999d) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                c cVarD = M4.l.D(it2);
                if (cVarD != null) {
                    return AbstractC4550a.u(cVarD);
                }
                return null;
        }
    }
}
