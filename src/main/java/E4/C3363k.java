package e4;

import J9.A;
import c4.C1052Q;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.model.PageModel;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: e4.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3363k extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3366n f31431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f31432c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3363k(C3366n c3366n, PageRefreshLayout pageRefreshLayout, N9.d dVar) {
        super(2, dVar);
        this.f31431b = c3366n;
        this.f31432c = pageRefreshLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3363k(this.f31431b, this.f31432c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3363k) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31430a;
        PageRefreshLayout pageRefreshLayout = this.f31432c;
        if (i7 == 0) {
            I4.d.u(obj);
            C3368p c3368p = (C3368p) this.f31431b.f31436G.getValue();
            int i9 = pageRefreshLayout.getCom.ss.texturerender.TextureRenderKeys.KEY_IS_INDEX java.lang.String();
            this.f31430a = 1;
            obj = c3368p.d(i9, this);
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
        if (pageModel == null) {
            PageRefreshLayout.K(pageRefreshLayout, null, 3);
        } else {
            PageRefreshLayout.z(pageRefreshLayout, pageModel.getModels(), new C1052Q(pageModel, 2));
        }
        return A.f4453a;
    }
}
