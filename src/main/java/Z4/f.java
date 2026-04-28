package z4;

import J9.A;
import W9.p;
import c4.C1052Q;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.model.PageModel;
import com.example.shortsky.modules.search.SearchActivity;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchActivity f39917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f39918c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(SearchActivity searchActivity, PageRefreshLayout pageRefreshLayout, N9.d dVar) {
        super(2, dVar);
        this.f39917b = searchActivity;
        this.f39918c = pageRefreshLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new f(this.f39917b, this.f39918c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f39916a;
        PageRefreshLayout pageRefreshLayout = this.f39918c;
        if (i7 == 0) {
            I4.d.u(obj);
            k kVarL = this.f39917b.l();
            int i9 = pageRefreshLayout.getCom.ss.texturerender.TextureRenderKeys.KEY_IS_INDEX java.lang.String();
            this.f39916a = 1;
            obj = kVarL.e(i9, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        PageModel pageModel = (PageModel) obj;
        if (pageModel != null) {
            PageRefreshLayout.z(pageRefreshLayout, pageModel.getModels(), new C1052Q(pageModel, 7));
        }
        return A.f4453a;
    }
}
