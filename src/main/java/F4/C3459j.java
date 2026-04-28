package f4;

import com.drake.statelayout.StateLayout;
import com.example.shortsky.Config;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: f4.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3459j extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StateLayout f31876c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3459j(DramaPlayActivity dramaPlayActivity, StateLayout stateLayout, N9.d dVar) {
        super(2, dVar);
        this.f31875b = dramaPlayActivity;
        this.f31876c = stateLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3459j(this.f31875b, this.f31876c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3459j) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31874a;
        DramaPlayActivity dramaPlayActivity = this.f31875b;
        if (i7 == 0) {
            I4.d.u(obj);
            C3444J c3444jL = dramaPlayActivity.l();
            long jT = DramaPlayActivity.t(dramaPlayActivity);
            this.f31874a = 1;
            obj = c3444jL.g(jT, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            StateLayout.g(this.f31876c);
            VideoModel videoModel = dramaPlayActivity.l().f31829d;
            if (videoModel != null) {
                Config.INSTANCE.setLastViewData(videoModel);
                dramaPlayActivity.l().f31830e.setValue(videoModel);
            }
        }
        return J9.A.f4453a;
    }
}
