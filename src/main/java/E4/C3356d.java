package e4;

import J9.A;
import c4.C1052Q;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.model.PageModel;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: e4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3356d extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3360h f31418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f31419c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3356d(C3360h c3360h, PageRefreshLayout pageRefreshLayout, N9.d dVar) {
        super(2, dVar);
        this.f31418b = c3360h;
        this.f31419c = pageRefreshLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3356d(this.f31418b, this.f31419c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3356d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31417a;
        PageRefreshLayout pageRefreshLayout = this.f31419c;
        if (i7 == 0) {
            I4.d.u(obj);
            C3362j c3362j = (C3362j) this.f31418b.f31425G.getValue();
            int i9 = pageRefreshLayout.getCom.ss.texturerender.TextureRenderKeys.KEY_IS_INDEX java.lang.String();
            this.f31417a = 1;
            obj = c3362j.d(i9, this);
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
            PageRefreshLayout.z(pageRefreshLayout, pageModel.getModels(), new C1052Q(pageModel, 1));
        }
        return A.f4453a;
    }
}
