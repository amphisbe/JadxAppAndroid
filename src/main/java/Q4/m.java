package q4;

import E4.b0;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelLazy;
import b4.AbstractC0894g1;
import ba.z;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import e4.C3357e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n7.C4039a;
import o4.C4113f;
import o4.C4118k;
import ob.X;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lq4/m;", "LP3/d;", "Lb4/g1;", "<init>", "()V", "n7/a", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInviteFriendsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InviteFriendsFragment.kt\ncom/example/shortsky/modules/invite/InviteFriendsFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 6 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,146:1\n106#2,15:147\n54#3,12:162\n256#4,2:174\n13#5,6:176\n243#6,6:182\n*S KotlinDebug\n*F\n+ 1 InviteFriendsFragment.kt\ncom/example/shortsky/modules/invite/InviteFriendsFragment\n*L\n40#1:147,15\n42#1:162,12\n63#1:174,2\n91#1:176,6\n94#1:182,6\n*E\n"})
public final class m extends P3.d<AbstractC0894g1> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f36295G;
    public final D2.n H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ z[] f36294J = {com.mbridge.msdk.video.bt.component.e.d(m.class, "showBack", "getShowBack()Z", 0)};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final C4039a f36293I = new C4039a();

    public m() {
        J9.g gVarK = C8.a.k(J9.h.f4469c, new j(new j(this, 0), 1));
        this.f36295G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(y.class), new C3357e(gVarK, 6), new l(this, gVarK), new k(gVarK));
        this.H = com.bumptech.glide.e.x(new C4118k(3));
    }

    @Override // P3.d
    public final void l() {
        int i7 = 11;
        int i9 = 9;
        ((AbstractC0894g1) m()).f11249z.setOnTitleBarListener(new o7.h(this, 2));
        TitleBar topBar = ((AbstractC0894g1) m()).f11249z;
        Intrinsics.checkNotNullExpressionValue(topBar, "topBar");
        z[] zVarArr = f36294J;
        z zVar = zVarArr[0];
        D2.n nVar = this.H;
        topBar.setVisibility(((Boolean) nVar.b(this, zVar)).booleanValue() ? 0 : 8);
        if (((Boolean) nVar.b(this, zVarArr[0])).booleanValue()) {
            TitleBar topBar2 = ((AbstractC0894g1) m()).f11249z;
            Intrinsics.checkNotNullExpressionValue(topBar2, "topBar");
            fc.a.B(topBar2);
        }
        FrameLayout inviteBtn = ((AbstractC0894g1) m()).f11241r;
        Intrinsics.checkNotNullExpressionValue(inviteBtn, "inviteBtn");
        fc.a.A(inviteBtn, new X(i9));
        LinearLayout inviteNum = ((AbstractC0894g1) m()).f11243t;
        Intrinsics.checkNotNullExpressionValue(inviteNum, "inviteNum");
        fc.a.A(inviteNum, new X(10));
        LinearLayout promoTip = ((AbstractC0894g1) m()).f11245v;
        Intrinsics.checkNotNullExpressionValue(promoTip, "promoTip");
        fc.a.A(promoTip, new A4.a(this, 25));
        TextView textView = ((AbstractC0894g1) m()).f11242s;
        b0 b0Var = b0.f2232a;
        textView.setText(b0.f());
        TextView inviteCode = ((AbstractC0894g1) m()).f11242s;
        Intrinsics.checkNotNullExpressionValue(inviteCode, "inviteCode");
        fc.a.A(inviteCode, new X(i7));
        RecyclerView ruleRv = ((AbstractC0894g1) m()).f11246w;
        Intrinsics.checkNotNullExpressionValue(ruleRv, "ruleRv");
        fc.a.v(ruleRv, 11);
        fc.a.m(ruleRv, new X(12));
        fc.a.C(ruleRv, new C4113f(9));
    }

    @Override // P3.d
    public final void n() {
        StateLayout stateLayout = ((AbstractC0894g1) m()).f11247x;
        A4.f block = new A4.f(this, 10);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // P3.d
    public final P3.e o() {
        return (y) this.f36295G.getValue();
    }

    @Override // P3.d
    public final int p() {
        return R.layout.invite_friends_fragment;
    }

    @Override // P3.d
    public final void r(boolean z3) {
        if (z3) {
            return;
        }
        StateLayout stateLayout = ((AbstractC0894g1) m()).f11247x;
        stateLayout.getClass();
        StateLayout.j(stateLayout, null, true, false, 5);
    }
}
