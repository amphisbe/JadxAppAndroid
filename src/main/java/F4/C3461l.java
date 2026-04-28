package f4;

import com.example.shortsky.model.UnlockModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: f4.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3461l extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f31883c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3461l(DramaPlayActivity dramaPlayActivity, int i7, N9.d dVar) {
        super(2, dVar);
        this.f31882b = dramaPlayActivity;
        this.f31883c = i7;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3461l(this.f31882b, this.f31883c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3461l) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        CustomOverlayChangeListener customOverlayChangeListener;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31881a;
        DramaPlayActivity dramaPlayActivity = this.f31882b;
        if (i7 == 0) {
            I4.d.u(obj);
            C3444J c3444jL = dramaPlayActivity.l();
            long jT = DramaPlayActivity.t(dramaPlayActivity);
            this.f31881a = 1;
            if (c3444jL.g(jT, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        dramaPlayActivity.l().f31833h = true;
        UnlockModel unlockModelD = dramaPlayActivity.l().d(this.f31883c);
        if (unlockModelD != null && (customOverlayChangeListener = (CustomOverlayChangeListener) dramaPlayActivity.f19274m.get(dramaPlayActivity.f19273l)) != null) {
            customOverlayChangeListener.showLockView(unlockModelD);
        }
        return J9.A.f4453a;
    }
}
