package f4;

import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener;
import com.hjq.toast.Toaster;

/* JADX INFO: renamed from: f4.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3467s extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f31896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W9.a f31897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3467s(DramaPlayActivity dramaPlayActivity, boolean z3, W9.a aVar, N9.d dVar) {
        super(3, dVar);
        this.f31895b = dramaPlayActivity;
        this.f31896c = z3;
        this.f31897d = aVar;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        W9.a aVar = this.f31897d;
        return new C3467s(this.f31895b, this.f31896c, aVar, (N9.d) obj3).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31894a;
        DramaPlayActivity dramaPlayActivity = this.f31895b;
        if (i7 == 0) {
            I4.d.u(obj);
            C3444J c3444jL = dramaPlayActivity.l();
            this.f31894a = 1;
            obj = c3444jL.f(this.f31896c, this);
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
            this.f31897d.invoke();
            Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("drama_unlock_successful"));
            Z5.e eVar = DramaPlayActivity.f19263w;
            CustomOverlayChangeListener customOverlayChangeListener = (CustomOverlayChangeListener) dramaPlayActivity.f19274m.get(dramaPlayActivity.f19273l);
            if (customOverlayChangeListener != null) {
                customOverlayChangeListener.hideLockView();
            }
            dramaPlayActivity.z();
        }
        return J9.A.f4453a;
    }
}
