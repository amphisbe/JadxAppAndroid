package com.example.shortsky.modules.point;

import A4.d;
import D2.n;
import P3.c;
import T3.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelLazy;
import b4.AbstractC0885e2;
import com.bumptech.glide.e;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import d4.C3303a;
import fc.a;
import h4.C3596a;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n4.C4019d;
import o4.C4118k;
import ob.AbstractC4133C;
import v4.C4524d;
import w4.E;
import w4.p;
import w4.x;
import w4.y;
import w4.z;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/point/PointTaskActivity;", "LP3/c;", "Lb4/e2;", "<init>", "()V", "n4/d", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPointTaskActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointTaskActivity.kt\ncom/example/shortsky/modules/point/PointTaskActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 4 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 8 Color.kt\nandroidx/core/graphics/ColorKt\n+ 9 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,281:1\n75#2,13:282\n14#3,11:295\n35#4,4:306\n39#4:311\n16#4:312\n40#4:313\n41#4:315\n13402#5:310\n13403#5:314\n1#6:316\n31#7,6:317\n470#8:323\n243#9,6:324\n*S KotlinDebug\n*F\n+ 1 PointTaskActivity.kt\ncom/example/shortsky/modules/point/PointTaskActivity\n*L\n42#1:282,13\n46#1:295,11\n85#1:306,4\n85#1:311\n85#1:312\n85#1:313\n85#1:315\n85#1:310\n85#1:314\n73#1:317,6\n74#1:323\n76#1:324,6\n*E\n"})
public final class PointTaskActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewModelLazy f19364d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(E.class), new z(this, 0), new y(this), new z(this, 1));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f19365e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f19366f = e.x(new C4118k(12));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f19363h = {com.mbridge.msdk.video.bt.component.e.d(PointTaskActivity.class, "reTime", "getReTime()J", 0)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C4019d f19362g = new C4019d();

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void t(com.example.shortsky.model.RewardTaskModel r9) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.example.shortsky.modules.point.PointTaskActivity.t(com.example.shortsky.model.RewardTaskModel):void");
    }

    @Override // P3.c
    public final void i() {
        l().f38476e = ((Number) this.f19366f.b(this, f19363h[0])).longValue();
        c.q(this, ((AbstractC0885e2) j()).f11210t, 1);
        ((AbstractC0885e2) j()).f11210t.setOnTitleBarListener(new C3303a(this, 28));
        RecyclerView rv = ((AbstractC0885e2) j()).f11208r;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        a.v(rv, 15);
        a.m(rv, new C4524d(10));
        a.C(rv, new p(this, 1));
    }

    @Override // P3.c
    public final void k() {
        StateLayout stateLayout = ((AbstractC0885e2) j()).f11209s;
        p block = new p(this, 0);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // P3.c
    public final int m() {
        return R.layout.point_task_activity;
    }

    @Override // P3.c
    public final void n() {
        f fVar = new f(0, new w4.n(this, 0));
        Observable observable = LiveEventBus.get(new String[]{"login_success"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(this, fVar);
        l().f38474c.observe(this, new d(new w4.n(this, 1)));
        LiveEventBus.get("reward_refresh").observe(this, new C3596a(this, 7));
    }

    @Override // P3.c
    public final void o(boolean z3) {
        if (z3) {
            return;
        }
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new x(this, null), 3);
    }

    @Override // P3.c
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final E l() {
        return (E) this.f19364d.getValue();
    }
}
