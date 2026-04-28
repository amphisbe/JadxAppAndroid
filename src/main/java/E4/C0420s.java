package E4;

import android.content.Context;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import c4.C1042G;
import com.chuckerteam.chucker.internal.ui.MainActivity;
import com.drake.brv.PageRefreshLayout;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.data.PromoBoxData;
import com.example.shortsky.model.InviteExtraRewardsModel;
import com.example.shortsky.model.PointRaceTaskModel;
import com.example.shortsky.model.RewardBoxTaskModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.drama.custom.CustomFrameLayout;
import com.example.shortsky.modules.point.PointRaceActivity;
import com.hjq.toast.Toaster;
import d.AbstractActivityC3295p;
import f4.C3451b;
import f4.C3460k;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import p3.EnumC4197e;

/* JADX INFO: renamed from: E4.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0420s implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2315c;

    public /* synthetic */ C0420s(int i7, Object obj, Object obj2) {
        this.f2313a = i7;
        this.f2314b = obj;
        this.f2315c = obj2;
    }

    @Override // W9.a
    public final Object invoke() {
        int i7 = 3;
        Object obj = null;
        byte b8 = 0;
        J9.A a3 = J9.A.f4453a;
        Object obj2 = this.f2315c;
        Object obj3 = this.f2314b;
        switch (this.f2313a) {
            case 0:
                W9.a onAdCloseAndDone = (W9.a) obj3;
                Intrinsics.checkNotNullParameter(onAdCloseAndDone, "$onAdCloseAndDone");
                AbstractActivityC3295p activity = (AbstractActivityC3295p) obj2;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                if (Intrinsics.areEqual("com.example.dramasdk", com.example.shortsky.b.a().getPackageName())) {
                    onAdCloseAndDone.invoke();
                } else {
                    V6.c cVar = new V6.c(onAdCloseAndDone, 6);
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter("task_video_2x", "position");
                    boolean z3 = M3.c.f5634a;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter("task_video_2x", "position");
                    M3.c.b(0, cVar, activity, "task_video_2x");
                }
                return a3;
            case 1:
                W9.a onDone = (W9.a) obj3;
                Intrinsics.checkNotNullParameter(onDone, "$onDone");
                x4.m dialog = (x4.m) obj2;
                Intrinsics.checkNotNullParameter(dialog, "$dialog");
                onDone.invoke();
                dialog.c();
                return a3;
            case 2:
                Z5.e eVar = DramaPlayActivity.f19263w;
                CustomFrameLayout this_run = (CustomFrameLayout) obj3;
                Intrinsics.checkNotNullParameter(this_run, "$this_run");
                DramaPlayActivity this$0 = (DramaPlayActivity) obj2;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (fc.a.u(this_run, 500L)) {
                    this$0.x();
                }
                return a3;
            case 3:
                VideoModel model = (VideoModel) obj3;
                Intrinsics.checkNotNullParameter(model, "$model");
                DramaPlayActivity this$02 = (DramaPlayActivity) obj2;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                C1042G c1042g = new C1042G(model.getShareUrl(), 1);
                S3.c.t(c1042g, new C3451b(this$02, 13), new C3451b(this$02, 14), 53);
                c1042g.q();
                return a3;
            case 4:
                int i9 = MainActivity.f19134g;
                int iOrdinal = ((EnumC4197e) obj3).ordinal();
                MainActivity mainActivity = (MainActivity) obj2;
                if (iOrdinal == 0) {
                    mainActivity.f19139e.a("transactions.txt");
                } else {
                    if (iOrdinal != 1) {
                        throw new A0.f();
                    }
                    mainActivity.f19140f.a("transactions.har");
                }
                return a3;
            case 5:
                p4.m this$03 = (p4.m) obj3;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                PageRefreshLayout this_onRefresh = (PageRefreshLayout) obj2;
                Intrinsics.checkNotNullParameter(this_onRefresh, "$this_onRefresh");
                LifecycleOwner viewLifecycleOwner = this$03.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new p4.h(this$03, this_onRefresh, null), 3);
                return a3;
            case 6:
                u4.e this$04 = (u4.e) obj3;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                InviteExtraRewardsModel it = (InviteExtraRewardsModel) obj2;
                Intrinsics.checkNotNullParameter(it, "$it");
                int id = it.getId();
                this$04.getClass();
                com.facebook.appevents.g.x(this$04, new C3460k(id, this$04, (N9.d) null));
                return a3;
            case 7:
                int i10 = u4.j.f37810B;
                ((u4.j) obj3).getClass();
                Iterator<T> it2 = ((PromoBoxData) obj2).getScheduleList().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        if (((PromoBoxData.Schedule) next).getStatus() == 0) {
                            obj = next;
                        }
                    }
                }
                PromoBoxData.Schedule schedule = (PromoBoxData.Schedule) obj;
                if (schedule != null) {
                    Toaster.show((CharSequence) com.example.shortsky.common.language.e.b(Intrinsics.areEqual(schedule.getType(), RewardBoxTaskModel.TYPE_WATCH_DRAMA) ? "box_incomplete_toast1" : "box_incomplete_toast2", String.valueOf(schedule.getSchedule().getCondition() - schedule.getSchedule().getCurr())));
                }
                return a3;
            case 8:
                Context context = ((StateLayout) obj3).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C0404b.m(context);
                ((u4.j) obj2).c();
                return a3;
            default:
                int i11 = PointRaceActivity.f19356e;
                PointRaceActivity this$05 = (PointRaceActivity) obj3;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                PointRaceTaskModel this_run2 = (PointRaceTaskModel) obj2;
                Intrinsics.checkNotNullParameter(this_run2, "$this_run");
                com.facebook.appevents.g.w(this$05, new C4.e(this$05, this_run2, b8 == true ? 1 : 0, i7));
                return a3;
        }
    }
}
