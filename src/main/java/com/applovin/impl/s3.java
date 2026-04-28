package com.applovin.impl;

import android.view.View;
import android.webkit.WebView;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.AdEvents;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.ErrorType;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public abstract class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AppLovinAdBase f15453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.applovin.impl.sdk.k f15454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.applovin.impl.sdk.o f15455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final String f15456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f15457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected AdSession f15458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected AdEvents f15459g;

    public s3(AppLovinAdBase appLovinAdBase) {
        this.f15453a = appLovinAdBase;
        this.f15454b = appLovinAdBase.getSdk();
        this.f15455c = appLovinAdBase.getSdk().O();
        String string = "AdEventTracker:" + appLovinAdBase.getAdIdNumber();
        if (StringUtils.isValidString(appLovinAdBase.getDspName())) {
            StringBuilder sbC = AbstractC4428f.c(string, ":");
            sbC.append(appLovinAdBase.getDspName());
            string = sbC.toString();
        }
        this.f15456d = string;
    }

    public abstract AdSessionConfiguration a();

    public abstract AdSessionContext a(WebView webView);

    public void h() {
        b("track loaded", new M0(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(WebView webView) {
        AdSessionContext adSessionContextA;
        if (!this.f15453a.isOpenMeasurementEnabled()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15455c.d(this.f15456d, "Skip starting session - Open Measurement disabled");
                return;
            }
            return;
        }
        if (this.f15458f != null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15455c.k(this.f15456d, "Attempting to start session again for ad: " + this.f15453a);
                return;
            }
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f15455c.a(this.f15456d, "Starting session");
        }
        AdSessionConfiguration adSessionConfigurationA = a();
        if (adSessionConfigurationA == null || (adSessionContextA = a(webView)) == null) {
            return;
        }
        try {
            AdSession adSessionCreateAdSession = AdSession.createAdSession(adSessionConfigurationA, adSessionContextA);
            this.f15458f = adSessionCreateAdSession;
            try {
                this.f15459g = AdEvents.createAdEvents(adSessionCreateAdSession);
                a(this.f15458f);
                this.f15458f.start();
                this.f15457e = true;
                if (com.applovin.impl.sdk.o.a()) {
                    this.f15455c.a(this.f15456d, "Session started");
                }
            } catch (Throwable th) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f15455c.a(this.f15456d, "Failed to create ad events", th);
                }
            }
        } catch (Throwable th2) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15455c.a(this.f15456d, "Failed to create session", th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f15459g.loaded();
    }

    public void a(AdSession adSession) {
    }

    public void c(WebView webView) {
        AppLovinSdkUtils.runOnUiThread(new E(19, this, webView));
    }

    public void e() {
        c((WebView) null);
    }

    public void f() {
        b("stop session", new M0(this, 0));
    }

    public void g() {
        b("track impression event", new M0(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        this.f15459g.impressionOccurred();
    }

    public void a(View view) {
        b(view, Collections.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view, List list) {
        this.f15458f.registerAdView(view);
        this.f15458f.removeAllFriendlyObstructions();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u3 u3Var = (u3) it.next();
            if (u3Var.c() != null) {
                try {
                    this.f15458f.addFriendlyObstruction(u3Var.c(), u3Var.b(), u3Var.a());
                } catch (Throwable th) {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f15455c.a(this.f15456d, "Failed to add friendly obstruction (" + u3Var + ")", th);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        this.f15458f.error(ErrorType.VIDEO, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Runnable runnable) {
        try {
            if (this.f15457e) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f15455c.a(this.f15456d, "Running operation: " + str);
                }
                runnable.run();
            }
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15455c.a(this.f15456d, "Failed to run operation: " + str, th);
            }
        }
    }

    public void b(View view, List list) {
        b("update main view: " + view, new F0.F(18, this, view, list));
    }

    public void b(String str) {
        b("track error", new E(18, this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        this.f15457e = false;
        this.f15458f.finish();
        this.f15458f = null;
        this.f15459g = null;
    }

    public void b(String str, Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(new F0.F(17, this, str, runnable));
    }
}
