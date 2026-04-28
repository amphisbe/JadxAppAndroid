package Na;

import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.B;
import Za.G;
import Za.K;
import Za.e0;
import Za.f0;
import ka.InterfaceC3787B;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends g {
    public s(f value) {
        Intrinsics.checkNotNullParameter(value, "value");
        q value2 = new q(value);
        Intrinsics.checkNotNullParameter(value2, "value");
        super(value2);
    }

    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        AbstractC0685y abstractC0685yC;
        Intrinsics.checkNotNullParameter(module, "module");
        K.f8938b.getClass();
        K k = K.f8939c;
        ha.i iVarC = module.c();
        iVarC.getClass();
        InterfaceC3811f interfaceC3811fI = iVarC.i(ha.o.f32877Q.g());
        Intrinsics.checkNotNullExpressionValue(interfaceC3811fI, "getKClass(...)");
        Intrinsics.checkNotNullParameter(module, "module");
        Object obj = this.f5978a;
        r rVar = (r) obj;
        if (rVar instanceof p) {
            abstractC0685yC = ((p) obj).f5987a;
        } else {
            if (!(rVar instanceof q)) {
                throw new A0.f();
            }
            f fVar = ((q) obj).f5988a;
            Ia.b bVar = fVar.f5976a;
            InterfaceC3811f interfaceC3811fR = Yb.l.R(module, bVar);
            int i7 = fVar.f5977b;
            if (interfaceC3811fR == null) {
                abstractC0685yC = bb.l.c(bb.k.f11885d, bVar.toString(), String.valueOf(i7));
            } else {
                B bF = interfaceC3811fR.f();
                Intrinsics.checkNotNullExpressionValue(bF, "getDefaultType(...)");
                e0 e0VarF = com.bumptech.glide.e.F(bF);
                for (int i9 = 0; i9 < i7; i9++) {
                    ha.i iVarC2 = module.c();
                    f0 f0Var = f0.f8984c;
                    e0VarF = iVarC2.g(e0VarF);
                }
                abstractC0685yC = e0VarF;
            }
        }
        return AbstractC0664c.t(k, interfaceC3811fI, Yb.l.X(new G(abstractC0685yC)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(Ia.b classId, int i7) {
        this(new f(classId, i7));
        Intrinsics.checkNotNullParameter(classId, "classId");
    }
}
