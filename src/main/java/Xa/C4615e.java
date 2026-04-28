package xa;

import K9.F;
import ja.C3717e;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;
import qa.AbstractC4285c;
import qa.AbstractC4287e;
import qa.C4286d;
import wa.C4568a;
import za.InterfaceC4748a;

/* JADX INFO: renamed from: xa.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4615e implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4616f f38799b;

    public /* synthetic */ C4615e(C4616f c4616f, int i7) {
        this.f38798a = i7;
        this.f38799b = c4616f;
    }

    @Override // W9.a
    public final Object invoke() throws IllegalAccessException, InvocationTargetException {
        switch (this.f38798a) {
            case 0:
                C4616f this$0 = this.f38799b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return AbstractC4285c.a(com.bumptech.glide.d.y(com.bumptech.glide.d.v(this$0.f38802b.f36415a))).a();
            case 1:
                C4616f this$02 = this.f38799b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Ia.c topLevelFqName = this$02.b();
                C4286d c4286d = this$02.f38802b;
                if (topLevelFqName == null) {
                    return bb.l.c(bb.k.f11882E, c4286d.toString());
                }
                A5.e eVar = this$02.f38801a;
                InterfaceC3811f interfaceC3811fB = C3717e.b(topLevelFqName, ((C4568a) eVar.f190b).f38612o.f35195d);
                if (interfaceC3811fB == null) {
                    qa.n javaClass = new qa.n(com.bumptech.glide.d.y(com.bumptech.glide.d.v(c4286d.f36415a)));
                    C4568a c4568a = (C4568a) eVar.f190b;
                    o7.h hVar = c4568a.k;
                    hVar.getClass();
                    Intrinsics.checkNotNullParameter(javaClass, "javaClass");
                    V6.c cVar = (V6.c) hVar.f35541b;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resolver");
                        cVar = null;
                    }
                    interfaceC3811fB = cVar.F(javaClass);
                    if (interfaceC3811fB == null) {
                        Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
                        Ia.c cVarE = topLevelFqName.e();
                        interfaceC3811fB = Yb.l.T(c4568a.f38612o, new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)")), c4568a.f38603d.c().f8004l);
                    }
                }
                return interfaceC3811fB.f();
            default:
                C4616f this$03 = this.f38799b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                ArrayList<InterfaceC4748a> arrayListB = this$03.f38802b.b();
                ArrayList arrayList = new ArrayList();
                for (InterfaceC4748a interfaceC4748a : arrayListB) {
                    Ia.f fVar = ((AbstractC4287e) interfaceC4748a).f36416a;
                    if (fVar == null) {
                        fVar = ta.y.f37612b;
                    }
                    Na.g gVarC = this$03.c(interfaceC4748a);
                    J9.j jVar = gVarC != null ? new J9.j(fVar, gVarC) : null;
                    if (jVar != null) {
                        arrayList.add(jVar);
                    }
                }
                return F.H(arrayList);
        }
    }
}
