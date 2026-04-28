package com.applovin.impl;

import android.app.Activity;
import androidx.exifinterface.media.ExifInterface;
import com.applovin.impl.r5;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class q5 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f15328g;

    public q5(com.applovin.impl.sdk.k kVar) {
        super("TaskInitializeSdk", kVar, true);
        this.f15328g = kVar;
    }

    private void f() {
        if (this.f15328g.S().c()) {
            return;
        }
        Activity activityU0 = this.f15328g.u0();
        if (activityU0 != null) {
            this.f15328g.S().a(activityU0);
            return;
        }
        this.f15328g.E().a(y1.f16334k0, this.f16226b + ":maybeInitializeAdapters()");
        this.f15328g.q0().a(new f6(this.f15328g, true, "initializeAdapters", new M(this, 7)), r5.b.CORE, TimeUnit.SECONDS.toMillis(1L));
    }

    private void g() {
        String str;
        boolean zC = this.f15328g.o0().c();
        Map mapN = this.f15328g.B().n();
        Map mapK = this.f15328g.B().K();
        String strA = zC ? this.f15328g.B().f().a() : "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        if (zC) {
            str = mapN.get("idfv") + " (use this for test devices)";
        } else {
            str = "<Enable verbose logging to see the App Set ID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        }
        n2 n2Var = new n2();
        n2Var.a().a("=====AppLovin SDK=====");
        n2Var.a("===SDK Versions===").a("Version", AppLovinSdk.VERSION).a("Plugin Version", this.f15328g.a(l4.f14272B3)).a("Ad Review Version", C1099i.b()).a("OM SDK Version", this.f15328g.d0().c());
        n2Var.a("===Device Info===").a("OS", a7.d()).a("GAID", strA).a("App Set ID", str).a(ExifInterface.TAG_MODEL, mapN.get("model")).a("Locale", mapN.get("locale")).a("Emulator", mapN.get("sim")).a("Tablet", mapN.get("is_tablet"));
        n2Var.a("===App Info===").a("Application ID", mapK.get(CampaignEx.JSON_KEY_PACKAGE_NAME)).a("Target SDK", mapK.get("target_sdk"));
        n2Var.a("===SDK Settings===").a("SDK Key", this.f15328g.i0()).a("Mediation Provider", this.f15328g.V()).a("TG", z6.a(this.f15328g)).a("MD", this.f15328g.a(l4.f14580t)).a("Test Mode On", Boolean.valueOf(this.f15328g.s0().c())).a("Verbose Logging On", Boolean.valueOf(zC));
        n2Var.a("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").a(AbstractC1106l0.a(a()));
        n2Var.a("===MAX Terms and Privcay Policy Flow===");
        C1114p0 c1114p0Y = this.f15328g.y();
        boolean zJ = c1114p0Y.j();
        n2Var.a("Enabled", Boolean.valueOf(zJ));
        if (zJ) {
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography = this.f15328g.w().getConsentFlowUserGeography();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeographyD = c1114p0Y.d();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography2 = AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
            String str2 = "Other";
            n2Var.a("Consent Flow Geography", consentFlowUserGeography == consentFlowUserGeography2 ? "GDPR" : consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? "Other" : "Unknown");
            if (a7.c(this.f15328g)) {
                if (consentFlowUserGeographyD == consentFlowUserGeography2) {
                    str2 = "GDPR";
                } else if (consentFlowUserGeography != AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) {
                    str2 = "None";
                }
                n2Var.a("Debug User Geography", str2);
            }
        }
        n2Var.a("Privacy Policy URI", c1114p0Y.f()).a("Terms of Service URI", c1114p0Y.h());
        n2Var.a("===CMP (CONSENT MANAGEMENT PLATFORM)===").a(this.f15328g.r0().i());
        n2Var.a();
        com.applovin.impl.sdk.o.g("AppLovinSdk", n2Var.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0200 A[PHI: r5 r8 r9
  0x0200: PHI (r5v3 java.lang.StringBuilder) = (r5v2 java.lang.StringBuilder), (r5v5 java.lang.StringBuilder) binds: [B:48:0x01fe, B:32:0x0179] A[DONT_GENERATE, DONT_INLINE]
  0x0200: PHI (r8v23 com.applovin.impl.sdk.o) = (r8v16 com.applovin.impl.sdk.o), (r8v71 com.applovin.impl.sdk.o) binds: [B:48:0x01fe, B:32:0x0179] A[DONT_GENERATE, DONT_INLINE]
  0x0200: PHI (r9v17 java.lang.String) = (r9v13 java.lang.String), (r9v25 java.lang.String) binds: [B:48:0x01fe, B:32:0x0179] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instruction units count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.q5.run():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f15328g.S().a(this.f15328g.e().b());
    }
}
