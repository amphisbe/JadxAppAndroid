package t4;

import J9.A;
import K9.F;
import K9.w;
import K9.x;
import M4.l;
import P9.j;
import W9.p;
import com.applovin.impl.N;
import com.example.shortsky.data.HomeIndex2Data;
import com.example.shortsky.data.RightFloatData;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37446a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new f(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37446a;
        if (i7 == 0) {
            I4.d.u(obj);
            A4.e eVar = new A4.e(19);
            F.x();
            x xVar = x.f4883a;
            w wVar = w.f4882a;
            tc.f fVarK = AbstractC4549a.k("/mobile.home/index_v2", new Object[0], true, V3.b.b(), xVar);
            Type typeP = N.p(fVarK, "", wVar, HomeIndex2Data.class, "type");
            Type type = wc.d.c(typeP);
            if (type == null) {
                type = typeP;
            }
            Intrinsics.checkNotNullParameter(type, "type");
            uc.a aVar2 = new V3.a(new Type[]{type});
            if (!Intrinsics.areEqual(type, typeP)) {
                aVar2 = new C4227c(aVar2, 6);
            }
            C3578c c3578cZ = l.z(P4.f.J(fVarK, aVar2), 5L);
            W3.b bVar = new W3.b(1, eVar);
            this.f37446a = 1;
            obj = l.J(c3578cZ, bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        HomeIndex2Data homeIndex2Data = (HomeIndex2Data) obj;
        if (homeIndex2Data != null) {
            h hVar = h.f37449a;
            List<RightFloatData> list = homeIndex2Data.getRightFloat();
            Intrinsics.checkNotNullParameter(list, "list");
            AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new g(list, null), 3);
        }
        return A.f4453a;
    }
}
