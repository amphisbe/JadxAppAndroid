package com.example.shortsky.modules.drama;

import B4.d;
import C8.a;
import D2.n;
import E3.h;
import E4.C0404b;
import E4.C0405c;
import E4.C0420s;
import E4.b0;
import M3.b;
import P3.c;
import R0.G;
import android.app.Activity;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.view.ViewModelLazy;
import b4.W;
import ba.z;
import com.applovin.impl.N;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.Config;
import com.example.shortsky.model.UnlockModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.drama.custom.CustomCoinsRewardsView;
import com.example.shortsky.modules.drama.custom.CustomFrameLayout;
import com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener;
import com.facebook.appevents.g;
import com.formal.shortsky.R;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.video.bt.component.e;
import e4.C3355c;
import f4.C3444J;
import f4.C3450a;
import f4.C3451b;
import f4.C3458i;
import f4.C3466q;
import f4.C3467s;
import f4.S;
import f4.U;
import f4.r;
import i4.C3675f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.x0;
import y2.t;
import y3.f;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/drama/DramaPlayActivity;", "LP3/c;", "Lb4/W;", "<init>", "()V", "Z5/e", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDramaPlayActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DramaPlayActivity.kt\ncom/example/shortsky/modules/drama/DramaPlayActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 7 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 8 View.kt\nandroidx/core/view/ViewKt\n+ 9 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n*L\n1#1,1080:1\n75#2,13:1081\n14#3,11:1094\n14#3,11:1105\n14#3,11:1116\n14#3,11:1127\n14#3,11:1138\n1#4:1149\n35#5,4:1150\n39#5:1155\n16#5:1156\n40#5:1157\n41#5:1159\n35#5,4:1160\n39#5:1165\n16#5:1166\n40#5:1167\n41#5:1169\n13402#6:1154\n13403#6:1158\n13402#6:1164\n13403#6:1168\n13#7,6:1170\n298#8,2:1176\n256#8,2:1178\n298#8,2:1180\n256#8,2:1182\n256#8,2:1184\n256#8,2:1190\n76#9,4:1186\n*S KotlinDebug\n*F\n+ 1 DramaPlayActivity.kt\ncom/example/shortsky/modules/drama/DramaPlayActivity\n*L\n82#1:1081,13\n84#1:1094,11\n86#1:1105,11\n88#1:1116,11\n90#1:1127,11\n92#1:1138,11\n306#1:1150,4\n306#1:1155\n306#1:1156\n306#1:1157\n306#1:1159\n320#1:1160,4\n320#1:1165\n320#1:1166\n320#1:1167\n320#1:1169\n306#1:1154\n306#1:1158\n320#1:1164\n320#1:1168\n795#1:1170,6\n831#1:1176,2\n846#1:1178,2\n847#1:1180,2\n861#1:1182,2\n862#1:1184,2\n330#1:1190,2\n1003#1:1186,4\n*E\n"})
public final class DramaPlayActivity extends c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static long f19265y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static long f19266z;
    public ShortPlayFragment j;
    public PSSDK.VideoPlayInfo k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19273l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19275n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public x0 f19276o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f19278q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f19279r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f19280s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public f f19283v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ z[] f19264x = {e.d(DramaPlayActivity.class, "shortPlayId", "getShortPlayId()J", 0), e.d(DramaPlayActivity.class, "startIndex", "getStartIndex()I", 0), e.d(DramaPlayActivity.class, "showAnthology", "getShowAnthology()Z", 0), N.c(DramaPlayActivity.class, "startTime", "getStartTime()I", 0), e.d(DramaPlayActivity.class, "isTg", "isTg()Z", 0)};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Z5.e f19263w = new Z5.e(24);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewModelLazy f19267d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C3444J.class), new r(this, 0), new C3466q(this), new r(this, 1));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f19268e = com.bumptech.glide.e.x(new C3355c(1));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f19269f = com.bumptech.glide.e.x(new C3355c(2));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f19270g = com.bumptech.glide.e.x(new C3355c(3));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f19271h = com.bumptech.glide.e.x(new C3355c(4));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f19272i = com.bumptech.glide.e.x(new C3355c(5));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SparseArray f19274m = new SparseArray();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f19277p = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f19281t = com.example.shortsky.common.language.e.a("play_auto");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final J9.n f19282u = a.l(new C0405c(24));

    public static final void s(DramaPlayActivity dramaPlayActivity, boolean z3) {
        dramaPlayActivity.f19275n = z3;
        FrameLayout playIcFl = ((W) dramaPlayActivity.j()).f11034x;
        Intrinsics.checkNotNullExpressionValue(playIcFl, "playIcFl");
        playIcFl.setVisibility(0);
        FrameLayout ctrlFl = ((W) dramaPlayActivity.j()).f11029s;
        Intrinsics.checkNotNullExpressionValue(ctrlFl, "ctrlFl");
        ctrlFl.setVisibility(z3 ? 8 : 0);
        CustomCoinsRewardsView rewardsView = ((W) dramaPlayActivity.j()).f11035y;
        Intrinsics.checkNotNullExpressionValue(rewardsView, "rewardsView");
        rewardsView.setVisibility(dramaPlayActivity.f19275n ? 8 : 0);
        SparseArray sparseArray = dramaPlayActivity.f19274m;
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            sparseArray.keyAt(i7);
            CustomOverlayChangeListener updateCustomOverlayAll = (CustomOverlayChangeListener) sparseArray.valueAt(i7);
            Intrinsics.checkNotNullParameter(updateCustomOverlayAll, "$this$updateCustomOverlayAll");
            updateCustomOverlayAll.immersiveMode(z3);
        }
        if (!z3) {
            x0 x0Var = dramaPlayActivity.f19276o;
            if (x0Var != null) {
                x0Var.a(null);
            }
            dramaPlayActivity.f19276o = null;
        }
        S.j = z3;
    }

    public static final long t(DramaPlayActivity dramaPlayActivity) {
        return ((Number) dramaPlayActivity.f19268e.b(dramaPlayActivity, f19264x[0])).longValue();
    }

    public static final void u(DramaPlayActivity dramaPlayActivity, UnlockModel unlockModel) {
        dramaPlayActivity.getClass();
        if (unlockModel.lookAdCompleted()) {
            g.w(dramaPlayActivity, new C3467s(dramaPlayActivity, false, new C0405c(25), null));
            return;
        }
        CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) dramaPlayActivity.f19274m.get(dramaPlayActivity.f19273l);
        if (updateCustomOverlay != null) {
            Intrinsics.checkNotNullParameter(unlockModel, "$unlockModel");
            Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
            updateCustomOverlay.showLockView(unlockModel);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.f19277p = false;
            x0 x0Var = this.f19276o;
            if (x0Var != null) {
                x0Var.a(null);
            }
            this.f19276o = null;
        } else if (action == 1 || action == 3) {
            this.f19277p = true;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // P3.c
    public final void i() {
        c.q(this, ((W) j()).f11026B, 1);
        if (!b.a("skit_interlude")) {
            h.a(this, "skit_interlude");
        }
        if (!b.a("back_interstitial")) {
            h.a(this, "back_interstitial");
        }
        getWindow().addFlags(128);
        ImageView back = ((W) j()).f11028r;
        Intrinsics.checkNotNullExpressionValue(back, "back");
        fc.a.A(back, new C3451b(this, 3));
        CustomFrameLayout customFrameLayout = ((W) j()).f11030t;
        customFrameLayout.setAddInterceptListener(new C0420s(2, customFrameLayout, this));
        final int i7 = 0;
        ((W) j()).f11033w.setOnClickListener(new View.OnClickListener(this) { // from class: f4.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DramaPlayActivity f31862b;

            {
                this.f31862b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DramaPlayActivity this$0 = this.f31862b;
                switch (i7) {
                    case 0:
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.z();
                        break;
                    default:
                        Z5.e eVar2 = DramaPlayActivity.f19263w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        ShortPlayFragment shortPlayFragment = this$0.j;
                        if (shortPlayFragment != null) {
                            shortPlayFragment.pausePlay();
                        }
                        break;
                }
            }
        });
        final int i9 = 1;
        ((W) j()).f11032v.setOnClickListener(new View.OnClickListener(this) { // from class: f4.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DramaPlayActivity f31862b;

            {
                this.f31862b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DramaPlayActivity this$0 = this.f31862b;
                switch (i9) {
                    case 0:
                        Z5.e eVar = DramaPlayActivity.f19263w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.z();
                        break;
                    default:
                        Z5.e eVar2 = DramaPlayActivity.f19263w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        ShortPlayFragment shortPlayFragment = this$0.j;
                        if (shortPlayFragment != null) {
                            shortPlayFragment.pausePlay();
                        }
                        break;
                }
            }
        });
        getSupportFragmentManager().V(new C3458i(this, 0), true);
        CustomCoinsRewardsView rewardsView = ((W) j()).f11035y;
        Intrinsics.checkNotNullExpressionValue(rewardsView, "rewardsView");
        fc.a.A(rewardsView, new C3451b(this, 4));
    }

    @Override // P3.c
    public final void k() {
        l().f31832g.getClass();
        U.a(new W3.a(25));
        y2.g.a("resetRecords: 观看记录已重置");
        StateLayout stateLayout = ((W) j()).f11036z;
        d block = new d(15);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.onLoading = block;
        C3450a block2 = new C3450a(this, 0);
        Intrinsics.checkNotNullParameter(block2, "block");
        stateLayout.f19196e = block2;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // P3.c
    public final int m() {
        return R.layout.drama_play_activity;
    }

    @Override // P3.c
    public final void n() {
        l().f31830e.observe(this, new A4.d(new C3451b(this, 5)));
        T3.f fVar = new T3.f(0, new C3451b(this, 6));
        Observable observable = LiveEventBus.get(new String[]{"vip_state_refresh"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(this, fVar);
        T3.f fVar2 = new T3.f(0, new C3451b(this, 7));
        Observable observable2 = LiveEventBus.get(new String[]{"login_success"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable2, "get(...)");
        observable2.observe(this, fVar2);
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity
    public final void onBackPressed() {
        int i7 = S.f31842b;
        S.b();
        S.j = false;
        if (Config.INSTANCE.getPlayingAdData().showBackCp((SystemClock.elapsedRealtime() / ((long) 1000)) - f19265y)) {
            b0 b0Var = b0.f2232a;
            if (!b0.n() && !Intrinsics.areEqual("com.example.dramasdk", com.example.shortsky.b.a().getPackageName())) {
                t tVar = t.f39290g;
                int iIndexOf = tVar.c().indexOf(this) + 1;
                if (iIndexOf < tVar.c().size()) {
                    Activity activity = (Activity) tVar.c().get(iIndexOf);
                    Intrinsics.checkNotNull(activity);
                    G g10 = new G(activity, 15);
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter("back_interstitial", "position");
                    boolean z3 = b.f5630a;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter("back_interstitial", "position");
                    b.c(0, g10, activity, "back_interstitial");
                }
            }
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public final void onPause() {
        super.onPause();
        y2.g.a("onPause: ");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        if (this.f19278q) {
            return;
        }
        if (z3) {
            z();
            y2.g.a("onWindowFocusChanged: ");
        } else {
            ShortPlayFragment shortPlayFragment = this.j;
            if (shortPlayFragment != null) {
                shortPlayFragment.pausePlay();
            }
            y2.g.a("onWindowFocusChanged: false");
        }
    }

    public final int v() {
        return ((Number) this.f19269f.b(this, f19264x[1])).intValue();
    }

    @Override // P3.c
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final C3444J l() {
        return (C3444J) this.f19267d.getValue();
    }

    public final void x() {
        ShortPlayFragment shortPlayFragment = this.j;
        if (shortPlayFragment != null) {
            shortPlayFragment.pausePlay();
        }
        if (l().f31834i == 0) {
            finish();
            C0404b.k(this);
        } else {
            Z5.e.z(f19263w, this, l().f31834i, 0, false, 0, 28);
            finish();
        }
    }

    public final void y(int i7) {
        VideoModel videoModel = l().f31829d;
        if (videoModel != null) {
            C3675f c3675f = new C3675f(videoModel, i7, new C3451b(this, 0));
            S3.c.t(c3675f, new C3451b(this, 1), new C3451b(this, 2), 53);
            c3675f.q();
        }
    }

    public final void z() {
        if (this.f19278q) {
            return;
        }
        ShortPlayFragment shortPlayFragment = this.j;
        if (shortPlayFragment != null) {
            shortPlayFragment.startPlay();
        }
        CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) this.f19274m.get(this.f19273l);
        if (updateCustomOverlay != null) {
            Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
            updateCustomOverlay.showOrHideErrorView(false, "");
        }
    }
}
