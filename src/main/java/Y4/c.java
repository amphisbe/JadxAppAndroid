package y4;

import androidx.fragment.app.N;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelKt;
import b4.AbstractC0955v2;
import com.example.shortsky.Config;
import com.example.shortsky.model.SignModel;
import com.hjq.toast.Toaster;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f39344b;

    public /* synthetic */ c(s sVar, int i7) {
        this.f39343a = i7;
        this.f39344b = sVar;
    }

    @Override // W9.a
    public final Object invoke() {
        J9.A a3 = J9.A.f4453a;
        s this$0 = this.f39344b;
        switch (this.f39343a) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                SignModel signModel = this$0.o().f39335o;
                if (signModel != null && (Config.INSTANCE.getSsDebug() || !signModel.isSign())) {
                    ((AbstractC0955v2) this$0.m()).f11623y.setVisibility(8);
                    if (!signModel.getHasAd()) {
                        this$0.v();
                    } else if (!Intrinsics.areEqual("com.example.dramasdk", com.example.shortsky.b.a().getPackageName())) {
                        N activity = this$0.getActivity();
                        if (activity != null) {
                            o7.h hVar = new o7.h(this$0, 12);
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter("check_video", "position");
                            boolean z3 = M3.c.f5634a;
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter("check_video", "position");
                            M3.c.b(0, hVar, activity, "check_video");
                        }
                    } else {
                        Toaster.show((CharSequence) "测试包跳过广告，直接签到");
                        this$0.v();
                    }
                }
                break;
            case 1:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                LifecycleOwner viewLifecycleOwner = this$0.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new k(this$0, null), 3);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                LifecycleOwner viewLifecycleOwner2 = this$0.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new f(this$0, null), 3);
                break;
            default:
                AbstractC4133C.w(ViewModelKt.getViewModelScope(this$0.o()), null, null, new p(this$0, null), 3);
                break;
        }
        return a3;
    }
}
