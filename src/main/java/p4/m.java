package p4;

import E4.AbstractC0416n;
import E4.C0404b;
import E4.b0;
import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.N;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleCoroutineScope;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelLazy;
import b4.R0;
import c4.C1059g;
import c4.C1061i;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.layoutmanager.HoverGridLayoutManager;
import com.example.shortsky.Config;
import com.example.shortsky.data.RightFloatData;
import com.example.shortsky.data.TodaySignNotifyData;
import com.example.shortsky.data.UpgradeData;
import com.example.shortsky.model.ActivityDialogModel;
import com.example.shortsky.model.HomeBannerModel;
import com.example.shortsky.model.RightFloatItemModel;
import com.formal.shortsky.R;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.tencent.mmkv.MMKV;
import e4.C3357e;
import f2.C3427a;
import f4.C3437C;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.AbstractC4133C;
import ob.X;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lp4/m;", "LP3/d;", "Lb4/R0;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeFragment.kt\ncom/example/shortsky/modules/home/HomeFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 4 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n+ 9 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 10 BindingAdapter.kt\ncom/drake/brv/BindingAdapter$BindingViewHolder\n+ 11 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,399:1\n106#2,15:400\n13#3,6:415\n13#3,6:421\n13#3,6:457\n59#4,4:427\n63#4:432\n16#4:433\n64#4:434\n65#4:436\n59#4,4:437\n63#4:442\n16#4:443\n64#4:444\n65#4:446\n13402#5:431\n13403#5:435\n13402#5:441\n13403#5:445\n1863#6,2:447\n1#7:449\n42#8:450\n143#8:451\n137#8,3:452\n43#8,2:455\n243#9,6:463\n243#9,6:491\n243#9,6:497\n243#9,6:503\n1161#10,11:469\n1161#10,11:480\n256#11,2:509\n*S KotlinDebug\n*F\n+ 1 HomeFragment.kt\ncom/example/shortsky/modules/home/HomeFragment\n*L\n62#1:400,15\n183#1:415,6\n185#1:421,6\n107#1:457,6\n234#1:427,4\n234#1:432\n234#1:433\n234#1:434\n234#1:436\n256#1:437,4\n256#1:442\n256#1:443\n256#1:444\n256#1:446\n234#1:431\n234#1:435\n256#1:441\n256#1:445\n290#1:447,2\n71#1:450\n71#1:451\n71#1:452,3\n71#1:455,2\n123#1:463,6\n112#1:491,6\n115#1:497,6\n117#1:503,6\n120#1:469,11\n137#1:480,11\n244#1:509,2\n*E\n"})
public final class m extends P3.d<R0> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f35995G;

    public m() {
        J9.g gVarK = C8.a.k(J9.h.f4469c, new Ab.f(new Ab.f(this, 26), 27));
        this.f35995G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(q.class), new C3357e(gVarK, 4), new l(this, gVarK), new k(gVarK));
    }

    @Override // P3.d
    public final void l() {
        P3.d.s(this, null, 3);
        LinearLayout titleBar = ((R0) m()).f10943D;
        Intrinsics.checkNotNullExpressionValue(titleBar, "titleBar");
        fc.a.B(titleBar);
        ImageView search = ((R0) m()).f10942C;
        Intrinsics.checkNotNullExpressionValue(search, "search");
        fc.a.A(search, new C4205c(this, 4));
        FrameLayout giftBox = ((R0) m()).f10950w;
        Intrinsics.checkNotNullExpressionValue(giftBox, "giftBox");
        fc.a.A(giftBox, new C4205c(this, 5));
        FrameLayout lastView = ((R0) m()).f10951x;
        Intrinsics.checkNotNullExpressionValue(lastView, "lastView");
        fc.a.A(lastView, new C4205c(this, 6));
        ImageView closeLast = ((R0) m()).f10947t;
        Intrinsics.checkNotNullExpressionValue(closeLast, "closeLast");
        fc.a.A(closeLast, new C4205c(this, 7));
        ((R0) m()).f10943D.setOnClickListener(new B4.e(this, 14));
        RecyclerView recyclerView = ((R0) m()).f10941B;
        HoverGridLayoutManager hoverGridLayoutManager = new HoverGridLayoutManager(requireContext(), 2);
        hoverGridLayoutManager.setSpanSizeLookup(new C4207e(this));
        recyclerView.setLayoutManager(hoverGridLayoutManager);
        RecyclerView rv = ((R0) m()).f10941B;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.m(rv, new X(4));
        fc.a.C(rv, new C4206d(this, 4));
        ((R0) m()).f10945r.a(new C4209g(this));
    }

    @Override // P3.d
    public final void n() {
        PageRefreshLayout pageRefreshLayout = ((R0) m()).f10953z;
        C4205c block = new C4205c(this, 0);
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        pageRefreshLayout.f19157Z0 = block;
        PageRefreshLayout.L(pageRefreshLayout, null, 3);
    }

    @Override // P3.d
    public final int p() {
        return R.layout.home_fragment;
    }

    @Override // P3.d
    public final void q() {
        T3.f fVar = new T3.f(1, new C4205c(this, 8));
        Observable observable = LiveEventBus.get(new String[]{"today_sign"}[0], TodaySignNotifyData.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(getViewLifecycleOwner(), fVar);
        o().f36004d.observe(getViewLifecycleOwner(), new C3437C(2, new C4205c(this, 1)));
        t4.h.f37450b.observe(getViewLifecycleOwner(), new C3437C(2, new C4205c(this, 2)));
        T3.f fVar2 = new T3.f(1, new X(2));
        Observable observable2 = LiveEventBus.get(new String[]{"vip_state_refresh"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable2, "get(...)");
        observable2.observe(getViewLifecycleOwner(), fVar2);
    }

    @Override // P3.d
    public final void r(boolean z3) {
        LifecycleCoroutineScope lifecycleScope;
        if (q.f36002g) {
            o().f36003c.setValue(Config.INSTANCE.getLastViewData());
        }
        t4.h hVar = t4.h.f37449a;
        LinearLayout rightLayout = ((R0) m()).f10940A;
        Intrinsics.checkNotNullExpressionValue(rightLayout, "rightLayout");
        t4.h.a(rightLayout, (List) t4.h.f37450b.getValue(), "home");
        if (z3) {
            Config config = Config.INSTANCE;
            UpgradeData upgradeData = config.getUpgradeData();
            if (upgradeData != null) {
                String strE = C0404b.e(null, 3);
                if (!Intrinsics.areEqual(config.getShowUpdateDialogTime(), strE)) {
                    config.setShowUpdateDialogTime(strE);
                    int i7 = C1061i.f12093D;
                    C1061i c1061iP = Yb.d.P(upgradeData);
                    if (c1061iP != null) {
                        c1061iP.r();
                    }
                    if (upgradeData.getUpdate() && upgradeData.getConstraint()) {
                        return;
                    }
                }
            }
            for (ActivityDialogModel activityDialogModel : config.getHomeDialogData().getList()) {
                String activityId = String.valueOf(activityDialogModel.getId());
                int limitType = activityDialogModel.getLimitType();
                if (limitType == 1) {
                    Intrinsics.checkNotNullParameter(activityId, "activityId");
                    MMKV mmkv = AbstractC0416n.f2299a;
                    String key = "app_activity_one_time_prefix_" + activityId;
                    Intrinsics.checkNotNullParameter(key, "key");
                    if (!AbstractC0416n.f2299a.a(key, false)) {
                        AbstractC0416n.a(Boolean.TRUE, Z1.a.l("app_activity_one_time_prefix_", activityId));
                        N nRequireActivity = requireActivity();
                        Intrinsics.checkNotNullExpressionValue(nRequireActivity, "requireActivity(...)");
                        new C1059g(nRequireActivity, activityDialogModel).r();
                    }
                } else if (limitType != 2) {
                    if (limitType == 3 && com.facebook.appevents.i.b(3, activityId)) {
                        N nRequireActivity2 = requireActivity();
                        Intrinsics.checkNotNullExpressionValue(nRequireActivity2, "requireActivity(...)");
                        new C1059g(nRequireActivity2, activityDialogModel).r();
                    }
                } else if (com.facebook.appevents.i.b(1, activityId)) {
                    N nRequireActivity3 = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(nRequireActivity3, "requireActivity(...)");
                    new C1059g(nRequireActivity3, activityDialogModel).r();
                }
            }
        }
        HashMap map = S3.f.f7278c;
        S3.f fVarL = T8.a.l(requireActivity().getLifecycle());
        if (fVarL.f7279a.size() > 0) {
            fVarL.f7280b = new C4.i(this, 12);
        } else {
            LifecycleOwner lifecycleOwnerS = com.bumptech.glide.c.s(this);
            if (lifecycleOwnerS != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerS)) != null) {
                AbstractC4133C.w(lifecycleScope, null, null, new j(2, null), 3);
            }
        }
        v();
    }

    @Override // P3.d
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final q o() {
        return (q) this.f35995G.getValue();
    }

    public final void u(HomeBannerModel homeBannerModel) {
        if (homeBannerModel != null) {
            Context context = requireContext();
            Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
            String coverUrl = homeBannerModel.getCoverUrl();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            List transformations = Yb.l.X(new R3.a(contextRequireContext));
            C4205c onSuccess = new C4205c(this, 3);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(transformations, "transformations");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            p2.g gVar = new p2.g(context);
            gVar.f35850c = coverUrl;
            gVar.k = Boolean.FALSE;
            gVar.f35853f = U8.b.T(transformations);
            gVar.f35851d = new V6.c(onSuccess, 5);
            gVar.f35862q = null;
            gVar.f35863r = null;
            gVar.f35864s = 0;
            C3427a.a(context).b(gVar.a());
        }
    }

    public final void v() {
        Activity activityI;
        List list;
        Object obj;
        Object next;
        b0 b0Var = b0.f2232a;
        if (b0.k() || !isResumed() || b0.j() || (activityI = AbstractC4667b.i()) == null || (list = (List) t4.h.f37450b.getValue()) == null) {
            return;
        }
        List list2 = list;
        Iterator it = list2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((RightFloatItemModel) next).getType(), RightFloatData.TYPE_BOX)) {
                    break;
                }
            }
        }
        if (((RightFloatItemModel) next) != null) {
            Config config = Config.INSTANCE;
            if (!config.getShowedRewardBox()) {
                config.setShowedRewardBox(true);
                u4.j jVar = new u4.j(activityI);
                S3.f fVar = jVar.f7268v;
                if (fVar != null) {
                    fVar.a(jVar);
                    return;
                }
                return;
            }
        }
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (Intrinsics.areEqual(((RightFloatItemModel) next2).getType(), RightFloatData.TYPE_INVITE)) {
                obj = next2;
                break;
            }
        }
        if (((RightFloatItemModel) obj) != null) {
            Config config2 = Config.INSTANCE;
            if (config2.getShowedInviteExtraRewards()) {
                return;
            }
            config2.setShowedInviteExtraRewards(true);
            u4.e eVar = new u4.e(activityI, false);
            S3.f fVar2 = eVar.f7268v;
            if (fVar2 != null) {
                fVar2.a(eVar);
            }
        }
    }
}
