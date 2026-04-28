package A7;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import b4.E0;
import com.example.shortsky.modules.hd.HdActivity;
import com.facebook.internal.L;
import com.facebook.internal.N;
import com.facebook.internal.S;
import com.facebook.internal.T;
import com.facebook.o;
import com.facebook.t;
import com.facebook.v;
import com.facebook.x;
import com.ss.ttm.player.C;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import n4.C4019d;
import w1.AbstractC4549a;
import y2.AbstractC4667b;
import y2.g;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f245b;

    public /* synthetic */ c(Object obj, int i7) {
        this.f244a = i7;
        this.f245b = obj;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        ProgressDialog progressDialog;
        Object obj = this.f245b;
        switch (this.f244a) {
            case 3:
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                super.onPageFinished(view, url);
                T t10 = (T) obj;
                if (!t10.j && (progressDialog = t10.f19665e) != null) {
                    progressDialog.dismiss();
                }
                FrameLayout frameLayout = t10.f19667g;
                if (frameLayout != null) {
                    frameLayout.setBackgroundColor(0);
                }
                S s3 = t10.f19664d;
                if (s3 != null) {
                    s3.setVisibility(0);
                }
                ImageView imageView = t10.f19666f;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                t10.k = true;
                break;
            case 4:
                super.onPageFinished(view, url);
                g.a(Z1.a.l("HDActivity onPageFinished ", url));
                C4019d c4019d = HdActivity.f19303w;
                ((E0) ((HdActivity) obj).j()).f10644u.setVisibility(4);
                break;
            default:
                super.onPageFinished(view, url);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap bitmap) {
        ProgressDialog progressDialog;
        Object obj = this.f245b;
        switch (this.f244a) {
            case 3:
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.stringPlus("Webview loading URL: ", url);
                v vVar = v.f19952a;
                super.onPageStarted(view, url, bitmap);
                T t10 = (T) obj;
                if (!t10.j && (progressDialog = t10.f19665e) != null) {
                    progressDialog.show();
                    break;
                }
                break;
            case 4:
                super.onPageStarted(view, url, bitmap);
                g.a(Z1.a.l("HDActivity onPageStarted ", url));
                C4019d c4019d = HdActivity.f19303w;
                ((E0) ((HdActivity) obj).j()).f10644u.setVisibility(0);
                break;
            default:
                super.onPageStarted(view, url, bitmap);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, int i7, String description, String failingUrl) {
        switch (this.f244a) {
            case 3:
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
                super.onReceivedError(view, i7, description, failingUrl);
                ((T) this.f245b).e(new o(description, i7, failingUrl));
                break;
            default:
                super.onReceivedError(view, i7, description, failingUrl);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        switch (this.f244a) {
            case 3:
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(error, "error");
                super.onReceivedSslError(view, handler, error);
                handler.cancel();
                ((T) this.f245b).e(new o(null, -11, null));
                break;
            case 4:
                super.onReceivedSslError(view, handler, error);
                if (handler != null) {
                    handler.cancel();
                }
                break;
            default:
                super.onReceivedSslError(view, handler, error);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        switch (this.f244a) {
            case 0:
                Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
                e eVar = (e) this.f245b;
                if (eVar.f() == webView) {
                    Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                    eVar.f239b = new E7.a(null);
                }
                webView.destroy();
                return true;
            case 1:
                Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
                K7.c cVar = (K7.c) this.f245b;
                if (cVar.g() == webView) {
                    Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                    cVar.f4735e = new E7.a(null);
                }
                webView.destroy();
                return true;
            case 2:
                Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
                U7.b bVar = (U7.b) this.f245b;
                if (bVar.g() == webView) {
                    Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                    bVar.f4735e = new E7.a(null);
                }
                webView.destroy();
                return true;
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        int i7;
        Object obj = this.f245b;
        switch (this.f244a) {
            case 3:
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.stringPlus("Redirect URL: ", url);
                v vVar = v.f19952a;
                Uri uri = Uri.parse(url);
                boolean z3 = uri.getPath() != null && Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", uri.getPath());
                T t10 = (T) obj;
                if (!u.g0(url, t10.f19662b, false)) {
                    if (u.g0(url, "fbconnect://cancel", false)) {
                        t10.cancel();
                        return true;
                    }
                    if (!z3 && !u.F(url, "touch", false)) {
                        try {
                            t10.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
                            return true;
                        } catch (ActivityNotFoundException unused) {
                        }
                    }
                    return false;
                }
                Bundle bundleC = t10.c(url);
                String string = bundleC.getString("error");
                if (string == null) {
                    string = bundleC.getString("error_type");
                }
                String string2 = bundleC.getString("error_msg");
                if (string2 == null) {
                    string2 = bundleC.getString("error_message");
                }
                if (string2 == null) {
                    string2 = bundleC.getString("error_description");
                }
                String string3 = bundleC.getString(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE);
                if (string3 != null && !L.D(string3)) {
                    try {
                        i7 = Integer.parseInt(string3);
                    } catch (NumberFormatException unused2) {
                        i7 = -1;
                    }
                    break;
                } else {
                    i7 = -1;
                }
                if (L.D(string) && L.D(string2) && i7 == -1) {
                    N n10 = t10.f19663c;
                    if (n10 == null || t10.f19669i) {
                        return true;
                    }
                    t10.f19669i = true;
                    n10.c(bundleC, null);
                    t10.dismiss();
                    return true;
                }
                if (string != null && (Intrinsics.areEqual(string, "access_denied") || Intrinsics.areEqual(string, "OAuthAccessDeniedException"))) {
                    t10.cancel();
                    return true;
                }
                if (i7 == 4201) {
                    t10.cancel();
                    return true;
                }
                t10.e(new x(new t(i7, string, string2), string2));
                return true;
            case 4:
                if (view != null) {
                    String strS = HdActivity.s((HdActivity) obj);
                    if (strS == null) {
                        strS = "";
                    }
                    view.loadUrl(strS);
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(view, url);
        }
    }

    public c(T this$0) {
        this.f244a = 3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this.f245b = this$0;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.f244a) {
            case 4:
                String strValueOf = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
                try {
                    boolean z3 = false;
                    boolean zF = u.F(strValueOf, "lz_open_browser=1", false);
                    HdActivity hdActivity = (HdActivity) this.f245b;
                    if (zF) {
                        if (!AbstractC4667b.n("com.android.chrome")) {
                            try {
                                z3 = AbstractC4667b.d().getPackageManager().getApplicationInfo("com.android.chrome", 0).enabled;
                                break;
                            } catch (PackageManager.NameNotFoundException unused) {
                            }
                        }
                        if (z3) {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strValueOf));
                            intent.setPackage("com.android.chrome");
                            hdActivity.startActivity(intent);
                        } else {
                            hdActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strValueOf)));
                        }
                    } else if (u.g0(strValueOf, "market:", false) || u.g0(strValueOf, "https://play.google.com/store/", false) || u.g0(strValueOf, "http://play.google.com/store/", false)) {
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        if (u.g0(strValueOf, "market://details?id=", false)) {
                            String strA0 = u.a0(strValueOf, "market://details", "https://play.google.com/store/apps/details");
                            g.a(AbstractC4549a.h("marketUrl replace: \n", strValueOf, "\n", strA0));
                            intent2.setData(Uri.parse(strA0));
                        } else {
                            intent2.setData(Uri.parse(strValueOf));
                        }
                        intent2.setFlags(C.ENCODING_PCM_MU_LAW);
                        hdActivity.startActivity(intent2);
                    } else if (webView != null) {
                        webView.loadUrl(strValueOf);
                    }
                } catch (Throwable unused2) {
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
