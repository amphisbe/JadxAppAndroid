package f4;

import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener;
import com.hjq.toast.Toaster;

/* JADX INFO: renamed from: f4.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3462m extends P9.j implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31885b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3462m(DramaPlayActivity dramaPlayActivity, N9.d dVar) {
        super(1, dVar);
        this.f31885b = dramaPlayActivity;
    }

    @Override // P9.a
    public final N9.d create(N9.d dVar) {
        return new C3462m(this.f31885b, dVar);
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        return ((C3462m) create((N9.d) obj)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31884a;
        DramaPlayActivity dramaPlayActivity = this.f31885b;
        if (i7 == 0) {
            I4.d.u(obj);
            C3444J c3444jL = dramaPlayActivity.l();
            this.f31884a = 1;
            obj = c3444jL.f(false, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("drama_unlock_successful"));
            Z5.e eVar = DramaPlayActivity.f19263w;
            CustomOverlayChangeListener customOverlayChangeListener = (CustomOverlayChangeListener) dramaPlayActivity.f19274m.get(dramaPlayActivity.f19273l);
            if (customOverlayChangeListener != null) {
                customOverlayChangeListener.hideLockView();
            }
            dramaPlayActivity.z();
        }
        return bool;
    }
}
