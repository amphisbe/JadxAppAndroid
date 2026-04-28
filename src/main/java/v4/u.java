package v4;

import K9.F;
import ba.C0987D;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.data.DramaData;
import com.example.shortsky.data.PageData;
import com.example.shortsky.model.CollectAddModel;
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

/* JADX INFO: loaded from: classes2.dex */
public final class u extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f38172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f38173c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(PageRefreshLayout pageRefreshLayout, x xVar, N9.d dVar) {
        super(2, dVar);
        this.f38172b = pageRefreshLayout;
        this.f38173c = xVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new u(this.f38172b, this.f38173c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38171a;
        PageRefreshLayout pageRefreshLayout = this.f38172b;
        if (i7 == 0) {
            I4.d.u(obj);
            Map mapC = F.C(new J9.j("page", new Integer(pageRefreshLayout.getCom.ss.texturerender.TextureRenderKeys.KEY_IS_INDEX java.lang.String())), new J9.j("limit", new Integer(20)));
            t tVar = new t(pageRefreshLayout, 0);
            K9.w wVar = K9.w.f4882a;
            tc.f fVarL = AbstractC4549a.l("/v1.drama/collects", new Object[0], true, V3.b.b(), mapC);
            fVarL.T("", wVar);
            fVarL.O();
            C0987D c0987d = C0987D.f11826c;
            Type type = S3.b.x(Reflection.typeOf(PageData.class, T8.a.p(Reflection.typeOf(DramaData.class))));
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
            W3.b bVar = new W3.b(1, tVar);
            this.f38171a = 1;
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
                arrayList.add(((DramaData) it.next()).toVideoModel());
            }
            ArrayList arrayListD1 = K9.t.d1(arrayList);
            boolean z3 = pageRefreshLayout.getCom.ss.texturerender.TextureRenderKeys.KEY_IS_INDEX java.lang.String() < pageData.getTotalPage();
            x xVar = this.f38173c;
            xVar.H = z3;
            if (!z3) {
                arrayListD1.add(new CollectAddModel());
            }
            PageRefreshLayout.z(pageRefreshLayout, arrayListD1, new r(xVar, 5));
            xVar.w();
            xVar.x();
        }
        return J9.A.f4453a;
    }
}
