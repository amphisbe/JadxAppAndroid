package com.example.shortsky.modules.firefly;

import D2.n;
import P3.c;
import P3.e;
import android.view.KeyEvent;
import android.webkit.WebView;
import androidx.view.ViewModelLazy;
import b4.AbstractC0926o0;
import ba.z;
import com.formal.shortsky.R;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import e4.C3355c;
import j4.C3701a;
import j4.C3702b;
import j4.C3703c;
import j4.C3704d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/example/shortsky/modules/firefly/FireFlyH5Activity;", "LP3/c;", "Lb4/o0;", "<init>", "()V", "B8/c", "j4/a", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFireFlyH5Activity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FireFlyH5Activity.kt\ncom/example/shortsky/modules/firefly/FireFlyH5Activity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n*L\n1#1,275:1\n75#2,13:276\n14#3,11:289\n14#3,11:300\n*S KotlinDebug\n*F\n+ 1 FireFlyH5Activity.kt\ncom/example/shortsky/modules/firefly/FireFlyH5Activity\n*L\n39#1:276,13\n41#1:289,11\n42#1:300,11\n*E\n"})
public final class FireFlyH5Activity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewModelLazy f19286d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(e.class), new C3704d(this, 0), new C3703c(this), new C3704d(this, 1));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f19287e = com.bumptech.glide.e.x(new C3355c(16));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f19288f = com.bumptech.glide.e.x(new C3355c(17));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WebView f19289g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ z[] f19285i = {com.mbridge.msdk.video.bt.component.e.d(FireFlyH5Activity.class, "url", "getUrl()Ljava/lang/String;", 0), com.mbridge.msdk.video.bt.component.e.d(FireFlyH5Activity.class, IPortraitService.TYPE_GROUP_PORTRAITS, "getGroup()Ljava/lang/String;", 0)};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final B8.c f19284h = new B8.c(28);

    @Override // P3.c
    public final void i() {
        WebView webView = null;
        c.q(this, null, 2);
        WebView webView2 = ((AbstractC0926o0) j()).f11451s;
        this.f19289g = webView2;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView2 = null;
        }
        webView2.getSettings().setJavaScriptEnabled(true);
        WebView webView3 = this.f19289g;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView3 = null;
        }
        webView3.getSettings().setSupportZoom(false);
        WebView webView4 = this.f19289g;
        if (webView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView4 = null;
        }
        webView4.getSettings().setDomStorageEnabled(true);
        WebView webView5 = this.f19289g;
        if (webView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView5 = null;
        }
        webView5.addJavascriptInterface(new C3701a(this, (String) this.f19288f.b(this, f19285i[1])), "Offerwall");
        WebView webView6 = this.f19289g;
        if (webView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        } else {
            webView = webView6;
        }
        webView.setWebViewClient(new C3702b());
    }

    @Override // P3.c
    public final void k() {
        WebView webView = this.f19289g;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.loadUrl((String) this.f19287e.b(this, f19285i[0]));
    }

    @Override // P3.c
    public final e l() {
        return (e) this.f19286d.getValue();
    }

    @Override // P3.c
    public final int m() {
        return R.layout.fire_fly_h5_activity;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        if (i7 == 4) {
            WebView webView = this.f19289g;
            WebView webView2 = null;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView = null;
            }
            if (webView.canGoBack()) {
                WebView webView3 = this.f19289g;
                if (webView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webView");
                } else {
                    webView2 = webView3;
                }
                webView2.goBack();
                return true;
            }
        }
        return super.onKeyDown(i7, keyEvent);
    }
}
