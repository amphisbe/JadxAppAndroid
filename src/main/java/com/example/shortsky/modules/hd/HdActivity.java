package com.example.shortsky.modules.hd;

import A4.j;
import D2.n;
import J.a;
import N9.d;
import P3.c;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.view.ViewModelLazy;
import b4.E0;
import ba.z;
import com.example.shortsky.modules.hd.HdActivity;
import com.facebook.appevents.g;
import com.formal.shortsky.R;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttm.player.C;
import com.ss.ttvideoengine.log.VideoEventOneOutSync;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import e4.C3355c;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import n4.C4016a;
import n4.C4019d;
import n4.C4020e;
import n4.C4021f;
import n4.C4022g;
import n4.h;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/example/shortsky/modules/hd/HdActivity;", "LP3/c;", "Lb4/E0;", "<init>", "()V", "n4/d", "J/a", "n4/e", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHdActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdActivity.kt\ncom/example/shortsky/modules/hd/HdActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n*L\n1#1,539:1\n75#2,13:540\n14#3,11:553\n14#3,11:564\n14#3,11:575\n14#3,11:586\n14#3,11:597\n*S KotlinDebug\n*F\n+ 1 HdActivity.kt\ncom/example/shortsky/modules/hd/HdActivity\n*L\n71#1:540,13\n73#1:553,11\n74#1:564,11\n75#1:575,11\n76#1:586,11\n77#1:597,11\n*E\n"})
public final class HdActivity extends c {
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19311l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19312m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f19313n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f19314o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f19315p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19316q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f19317r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public WebView f19318s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ScheduledFuture f19320u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ z[] f19304x = {e.d(HdActivity.class, ScarConstants.TOKEN_ID_KEY, "getTid()Ljava/lang/String;", 0), e.d(HdActivity.class, "url", "getUrl()Ljava/lang/String;", 0), e.d(HdActivity.class, "time", "getTime()I", 0), e.d(HdActivity.class, "clickNum", "getClickNum()I", 0), e.d(HdActivity.class, "coin", "getCoin()Ljava/lang/String;", 0)};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final C4019d f19303w = new C4019d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewModelLazy f19305d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(P3.e.class), new h(this, 0), new C4022g(this), new h(this, 1));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f19306e = com.bumptech.glide.e.x(new C3355c(21));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f19307f = com.bumptech.glide.e.x(new C3355c(22));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f19308g = com.bumptech.glide.e.x(new C3355c(23));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f19309h = com.bumptech.glide.e.x(new C3355c(24));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f19310i = com.bumptech.glide.e.x(new C3355c(25));

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f19319t = new ScheduledThreadPoolExecutor(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a f19321v = new a(this);

    public static final String s(HdActivity hdActivity) {
        return (String) hdActivity.f19307f.b(hdActivity, f19304x[1]);
    }

    @Override // P3.c
    public final void i() {
        int i7 = 4;
        final int i9 = 0;
        p(((E0) j()).f10646w, false);
        ((E0) j()).f10641r.setOnClickListener(new View.OnClickListener(this) { // from class: n4.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HdActivity f34900b;

            {
                this.f34900b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebView webView = null;
                HdActivity this$0 = this.f34900b;
                switch (i9) {
                    case 0:
                        C4019d c4019d = HdActivity.f19303w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        WebView webView2 = this$0.f19318s;
                        if (webView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("webView");
                            webView2 = null;
                        }
                        if (!webView2.canGoBack()) {
                            this$0.v();
                        } else {
                            WebView webView3 = this$0.f19318s;
                            if (webView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("webView");
                            } else {
                                webView = webView3;
                            }
                            webView.goBack();
                        }
                        break;
                    case 1:
                        C4019d c4019d2 = HdActivity.f19303w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.v();
                        break;
                    default:
                        C4019d c4019d3 = HdActivity.f19303w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        WebView webView4 = this$0.f19318s;
                        if (webView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("webView");
                        } else {
                            webView = webView4;
                        }
                        webView.clearHistory();
                        this$0.k();
                        break;
                }
            }
        });
        final int i10 = 1;
        ((E0) j()).f10642s.setOnClickListener(new View.OnClickListener(this) { // from class: n4.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HdActivity f34900b;

            {
                this.f34900b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebView webView = null;
                HdActivity this$0 = this.f34900b;
                switch (i10) {
                    case 0:
                        C4019d c4019d = HdActivity.f19303w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        WebView webView2 = this$0.f19318s;
                        if (webView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("webView");
                            webView2 = null;
                        }
                        if (!webView2.canGoBack()) {
                            this$0.v();
                        } else {
                            WebView webView3 = this$0.f19318s;
                            if (webView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("webView");
                            } else {
                                webView = webView3;
                            }
                            webView.goBack();
                        }
                        break;
                    case 1:
                        C4019d c4019d2 = HdActivity.f19303w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.v();
                        break;
                    default:
                        C4019d c4019d3 = HdActivity.f19303w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        WebView webView4 = this$0.f19318s;
                        if (webView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("webView");
                        } else {
                            webView = webView4;
                        }
                        webView.clearHistory();
                        this$0.k();
                        break;
                }
            }
        });
        final int i11 = 2;
        ((E0) j()).f10643t.setOnClickListener(new View.OnClickListener(this) { // from class: n4.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HdActivity f34900b;

            {
                this.f34900b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebView webView = null;
                HdActivity this$0 = this.f34900b;
                switch (i11) {
                    case 0:
                        C4019d c4019d = HdActivity.f19303w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        WebView webView2 = this$0.f19318s;
                        if (webView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("webView");
                            webView2 = null;
                        }
                        if (!webView2.canGoBack()) {
                            this$0.v();
                        } else {
                            WebView webView3 = this$0.f19318s;
                            if (webView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("webView");
                            } else {
                                webView = webView3;
                            }
                            webView.goBack();
                        }
                        break;
                    case 1:
                        C4019d c4019d2 = HdActivity.f19303w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.v();
                        break;
                    default:
                        C4019d c4019d3 = HdActivity.f19303w;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        WebView webView4 = this$0.f19318s;
                        if (webView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("webView");
                        } else {
                            webView = webView4;
                        }
                        webView.clearHistory();
                        this$0.k();
                        break;
                }
            }
        });
        this.f19311l = u();
        this.f19312m = 0;
        this.f19313n = 1;
        this.f19314o = t() + 1;
        if (t() > 0) {
            this.f19315p = u() / this.f19314o;
            this.f19316q = u() % this.f19314o;
            this.f19317r = this.f19315p;
        } else {
            int iU = u();
            this.f19315p = iU;
            this.f19316q = 0;
            this.f19317r = iU;
        }
        WebView webView = ((E0) j()).f10647x;
        this.f19318s = webView;
        WebView webView2 = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        WebSettings settings = webView.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setDomStorageEnabled(true);
        settings.setGeolocationEnabled(false);
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setBlockNetworkImage(false);
        settings.setBlockNetworkLoads(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setMixedContentMode(0);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setLoadsImagesAutomatically(true);
        settings.setDefaultTextEncodingName("utf-8");
        WebView webView3 = this.f19318s;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView3 = null;
        }
        webView3.setHorizontalScrollBarEnabled(false);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "Mozilla/5.0 (Linux; <Android %s>; %s Build/%s) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/80.0.3987.149 Mobile Safari/537.36", Arrays.copyOf(new Object[]{Build.VERSION.RELEASE, Build.MODEL, Build.DISPLAY}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        settings.setUserAgentString(str);
        WebView webView4 = this.f19318s;
        if (webView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView4 = null;
        }
        webView4.addJavascriptInterface(new C4020e(this), "ShortSky");
        WebView webView5 = this.f19318s;
        if (webView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView5 = null;
        }
        webView5.setWebViewClient(new A7.c(this, i7));
        WebView webView6 = this.f19318s;
        if (webView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView6 = null;
        }
        webView6.setWebChromeClient(new C4021f(this));
        WebView webView7 = this.f19318s;
        if (webView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        } else {
            webView2 = webView7;
        }
        webView2.setDownloadListener(new DownloadListener() { // from class: n4.c
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                C4019d c4019d = HdActivity.f19303w;
                HdActivity this$0 = this.f34901a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2));
                intent.setFlags(C.ENCODING_PCM_MU_LAW);
                this$0.startActivity(intent);
            }
        });
        ((E0) j()).f10647x.setOnTouchListener(new com.kwai.network.a.C(this, 4));
    }

    @Override // P3.c
    public final void k() {
        g.w(this, new j(this, (d) null));
    }

    @Override // P3.c
    public final P3.e l() {
        return (P3.e) this.f19305d.getValue();
    }

    @Override // P3.c
    public final int m() {
        return R.layout.hd_activity;
    }

    @Override // P3.c, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.N, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.f19319t.shutdown();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        if (i7 == 4) {
            WebView webView = this.f19318s;
            WebView webView2 = null;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView = null;
            }
            if (webView.canGoBack()) {
                WebView webView3 = this.f19318s;
                if (webView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webView");
                } else {
                    webView2 = webView3;
                }
                webView2.goBack();
                return true;
            }
        }
        v();
        return super.onKeyDown(i7, keyEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.N, android.app.Activity
    public final void onStart() {
        super.onStart();
        w();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.N, android.app.Activity
    public final void onStop() {
        super.onStop();
        x();
    }

    public final int t() {
        return ((Number) this.f19309h.b(this, f19304x[3])).intValue();
    }

    public final int u() {
        return ((Number) this.f19308g.b(this, f19304x[2])).intValue();
    }

    public final void v() {
        boolean z3 = this.j;
        z[] zVarArr = f19304x;
        if (!z3) {
            this.k = true;
            x();
            new n4.j(this, (String) this.f19310i.b(this, zVarArr[4]), this.f19312m, this.f19311l, new C4016a(this, 0), new C4016a(this, 1), new C4016a(this, 2)).q();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(VideoEventOneOutSync.END_TYPE_FINISH, true);
        intent.putExtra(ScarConstants.TOKEN_ID_KEY, (String) this.f19306e.b(this, zVarArr[0]));
        setResult(-1, intent);
        finish();
    }

    public final void w() {
        if (this.f19315p <= 0) {
            y2.g.a("时间阶段为空，不计时");
            return;
        }
        if (this.j) {
            y2.g.a("已经完成不计时");
            return;
        }
        if (this.k) {
            y2.g.a("返回浮层打开时不计时");
            return;
        }
        try {
            if (this.f19320u == null) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f19319t;
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    return;
                }
                y2.g.a("开始倒计时");
                this.f19320u = scheduledThreadPoolExecutor.scheduleWithFixedDelay(this.f19321v, 1L, 1L, TimeUnit.SECONDS);
            }
        } catch (RejectedExecutionException e2) {
            e2.printStackTrace();
        }
    }

    public final void x() {
        y2.g.a("停止倒计时");
        ScheduledFuture scheduledFuture = this.f19320u;
        if (scheduledFuture != null) {
            Intrinsics.checkNotNull(scheduledFuture);
            if (scheduledFuture.isCancelled()) {
                return;
            }
            ScheduledFuture scheduledFuture2 = this.f19320u;
            Intrinsics.checkNotNull(scheduledFuture2);
            scheduledFuture2.cancel(false);
            this.f19320u = null;
        }
    }
}
