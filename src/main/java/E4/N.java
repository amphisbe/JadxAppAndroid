package E4;

import h1.C3578c;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class N extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2191b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(String str, N9.d dVar) {
        super(2, dVar);
        this.f2191b = str;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new N(this.f2191b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((N) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2190a;
        if (i7 == 0) {
            I4.d.u(obj);
            Map mapB = K9.F.B(new J9.j("task_key", this.f2191b));
            A4.e eVar = new A4.e(19);
            K9.w wVar = K9.w.f4882a;
            tc.f fVarL = AbstractC4549a.l("/mobile.statistics/task_point", new Object[0], true, V3.b.b(), mapB);
            Type typeP = com.applovin.impl.N.p(fVarL, "", wVar, Object.class, "type");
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
            W3.b bVar = new W3.b(1, eVar);
            this.f2190a = 1;
            if (M4.l.J(c3578cZ, bVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return J9.A.f4453a;
    }
}
