package q4;

import J9.A;
import c4.C1052Q;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.model.PageModel;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: q4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4267d extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4269f f36279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f36280c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4267d(C4269f c4269f, PageRefreshLayout pageRefreshLayout, N9.d dVar) {
        super(2, dVar);
        this.f36279b = c4269f;
        this.f36280c = pageRefreshLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4267d(this.f36279b, this.f36280c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4267d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f36278a;
        PageRefreshLayout pageRefreshLayout = this.f36280c;
        if (i7 == 0) {
            I4.d.u(obj);
            int i9 = pageRefreshLayout.getCom.ss.texturerender.TextureRenderKeys.KEY_IS_INDEX java.lang.String();
            this.f36278a = 1;
            obj = C4269f.v(this.f36279b, 0, i9, this);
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
            PageRefreshLayout.z(pageRefreshLayout, pageModel.getModels(), new C1052Q(pageModel, 6));
        }
        return A.f4453a;
    }
}
