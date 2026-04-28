package Va;

import Da.G;
import java.util.List;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f8035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f8037c;

    public r(t tVar, boolean z3, G g10) {
        this.f8035a = tVar;
        this.f8036b = z3;
        this.f8037c = g10;
    }

    @Override // W9.a
    public final Object invoke() {
        List listC1;
        t this$0 = this.f8035a;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        G proto = this.f8037c;
        Intrinsics.checkNotNullParameter(proto, "$proto");
        C1.E eA = this$0.a((InterfaceC3817l) this$0.f8044a.f1490c);
        if (eA != null) {
            boolean z3 = this.f8036b;
            D6.e eVar = this$0.f8044a;
            listC1 = z3 ? K9.t.c1(((j) eVar.f1488a).f7999e.D0(eA, proto)) : K9.t.c1(((j) eVar.f1488a).f7999e.y(eA, proto));
        } else {
            listC1 = null;
        }
        return listC1 == null ? K9.w.f4882a : listC1;
    }
}
