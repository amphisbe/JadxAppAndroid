package com.applovin.impl.adview;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebSettings;
import com.applovin.impl.AbstractC1094f0;
import com.applovin.impl.AbstractC1104k0;
import com.applovin.impl.C1118s;
import com.applovin.impl.a2;
import com.applovin.impl.a7;
import com.applovin.impl.b7;
import com.applovin.impl.b8;
import com.applovin.impl.e7;
import com.applovin.impl.h4;
import com.applovin.impl.j7;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b extends AbstractC1094f0 {
    private static final Set j = Collections.newSetFromMap(new WeakHashMap());
    private static final Object k = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f13611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f13612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.applovin.impl.sdk.ad.b f13613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f13616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f13617i;

    public class a extends h4 {
        public a() {
        }

        @Override // com.applovin.impl.h4
        public Map a() {
            return CollectionUtils.hashMap("name", "AdWebView");
        }
    }

    public b(c cVar, com.applovin.impl.sdk.k kVar, Context context) {
        super(context);
        this.f13616h = new ArrayList();
        this.f13617i = new Object();
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.f13612d = kVar;
        this.f13611c = kVar.O();
        Integer num = (Integer) kVar.a(l4.f14459c6);
        if (num.intValue() > 0) {
            synchronized (k) {
                Set set = j;
                set.add(this);
                a7.a("AdWebView", set.size(), num.intValue(), kVar.E());
            }
        }
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptEnabled(true);
        setWebViewClient(cVar != null ? cVar : new a());
        setWebChromeClient(new C1118s(cVar != null ? cVar.d() : null, kVar));
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
        if (AbstractC1104k0.i() && ((Boolean) kVar.a(l4.f14617x5)).booleanValue()) {
            setWebViewRenderProcessClient(new d(kVar).a());
        }
        setOnTouchListener(new q(0));
        setOnLongClickListener(new View.OnLongClickListener() { // from class: com.applovin.impl.adview.r
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f13660a.a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.f13614f = true;
        this.f13615g = false;
        super.destroy();
    }

    public com.applovin.impl.sdk.ad.b getCurrentAd() {
        return this.f13613e;
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i7, int i9, int i10, int i11) {
    }

    @Override // android.view.View
    public void scrollTo(int i7, int i9) {
    }

    public void setAdHtmlLoaded(boolean z3) {
        this.f13615g = z3;
        if (z3 && ((Boolean) this.f13612d.a(l4.f14405U5)).booleanValue()) {
            b();
        }
    }

    private void b() {
        synchronized (this.f13617i) {
            try {
                Iterator it = this.f13616h.iterator();
                while (it.hasNext()) {
                    b8.a(this, (String) it.next(), "AdWebView", this.f13612d);
                }
                this.f13616h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view) {
        if (!com.applovin.impl.sdk.o.a()) {
            return true;
        }
        this.f13611c.a("AdWebView", "Received a LongClick event.");
        return true;
    }

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        String string;
        if (!this.f13614f) {
            this.f13613e = bVar;
            try {
                applySettings(bVar);
                if (a7.a(bVar.getSize())) {
                    setVisibility(0);
                }
                if (bVar instanceof com.applovin.impl.sdk.ad.a) {
                    loadDataWithBaseURL(bVar.k(), ((com.applovin.impl.sdk.ad.a) bVar).o1(), "text/html", null, "");
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f13611c.a("AdWebView", "AppLovinAd rendered");
                        return;
                    }
                    return;
                }
                if (bVar instanceof b7) {
                    b7 b7Var = (b7) bVar;
                    e7 e7VarO1 = b7Var.o1();
                    if (e7VarO1 != null) {
                        j7 j7VarE = e7VarO1.e();
                        Uri uriC = j7VarE.c();
                        if (uriC != null) {
                            string = uriC.toString();
                        } else {
                            string = "";
                        }
                        String str = string;
                        String strB = j7VarE.b();
                        String strQ1 = b7Var.q1();
                        if (!StringUtils.isValidString(str) && !StringUtils.isValidString(strB)) {
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f13611c.b("AdWebView", "Unable to load companion ad. No resources provided.");
                                return;
                            }
                            return;
                        }
                        if (j7VarE.d() == j7.a.STATIC) {
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f13611c.a("AdWebView", "Rendering WebView for static VAST ad");
                            }
                            String strA = a((String) this.f13612d.a(l4.f14547o4), str);
                            if (b7Var.F1() && b7Var.isOpenMeasurementEnabled() && b7Var.G1()) {
                                strA = this.f13612d.d0().a(strA, a2.a((AppLovinAdImpl) bVar));
                            }
                            loadDataWithBaseURL(bVar.k(), strA, "text/html", null, "");
                            return;
                        }
                        if (j7VarE.d() == j7.a.HTML) {
                            if (StringUtils.isValidString(strB)) {
                                String strA2 = a(strQ1, strB);
                                String str2 = StringUtils.isValidString(strA2) ? strA2 : strB;
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f13611c.a("AdWebView", "Rendering WebView for HTML VAST ad with resourceContents: " + str2);
                                }
                                loadDataWithBaseURL(bVar.k(), str2, "text/html", null, "");
                                return;
                            }
                            if (StringUtils.isValidString(str)) {
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f13611c.a("AdWebView", "Preparing to load HTML VAST ad resourceUri");
                                }
                                a(str, bVar.k(), strQ1, this.f13612d, b7Var);
                                return;
                            }
                            return;
                        }
                        if (j7VarE.d() == j7.a.IFRAME) {
                            if (StringUtils.isValidString(str)) {
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f13611c.a("AdWebView", "Preparing to load iFrame VAST ad resourceUri");
                                }
                                a(str, bVar.k(), strQ1, this.f13612d, b7Var);
                                return;
                            } else {
                                if (StringUtils.isValidString(strB)) {
                                    String strA3 = a(strQ1, strB);
                                    String str3 = StringUtils.isValidString(strA3) ? strA3 : strB;
                                    if (com.applovin.impl.sdk.o.a()) {
                                        this.f13611c.a("AdWebView", "Rendering WebView for iFrame VAST ad with resourceContents: " + str3);
                                    }
                                    loadDataWithBaseURL(bVar.k(), str3, "text/html", null, "");
                                    return;
                                }
                                return;
                            }
                        }
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f13611c.b("AdWebView", "Failed to render VAST companion ad of invalid type");
                            return;
                        }
                        return;
                    }
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f13611c.a("AdWebView", "No companion ad provided.");
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                throw new RuntimeException("Unable to render AppLovin ad (" + (bVar != null ? String.valueOf(bVar.getAdIdNumber()) : "null") + ") - " + th);
            }
        }
        com.applovin.impl.sdk.o.h("AdWebView", "Ad can not be loaded in a destroyed webview");
    }

    public void a(String str) {
        if (((Boolean) this.f13612d.a(l4.f14405U5)).booleanValue()) {
            if (this.f13615g) {
                b8.a(this, str, "AdWebView", this.f13612d);
                return;
            }
            synchronized (this.f13616h) {
                this.f13616h.add(str);
            }
            return;
        }
        b8.a(this, str, "AdWebView", this.f13612d);
    }

    private void a(String str, String str2, String str3, com.applovin.impl.sdk.k kVar, b7 b7Var) {
        String strA = a(str3, str);
        if (StringUtils.isValidString(strA)) {
            if (com.applovin.impl.sdk.o.a()) {
                Z1.a.y("Rendering webview for VAST ad with resourceContents : ", strA, this.f13611c, "AdWebView");
            }
            loadDataWithBaseURL(str2, strA, "text/html", null, "");
            return;
        }
        String strA2 = a((String) kVar.a(l4.f14555p4), str);
        if (StringUtils.isValidString(strA2)) {
            if (b7Var.F1() && b7Var.isOpenMeasurementEnabled()) {
                strA2 = kVar.d0().a(strA2, a2.a((AppLovinAdImpl) b7Var));
            }
            String str4 = strA2;
            if (com.applovin.impl.sdk.o.a()) {
                Z1.a.y("Rendering webview for VAST ad with resourceContents : ", str4, this.f13611c, "AdWebView");
            }
            loadDataWithBaseURL(str2, str4, "text/html", null, "");
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            Z1.a.y("Rendering webview for VAST ad with resourceURL : ", str, this.f13611c, "AdWebView");
        }
        loadUrl(str);
    }

    private String a(String str, String str2) {
        if (StringUtils.isValidString(str)) {
            return str.replace("{SOURCE}", str2);
        }
        return null;
    }
}
