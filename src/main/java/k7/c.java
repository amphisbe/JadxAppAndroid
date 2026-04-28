package K7;

import G7.d;
import G7.j;
import I7.f;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WebView f4737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f4738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f4739i;

    public c(String str, Map map) {
        super(str, 0);
        this.f4738h = null;
        this.f4739i = map;
    }

    @Override // K7.a
    public final void a(j jVar, d dVar) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap(dVar.f3267d);
        Iterator it = mapUnmodifiableMap.keySet().iterator();
        if (it.hasNext()) {
            mapUnmodifiableMap.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
        b(jVar, dVar, jSONObject);
    }

    @Override // K7.a
    public final void f() {
        super.f();
        new Handler().postDelayed(new A7.d(this), Math.max(4000 - (this.f4738h == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f4738h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f4737g = null;
    }

    @Override // K7.a
    public final void h() {
        WebView webView = new WebView(f.f4089b.f4090a);
        this.f4737g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f4737g.getSettings().setAllowContentAccess(false);
        this.f4737g.getSettings().setAllowFileAccess(false);
        this.f4737g.setWebViewClient(new A7.c(this, 1));
        this.f4735e = new E7.a(this.f4737g);
        WebView webView2 = this.f4737g;
        if (webView2 != null && !TextUtils.isEmpty(null)) {
            try {
                webView2.evaluateJavascript(null, null);
            } catch (IllegalStateException unused) {
                webView2.loadUrl("javascript: null");
            }
        }
        Map map = this.f4739i;
        Iterator it = map.keySet().iterator();
        if (it.hasNext()) {
            map.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
        this.f4738h = Long.valueOf(System.nanoTime());
    }
}
