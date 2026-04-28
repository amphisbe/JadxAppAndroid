package ka;

import ja.C3726n;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ka.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3789D implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y1.h f33970b;

    public /* synthetic */ C3789D(Y1.h hVar, int i7) {
        this.f33969a = i7;
        this.f33970b = hVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f33969a) {
            case 0:
                Ia.c fqName = (Ia.c) obj;
                Y1.h this$0 = this.f33970b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(fqName, "fqName");
                return new C3726n((InterfaceC3787B) this$0.f8619c, fqName, 1);
            default:
                C3790E c3790e = (C3790E) obj;
                Y1.h this$02 = this.f33970b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(c3790e, "<destruct>");
                Ia.b bVar = c3790e.f33971a;
                if (bVar.f4104c) {
                    throw new UnsupportedOperationException("Unresolved local class: " + bVar);
                }
                Ia.b bVarE = bVar.e();
                List list = c3790e.f33972b;
                InterfaceC3813h interfaceC3813hT = bVarE != null ? this$02.t(bVarE, K9.t.x0(list, 1)) : (InterfaceC3813h) ((Ya.e) this$02.f8620d).invoke(bVar.f4102a);
                boolean z3 = !bVar.f4103b.e().d();
                Ya.o oVar = (Ya.o) this$02.f8618b;
                Ia.f fVarF = bVar.f();
                Integer num = (Integer) K9.t.E0(list);
                return new C3791F(oVar, interfaceC3813hT, fVarF, z3, num != null ? num.intValue() : 0);
        }
    }
}
