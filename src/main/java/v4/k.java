package v4;

import E4.b0;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelLazy;
import b4.AbstractC0970z1;
import com.example.shortsky.Config;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import e4.C3357e;
import f4.C3437C;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.AbstractC4133C;
import ob.X;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lv4/k;", "LP3/d;", "Lb4/z1;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMineFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MineFragment.kt\ncom/example/shortsky/modules/mine/MineFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 Color.kt\nandroidx/core/graphics/ColorKt\n+ 7 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n+ 8 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 9 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,286:1\n106#2,15:287\n256#3,2:302\n256#3,2:304\n256#3,2:306\n256#3,2:308\n256#3,2:310\n256#3,2:402\n256#3,2:404\n59#4,4:312\n63#4:317\n16#4:318\n64#4:319\n65#4:321\n59#4,4:322\n63#4:327\n16#4:328\n64#4:329\n65#4:331\n13402#5:316\n13403#5:320\n13402#5:326\n13403#5:330\n470#6:332\n470#6:333\n470#6:381\n42#7:334\n143#7:335\n137#7,3:336\n43#7,2:339\n42#7:341\n143#7:342\n137#7,3:343\n43#7,2:346\n42#7:348\n143#7:349\n137#7,3:350\n43#7,2:353\n42#7:355\n143#7:356\n137#7,3:357\n43#7,2:360\n42#7:362\n143#7:363\n137#7,3:364\n43#7,2:367\n42#7:382\n143#7:383\n137#7,3:384\n43#7,2:387\n42#7:389\n143#7:390\n137#7,3:391\n43#7,2:394\n31#8,6:369\n13#8,6:375\n257#9,6:396\n*S KotlinDebug\n*F\n+ 1 MineFragment.kt\ncom/example/shortsky/modules/mine/MineFragment\n*L\n45#1:287,15\n96#1:302,2\n106#1:304,2\n107#1:306,2\n108#1:308,2\n111#1:310,2\n205#1:402,2\n208#1:404,2\n175#1:312,4\n175#1:317\n175#1:318\n175#1:319\n175#1:321\n185#1:322,4\n185#1:327\n185#1:328\n185#1:329\n185#1:331\n175#1:316\n175#1:320\n185#1:326\n185#1:330\n57#1:332\n58#1:333\n120#1:381\n74#1:334\n74#1:335\n74#1:336,3\n74#1:339,2\n79#1:341\n79#1:342\n79#1:343,3\n79#1:346,2\n85#1:348\n85#1:349\n85#1:350,3\n85#1:353,2\n87#1:355\n87#1:356\n87#1:357,3\n87#1:360,2\n94#1:362\n94#1:363\n94#1:364,3\n94#1:367,2\n159#1:382\n159#1:383\n159#1:384,3\n159#1:387,2\n163#1:389\n163#1:390\n163#1:391,3\n163#1:394,2\n118#1:369,6\n119#1:375,6\n122#1:396,6\n*E\n"})
public final class k extends P3.d<AbstractC0970z1> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f38144G;
    public boolean H;

    public k() {
        J9.g gVarK = C8.a.k(J9.h.f4469c, new q4.j(new q4.j(this, 6), 7));
        this.f38144G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(m.class), new C3357e(gVarK, 9), new j(this, gVarK), new i(gVarK));
        this.H = true;
    }

    @Override // P3.d
    public final void l() {
        P3.d.s(this, ((AbstractC0970z1) m()).f11727x, 1);
        ((AbstractC0970z1) m()).f11719E.post(new d6.w(this, 7));
        u();
        RecyclerView rv = ((AbstractC0970z1) m()).f11728y;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.v(rv, 11);
        fc.a.m(rv, new C4524d(0));
        fc.a.C(rv, new C4522b(this, 0));
        LinearLayout userInfo = ((AbstractC0970z1) m()).f11717C;
        Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
        fc.a.A(userInfo, new X(29));
        ShapeLinearLayout sllCoin = ((AbstractC0970z1) m()).f11729z;
        Intrinsics.checkNotNullExpressionValue(sllCoin, "sllCoin");
        fc.a.A(sllCoin, new C4523c(this, 0));
        FrameLayout flWithdrawal = ((AbstractC0970z1) m()).f11721r;
        Intrinsics.checkNotNullExpressionValue(flWithdrawal, "flWithdrawal");
        fc.a.A(flWithdrawal, new C4523c(this, 1));
        LinearLayout vipLayout = ((AbstractC0970z1) m()).f11718D;
        Intrinsics.checkNotNullExpressionValue(vipLayout, "vipLayout");
        fc.a.A(vipLayout, new C4523c(this, 2));
        LinearLayout llTest = ((AbstractC0970z1) m()).f11722s;
        Intrinsics.checkNotNullExpressionValue(llTest, "llTest");
        llTest.setVisibility(8);
    }

    @Override // P3.d
    public final void n() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new e(this, null), 3);
    }

    @Override // P3.d, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new h(this, null), 3);
        t4.h hVar = t4.h.f37449a;
        LinearLayout rightLayout = ((AbstractC0970z1) m()).f11726w;
        Intrinsics.checkNotNullExpressionValue(rightLayout, "rightLayout");
        t4.h.a(rightLayout, (List) t4.h.f37453e.getValue(), "me");
    }

    @Override // P3.d
    public final int p() {
        return R.layout.mine_fragment;
    }

    @Override // P3.d
    public final void q() {
        T3.f fVar = new T3.f(1, new C4523c(this, 3));
        Observable observable = LiveEventBus.get(new String[]{"login_success"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(getViewLifecycleOwner(), fVar);
        T3.f fVar2 = new T3.f(1, new C4523c(this, 4));
        Observable observable2 = LiveEventBus.get(new String[]{"my_load"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable2, "get(...)");
        observable2.observe(getViewLifecycleOwner(), fVar2);
        o().f38151d.observe(this, new C3437C(4, new C4523c(this, 5)));
        t4.h.f37453e.observe(getViewLifecycleOwner(), new C3437C(4, new C4523c(this, 6)));
    }

    @Override // P3.d
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final m o() {
        return (m) this.f38144G.getValue();
    }

    public final void u() {
        ShapeLinearLayout sllCoin = ((AbstractC0970z1) m()).f11729z;
        Intrinsics.checkNotNullExpressionValue(sllCoin, "sllCoin");
        b0 b0Var = b0.f2232a;
        sllCoin.setVisibility(!b0.k() ? 0 : 8);
        FrameLayout flWithdrawal = ((AbstractC0970z1) m()).f11721r;
        Intrinsics.checkNotNullExpressionValue(flWithdrawal, "flWithdrawal");
        flWithdrawal.setVisibility(b0.f2233b.getShowTx() == 1 ? 0 : 8);
        TextView tvCoinStr = ((AbstractC0970z1) m()).f11716B;
        Intrinsics.checkNotNullExpressionValue(tvCoinStr, "tvCoinStr");
        tvCoinStr.setVisibility((b0.f2233b.getShowTx() != 1 || com.facebook.appevents.i.D(b0.g().getJinbi()) <= 0) ? 8 : 0);
        LinearLayout vipLayout = ((AbstractC0970z1) m()).f11718D;
        Intrinsics.checkNotNullExpressionValue(vipLayout, "vipLayout");
        vipLayout.setVisibility(Config.INSTANCE.isOpenVip() ? 0 : 8);
    }
}
