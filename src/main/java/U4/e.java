package u4;

import J9.A;
import K9.w;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import b4.AbstractC0879d1;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.Config;
import com.example.shortsky.data.ShareData;
import com.example.shortsky.model.InviteExtraRewardsModel;
import com.example.shortsky.modules.invite.InviteFriendsActivity;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.hjq.shape.view.ShapeTextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import o4.C4113f;
import ob.X;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends S3.c {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final /* synthetic */ int f37792F = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public List f37793A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f37794B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f37795C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final String f37796D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public String f37797E;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Activity f37798y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f37799z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Activity act, boolean z3) {
        String inviteTotalRewardCoin;
        super(act);
        Intrinsics.checkNotNullParameter(act, "act");
        this.f37798y = act;
        this.f37799z = z3;
        this.f37793A = w.f4882a;
        ShareData shareData = Config.INSTANCE.getShareData();
        this.f37796D = "+".concat((shareData == null || (inviteTotalRewardCoin = shareData.getInviteTotalRewardCoin()) == null) ? "" : inviteTotalRewardCoin);
        this.f37797E = "";
    }

    public final Context getAct() {
        return this.f37798y;
    }

    public final boolean getHideTitle() {
        return this.f37799z;
    }

    public final String getInviteRewards() {
        return this.f37796D;
    }

    @Override // S3.c
    public int getLayoutId() {
        return R.layout.invite_extra_rewards_dialog;
    }

    public final List<InviteExtraRewardsModel> getList() {
        return this.f37793A;
    }

    public final int getMaxNum() {
        return this.f37795C;
    }

    public final int getNum() {
        return this.f37794B;
    }

    public final String getTips() {
        return this.f37797E;
    }

    @Override // t8.f
    public final void o() {
        StateLayout stateLayout = ((AbstractC0879d1) getBinding()).f11179u;
        C4495a block = new C4495a(this, 0);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // S3.c
    public final void s() {
        ((AbstractC0879d1) getBinding()).B(this);
        ImageView close = ((AbstractC0879d1) getBinding()).f11176r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: u4.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f37787b;

            {
                this.f37787b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                A a3 = A.f4453a;
                e this$0 = this.f37787b;
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        int i9 = InviteFriendsActivity.f19335e;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        J4.i.t(context);
                        break;
                }
                return a3;
            }
        });
        ShapeRecyclerView rv = ((AbstractC0879d1) getBinding()).f11178t;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.v(rv, 11);
        fc.a.m(rv, new X(26));
        fc.a.C(rv, new C4495a(this, 1));
        ShapeTextView inviteBtn = ((AbstractC0879d1) getBinding()).f11177s;
        Intrinsics.checkNotNullExpressionValue(inviteBtn, "inviteBtn");
        fc.a.A(inviteBtn, new X(27));
        ShapeTextView viewRule = ((AbstractC0879d1) getBinding()).f11180v;
        Intrinsics.checkNotNullExpressionValue(viewRule, "viewRule");
        final int i9 = 1;
        fc.a.A(viewRule, new W9.l(this) { // from class: u4.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f37787b;

            {
                this.f37787b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                A a3 = A.f4453a;
                e this$0 = this.f37787b;
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        int i92 = InviteFriendsActivity.f19335e;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        J4.i.t(context);
                        break;
                }
                return a3;
            }
        });
        StateLayout stateLayout = ((AbstractC0879d1) getBinding()).f11179u;
        C4113f block = new C4113f(15);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.onLoading = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    public final void setList(List<InviteExtraRewardsModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f37793A = list;
    }

    public final void setMaxNum(int i7) {
        this.f37795C = i7;
    }

    public final void setNum(int i7) {
        this.f37794B = i7;
    }

    public final void setTips(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f37797E = str;
    }
}
