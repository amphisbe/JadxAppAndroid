package E4;

import c4.C1040E;
import com.example.shortsky.data.JinbiInfoData;
import com.example.shortsky.data.JinbiInfoWrapData;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class E extends P9.j implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JinbiInfoData f2149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t8.f f2150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W9.a f2151d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(JinbiInfoData jinbiInfoData, t8.f fVar, W9.a aVar, N9.d dVar) {
        super(1, dVar);
        this.f2149b = jinbiInfoData;
        this.f2150c = fVar;
        this.f2151d = aVar;
    }

    @Override // P9.a
    public final N9.d create(N9.d dVar) {
        return new E(this.f2149b, this.f2150c, this.f2151d, dVar);
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        return ((E) create((N9.d) obj)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2148a;
        JinbiInfoData jinbiInfoData = this.f2149b;
        if (i7 == 0) {
            I4.d.u(obj);
            Map mapT = Z1.a.t("fanbei_mima", jinbiInfoData.getFanbeiMima());
            K9.w wVar = K9.w.f4882a;
            nc.a aVarB = V3.b.b();
            W3.c cVar = W3.c.f8090a;
            tc.f fVarL = AbstractC4549a.l("/mobile.fanbei/jiangli", new Object[0], true, aVarB, mapT);
            Type typeP = com.applovin.impl.N.p(fVarL, "", wVar, JinbiInfoWrapData.class, "type");
            Type type = wc.d.c(typeP);
            if (type == null) {
                type = typeP;
            }
            Intrinsics.checkNotNullParameter(type, "type");
            uc.a aVar2 = new V3.a(new Type[]{type});
            if (!Intrinsics.areEqual(type, typeP)) {
                aVar2 = new C4227c(aVar2, 6);
            }
            C3578c c3578cZ = M4.l.z(P4.f.J(fVarL, aVar2), 2L);
            W3.b bVar = new W3.b(1, cVar);
            this.f2148a = 1;
            obj = M4.l.J(c3578cZ, bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        JinbiInfoWrapData jinbiInfoWrapData = (JinbiInfoWrapData) obj;
        if (jinbiInfoWrapData != null) {
            int i9 = C1040E.f12023J;
            t8.f fVar = this.f2150c;
            Z5.e.C(fVar.getContext(), null, jinbiInfoData.getJinbi(), jinbiInfoData.getJinbiYue(), null, 106);
            W9.a aVar3 = this.f2151d;
            if (aVar3 != null) {
                aVar3.invoke();
            }
            fVar.c();
        } else {
            jinbiInfoWrapData = null;
        }
        return Boolean.valueOf(jinbiInfoWrapData != null);
    }
}
