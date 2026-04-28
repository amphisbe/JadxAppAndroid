package com.applovin.sdk;

import android.content.Context;
import com.applovin.impl.AbstractC1106l0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinPrivacySettings {
    public static Boolean getAdditionalConsentStatus(int i7) {
        k kVar = k.f15684C0;
        if (kVar != null) {
            return kVar.r0().a(i7);
        }
        o.h("AppLovinPrivacySettings", "AppLovinPrivacySettings.getAdditionalConsentStatus(...) called when AppLovin MAX SDK is not initialized yet");
        return null;
    }

    public static Boolean getPurposeConsentStatus(int i7) {
        k kVar = k.f15684C0;
        if (kVar != null) {
            return kVar.r0().b(i7);
        }
        o.h("AppLovinPrivacySettings", "AppLovinPrivacySettings.getPurposeConsentStatus(...) called when AppLovin MAX SDK is not initialized yet");
        return null;
    }

    public static Boolean getSpecialFeatureOptInStatus(int i7) {
        k kVar = k.f15684C0;
        if (kVar != null) {
            return kVar.r0().c(i7);
        }
        o.h("AppLovinPrivacySettings", "AppLovinPrivacySettings.getSpecialFeatureOptInStatus(...) called when AppLovin MAX SDK is not initialized yet");
        return null;
    }

    public static Boolean getTcfVendorConsentStatus(int i7) {
        k kVar = k.f15684C0;
        if (kVar != null) {
            return kVar.r0().d(i7);
        }
        o.h("AppLovinPrivacySettings", "AppLovinPrivacySettings.getTcfVendorConsentStatus(...) called when AppLovin MAX SDK is not initialized yet");
        return null;
    }

    public static boolean hasUserConsent() {
        return hasUserConsent(k.o());
    }

    public static boolean isDoNotSell() {
        return isDoNotSell(k.o());
    }

    public static boolean isDoNotSellSet() {
        return isDoNotSellSet(k.o());
    }

    public static boolean isUserConsentSet() {
        return isUserConsentSet(k.o());
    }

    public static void setDoNotSell(boolean z3) {
        setDoNotSell(z3, k.o());
    }

    public static void setHasUserConsent(boolean z3) {
        setHasUserConsent(z3, k.o());
    }

    @Deprecated
    public static boolean hasUserConsent(Context context) {
        Boolean boolB = AbstractC1106l0.b().b(context);
        if (boolB != null) {
            return boolB.booleanValue();
        }
        return false;
    }

    @Deprecated
    public static boolean isDoNotSell(Context context) {
        Boolean boolB = AbstractC1106l0.a().b(context);
        if (boolB != null) {
            return boolB.booleanValue();
        }
        return false;
    }

    @Deprecated
    public static boolean isDoNotSellSet(Context context) {
        return AbstractC1106l0.a().b(context) != null;
    }

    @Deprecated
    public static boolean isUserConsentSet(Context context) {
        return AbstractC1106l0.b().b(context) != null;
    }

    @Deprecated
    public static void setDoNotSell(boolean z3, Context context) {
        o.g("AppLovinPrivacySettings", "setDoNotSell()");
        if (AbstractC1106l0.a(z3, context)) {
            AppLovinSdk.getInstance(context).reinitialize(null, Boolean.valueOf(z3));
        }
    }

    @Deprecated
    public static void setHasUserConsent(boolean z3, Context context) {
        o.g("AppLovinPrivacySettings", "setHasUserConsent()");
        if (AbstractC1106l0.b(z3, context)) {
            AppLovinSdk.getInstance(context).reinitialize(Boolean.valueOf(z3), null);
        }
    }
}
