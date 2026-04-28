package com.applovin.impl.privacy.cmp;

import G0.m;
import S4.f;
import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.C1096g0;
import com.applovin.impl.a7;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.HashMap;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f15244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConsentForm f15245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15246d;

    /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.a$a, reason: collision with other inner class name */
    public interface InterfaceC0028a {
        void onFlowHidden(Bundle bundle);

        void onFlowLoadFailed(CmpErrorImpl cmpErrorImpl);

        void onFlowLoaded(Bundle bundle);

        void onFlowShowFailed(CmpErrorImpl cmpErrorImpl);
    }

    public a(k kVar) {
        this.f15243a = kVar;
        this.f15244b = kVar.O();
        ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(k.o());
        a("Initializing with SDK Version: " + b() + ", consentStatus: " + consentInformation.getConsentStatus() + ", consentFormAvailable: " + consentInformation.isConsentFormAvailable());
    }

    public void a() {
        if (this.f15245c != null) {
            this.f15245c = null;
        }
        this.f15246d = 0;
    }

    public String b() {
        return null;
    }

    public void c() {
        a("Resetting consent information");
        UserMessagingPlatform.getConsentInformation(k.o()).reset();
    }

    public boolean d() {
        return true;
    }

    public boolean e() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(InterfaceC0028a interfaceC0028a, FormError formError) {
        b("Failed to request consent info with error: " + formError.getMessage());
        interfaceC0028a.onFlowLoadFailed(a(formError, "Consent info update failed"));
    }

    private boolean c(String str) {
        if (!this.f15243a.c(l4.f14603v6).contains(str)) {
            return false;
        }
        Integer num = (Integer) this.f15243a.a(l4.f14595u6);
        return num.intValue() < 0 || this.f15246d < num.intValue();
    }

    public void a(Activity activity, C1096g0 c1096g0, InterfaceC0028a interfaceC0028a) {
        ConsentRequestParameters.Builder builder = new ConsentRequestParameters.Builder();
        if (a7.c(this.f15243a) && c1096g0.a() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR) {
            builder.setConsentDebugSettings(new ConsentDebugSettings.Builder(activity).setForceTesting(true).setDebugGeography(1).addTestDeviceHashedId(StringUtils.emptyIfNull(this.f15243a.n0().getExtraParameters().get("google_test_device_hashed_id"))).build());
        }
        UserMessagingPlatform.getConsentInformation(activity).requestConsentInfoUpdate(activity, builder.build(), new m(8, this, activity, interfaceC0028a), new b(this, interfaceC0028a));
    }

    public void b(Activity activity, final C1096g0 c1096g0, final InterfaceC0028a interfaceC0028a) {
        if (this.f15245c == null) {
            b("Failed to show - not ready yet");
            interfaceC0028a.onFlowShowFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_UNAVAILABLE, "Consent form not ready"));
        } else {
            a("Showing consent form...");
            this.f15245c.show(activity, new ConsentForm.OnConsentFormDismissedListener() { // from class: com.applovin.impl.privacy.cmp.c
                @Override // com.google.android.ump.ConsentForm.OnConsentFormDismissedListener
                public final void onConsentFormDismissed(FormError formError) {
                    this.f15249a.a(c1096g0, interfaceC0028a, formError);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(FormError formError, C1096g0 c1096g0, InterfaceC0028a interfaceC0028a) {
        a("Retrying to load and show consent form...");
        this.f15246d++;
        UserMessagingPlatform.loadConsentForm(k.o(), new Y.b(this, interfaceC0028a, formError, c1096g0), new m(9, this, interfaceC0028a, formError));
    }

    private void b(String str) {
        if (o.a()) {
            this.f15244b.b("GoogleCmpAdapter", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Activity activity, InterfaceC0028a interfaceC0028a) {
        ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(activity);
        boolean zIsConsentFormAvailable = consentInformation.isConsentFormAvailable();
        int consentStatus = consentInformation.getConsentStatus();
        a("Loaded parameters consentStatus: " + consentStatus + ", consentFormAvailable: " + zIsConsentFormAvailable);
        if (!zIsConsentFormAvailable) {
            b("Failed to load form.");
            interfaceC0028a.onFlowLoadFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_UNAVAILABLE, "Consent form unavailable"));
        } else if (consentStatus != 2) {
            b(AbstractC3879d.k(consentStatus, "Failed to load with consent status: "));
            interfaceC0028a.onFlowLoadFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_NOT_REQUIRED, AbstractC3879d.k(consentStatus, "Consent form not required for consent status: ")));
        } else {
            a("Successfully requested consent info");
            a("Loading consent form...");
            UserMessagingPlatform.loadConsentForm(activity, new b(this, interfaceC0028a), new b(this, interfaceC0028a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InterfaceC0028a interfaceC0028a, ConsentForm consentForm) {
        a("Successfully loaded consent form");
        this.f15245c = consentForm;
        interfaceC0028a.onFlowLoaded(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InterfaceC0028a interfaceC0028a, FormError formError) {
        b("Failed to load with error: " + formError.getMessage());
        interfaceC0028a.onFlowLoadFailed(a(formError, "Consent form load failed"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(C1096g0 c1096g0, InterfaceC0028a interfaceC0028a, FormError formError) {
        if (formError != null) {
            String strValueOf = String.valueOf(formError.getErrorCode());
            String message = formError.getMessage();
            HashMap map = new HashMap(2);
            map.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, strValueOf);
            map.put("error_message", message);
            this.f15243a.E().a(y1.f16351t0, "googleConsentFormDismissed", map);
            if (c(strValueOf)) {
                a(Z1.a.l("Consent form was dismissed due to error: ", message));
                AppLovinSdkUtils.runOnUiThread(new f(7, this, formError, c1096g0, interfaceC0028a));
                return;
            } else {
                b(Z1.a.l("Failed to show with error: ", message));
                interfaceC0028a.onFlowShowFailed(a(formError, "Consent form show failed"));
                return;
            }
        }
        a("Consent form finished showing");
        interfaceC0028a.onFlowHidden(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InterfaceC0028a interfaceC0028a, FormError formError, C1096g0 c1096g0, ConsentForm consentForm) {
        a("Successfully re-loaded consent form");
        this.f15245c = consentForm;
        Activity activityU0 = this.f15243a.u0();
        if (activityU0 == null) {
            interfaceC0028a.onFlowShowFailed(a(formError, "Consent form show failed"));
        } else {
            b(activityU0, c1096g0, interfaceC0028a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InterfaceC0028a interfaceC0028a, FormError formError, FormError formError2) {
        b("Retry to load failed with error: " + formError2.getMessage());
        interfaceC0028a.onFlowShowFailed(a(formError, "Consent form show failed"));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.applovin.impl.privacy.cmp.CmpErrorImpl a(com.google.android.ump.FormError r4, java.lang.String r5) {
        /*
            r3 = this;
            com.applovin.sdk.AppLovinCmpError$Code r0 = com.applovin.sdk.AppLovinCmpError.Code.UNSPECIFIED
            int r1 = r4.getErrorCode()
            r2 = 1
            if (r1 == r2) goto L16
            r2 = 2
            if (r1 == r2) goto L16
            r2 = 3
            if (r1 == r2) goto L13
            r2 = 4
            if (r1 == r2) goto L16
            goto L18
        L13:
            com.applovin.sdk.AppLovinCmpError$Code r0 = com.applovin.sdk.AppLovinCmpError.Code.INTEGRATION_ERROR
            goto L18
        L16:
            com.applovin.sdk.AppLovinCmpError$Code r0 = com.applovin.sdk.AppLovinCmpError.Code.FORM_UNAVAILABLE
        L18:
            com.applovin.impl.privacy.cmp.CmpErrorImpl r1 = new com.applovin.impl.privacy.cmp.CmpErrorImpl
            int r2 = r4.getErrorCode()
            java.lang.String r4 = r4.getMessage()
            r1.<init>(r0, r5, r2, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.privacy.cmp.a.a(com.google.android.ump.FormError, java.lang.String):com.applovin.impl.privacy.cmp.CmpErrorImpl");
    }

    private void a(String str) {
        if (o.a()) {
            this.f15244b.a("GoogleCmpAdapter", str);
        }
    }
}
