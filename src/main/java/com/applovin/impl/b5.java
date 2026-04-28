package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.b7;
import com.applovin.impl.j7;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
class b5 extends z4 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b7 f13691l;

    public b5(b7 b7Var, com.applovin.impl.sdk.k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheVastAd", b7Var, kVar, appLovinAdLoadListener);
        this.f13691l = b7Var;
    }

    private String d(String str) {
        for (String str2 : StringUtils.getRegexMatches(StringUtils.match(str, (String) this.f16225a.a(l4.f14326I4)), 1)) {
            if (!TextUtils.isEmpty(str2)) {
                Uri uriA = a(str2, Collections.emptyList(), false);
                if (uriA != null) {
                    str = str.replace(str2, uriA.toString());
                    this.f16425g.a(uriA);
                } else if (com.applovin.impl.sdk.o.a()) {
                    this.f16227c.b(this.f16226b, "Failed to cache JavaScript resource: " + str2);
                }
            }
        }
        return str;
    }

    private void l() {
        if (k()) {
            return;
        }
        if (!this.f13691l.C1()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Companion ad caching disabled. Skipping...");
                return;
            }
            return;
        }
        e7 e7VarO1 = this.f13691l.o1();
        if (e7VarO1 == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "No companion ad provided. Skipping...");
                return;
            }
            return;
        }
        j7 j7VarE = e7VarO1.e();
        if (j7VarE == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Failed to retrieve non-video resources from companion ad. Skipping...");
                return;
            }
            return;
        }
        Uri uriC = j7VarE.c();
        String string = uriC != null ? uriC.toString() : "";
        String strB = j7VarE.b();
        if (!URLUtil.isValidUrl(string) && !StringUtils.isValidString(strB)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.k(this.f16226b, "Companion ad does not have any resources attached. Skipping...");
                return;
            }
            return;
        }
        if (j7VarE.d() == j7.a.STATIC) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Caching static companion ad at " + string + "...");
            }
            Uri uriA = a(string, Collections.emptyList(), false);
            if (uriA != null) {
                j7VarE.a(uriA);
                this.f13691l.b(true);
                return;
            } else {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16227c.b(this.f16226b, "Failed to cache static companion ad");
                    return;
                }
                return;
            }
        }
        if (j7VarE.d() != j7.a.HTML) {
            if (j7VarE.d() == j7.a.IFRAME && com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Skip caching of iFrame resource...");
                return;
            }
            return;
        }
        if (!StringUtils.isValidString(string)) {
            if (com.applovin.impl.sdk.o.a()) {
                Z1.a.y("Caching provided HTML for companion ad. No fetch required. HTML: ", strB, this.f16227c, this.f16226b);
            }
            if (((Boolean) this.f16225a.a(l4.f14319H4)).booleanValue()) {
                strB = d(strB);
            }
            j7VarE.a(a(strB, Collections.emptyList(), this.f13691l));
            this.f13691l.b(true);
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Begin caching HTML companion ad. Fetching from " + string + "...");
        }
        String strC = c(string, null, false);
        if (StringUtils.isValidString(strC)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "HTML fetched. Caching HTML now...");
            }
            j7VarE.a(a(strC, Collections.emptyList(), this.f13691l));
            this.f13691l.b(true);
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.b(this.f16226b, "Unable to load companion ad resources from " + string);
        }
    }

    private void m() {
        if (k() || !n7.a(this.f13691l)) {
            return;
        }
        String strQ1 = this.f13691l.q1();
        if (!StringUtils.isValidString(strQ1)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Unable to load HTML template");
                return;
            }
            return;
        }
        String strA = a(strQ1, this.f13691l.c0(), this.f16425g);
        if (this.f13691l.isOpenMeasurementEnabled()) {
            strA = this.f16225a.d0().a(strA, a2.a((AppLovinAdImpl) this.f16425g));
        }
        this.f13691l.d(strA);
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Finish caching HTML template " + this.f13691l.q1() + " for ad #" + this.f13691l.getAdIdNumber());
        }
    }

    private void n() {
        p7 p7VarY1;
        Uri uriE;
        if (k()) {
            return;
        }
        if (!this.f13691l.D1()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Video caching disabled. Skipping...");
                return;
            }
            return;
        }
        if (this.f13691l.x1() == null || (p7VarY1 = this.f13691l.y1()) == null || (uriE = p7VarY1.e()) == null) {
            return;
        }
        Uri uriB = b(uriE.toString(), Collections.emptyList(), false);
        if (uriB != null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.a(this.f16226b, "Video file successfully cached into: " + uriB);
            }
            p7VarY1.a(uriB);
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.b(this.f16226b, "Failed to cache video file: " + p7VarY1);
        }
    }

    @Override // com.applovin.impl.z4
    public void a(int i7) {
        this.f13691l.getAdEventTracker().f();
        super.a(i7);
    }

    @Override // com.applovin.impl.z4
    public void e() {
        this.f13691l.getAdEventTracker().h();
        super.e();
    }

    @Override // com.applovin.impl.z4, java.lang.Runnable
    public void run() {
        super.run();
        boolean zQ0 = this.f13691l.Q0();
        if (com.applovin.impl.sdk.o.a()) {
            com.applovin.impl.sdk.o oVar = this.f16227c;
            String str = this.f16226b;
            StringBuilder sb2 = new StringBuilder("Begin caching for VAST ");
            sb2.append(zQ0 ? "streaming " : "");
            sb2.append("ad #");
            sb2.append(this.f16425g.getAdIdNumber());
            sb2.append("...");
            oVar.a(str, sb2.toString());
        }
        if (zQ0) {
            i();
            if (this.f13691l.A1()) {
                e();
            }
            b7.c cVarR1 = this.f13691l.r1();
            b7.c cVar = b7.c.COMPANION_AD;
            if (cVarR1 == cVar) {
                l();
                m();
                a(this.f13691l);
            } else {
                n();
            }
            if (!this.f13691l.A1()) {
                e();
            }
            if (this.f13691l.r1() == cVar) {
                n();
            } else {
                l();
                m();
                a(this.f13691l);
            }
        } else {
            i();
            l();
            n();
            m();
            a(this.f13691l);
            e();
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Finished caching VAST ad #" + this.f13691l.getAdIdNumber());
        }
        this.f13691l.B1();
        j();
    }
}
