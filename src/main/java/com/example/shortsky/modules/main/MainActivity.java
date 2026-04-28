package com.example.shortsky.modules.main;

import D2.n;
import E4.C0404b;
import E4.b0;
import F4.k;
import F4.l;
import J9.A;
import K9.p;
import K9.w;
import P3.c;
import T3.D;
import T3.f;
import T3.t;
import android.graphics.Color;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import b4.AbstractC0962x1;
import ba.z;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.bumptech.glide.e;
import com.example.shortsky.Config;
import com.example.shortsky.b;
import com.example.shortsky.model.BottomTabModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.main.MainActivity;
import com.formal.shortsky.R;
import com.google.android.gms.common.Scopes;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import e4.C3353a;
import h4.C3596a;
import i4.C3677h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n7.C4041c;
import net.lucode.hackware.magicindicator.MagicIndicator;
import o4.C4118k;
import t4.C4441b;
import y2.AbstractC4668c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/example/shortsky/modules/main/MainActivity;", "LP3/c;", "Lb4/x1;", "Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;", "<init>", "()V", "n7/c", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/example/shortsky/modules/main/MainActivity\n+ 2 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 3 Color.kt\nandroidx/core/graphics/ColorKt\n+ 4 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,308:1\n14#2,11:309\n470#3:320\n470#3:321\n35#4,4:322\n39#4:327\n16#4:328\n40#4:329\n41#4:331\n35#4,4:332\n39#4:337\n16#4:338\n40#4:339\n41#4:341\n13402#5:326\n13403#5:330\n13402#5:336\n13403#5:340\n256#6,2:342\n256#6,2:344\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/example/shortsky/modules/main/MainActivity\n*L\n46#1:309,11\n107#1:320\n108#1:321\n278#1:322,4\n278#1:327\n278#1:328\n278#1:329\n278#1:331\n282#1:332,4\n282#1:337\n282#1:338\n282#1:339\n282#1:341\n278#1:326\n278#1:330\n282#1:336\n282#1:340\n288#1:342,2\n289#1:344,2\n*E\n"})
public final class MainActivity extends c implements AppLovinCommunicatorSubscriber {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f19346h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f19347d = e.x(new C4118k(7));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f19348e = w.f4882a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f19345g = {com.mbridge.msdk.video.bt.component.e.d(MainActivity.class, "linkData", "getLinkData()Lcom/example/shortsky/tool/deeplinks/LinkData;", 0)};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4041c f19344f = new C4041c();

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public final String getCommunicatorId() {
        String packageName = b.a().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return packageName;
    }

