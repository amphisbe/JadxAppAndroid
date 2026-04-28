package com.applovin.impl;

import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1099i implements AppLovinCommunicatorSubscriber {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f14086b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedHashMap f14087c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f14088d = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: com.applovin.impl.i$a */
    public class a extends LinkedHashMap {
        public a() {
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            return size() > 16;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.i$b */
    public interface b {
        void onCreativeIdGenerated(String str, String str2);
    }

    public C1099i(com.applovin.impl.sdk.k kVar) {
        this.f14085a = kVar;
        if (c()) {
            AppLovinCommunicator.getInstance(com.applovin.impl.sdk.k.o()).subscribe(this, "safedk_ad_info");
        }
    }

    public void b(b bVar) {
        this.f14088d.remove(bVar);
    }

    public void c(String str) {
        this.f14085a.O();
        if (com.applovin.impl.sdk.o.a()) {
            Z1.a.y("Removing ad info for serve id: ", str, this.f14085a.O(), "AdReviewManager");
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f14086b) {
            this.f14087c.remove(str);
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return com.kuaishou.weapon.p0.t.f21488e;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("safedk_ad_info".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle bundle = appLovinCommunicatorMessage.getMessageData().getBundle("public");
            if (bundle == null) {
                this.f14085a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14085a.O().k("AdReviewManager", "Received SafeDK ad info without public data");
                    return;
                }
                return;
            }
            Bundle bundle2 = appLovinCommunicatorMessage.getMessageData().getBundle("private");
            if (bundle2 == null) {
                this.f14085a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14085a.O().k("AdReviewManager", "Received SafeDK ad info without private data");
                    return;
                }
                return;
            }
            if (MaxAdFormat.formatFromString(bundle2.getString("ad_format")) == null) {
                this.f14085a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14085a.O().k("AdReviewManager", "Received SafeDK ad info without ad format");
                    return;
                }
                return;
            }
            String string = bundle2.getString("id");
            if (TextUtils.isEmpty(string)) {
                this.f14085a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14085a.O().k("AdReviewManager", "Received SafeDK ad info without serve id");
                    return;
                }
                return;
            }
            synchronized (this.f14086b) {
                try {
                    this.f14085a.O();
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f14085a.O().a("AdReviewManager", "Storing current SafeDK ad info for serve id: " + string + ", public data: " + bundle);
                    }
                    this.f14087c.put(string, bundle);
                } catch (Throwable th) {
                    throw th;
                }
            }
            String string2 = bundle.getString("ad_review_creative_id");
            this.f14085a.O();
            if (com.applovin.impl.sdk.o.a()) {
                Z1.a.y("Received SafeDK ad info with Ad Review creative id: ", string2, this.f14085a.O(), "AdReviewManager");
            }
            if (!StringUtils.isValidString(string2) || this.f14088d.isEmpty()) {
                return;
            }
            HashSet hashSet = new HashSet(this.f14088d);
            this.f14085a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f14085a.O().a("AdReviewManager", "Notifying listeners: " + this.f14088d);
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                this.f14085a.q0().a((w4) new f6(this.f14085a, "creativeIdGenerated", new S4.f(this, (b) it.next(), string, string2)), r5.b.OTHER);
            }
        }
    }

    public static String b() {
        return b(MobileAdsBridge.versionMethodName);
    }

    public Bundle a(String str) {
        Bundle bundle;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f14086b) {
            bundle = (Bundle) this.f14087c.get(str);
        }
        this.f14085a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f14085a.O().a("AdReviewManager", "Retrieved ad info (" + bundle + ") for serve id: " + str);
        }
        return bundle;
    }

    private static String b(String str) {
        Class<?> cls;
        try {
            try {
                cls = Class.forName("com.applovin.quality.AppLovinQualityService");
            } catch (Throwable unused) {
                cls = Class.forName("com.safedk.android.SafeDK");
            }
            return (String) cls.getMethod(str, null).invoke(null, null);
        } catch (Throwable unused2) {
            return "";
        }
    }

    public void a(b bVar) {
        this.f14088d.add(bVar);
    }

    public static String a() {
        return b("getSdkKey");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(b bVar, String str, String str2) {
        this.f14085a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f14085a.O().a("AdReviewManager", "Notifying Ad Review creative id generated for listener: " + bVar);
        }
        bVar.onCreativeIdGenerated(str, str2);
    }

    public static boolean c() {
        return StringUtils.isValidString(b());
    }
}
