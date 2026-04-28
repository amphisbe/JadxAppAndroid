package y4;

import F0.C0470q;
import android.animation.AnimatorSet;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.N;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelLazy;
import b4.AbstractC0955v2;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.zhpan.bannerview.BannerViewPager;
import e4.C3357e;
import f4.C3437C;
import h4.C3596a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.AbstractC4133C;
import p4.C4203a;
import v4.C4524d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ly4/s;", "LP3/d;", "Lb4/v2;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRewardsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RewardsFragment.kt\ncom/example/shortsky/modules/rewards/RewardsFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 BindingAdapter.kt\ncom/drake/brv/BindingAdapter$BindingViewHolder\n+ 7 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 8 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 9 Color.kt\nandroidx/core/graphics/ColorKt\n+ 10 View.kt\nandroidx/core/view/ViewKt\n+ 11 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n+ 12 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,803:1\n106#2,15:804\n1#3:819\n59#4,4:820\n63#4:825\n16#4:826\n64#4:827\n65#4:829\n13402#5:824\n13403#5:828\n1147#6,7:830\n1147#6,7:850\n1147#6,7:867\n1147#6,7:874\n1147#6,7:889\n1147#6,7:896\n1147#6,7:903\n1147#6,7:916\n1147#6,7:923\n243#7,6:837\n257#7,6:883\n257#7,6:910\n243#7,6:930\n31#8,6:843\n27#8,10:857\n470#9:849\n256#10,2:881\n42#11:936\n143#11:937\n137#11,3:938\n43#11,2:941\n43#12:943\n43#12:944\n43#12:945\n43#12:946\n*S KotlinDebug\n*F\n+ 1 RewardsFragment.kt\ncom/example/shortsky/modules/rewards/RewardsFragment\n*L\n74#1:804,15\n555#1:820,4\n555#1:825\n555#1:826\n555#1:827\n555#1:829\n555#1:824\n555#1:828\n171#1:830,7\n199#1:850,7\n220#1:867,7\n239#1:874,7\n212#1:889,7\n283#1:896,7\n287#1:903,7\n191#1:916,7\n297#1:923,7\n164#1:837,6\n218#1:883,6\n197#1:910,6\n189#1:930,6\n193#1:843,6\n214#1:857,10\n195#1:849\n240#1:881,2\n551#1:936\n551#1:937\n551#1:938,3\n551#1:941,2\n582#1:943\n585#1:944\n588#1:945\n591#1:946\n*E\n"})
public final class s extends P3.d<AbstractC0955v2> {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static boolean f39377P;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f39378G;
    public BannerViewPager H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final LinkedHashMap f39379I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public AnimatorSet f39380J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public AnimatorSet f39381K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public AnimatorSet f39382L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f39383M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f39384N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public S3.g f39385O;

