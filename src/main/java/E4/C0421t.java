package E4;

import android.content.Context;
import com.example.shortsky.data.JinbiInfoData;
import com.example.shortsky.data.ZiXunInfo;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.RightFloatItemModel;
import d.AbstractActivityC3295p;
import i4.C3677h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E4.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0421t implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2319d;

    public /* synthetic */ C0421t(int i7, Object obj, Object obj2, Object obj3) {
        this.f2316a = i7;
        this.f2317b = obj;
        this.f2318c = obj2;
        this.f2319d = obj3;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [P9.j, W9.l, java.lang.Object] */
    @Override // W9.a
    public final Object invoke() {
        N9.d dVar = null;
        J9.A a3 = J9.A.f4453a;
        int i7 = 0;
        byte b8 = 0;
        Object obj = this.f2319d;
        Object obj2 = this.f2318c;
        Object obj3 = this.f2317b;
        switch (this.f2316a) {
            case 0:
                JinbiInfoData jinbiInfo = (JinbiInfoData) obj3;
                Intrinsics.checkNotNullParameter(jinbiInfo, "$jinbiInfo");
                AbstractActivityC3295p activity = (AbstractActivityC3295p) obj2;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                ?? onInfoDone = (P9.j) obj;
                Intrinsics.checkNotNullParameter(onInfoDone, "$onInfoDone");
                ZiXunInfo ziXunInfo = jinbiInfo.getZiXunInfo();
                if (ziXunInfo != null) {
                    String url = ziXunInfo.getUrl();
                    String taskId = ziXunInfo.getTaskId();
                    B onComplete = new B(onInfoDone, null);
                    C3677h onStateRefresh = new C3677h(1);
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(taskId, "taskId");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter("double_reward", "type");
                    Intrinsics.checkNotNullParameter(onStateRefresh, "onStateRefresh");
                    Intrinsics.checkNotNullParameter(onComplete, "onComplete");
                    com.facebook.appevents.g.w(activity, new M(taskId, onComplete, activity, url, "double_reward", onStateRefresh, null));
                }
                break;
            case 1:
                Context context = (Context) obj3;
                Intrinsics.checkNotNullParameter(context, "$context");
                RightFloatItemModel model = (RightFloatItemModel) obj2;
                Intrinsics.checkNotNullParameter(model, "$model");
                String position = (String) obj;
                Intrinsics.checkNotNullParameter(position, "$position");
                t4.h hVar = t4.h.f37449a;
                t4.h.c(context, model, position);
                break;
            default:
                RewardTaskModel model2 = (RewardTaskModel) obj3;
                Intrinsics.checkNotNullParameter(model2, "$model");
                y4.s this$0 = (y4.s) obj2;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                androidx.fragment.app.N activity2 = (androidx.fragment.app.N) obj;
                Intrinsics.checkNotNullParameter(activity2, "$it");
                if (!model2.getCountTimeEnable()) {
                    if (!Intrinsics.areEqual("com.example.dramasdk", com.example.shortsky.b.a().getPackageName())) {
                        Za.J j = new Za.J(27, (Object) this$0, (Object) model2, (boolean) (b8 == true ? 1 : 0));
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        Intrinsics.checkNotNullParameter("task_earn_video", "position");
                        boolean z3 = M3.c.f5634a;
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        Intrinsics.checkNotNullParameter("task_earn_video", "position");
                        M3.c.b(0, j, activity2, "task_earn_video");
                    } else {
                        this$0.getClass();
                        y4.s.u(model2);
                        com.facebook.appevents.g.u(this$0, new y4.h(this$0, model2, dVar, i7));
                    }
                }
                break;
        }
        return a3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0421t(JinbiInfoData jinbiInfoData, AbstractActivityC3295p abstractActivityC3295p, W9.l lVar) {
        this.f2316a = 0;
        this.f2317b = jinbiInfoData;
        this.f2318c = abstractActivityC3295p;
        this.f2319d = (P9.j) lVar;
    }
}
