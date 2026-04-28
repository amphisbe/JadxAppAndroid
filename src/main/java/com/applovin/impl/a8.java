package com.applovin.impl;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class a8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f13540a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f13543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f13544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f13545f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f13541b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f13542c = new AtomicBoolean();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicBoolean f13546g = new AtomicBoolean();

    static {
        com.applovin.impl.sdk.k kVar = com.applovin.impl.sdk.k.f15684C0;
        if (kVar != null && ((Boolean) kVar.a(l4.f14396T3)).booleanValue() && e()) {
            f13540a = (String) o4.a(n4.f15096I, "", com.applovin.impl.sdk.k.o());
        } else {
            f13540a = "";
            o4.b(n4.f15096I, (Object) null, com.applovin.impl.sdk.k.o());
        }
    }

    public static void a(com.applovin.impl.sdk.k kVar) {
        if (f13542c.getAndSet(true)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new B(0, kVar));
    }

    public static String b() {
        return f13545f;
    }

    public static String c() {
        return f13544e;
    }

    public static int d() {
        return f13543d;
    }

    public static void b(com.applovin.impl.sdk.k kVar) {
        if (f13546g.getAndSet(true)) {
            return;
        }
        PackageInfo packageInfoC = c(kVar);
        if (packageInfoC != null) {
            f13543d = packageInfoC.versionCode;
            f13544e = packageInfoC.versionName;
            f13545f = packageInfoC.packageName;
        } else {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().b("WebViewDataCollector", "Failed to get WebView package info");
            }
        }
    }

    private static PackageInfo c(com.applovin.impl.sdk.k kVar) {
        PackageManager packageManager = com.applovin.impl.sdk.k.o().getPackageManager();
        if (AbstractC1104k0.g()) {
            return WebView.getCurrentWebViewPackage();
        }
        Iterator it = kVar.c(l4.f14472e4).iterator();
        while (it.hasNext()) {
            try {
                return packageManager.getPackageInfo((String) it.next(), 0);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(com.applovin.impl.sdk.k kVar) {
        try {
            synchronized (f13541b) {
                try {
                    String defaultUserAgent = WebSettings.getDefaultUserAgent(com.applovin.impl.sdk.k.o());
                    if (!TextUtils.isEmpty(defaultUserAgent)) {
                        f13540a = defaultUserAgent;
                        o4.b(n4.f15096I, f13540a, com.applovin.impl.sdk.k.o());
                    } else {
                        kVar.O();
                        if (com.applovin.impl.sdk.o.a()) {
                            kVar.O().b("WebViewDataCollector", "Collected invalid user agent");
                        }
                        kVar.E().a(y1.f16297F0, "collectedInvalidUserAgent");
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().a("WebViewDataCollector", "Failed to collect user agent", th);
            }
            kVar.E().a("WebViewDataCollector", "collectUserAgent", th);
        }
    }

    private static boolean e() {
        boolean zIsValidString;
        synchronized (f13541b) {
            zIsValidString = StringUtils.isValidString((String) o4.a(n4.f15096I, "", com.applovin.impl.sdk.k.o()));
        }
        return zIsValidString;
    }

    public static String a() {
        String str;
        synchronized (f13541b) {
            str = f13540a;
        }
        return str;
    }
}
