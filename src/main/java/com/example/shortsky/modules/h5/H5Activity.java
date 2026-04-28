package com.example.shortsky.modules.h5;

import D2.n;
import P3.c;
import P3.e;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import androidx.view.ViewModelLazy;
import b4.C0;
import ba.z;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.JsInterfaceHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import d4.C3303a;
import e4.C3355c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import m4.C3917h;
import m4.C3918i;
import m4.C3919j;
import r6.C4350b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/h5/H5Activity;", "LP3/c;", "Lb4/C0;", "<init>", "()V", "r6/b", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nH5Activity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H5Activity.kt\ncom/example/shortsky/modules/h5/H5Activity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,110:1\n75#2,13:111\n14#3,11:124\n14#3,11:135\n256#4,2:146\n*S KotlinDebug\n*F\n+ 1 H5Activity.kt\ncom/example/shortsky/modules/h5/H5Activity\n*L\n20#1:111,13\n22#1:124,11\n24#1:135,11\n44#1:146,2\n*E\n"})
public final class H5Activity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewModelLazy f19299d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(e.class), new C3919j(this, 0), new C3918i(this), new C3919j(this, 1));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f19300e = com.bumptech.glide.e.x(new C3355c(19));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f19301f = com.bumptech.glide.e.x(new C3355c(20));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AgentWeb f19302g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ z[] f19298i = {com.mbridge.msdk.video.bt.component.e.d(H5Activity.class, "url", "getUrl()Ljava/lang/String;", 0), com.mbridge.msdk.video.bt.component.e.d(H5Activity.class, CampaignEx.JSON_KEY_TITLE, "getTitle()Ljava/lang/String;", 0)};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C4350b f19297h = new C4350b();

    @Override // P3.c
    public final void i() {
        z[] zVarArr = f19298i;
        z zVar = zVarArr[1];
        n nVar = this.f19301f;
        AgentWeb agentWeb = null;
        if (((String) nVar.b(this, zVar)).length() > 0) {
            ((C0) j()).f10617t.setTitle((String) nVar.b(this, zVarArr[1]));
            TitleBar titleBar = ((C0) j()).f10617t;
            Intrinsics.checkNotNullExpressionValue(titleBar, "titleBar");
            titleBar.setVisibility(0);
            p(((C0) j()).f10617t, false);
        } else {
            c.q(this, null, 2);
        }
        ((C0) j()).f10617t.setOnTitleBarListener(new C3303a(this, 14));
        AgentWeb agentWebGo = AgentWeb.with(this).setAgentWebParent(((C0) j()).f10615r, new ViewGroup.LayoutParams(-1, -1)).useDefaultIndicator().createAgentWeb().ready().go((String) this.f19300e.b(this, zVarArr[0]));
        this.f19302g = agentWebGo;
        if (agentWebGo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            agentWebGo = null;
        }
        WebSettings webSettings = agentWebGo.getAgentWebSettings().getWebSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        AgentWeb agentWeb2 = this.f19302g;
        if (agentWeb2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            agentWeb2 = null;
        }
        JsInterfaceHolder jsInterfaceHolder = agentWeb2.getJsInterfaceHolder();
        AgentWeb agentWeb3 = this.f19302g;
        if (agentWeb3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
        } else {
            agentWeb = agentWeb3;
        }
        jsInterfaceHolder.addJavaObject("android", new C3917h(this, agentWeb));
    }

    @Override // P3.c
    public final void k() {
    }

    @Override // P3.c
    public final e l() {
        return (e) this.f19299d.getValue();
    }

    @Override // P3.c
    public final int m() {
        return R.layout.h5_activity;
    }

    @Override // P3.c, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.N, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AgentWeb agentWeb = this.f19302g;
        if (agentWeb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            agentWeb = null;
        }
        agentWeb.getWebLifeCycle().onDestroy();
    }
}
