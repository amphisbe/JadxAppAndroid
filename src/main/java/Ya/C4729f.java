package ya;

import J4.i;
import J9.j;
import K9.q;
import Sa.o;
import Yb.l;
import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.B;
import Za.C0665d;
import Za.G;
import Za.K;
import Za.P;
import Za.U;
import Za.X;
import Za.a0;
import Za.f0;
import bb.k;
import java.util.ArrayList;
import java.util.List;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.W;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ya.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4729f extends X {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4724a f39823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4724a f39824d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.facebook.applinks.a f39825b = new com.facebook.applinks.a(new C4728e());

    static {
        a0 a0Var = a0.f8966b;
        f39823c = i.x(a0Var, false, true, null, 5).b(EnumC4725b.f39815c);
        f39824d = i.x(a0Var, false, true, null, 5).b(EnumC4725b.f39814b);
    }

    @Override // Za.X
    public final U e(AbstractC0685y key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new G(i(key, new C4724a(a0.f8966b, false, false, null, 62)));
    }

    public final j h(B b8, InterfaceC3811f interfaceC3811f, C4724a c4724a) {
        if (b8.h0().getParameters().isEmpty()) {
            return new j(b8, Boolean.FALSE);
        }
        if (ha.i.y(b8)) {
            U u10 = (U) b8.b0().get(0);
            f0 f0VarA = u10.a();
            AbstractC0685y abstractC0685yB = u10.b();
            Intrinsics.checkNotNullExpressionValue(abstractC0685yB, "getType(...)");
            return new j(AbstractC0664c.v(b8.c0(), b8.h0(), l.X(new G(i(abstractC0685yB, c4724a), f0VarA)), b8.m0()), Boolean.FALSE);
        }
        if (AbstractC0664c.k(b8)) {
            return new j(bb.l.c(k.f11893n, b8.h0().toString()), Boolean.FALSE);
        }
        o oVarP = interfaceC3811f.P(this);
        Intrinsics.checkNotNullExpressionValue(oVarP, "getMemberScope(...)");
        K kC0 = b8.c0();
        P pL = interfaceC3811f.l();
        Intrinsics.checkNotNullExpressionValue(pL, "getTypeConstructor(...)");
        List parameters = interfaceC3811f.l().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        List<W> list = parameters;
        ArrayList arrayList = new ArrayList(q.k0(list, 10));
        for (W w9 : list) {
            Intrinsics.checkNotNull(w9);
            com.facebook.applinks.a aVar = this.f39825b;
            arrayList.add(C4728e.a(w9, c4724a, aVar, aVar.I(w9, c4724a)));
        }
        return new j(AbstractC0664c.x(kC0, pL, arrayList, b8.m0(), oVarP, new C0665d(2, interfaceC3811f, this, b8, c4724a)), Boolean.TRUE);
    }

    public final AbstractC0685y i(AbstractC0685y abstractC0685y, C4724a c4724a) {
        InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
        if (interfaceC3814iD instanceof W) {
            c4724a.getClass();
            return i(this.f39825b.I((W) interfaceC3814iD, C4724a.a(c4724a, null, true, null, null, 59)), c4724a);
        }
        if (!(interfaceC3814iD instanceof InterfaceC3811f)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + interfaceC3814iD).toString());
        }
        InterfaceC3814i interfaceC3814iD2 = AbstractC0664c.F(abstractC0685y).h0().d();
        if (interfaceC3814iD2 instanceof InterfaceC3811f) {
            j jVarH = h(AbstractC0664c.m(abstractC0685y), (InterfaceC3811f) interfaceC3814iD, f39823c);
            B b8 = (B) jVarH.f4471a;
            boolean zBooleanValue = ((Boolean) jVarH.f4472b).booleanValue();
            j jVarH2 = h(AbstractC0664c.F(abstractC0685y), (InterfaceC3811f) interfaceC3814iD2, f39824d);
            B b10 = (B) jVarH2.f4471a;
            return (zBooleanValue || ((Boolean) jVarH2.f4472b).booleanValue()) ? new C4731h(b8, b10) : AbstractC0664c.f(b8, b10);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + interfaceC3814iD2 + "\" while for lower it's \"" + interfaceC3814iD + '\"').toString());
    }
}
