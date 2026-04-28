package androidx.webkit;

import K2.C;
import Q1.b;
import Q1.f;
import R0.G;
import R1.d;
import R1.i;
import R1.o;
import R1.r;
import R1.u;
import R1.v;
import Yb.l;
import android.app.PendingIntent;
import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import fc.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewClientBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract class WebViewClientCompat extends WebViewClient implements WebViewClientBoundaryInterface {
    private static final String[] sSupportedFeatures = {"VISUAL_STATE_CALLBACK", "RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_HTTP_ERROR", "SHOULD_OVERRIDE_WITH_REDIRECTS", "SAFE_BROWSING_HIT"};

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return sSupportedFeatures;
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public void onPageCommitVisible(WebView webView, String str) {
    }

    public abstract void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, f fVar);

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, InvocationHandler invocationHandler) {
        r rVar = new r();
        rVar.f6942b = (WebResourceErrorBoundaryInterface) a.d(WebResourceErrorBoundaryInterface.class, invocationHandler);
        onReceivedError(webView, webResourceRequest, rVar);
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i7, InvocationHandler invocationHandler) {
        o oVar = new o();
        oVar.f6937b = (SafeBrowsingResponseBoundaryInterface) a.d(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
        onSafeBrowsingHit(webView, webResourceRequest, i7, oVar);
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public boolean onWebAuthnIntent(WebView webView, PendingIntent pendingIntent, InvocationHandler invocationHandler) {
        return false;
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, d.a(webResourceRequest).toString());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        r rVar = new r();
        rVar.f6941a = webResourceError;
        onReceivedError(webView, webResourceRequest, rVar);
    }

    @Override // android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i7, SafeBrowsingResponse safeBrowsingResponse) {
        o oVar = new o();
        oVar.f6936a = safeBrowsingResponse;
        onSafeBrowsingHit(webView, webResourceRequest, i7, oVar);
    }

    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i7, b bVar) {
        if (l.W("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL")) {
            o oVar = (o) bVar;
            oVar.getClass();
            R1.b bVar2 = u.f6946c;
            if (bVar2.a()) {
                if (oVar.f6936a == null) {
                    G g10 = v.f6953a;
                    oVar.f6936a = C.e(((WebkitToCompatConverterBoundaryInterface) g10.f6803b).convertSafeBrowsingResponse(Proxy.getInvocationHandler(oVar.f6937b)));
                }
                i.e(oVar.f6936a, true);
                return;
            }
            if (bVar2.b()) {
                if (oVar.f6937b == null) {
                    G g11 = v.f6953a;
                    oVar.f6937b = (SafeBrowsingResponseBoundaryInterface) a.d(SafeBrowsingResponseBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) g11.f6803b).convertSafeBrowsingResponse(oVar.f6936a));
                }
                oVar.f6937b.showInterstitial(true);
                return;
            }
            throw u.a();
        }
        throw u.a();
    }
}
