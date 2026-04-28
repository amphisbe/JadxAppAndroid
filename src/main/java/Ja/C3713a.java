package ja;

import K9.w;
import java.util.List;
import ka.AbstractC3822q;
import ka.C3802Q;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4064b;
import na.C4054J;
import na.C4082t;

/* JADX INFO: renamed from: ja.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3713a extends Sa.h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ia.f f33444e;

    static {
        Ia.f fVarE = Ia.f.e("clone");
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        f33444e = fVarE;
    }

    @Override // Sa.h
    public final List h() {
        EnumC3808c enumC3808c = EnumC3808c.f33990a;
        C3802Q c3802q = InterfaceC3803S.f33984a;
        AbstractC4064b abstractC4064b = this.f7357b;
        C4054J c4054jQ0 = C4054J.Q0(abstractC4064b, f33444e, enumC3808c, c3802q);
        C4082t c4082tS0 = abstractC4064b.s0();
        w wVar = w.f4882a;
        c4054jQ0.K0(null, c4082tS0, wVar, wVar, wVar, Pa.e.e(abstractC4064b).e(), EnumC3786A.f33964d, AbstractC3822q.f34019c);
        return Yb.l.X(c4054jQ0);
    }
}
