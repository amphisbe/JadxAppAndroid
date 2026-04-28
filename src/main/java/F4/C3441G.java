package f4;

import com.example.shortsky.data.DramaNextData;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: f4.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3441G extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f31816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3444J f31817c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3441G(long j, C3444J c3444j, N9.d dVar) {
        super(2, dVar);
        this.f31816b = j;
        this.f31817c = c3444j;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3441G(this.f31816b, this.f31817c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3441G) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31815a;
        if (i7 == 0) {
            I4.d.u(obj);
            Map mapB = K9.F.B(new J9.j("id", new Long(this.f31816b)));
            K9.w wVar = K9.w.f4882a;
            nc.a aVarB = V3.b.b();
            W3.c cVar = W3.c.f8090a;
            tc.f fVarL = AbstractC4549a.l("/v1.drama/relation", new Object[0], true, aVarB, mapB);
            Type typeP = com.applovin.impl.N.p(fVarL, "", wVar, DramaNextData.class, "type");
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
            this.f31815a = 1;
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
        DramaNextData dramaNextData = (DramaNextData) obj;
        if (dramaNextData != null) {
            this.f31817c.f31834i = dramaNextData.getId();
        }
        return J9.A.f4453a;
    }
}