    @Override // P3.c
    public final void i() {
        String str;
        AppLovinCommunicator.getInstance().subscribe(this, "max_revenue_events");
        Config config = Config.INSTANCE;
        if (config.getSgLink() != null) {
            l sgLink = config.getSgLink();
            Intrinsics.checkNotNull(sgLink);
            Intrinsics.checkNotNullParameter(this, "context");
            if (sgLink != null && AbstractC4668c.a(500L, "SingularLinkTools")) {
                String str2 = sgLink.f2950a;
                if (Intrinsics.areEqual(str2, "recommend")) {
                    C0404b.k(this);
                } else if (Intrinsics.areEqual(str2, "playpage") && (str = sgLink.f2951b) != null && str.length() != 0) {
                    String str3 = sgLink.f2952c;
                    if (str3 == null) {
                        str3 = "1";
                    }
                    Z5.e.z(DramaPlayActivity.f19263w, this, Long.parseLong(str), Integer.parseInt(str3), true, 0, 16);
                }
            }
            config.setSgLink(null);
        } else {
            k kVar = (k) this.f19347d.b(this, f19345g[0]);
            if (kVar != null && kVar.f2949d.length() != 0) {
                C0404b.j(this, C0404b.d(kVar.f2949d), null);
            }
            if (b0.f2233b.getChannelId() > 0 && !config.getChannelTzState()) {
                config.setChannelTzState(true);
                long dramaId = config.getDramaId();
                Long lValueOf = Long.valueOf(dramaId);
                if (dramaId <= 0) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    Z5.e.z(DramaPlayActivity.f19263w, this, lValueOf.longValue(), config.getChannelDramaIndex(), true, 0, 16);
                } else {
                    C0404b.k(this);
                }
            } else if (Intrinsics.areEqual(config.getTzType(), "recommend")) {
                C0404b.k(this);
            } else {
                long dramaId2 = config.getDramaId();
                Long lValueOf2 = Long.valueOf(dramaId2);
                if (dramaId2 <= 0) {
                    lValueOf2 = null;
                }
                if (lValueOf2 != null) {
                    Z5.e.z(DramaPlayActivity.f19263w, this, lValueOf2.longValue(), config.getChannelDramaIndex(), false, 0, 24);
                }
            }
        }
        BottomTabModel bottomTabModel = new BottomTabModel(com.example.shortsky.common.language.e.a("home"), R.drawable.nav_icon_home_default, R.drawable.nav_icon_home_current, Color.parseColor("#B3B8B8B8"), Color.parseColor("#F0F0F0"), false, new C3677h(12), 32, null);
        this.f19348e = p.f0(bottomTabModel, BottomTabModel.copy$default(bottomTabModel, com.example.shortsky.common.language.e.a("video"), R.drawable.nav_icon_video_default, R.drawable.nav_icon_video_current, 0, 0, false, new C3677h(13), 56, null), BottomTabModel.copy$default(bottomTabModel, com.example.shortsky.common.language.e.a("reward"), R.drawable.nav_icon_rewards_default, R.drawable.nav_icon_rewards_default, 0, 0, false, new C3677h(14), 56, null), BottomTabModel.copy$default(bottomTabModel, com.example.shortsky.common.language.e.a("list_my1"), R.drawable.nav_icon_list_default, R.drawable.nav_icon_list_current, 0, 0, false, new C3677h(15), 56, null), BottomTabModel.copy$default(bottomTabModel, com.example.shortsky.common.language.e.a(Scopes.PROFILE), R.drawable.nav_icon_profile_default, R.drawable.nav_icon_profile_current, 0, 0, false, new C3677h(16), 56, null));
        c.q(this, null, 3);
        ViewPager2 viewPager2 = ((AbstractC0962x1) j()).f11677u;
        viewPager2.setOffscreenPageLimit(this.f19348e.size());
        viewPager2.setUserInputEnabled(false);
        viewPager2.setAdapter(new C3353a(this, 3));
        viewPager2.registerOnPageChangeCallback(new C4441b(this));
        Intrinsics.checkNotNull(viewPager2);
        D.a(viewPager2);
        MagicIndicator bottomBar = ((AbstractC0962x1) j()).f11674r;
        Intrinsics.checkNotNullExpressionValue(bottomBar, "bottomBar");
        List tabs = this.f19348e;
        ViewPager2 vp = ((AbstractC0962x1) j()).f11677u;
        Intrinsics.checkNotNullExpressionValue(vp, "viewPager");
        Intrinsics.checkNotNullParameter(bottomBar, "<this>");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(vp, "vp");
        Lb.b bVar = new Lb.b(bottomBar.getContext());
        bVar.setAdjustMode(true);
        bVar.setAdapter(new T3.n(tabs, vp));
        bottomBar.setNavigator(bVar);
        t.a(bottomBar, vp);
        ((AbstractC0962x1) j()).f11677u.setCurrentItem(f19346h, false);
    }

    @Override // P3.c
    public final void k() {
    }

    @Override // P3.c
    public final P3.e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.main_activity;
    }

    @Override // P3.c
    public final void n() {
        LiveEventBus.get("jump_page_index").observe(this, new C3596a(this, 6));
        final int i7 = 0;
        f fVar = new f(0, new W9.l(this) { // from class: t4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MainActivity f37434b;

            {
                this.f37434b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                A a3 = A.f4453a;
                MainActivity this$0 = this.f37434b;
                int i9 = i7;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                switch (i9) {
                    case 0:
                        C4041c c4041c = MainActivity.f19344f;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.t(zBooleanValue);
                        break;
                    default:
                        C4041c c4041c2 = MainActivity.f19344f;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.s(zBooleanValue);
                        break;
                }
                return a3;
            }
        });
        Observable observable = LiveEventBus.get(new String[]{"my_red_state"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(this, fVar);
        final int i9 = 1;
        f fVar2 = new f(0, new W9.l(this) { // from class: t4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MainActivity f37434b;

            {
                this.f37434b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                A a3 = A.f4453a;
                MainActivity this$0 = this.f37434b;
                int i92 = i9;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                switch (i92) {
                    case 0:
                        C4041c c4041c = MainActivity.f19344f;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.t(zBooleanValue);
                        break;
                    default:
                        C4041c c4041c2 = MainActivity.f19344f;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.s(zBooleanValue);
                        break;
                }
                return a3;
            }
        });
        Observable observable2 = LiveEventBus.get(new String[]{"show_hide_bottom_tab"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable2, "get(...)");
        observable2.observe(this, fVar2);
    }

    @Override // P3.c, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.N, android.app.Activity
    public final void onDestroy() {
        f19346h = 0;
        AppLovinCommunicator.getInstance().unsubscribe(this, "max_revenue_events");
        try {
            super.onDestroy();
        } catch (UnsatisfiedLinkError e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public final void onMessageReceived(AppLovinCommunicatorMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        O3.c.e(message);
    }

    public final void s(boolean z3) {
        MagicIndicator bottomBar = ((AbstractC0962x1) j()).f11674r;
        Intrinsics.checkNotNullExpressionValue(bottomBar, "bottomBar");
        bottomBar.setVisibility(z3 ? 0 : 8);
        View line = ((AbstractC0962x1) j()).f11675s;
        Intrinsics.checkNotNullExpressionValue(line, "line");
        line.setVisibility(z3 ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(boolean r4) {
        /*
            r3 = this;
            java.util.List r0 = r3.f19348e
            java.lang.Object r0 = K9.t.L0(r0)
            com.example.shortsky.model.BottomTabModel r0 = (com.example.shortsky.model.BottomTabModel) r0
            if (r4 == 0) goto L21
            h0.m r4 = r3.j()
            b4.x1 r4 = (b4.AbstractC0962x1) r4
            androidx.viewpager2.widget.ViewPager2 r4 = r4.f11677u
            int r4 = r4.getCurrentItem()
            java.util.List r1 = r3.f19348e
            int r1 = r1.size()
            r2 = 1
            int r1 = r1 - r2
            if (r4 == r1) goto L21
            goto L22
        L21:
            r2 = 0
        L22:
            r0.setShowRedDot(r2)
            r0.notifyChange()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.shortsky.modules.main.MainActivity.t(boolean):void");
    }
}
