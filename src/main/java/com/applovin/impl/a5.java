package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a5 extends z4 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.applovin.impl.sdk.ad.a f13526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f13527m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f13528n;

    public a5(com.applovin.impl.sdk.ad.a aVar, com.applovin.impl.sdk.k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheAppLovinAd", aVar, kVar, appLovinAdLoadListener);
        this.f13526l = aVar;
    }

    private String d(String str) {
        if (a7.h(com.applovin.impl.sdk.k.o())) {
            str = a7.c(str);
        }
        if (!this.f13526l.isOpenMeasurementEnabled()) {
            return str;
        }
        return this.f16225a.d0().a(str, a2.a((AppLovinAdImpl) this.f16425g));
    }

    private void l() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Caching non-optional HTML resources...");
        }
        this.f13526l.d(d(a(this.f13526l.o1(), this.f13526l.c0(), this.f13526l)));
        this.f13526l.b(true);
        a(this.f13526l);
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Finish caching non-optional HTML resources for ad #" + this.f13526l.getAdIdNumber());
        }
        this.f16227c.f(this.f16226b, "Ad HTML updated to reference locally cached non-optional resources = " + this.f13526l.o1());
    }

    private void m() {
        Uri uriC;
        if (k() || (uriC = c(this.f13526l.s1())) == null) {
            return;
        }
        this.f13526l.u1();
        this.f13526l.d(uriC);
    }

    private void n() {
        List<String> listR = this.f13526l.R();
        if (CollectionUtils.isEmpty(listR)) {
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Caching optional HTML resources...");
        }
        String strO1 = this.f13526l.o1();
        for (String str : listR) {
            if (com.applovin.impl.sdk.o.a()) {
                Z1.a.y("Caching optional resource: ", str, this.f16227c, this.f16226b);
            }
            String strA = this.f16225a.H().a(com.applovin.impl.sdk.k.o(), str, this.f13526l.getCachePrefix(), this.f13526l.c0(), true, true, this.f16225a.H().a(str, this.f16425g), this.f13526l.i0(), a2.a((AppLovinAdImpl) this.f16425g));
            if (StringUtils.isValidString(strA)) {
                if (com.applovin.impl.sdk.o.a()) {
                    Z1.a.y("Updating HTML with cached optional resource: ", strA, this.f16227c, this.f16226b);
                }
                this.f13526l.a(Uri.parse(strA));
                strO1 = strO1.replace(str, strA);
                this.f13526l.d(strO1);
            } else {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16227c.b(this.f16226b, "Failed to cache optional resource: " + str);
                }
                this.f16225a.E().a(y1.f16347r0, "cacheOptionalHtmlResource", CollectionUtils.hashMap("url", str));
            }
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Finish caching optional HTML resources for ad #" + this.f13526l.getAdIdNumber());
        }
    }

    public void b(boolean z3) {
        this.f13528n = z3;
    }

    public void c(boolean z3) {
        this.f13527m = z3;
    }

    @Override // com.applovin.impl.z4, java.lang.Runnable
    public void run() {
        super.run();
        boolean zQ0 = this.f13526l.Q0();
        boolean z3 = this.f13528n;
        if (zQ0 || z3) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Begin caching for streaming ad #" + this.f13526l.getAdIdNumber() + "...");
            }
            i();
            if (zQ0) {
                if (this.f13527m) {
                    e();
                }
                l();
                if (!this.f13527m) {
                    e();
                }
                m();
            } else {
                e();
                l();
            }
        } else {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Begin processing for non-streaming ad #" + this.f13526l.getAdIdNumber() + "...");
            }
            i();
            l();
            m();
            e();
            n();
        }
        j();
    }
}