    public s() {
        J9.g gVarK = C8.a.k(J9.h.f4469c, new q4.j(new q4.j(this, 8), 9));
        this.f39378G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(B.class), new C3357e(gVarK, 10), new r(this, gVarK), new q(gVarK));
        this.f39379I = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void u(com.example.shortsky.model.RewardTaskModel r9) {
        /*
            java.util.Map r0 = r9.getPeiZhi()
            r1 = 60500(0xec54, double:2.9891E-319)
            if (r0 == 0) goto L3c
            java.lang.String r3 = "time"
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L34
            int r3 = java.lang.Integer.parseInt(r0)
            r4 = 1
            if (r3 > r4) goto L20
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 + r1
            goto L2f
        L20:
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = java.lang.Long.parseLong(r0)
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 * r7
            long r5 = r5 + r3
            r3 = 500(0x1f4, double:2.47E-321)
            long r3 = r3 + r5
        L2f:
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            goto L35
        L34:
            r0 = 0
        L35:
            if (r0 == 0) goto L3c
            long r0 = r0.longValue()
            goto L42
        L3c:
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r3 + r1
        L42:
            java.lang.String r2 = "handleCountTime endTime: "
            java.lang.String r2 = Z1.a.f(r0, r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            y2.g.a(r2)
            com.example.shortsky.Config r2 = com.example.shortsky.Config.INSTANCE
            com.example.shortsky.data.RenWuCountTimeData r3 = r2.getCountMap()
            java.util.Map r3 = r3.getMap()
            java.lang.String r9 = r9.getTid()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.put(r9, r0)
            java.util.LinkedHashMap r9 = K9.F.K(r3)
            com.example.shortsky.data.RenWuCountTimeData r0 = new com.example.shortsky.data.RenWuCountTimeData
            r0.<init>(r9)
            r2.setCountMap(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.s.u(com.example.shortsky.model.RewardTaskModel):void");
    }

    @Override // P3.d
    public final void l() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            boolean z3 = arguments.getBoolean("ARG_PARAM_SCROLL_BOTTOM", false);
            this.f39383M = z3;
            this.f39384N = z3;
        }
        LinearLayout signLl = ((AbstractC0955v2) m()).f11623y;
        Intrinsics.checkNotNullExpressionValue(signLl, "signLl");
        fc.a.A(signLl, new C4524d(11));
        ImageView signClose = ((AbstractC0955v2) m()).f11622x;
        Intrinsics.checkNotNullExpressionValue(signClose, "signClose");
        fc.a.A(signClose, new C4673a(this, 1));
        ((AbstractC0955v2) m()).f11624z.setBtnOnClickListener(new B4.e(this, 16));
        BannerViewPager bannerViewPager = (BannerViewPager) ((AbstractC0955v2) m()).f32523d.findViewById(R.id.banner);
        this.H = bannerViewPager;
        if (bannerViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            bannerViewPager = null;
        }
        bannerViewPager.f30888i = new C4203a(1);
        Lifecycle lifecycle = getViewLifecycleOwner().getLifecycle();
        lifecycle.addObserver(bannerViewPager);
        bannerViewPager.f30891n = lifecycle;
        bannerViewPager.f30886g.a().f37500a = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        bannerViewPager.f30886g.a().f37509l = 1000;
        com.ss.ttvideoengine.strategy.f fVar = new com.ss.ttvideoengine.strategy.f(bannerViewPager, 22);
        s9.c cVar = bannerViewPager.f30888i;
        if (cVar != null) {
            cVar.k = new C0470q(25, bannerViewPager, fVar);
        }
        bannerViewPager.c(new ArrayList());
        ShapeLinearLayout signBtn = ((AbstractC0955v2) m()).f11621w;
        Intrinsics.checkNotNullExpressionValue(signBtn, "signBtn");
        fc.a.A(signBtn, new C4673a(this, 0));
        RecyclerView rvSign = ((AbstractC0955v2) m()).f11618t;
        Intrinsics.checkNotNullExpressionValue(rvSign, "rvSign");
        fc.a.s(rvSign, 7, 6);
        fc.a.C(rvSign, new C4674b(this, 1));
        RecyclerView rvTask = ((AbstractC0955v2) m()).f11619u;
        Intrinsics.checkNotNullExpressionValue(rvTask, "rvTask");
        fc.a.v(rvTask, 11);
        fc.a.C(rvTask, new C4674b(this, 4));
    }

    @Override // P3.d
    public final void n() {
        StateLayout stateLayout = ((AbstractC0955v2) m()).f11611B;
        C4674b block = new C4674b(this, 6);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        AnimatorSet animatorSet = this.f39380J;
        if (animatorSet != null) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.f39381K;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
            animatorSet2.removeAllListeners();
        }
        this.f39380J = null;
        this.f39381K = null;
        AnimatorSet animatorSet3 = this.f39382L;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
            animatorSet3.removeAllListeners();
        }
        this.f39382L = null;
    }

    @Override // P3.d, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new o(this, null), 3);
    }

    @Override // P3.d
    public final int p() {
        return R.layout.rewards_fragment;
    }

    @Override // P3.d
    public final void q() {
        LinearLayout llTop = ((AbstractC0955v2) m()).f11617s;
        Intrinsics.checkNotNullExpressionValue(llTop, "llTop");
        fc.a.A(llTop, new C4673a(this, 5));
        T3.f fVar = new T3.f(1, new C4673a(this, 6));
        Observable observable = LiveEventBus.get(new String[]{"login_success"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(getViewLifecycleOwner(), fVar);
        o().f39325c.observe(getViewLifecycleOwner(), new C3437C(5, new C4673a(this, 7)));
        o().f39326d.observe(getViewLifecycleOwner(), new C3437C(5, new C4673a(this, 8)));
        o().f39327e.observe(getViewLifecycleOwner(), new C3437C(5, new C4673a(this, 9)));
        o().f39330h.observe(getViewLifecycleOwner(), new C3437C(5, new C4673a(this, 10)));
        LiveEventBus.get("reward_refresh").observe(this, new C3596a(this, 9));
    }

    @Override // P3.d
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final B o() {
        return (B) this.f39378G.getValue();
    }

    public final void v() {
        N activity = getActivity();
        if (activity != null) {
            com.facebook.appevents.g.u(this, new A4.j(this, activity, null));
        }
    }
}
