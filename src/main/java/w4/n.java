package w4;

import androidx.view.LifecycleOwnerKt;
import com.example.shortsky.data.JinbiInfoData;
import com.example.shortsky.modules.point.PointTaskActivity;
import kotlin.jvm.internal.Intrinsics;
import n4.C4019d;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PointTaskActivity f38520b;

    public /* synthetic */ n(PointTaskActivity pointTaskActivity, int i7) {
        this.f38519a = i7;
        this.f38520b = pointTaskActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        J9.A a3 = J9.A.f4453a;
        switch (this.f38519a) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C4019d c4019d = PointTaskActivity.f19362g;
                PointTaskActivity this$0 = this.f38520b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (zBooleanValue) {
                    y2.g.a("observeBus: 登录成功");
                    AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new u(this$0, null), 3);
                }
                break;
            default:
                JinbiInfoData jinbiInfo = (JinbiInfoData) obj;
                C4019d c4019d2 = PointTaskActivity.f19362g;
                PointTaskActivity activity = this.f38520b;
                Intrinsics.checkNotNullParameter(activity, "this$0");
                Intrinsics.checkNotNull(jinbiInfo);
                C4.i onDone = new C4.i(activity, 18);
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(jinbiInfo, "jinbiInfo");
                Intrinsics.checkNotNullParameter(onDone, "onDone");
                new x4.m(activity, jinbiInfo.getJinbi(), jinbiInfo.getActiveScore(), jinbiInfo.getTips(), Integer.valueOf(jinbiInfo.getBtnIcon()), jinbiInfo.getBtnText(), new B4.c(1, activity, jinbiInfo, onDone)).q();
                break;
        }
        return a3;
    }
}
