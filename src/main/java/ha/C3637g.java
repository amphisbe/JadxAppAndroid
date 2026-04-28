package ha;

import Za.B;
import Za.f0;
import ka.InterfaceC3787B;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import na.C4084v;
import na.z;
import sa.EnumC4419c;

/* JADX INFO: renamed from: ha.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3637g implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f32833b;

    public /* synthetic */ C3637g(i iVar, int i7) {
        this.f32832a = i7;
        this.f32833b = iVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        i this_createDeprecatedAnnotation = this.f32833b;
        switch (this.f32832a) {
            case 0:
                Ia.f fVar = (Ia.f) obj;
                z zVarK = this_createDeprecatedAnnotation.k();
                Ia.c cVar = p.f32924l;
                Sa.k kVar = ((C4084v) zVarK.d0(cVar)).f35187g;
                if (kVar == null) {
                    i.a(11);
                    throw null;
                }
                InterfaceC3814i interfaceC3814iG = kVar.g(fVar, EnumC4419c.f37287a);
                if (interfaceC3814iG == null) {
                    throw new AssertionError("Built-in class " + cVar.c(fVar) + " is not found");
                }
                if (interfaceC3814iG instanceof InterfaceC3811f) {
                    return (InterfaceC3811f) interfaceC3814iG;
                }
                throw new AssertionError("Must be a class descriptor " + fVar + ", but was " + interfaceC3814iG);
            default:
                InterfaceC3787B module = (InterfaceC3787B) obj;
                Intrinsics.checkNotNullParameter(this_createDeprecatedAnnotation, "$this_createDeprecatedAnnotation");
                Intrinsics.checkNotNullParameter(module, "module");
                i iVarC = module.c();
                f0 f0Var = f0.f8984c;
                B bG = iVarC.g(this_createDeprecatedAnnotation.u());
                Intrinsics.checkNotNullExpressionValue(bG, "getArrayType(...)");
                return bG;
        }
    }
}
