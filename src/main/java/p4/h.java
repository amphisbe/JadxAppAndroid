package p4;

import c4.C1052Q;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.model.PageModel;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f35987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f35988c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, PageRefreshLayout pageRefreshLayout, N9.d dVar) {
        super(2, dVar);
        this.f35987b = mVar;
        this.f35988c = pageRefreshLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new h(this.f35987b, this.f35988c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f35986a;
        PageRefreshLayout pageRefreshLayout = this.f35988c;
        if (i7 == 0) {
            I4.d.u(obj);
            q qVarO = this.f35987b.o();
            int i9 = pageRefreshLayout.getCom.ss.texturerender.TextureRenderKeys.KEY_IS_INDEX java.lang.String();
            this.f35986a = 1;
            qVarO.getClass();
            obj = AbstractC4133C.j(new p(i9, qVarO, null), this);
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
            PageRefreshLayout.z(pageRefreshLayout, pageModel.getModels(), new C1052Q(pageModel, 4));
        }
        return J9.A.f4453a;
    }
}
