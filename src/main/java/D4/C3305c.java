package d4;

import E4.l0;
import J9.A;
import P9.j;
import W9.p;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.model.VideoType;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: d4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3305c extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f31013b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3305c(PageRefreshLayout pageRefreshLayout, N9.d dVar) {
        super(2, dVar);
        this.f31013b = pageRefreshLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3305c(this.f31013b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3305c) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31012a;
        if (i7 == 0) {
            I4.d.u(obj);
            l0 l0Var = l0.f2293a;
            int i9 = this.f31013b.getCom.ss.texturerender.TextureRenderKeys.KEY_IS_INDEX java.lang.String();
            this.f31012a = 1;
            obj = l0.c(l0Var, VideoType.NEW, i9, 0, null, null, this, 124);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return obj;
    }
}
