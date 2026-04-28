package A7;

import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import v7.h;
import v7.i;
import y7.g;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WebView f248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f250i;
    public final String j;

    public e(String str, Map map, String str2) {
        super(str);
        this.f249h = null;
        this.f250i = map;
        this.j = str2;
    }

    @Override // A7.a
    public final void c(i iVar, D9.d dVar) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap((HashMap) dVar.f1539d);
        for (String str : mapUnmodifiableMap.keySet()) {
            h hVar = (h) mapUnmodifiableMap.get(str);
            hVar.getClass();
            JSONObject jSONObject2 = new JSONObject();
            B7.b.b(jSONObject2, "vendorKey", hVar.f38331a);
            B7.b.b(jSONObject2, "resourceUrl", hVar.f38332b.toString());
            B7.b.b(jSONObject2, "verificationParameters", hVar.f38333c);
            B7.b.b(jSONObject, str, jSONObject2);
        }
        d(iVar, dVar, jSONObject);
    }

    @Override // A7.a
    public final void e() {
        super.e();
        new Handler().postDelayed(new d(this), Math.max(4000 - (this.f249h == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f249h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f248g = null;
    }

    @Override // A7.a
    public final void g() {
        WebView webView = new WebView(g.f39784b.f39785a);
        this.f248g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f248g.getSettings().setAllowContentAccess(false);
        this.f248g.getSettings().setAllowFileAccess(false);
        this.f248g.setWebViewClient(new c(this, 0));
        this.f239b = new E7.a(this.f248g);
        WebView webView2 = this.f248g;
        if (webView2 != null) {
            String str = this.j;
            if (!TextUtils.isEmpty(str)) {
                try {
                    webView2.evaluateJavascript(str, null);
                } catch (IllegalStateException unused) {
                    webView2.loadUrl("javascript: " + str);
                }
            }
        }
        Map map = this.f250i;
        for (String str2 : map.keySet()) {
            String externalForm = ((h) map.get(str2)).f38332b.toExternalForm();
            WebView webView3 = this.f248g;
            if (externalForm != null && !TextUtils.isEmpty(str2)) {
                String strReplace = "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", externalForm).replace("%INJECTION_ID%", str2);
                if (webView3 != null && !TextUtils.isEmpty(strReplace)) {
                    try {
                        webView3.evaluateJavascript(strReplace, null);
                    } catch (IllegalStateException unused2) {
                        webView3.loadUrl("javascript: " + strReplace);
                    }
                }
            }
        }
        this.f249h = Long.valueOf(System.nanoTime());
    }
}
