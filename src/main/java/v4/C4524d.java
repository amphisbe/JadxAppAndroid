package v4;

import android.graphics.Color;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import b4.B2;
import b4.D2;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.RewardTaskTypeModel;
import com.example.shortsky.model.WDReward;
import com.example.shortsky.modules.point.PointInfoActivity;
import com.example.shortsky.modules.point.PointRaceActivity;
import com.example.shortsky.modules.point.PointRuleActivity;
import com.example.shortsky.modules.point.PointTaskActivity;
import com.example.shortsky.modules.search.SearchActivity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import h0.AbstractC3574m;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import n4.C4019d;
import n7.C4041c;
import t3.EnumC4439a;
import w1.AbstractC4549a;
import w4.C4558a;
import y2.AbstractC4667b;

/* JADX INFO: renamed from: v4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4524d implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38132a;

    public /* synthetic */ C4524d(int i7) {
        this.f38132a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) throws IllegalAccessException, InvocationTargetException {
        B2 b22;
        List<WDReward> watchDramaRewardConfig;
        D2 d22;
        D2 d23;
        EnumC4439a enumC4439a = EnumC4439a.f37429a;
        J9.A a3 = J9.A.f4453a;
        switch (this.f38132a) {
            case 0:
                r3.g divider = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider, "$this$divider");
                divider.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                float f5 = 15;
                r3.g.c(divider, AbstractC4667b.p(f5), AbstractC4667b.p(f5), false, 28);
                divider.b(Color.parseColor("#2C2D34"));
                return a3;
            case 1:
                r3.g divider2 = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider2, "$this$divider");
                divider2.f36914d = AbstractC4667b.p((float) 12.5d);
                divider2.b(0);
                Intrinsics.checkNotNullParameter(enumC4439a, "<set-?>");
                divider2.f36912b = enumC4439a;
                return a3;
            case 2:
                r3.g divider3 = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider3, "$this$divider");
                divider3.f36914d = AbstractC4667b.p((float) 12.5d);
                divider3.b(0);
                Intrinsics.checkNotNullParameter(enumC4439a, "<set-?>");
                divider3.f36912b = enumC4439a;
                return a3;
            case 3:
                View it = (View) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                LiveEventBus.get("jump_page_index").post(0);
                return a3;
            case 4:
                r3.d addData = (r3.d) obj;
                Intrinsics.checkNotNullParameter(addData, "$this$addData");
                return Boolean.FALSE;
            case 5:
                View it2 = (View) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                LiveEventBus.get("jump_page_index").post(0);
                return a3;
            case 6:
                r3.g divider4 = (r3.g) obj;
                C4558a c4558a = PointInfoActivity.f19353e;
                Intrinsics.checkNotNullParameter(divider4, "$this$divider");
                divider4.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                float f10 = 15;
                r3.g.c(divider4, AbstractC4667b.p(f10), AbstractC4667b.p(f10), false, 28);
                divider4.b(Color.parseColor("#EDEDED"));
                return a3;
            case 7:
                r3.g divider5 = (r3.g) obj;
                int i7 = PointRaceActivity.f19356e;
                Intrinsics.checkNotNullParameter(divider5, "$this$divider");
                divider5.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                float f11 = 15;
                r3.g.c(divider5, AbstractC4667b.p(f11), AbstractC4667b.p(f11), false, 28);
                divider5.b(Color.parseColor("#FCEFF1"));
                return a3;
            case 8:
                mb.e it3 = (mb.e) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                return new C3.b("#FDFFD6");
            case 9:
                r3.g divider6 = (r3.g) obj;
                C4041c c4041c = PointRuleActivity.f19358f;
                Intrinsics.checkNotNullParameter(divider6, "$this$divider");
                divider6.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                divider6.b(Color.parseColor("#EDEDED"));
                return a3;
            case 10:
                r3.g divider7 = (r3.g) obj;
                C4019d c4019d = PointTaskActivity.f19362g;
                Intrinsics.checkNotNullParameter(divider7, "$this$divider");
                divider7.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                divider7.b(Color.parseColor("#EDEDED"));
                return a3;
            case 11:
                View it4 = (View) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                return a3;
            case 12:
                r3.b onBind = (r3.b) obj;
                Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
                RewardTaskTypeModel rewardTaskTypeModel = (RewardTaskTypeModel) onBind.r();
                AbstractC3574m abstractC3574m = onBind.f36881w;
                if (abstractC3574m == null) {
                    Object objInvoke = B2.class.getMethod("B", View.class).invoke(null, onBind.itemView);
                    if (objInvoke == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.databinding.RewardsTaskTypeItemBinding");
                    }
                    b22 = (B2) objInvoke;
                    onBind.f36881w = b22;
                } else {
                    b22 = (B2) abstractC3574m;
                }
                RecyclerView rv = b22.f10602r;
                Intrinsics.checkNotNullExpressionValue(rv, "rv");
                fc.a.z(rv, rewardTaskTypeModel.getTaskList());
                return a3;
            case 13:
                r3.g divider8 = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider8, "$this$divider");
                divider8.f36914d = (int) AbstractC4549a.b((float) 0.5d, 1);
                r3.g.c(divider8, 16, 16, true, 24);
                divider8.b(Color.parseColor("#1AEBEBEB"));
                return a3;
            case 14:
                r3.b onBind2 = (r3.b) obj;
                Intrinsics.checkNotNullParameter(onBind2, "$this$onBind");
                RewardTaskModel rewardTaskModel = (RewardTaskModel) onBind2.r();
                if (rewardTaskModel.getTid().length() == 0 && (watchDramaRewardConfig = rewardTaskModel.getWatchDramaRewardConfig()) != null && !watchDramaRewardConfig.isEmpty()) {
                    AbstractC3574m abstractC3574m2 = onBind2.f36881w;
                    if (abstractC3574m2 == null) {
                        Object objInvoke2 = D2.class.getMethod("B", View.class).invoke(null, onBind2.itemView);
                        if (objInvoke2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.databinding.RewardsTaskWatchItemBinding");
                        }
                        d22 = (D2) objInvoke2;
                        onBind2.f36881w = d22;
                    } else {
                        d22 = (D2) abstractC3574m2;
                    }
                    RecyclerView rv2 = d22.f10631r;
                    Intrinsics.checkNotNullExpressionValue(rv2, "rv");
                    fc.a.z(rv2, rewardTaskModel.getWatchDramaRewardConfig());
                    if (rewardTaskModel.watchScrollPosition() > 0) {
                        AbstractC3574m abstractC3574m3 = onBind2.f36881w;
                        if (abstractC3574m3 == null) {
                            Object objInvoke3 = D2.class.getMethod("B", View.class).invoke(null, onBind2.itemView);
                            if (objInvoke3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.databinding.RewardsTaskWatchItemBinding");
                            }
                            d23 = (D2) objInvoke3;
                            onBind2.f36881w = d23;
                        } else {
                            d23 = (D2) abstractC3574m3;
                        }
                        d23.f10631r.scrollToPosition(rewardTaskModel.watchScrollPosition());
                    }
                }
                return a3;
            case 15:
                r3.g divider9 = (r3.g) obj;
                Intrinsics.checkNotNullParameter(divider9, "$this$divider");
                divider9.f36914d = (int) AbstractC4549a.b(10, 1);
                divider9.b(0);
                return a3;
            case 16:
                Throwable it5 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                y2.g.a("ReWuData " + it5);
                return a3;
            case 17:
                r3.g divider10 = (r3.g) obj;
                int i9 = SearchActivity.f19370e;
                Intrinsics.checkNotNullParameter(divider10, "$this$divider");
                divider10.f36914d = AbstractC4667b.p(12);
                divider10.b(0);
                Intrinsics.checkNotNullParameter(enumC4439a, "<set-?>");
                divider10.f36912b = enumC4439a;
                return a3;
            case 18:
                Throwable it6 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it6, "it");
                return a3;
            case 19:
                mb.e it7 = (mb.e) obj;
                Intrinsics.checkNotNullParameter(it7, "it");
                return new C3.b("#FF6F17");
            default:
                mb.e it8 = (mb.e) obj;
                Intrinsics.checkNotNullParameter(it8, "it");
                return new C3.b("#FF6F17");
        }
    }
}
