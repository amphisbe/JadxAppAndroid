package A4;

import E4.b0;
import J9.A;
import K9.F;
import K9.w;
import K9.x;
import c4.C1061i;
import com.applovin.impl.N;
import com.example.shortsky.data.SettingData;
import com.hjq.toast.Toaster;
import h1.C3578c;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f164b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i7, N9.d dVar, int i9) {
        super(i7, dVar);
        this.f163a = i9;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        N9.d dVar = (N9.d) obj3;
        switch (this.f163a) {
            case 0:
                return new n(3, dVar, 0).invokeSuspend(A.f4453a);
            default:
                return new n(3, dVar, 1).invokeSuspend(A.f4453a);
        }
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        A a3 = A.f4453a;
        switch (this.f163a) {
            case 0:
                O9.a aVar = O9.a.f6161a;
                int i7 = this.f164b;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                    return a3;
                }
                I4.d.u(obj);
                b0 b0Var = b0.f2232a;
                this.f164b = 1;
                return b0Var.o(this) == aVar ? aVar : a3;
            default:
                O9.a aVar2 = O9.a.f6161a;
                int i9 = this.f164b;
                if (i9 == 0) {
                    I4.d.u(obj);
                    F.x();
                    x xVar = x.f4883a;
                    w wVar = w.f4882a;
                    nc.a aVarB = V3.b.b();
                    W3.c cVar = W3.c.f8090a;
                    tc.f fVarK = AbstractC4549a.k("/mobile.setting", new Object[0], true, aVarB, xVar);
                    Type typeP = N.p(fVarK, "", wVar, SettingData.class, "type");
                    Type type = wc.d.c(typeP);
                    if (type == null) {
                        type = typeP;
                    }
                    Intrinsics.checkNotNullParameter(type, "type");
                    uc.a aVar3 = new V3.a(new Type[]{type});
                    if (!Intrinsics.areEqual(type, typeP)) {
                        aVar3 = new C4227c(aVar3, 6);
                    }
                    C3578c c3578cZ = M4.l.z(P4.f.J(fVarK, aVar3), 2L);
                    W3.b bVar = new W3.b(1, cVar);
                    this.f164b = 1;
                    obj = M4.l.J(c3578cZ, bVar, this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                SettingData settingData = (SettingData) obj;
                if (settingData == null) {
                    return a3;
                }
                if (!settingData.getUpgradeData().getUpdate()) {
                    Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("version_tips"));
                    return a3;
                }
                int i10 = C1061i.f12093D;
                C1061i c1061iP = Yb.d.P(settingData.getUpgradeData());
                if (c1061iP == null) {
                    return a3;
                }
                c1061iP.q();
                return a3;
        }
    }
}
