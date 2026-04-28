package U7;

import A7.c;
import Ba.d;
import Q7.g;
import Q7.h;
import S7.f;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends K7.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WebView f7844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f7845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f7846i;
    public final String j;

    public b(String str, Map map, String str2) {
        super(str, 1);
        this.f7845h = null;
        this.f7846i = map;
        this.j = str2;
    }

    @Override // K7.a
    public final void c(h hVar, d dVar) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap((HashMap) dVar.f595d);
        for (String str : mapUnmodifiableMap.keySet()) {
            g gVar = (g) mapUnmodifiableMap.get(str);
            gVar.getClass();
            JSONObject jSONObject2 = new JSONObject();
            V7.b.b(jSONObject2, "vendorKey", gVar.f6738a);
            V7.b.b(jSONObject2, "resourceUrl", gVar.f6739b.toString());
            V7.b.b(jSONObject2, "verificationParameters", gVar.f6740c);
            V7.b.b(jSONObject, str, jSONObject2);
        }
        d(hVar, dVar, jSONObject);
    }

    @Override // K7.a
    public final void f() {
        super.f();
        new Handler().postDelayed(new A7.d(this), Math.max(4000 - (this.f7845h == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f7845h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f7844g = null;
    }

    @Override // K7.a
    public final void h() {
        WebView webView = new WebView(f.f7322b.f7323a);
        this.f7844g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f7844g.getSettings().setAllowContentAccess(false);
        this.f7844g.getSettings().setAllowFileAccess(false);
        this.f7844g.setWebViewClient(new c(this, 2));
        this.f4735e = new E7.a(this.f7844g);
        WebView webView2 = this.f7844g;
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
        Map map = this.f7846i;
        for (String str2 : map.keySet()) {
            String externalForm = ((g) map.get(str2)).f6739b.toExternalForm();
            WebView webView3 = this.f7844g;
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
        this.f7845h = Long.valueOf(System.nanoTime());
    }
}
