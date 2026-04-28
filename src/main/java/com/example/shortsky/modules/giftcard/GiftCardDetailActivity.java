package com.example.shortsky.modules.giftcard;

import A4.d;
import A4.f;
import D2.n;
import P3.c;
import Z6.a;
import android.widget.FrameLayout;
import androidx.view.ViewModelLazy;
import b4.AbstractC0945t0;
import ba.z;
import com.bumptech.glide.e;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import com.just.agentweb.AgentWeb;
import e4.C3355c;
import k4.C3766g;
import k4.h;
import k4.j;
import k4.k;
import k4.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;
import y2.g;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/giftcard/GiftCardDetailActivity;", "LP3/c;", "Lb4/t0;", "<init>", "()V", "N6/e", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGiftCardDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GiftCardDetailActivity.kt\ncom/example/shortsky/modules/giftcard/GiftCardDetailActivity\n+ 2 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 3 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,204:1\n14#2,11:205\n75#3,13:216\n*S KotlinDebug\n*F\n+ 1 GiftCardDetailActivity.kt\ncom/example/shortsky/modules/giftcard/GiftCardDetailActivity\n*L\n43#1:205,11\n44#1:216,13\n*E\n"})
public final class GiftCardDetailActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f19294d = e.x(new C3355c(18));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewModelLazy f19295e = new ViewModelLazy(Reflection.getOrCreateKotlinClass(w.class), new k(this, 0), new j(this), new k(this, 1));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AgentWeb f19296f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ z[] f19293h = {com.mbridge.msdk.video.bt.component.e.d(GiftCardDetailActivity.class, "gcId", "getGcId()I", 0)};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final N6.e f19292g = new N6.e(28);

    @Override // P3.c
    public final void i() {
        p(((AbstractC0945t0) j()).f11564u, false);
        ((AbstractC0945t0) j()).f11564u.setOnTitleBarListener(new a(this, 20));
        g.a(AbstractC3879d.k(s(), "id: "));
        ShapeTextView stv = ((AbstractC0945t0) j()).f11563t;
        Intrinsics.checkNotNullExpressionValue(stv, "stv");
        fc.a.A(stv, new C3766g(this, 1));
        AgentWeb agentWeb = AgentWeb.with(this).setAgentWebParent(((AbstractC0945t0) j()).f11561r, new FrameLayout.LayoutParams(-1, -1)).closeIndicator().setWebViewClient(new h(this)).createAgentWeb().ready().get();
        this.f19296f = agentWeb;
        if (agentWeb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            agentWeb = null;
        }
        agentWeb.getAgentWebSettings().getWebSettings().setJavaScriptEnabled(true);
    }

    @Override // P3.c
    public final void k() {
        StateLayout stateLayout = ((AbstractC0945t0) j()).f11562s;
        f block = new f(this, 8);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // P3.c
    public final int m() {
        return R.layout.gift_card_detail_activity;
    }

    @Override // P3.c
    public final void n() {
        l().f33867d.observe(this, new d(new C3766g(this, 0)));
    }

    public final int s() {
        return ((Number) this.f19294d.b(this, f19293h[0])).intValue();
    }

    @Override // P3.c
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final w l() {
        return (w) this.f19295e.getValue();
    }
}
