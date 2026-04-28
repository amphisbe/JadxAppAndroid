package d4;

import E4.l0;
import J9.A;
import P9.j;
import W9.p;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.model.VideoType;
import java.util.ArrayList;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: d4.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3307e extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f31017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f31018c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3307e(PageRefreshLayout pageRefreshLayout, ArrayList arrayList, N9.d dVar) {
        super(2, dVar);
        this.f31017b = pageRefreshLayout;
        this.f31018c = arrayList;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3307e(this.f31017b, this.f31018c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3307e) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31016a;
        if (i7 == 0) {
            I4.d.u(obj);
            l0 l0Var = l0.f2293a;
            int i9 = this.f31017b.getCom.ss.texturerender.TextureRenderKeys.KEY_IS_INDEX java.lang.String();
            this.f31016a = 1;
            obj = l0.c(l0Var, VideoType.CATEGORY, i9, 0, this.f31018c, null, this, 92);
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
