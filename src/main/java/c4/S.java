package c4;

import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.data.TurntableRecordData;
import com.example.shortsky.model.PageModel;
import com.example.shortsky.model.WinningRecordModel;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class S extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f12075b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(PageRefreshLayout pageRefreshLayout, N9.d dVar) {
        super(2, dVar);
        this.f12075b = pageRefreshLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new S(this.f12075b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((S) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f12074a;
        PageRefreshLayout pageRefreshLayout = this.f12075b;
        if (i7 == 0) {
            I4.d.u(obj);
            Map mapB = K9.F.B(new J9.j("page", new Integer(pageRefreshLayout.getCom.ss.texturerender.TextureRenderKeys.KEY_IS_INDEX java.lang.String())));
            K9.w wVar = K9.w.f4882a;
            nc.a aVarB = V3.b.b();
            W3.c cVar = W3.c.f8090a;
            tc.f fVarL = AbstractC4549a.l("/mobile.zhuanpan/jilu", new Object[0], true, aVarB, mapB);
            Type typeP = com.applovin.impl.N.p(fVarL, "", wVar, TurntableRecordData.class, "type");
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
            this.f12074a = 1;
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
        TurntableRecordData turntableRecordData = (TurntableRecordData) obj;
        if (turntableRecordData != null) {
            PageModel<WinningRecordModel> pageModel = turntableRecordData.toPageModel();
            PageRefreshLayout.z(pageRefreshLayout, pageModel.getModels(), new C1052Q(pageModel, 0));
        }
        return J9.A.f4453a;
    }
}
