package w4;

import Za.J;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.modules.point.PointTaskActivity;
import kotlin.jvm.internal.Intrinsics;
import n4.C4019d;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PointTaskActivity f38522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RewardTaskModel f38523c;

    public /* synthetic */ o(RewardTaskModel rewardTaskModel, PointTaskActivity pointTaskActivity) {
        this.f38521a = 2;
        this.f38523c = rewardTaskModel;
        this.f38522b = pointTaskActivity;
    }

    @Override // W9.a
    public final Object invoke() {
        int i7 = 0;
        N9.d dVar = null;
        J9.A a3 = J9.A.f4453a;
        PointTaskActivity this$0 = this.f38522b;
        RewardTaskModel model = this.f38523c;
        switch (this.f38521a) {
            case 0:
                C4019d c4019d = PointTaskActivity.f19362g;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(model, "$model");
                com.facebook.appevents.g.w(this$0, new r(this$0, model, dVar, 3));
                break;
            case 1:
                C4019d c4019d2 = PointTaskActivity.f19362g;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(model, "$model");
                com.facebook.appevents.g.w(this$0, new r(this$0, model, dVar, 4));
                break;
            case 2:
                C4019d c4019d3 = PointTaskActivity.f19362g;
                Intrinsics.checkNotNullParameter(model, "$model");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (!model.getCountTimeEnable()) {
                    if (!Intrinsics.areEqual("com.example.dramasdk", com.example.shortsky.b.a().getPackageName())) {
                        J j = new J(24, (Object) this$0, (Object) model, false);
                        Intrinsics.checkNotNullParameter(this$0, "activity");
                        Intrinsics.checkNotNullParameter("task_earn_video", "position");
                        boolean z3 = M3.c.f5634a;
                        Intrinsics.checkNotNullParameter(this$0, "activity");
                        Intrinsics.checkNotNullParameter("task_earn_video", "position");
                        M3.c.b(0, j, this$0, "task_earn_video");
                    } else {
                        this$0.getClass();
                        PointTaskActivity.t(model);
                        com.facebook.appevents.g.w(this$0, new r(this$0, model, dVar, i7));
                    }
                }
                break;
            default:
                C4019d c4019d4 = PointTaskActivity.f19362g;
                this$0.getClass();
                PointTaskActivity.t(model);
                break;
        }
        return a3;
    }

    public /* synthetic */ o(PointTaskActivity pointTaskActivity, RewardTaskModel rewardTaskModel, int i7) {
        this.f38521a = i7;
        this.f38522b = pointTaskActivity;
        this.f38523c = rewardTaskModel;
    }
}
