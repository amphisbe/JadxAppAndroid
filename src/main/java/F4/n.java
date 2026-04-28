package F4;

import J9.A;
import K9.F;
import K9.w;
import W9.p;
import com.applovin.impl.N;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f2956b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, N9.d dVar) {
        super(2, dVar);
        this.f2956b = oVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new n(this.f2956b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        String strC;
        String strC2;
        String str;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2955a;
        if (i7 == 0) {
            I4.d.u(obj);
            o oVar = this.f2956b;
            String str2 = oVar.f2957a;
            if (str2 == null || str2.length() == 0) {
                strC = "";
            } else {
                String str3 = oVar.f2957a;
                Intrinsics.checkNotNull(str3);
                strC = com.facebook.appevents.i.C(str3);
            }
            String str4 = oVar.f2958b;
            if (str4 == null || str4.length() == 0) {
                strC2 = "";
            } else {
                String str5 = oVar.f2958b;
                Intrinsics.checkNotNull(str5);
                strC2 = com.facebook.appevents.i.C(str5);
            }
            String str6 = oVar.f2959c;
            if (str6 == null || str6.length() == 0) {
                str = "";
            } else {
                str = oVar.f2959c;
                Intrinsics.checkNotNull(str);
            }
            Map mapC = F.C(new J9.j("deep_link_data", strC), new J9.j("delivery_link_data", strC2), new J9.j("channel_id", str));
            A4.e eVar = new A4.e(19);
            w wVar = w.f4882a;
            tc.f fVarL = AbstractC4549a.l("/mobile.user/delivery_report", new Object[0], true, V3.b.b(), mapC);
            Type typeP = N.p(fVarL, "", wVar, Object.class, "type");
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
            this.f2955a = 1;
            if (M4.l.J(c3578cZ, bVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return A.f4453a;
    }
}
