package o4;

import J9.A;
import K9.F;
import K9.w;
import ba.C0987D;
import c4.C1052Q;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.data.FeedbackItemData;
import com.example.shortsky.data.PageData;
import com.example.shortsky.model.PageModel;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ob.InterfaceC4131A;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: o4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4111d extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f35439b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4111d(PageRefreshLayout pageRefreshLayout, N9.d dVar) {
        super(2, dVar);
        this.f35439b = pageRefreshLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4111d(this.f35439b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4111d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        PageModel pageModel;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f35438a;
        PageRefreshLayout pageRefreshLayout = this.f35439b;
        if (i7 == 0) {
            I4.d.u(obj);
            Map mapC = F.C(new J9.j("page", new Integer(pageRefreshLayout.getCom.ss.texturerender.TextureRenderKeys.KEY_IS_INDEX java.lang.String())), new J9.j("limit", new Integer(20)));
            w wVar = w.f4882a;
            nc.a aVarB = V3.b.b();
            W3.c cVar = W3.c.f8090a;
            tc.f fVarL = AbstractC4549a.l("/v1.feedback", new Object[0], true, aVarB, mapC);
            fVarL.T("", wVar);
            fVarL.O();
            C0987D c0987d = C0987D.f11826c;
            Type type = S3.b.x(Reflection.typeOf(PageData.class, T8.a.p(Reflection.typeOf(FeedbackItemData.class))));
            Intrinsics.checkNotNullParameter(type, "type");
            Type type2 = wc.d.c(type);
            if (type2 == null) {
                type2 = type;
            }
            Intrinsics.checkNotNullParameter(type2, "type");
            uc.a aVar2 = new V3.a(new Type[]{type2});
            if (!Intrinsics.areEqual(type2, type)) {
                aVar2 = new C4227c(aVar2, 6);
            }
            C3578c c3578cZ = M4.l.z(P4.f.J(fVarL, aVar2), 2L);
            W3.b bVar = new W3.b(1, cVar);
            this.f35438a = 1;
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
        PageData pageData = (PageData) obj;
        if (pageData != null) {
            List dataList = pageData.getDataList();
            ArrayList arrayList = new ArrayList(K9.q.k0(dataList, 10));
            Iterator it = dataList.iterator();
            while (it.hasNext()) {
                arrayList.add(((FeedbackItemData) it.next()).toFeedbackHistoryModel());
            }
            pageModel = new PageModel(pageRefreshLayout.getCom.ss.texturerender.TextureRenderKeys.KEY_IS_INDEX java.lang.String() < pageData.getTotalPage(), arrayList);
        } else {
            pageModel = null;
        }
        if (pageModel != null) {
            PageRefreshLayout.z(pageRefreshLayout, pageModel.getModels(), new C1052Q(pageModel, 3));
        } else {
            PageRefreshLayout.K(pageRefreshLayout, null, 3);
        }
        return A.f4453a;
    }
}
