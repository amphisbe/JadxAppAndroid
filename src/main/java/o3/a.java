package O3;

import J9.A;
import K9.F;
import K9.w;
import M4.l;
import P9.j;
import W9.p;
import com.applovin.impl.N;
import com.bytedance.vodsetting.Module;
import com.example.shortsky.ad.model.AdInfoModel;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import pa.C4227c;
import tc.f;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdInfoModel f6103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f6105d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AdInfoModel adInfoModel, int i7, String str, N9.d dVar) {
        super(2, dVar);
        this.f6103b = adInfoModel;
        this.f6104c = i7;
        this.f6105d = str;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new a(this.f6103b, this.f6104c, this.f6105d, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f6102a;
        if (i7 == 0) {
            I4.d.u(obj);
            AdInfoModel adInfoModel = this.f6103b;
            Map mapC = F.C(new J9.j("id", new Integer(adInfoModel.getGg_id())), new J9.j(Module.ResponseKey.Code, adInfoModel.getCode()), new J9.j("ad_id", adInfoModel.getPlat()), new J9.j("laqu", new Integer(adInfoModel.getIsLaqu() ? 1 : 0)), new J9.j("zhanshi", new Integer(adInfoModel.getIsZhanshi() ? 1 : 0)), new J9.j("dianji", new Integer(adInfoModel.getIsClick() ? 1 : 0)), new J9.j("wancheng", new Integer(adInfoModel.getIsWancheng() ? 1 : 0)), new J9.j("ad_type", new Integer(this.f6104c)), new J9.j("err_info", this.f6105d));
            adInfoModel.setLaqu(false);
            adInfoModel.setZhanshi(false);
            adInfoModel.setClick(false);
            adInfoModel.setWancheng(false);
            A4.e eVar = new A4.e(19);
            w wVar = w.f4882a;
            f fVarL = AbstractC4549a.l("/mobile.ad/record", new Object[0], true, V3.b.b(), mapC);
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
            C3578c c3578cZ = l.z(P4.f.J(fVarL, aVar2), 2L);
            W3.b bVar = new W3.b(1, eVar);
            this.f6102a = 1;
            if (l.J(c3578cZ, bVar, this) == aVar) {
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
