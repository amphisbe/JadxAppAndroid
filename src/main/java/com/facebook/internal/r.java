package com.facebook.internal;

import android.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public enum r {
    Unknown(-1),
    Core(0),
    AppEvents(65536),
    CodelessEvents(65792),
    CloudBridge(67584),
    RestrictiveDataFiltering(66048),
    AAM(66304),
    PrivacyProtection(66560),
    SuggestedEvents(66561),
    IntelligentIntegrity(66562),
    ModelRequest(66563),
    ProtectedMode(66564),
    MACARuleMatching(66565),
    BlocklistEvents(66566),
    FilterRedactedEvents(66567),
    FilterSensitiveParams(66568),
    EventDeactivation(66816),
    OnDeviceEventProcessing(67072),
    OnDevicePostInstallEventProcessing(67073),
    IapLogging(67328),
    IapLoggingLib2(67329),
    Instrument(131072),
    CrashReport(131328),
    CrashShield(131329),
    ThreadCheck(131330),
    ErrorReport(131584),
    AnrReport(131840),
    Monitoring(196608),
    ServiceUpdateCompliance(196864),
    /* JADX INFO: Fake field, exist only in values array */
    Login(262144),
    /* JADX INFO: Fake field, exist only in values array */
    Elora(327680),
    /* JADX INFO: Fake field, exist only in values array */
    Login(16777216),
    ChromeCustomTabsPrefetching(R.attr.theme),
    IgnoreAppSwitchToLoggedOut(R.id.background),
    BypassAppSwitch(R.style.Animation),
    /* JADX INFO: Fake field, exist only in values array */
    Share(33554432);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19735a;

    r(int i7) {
        this.f19735a = i7;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static r[] valuesCustom() {
        return (r[]) Arrays.copyOf(values(), 36);
    }

    @Override // java.lang.Enum
    public final String toString() {
        switch (ordinal()) {
            case 1:
                return "CoreKit";
            case 2:
                return "AppEvents";
            case 3:
                return "CodelessEvents";
            case 4:
                return "AppEventsCloudbridge";
            case 5:
                return "RestrictiveDataFiltering";
            case 6:
                return "AAM";
            case 7:
                return "PrivacyProtection";
            case 8:
                return "SuggestedEvents";
            case 9:
                return "IntelligentIntegrity";
            case 10:
                return "ModelRequest";
            case 11:
                return "ProtectedMode";
            case 12:
                return "MACARuleMatching";
            case 13:
                return "BlocklistEvents";
            case 14:
                return "FilterRedactedEvents";
            case 15:
                return "FilterSensitiveParams";
            case 16:
                return "EventDeactivation";
            case 17:
                return "OnDeviceEventProcessing";
            case 18:
                return "OnDevicePostInstallEventProcessing";
            case 19:
                return "IAPLogging";
            case 20:
                return "IAPLoggingLib2";
            case 21:
                return "Instrument";
            case 22:
                return "CrashReport";
            case 23:
                return "CrashShield";
            case 24:
                return "ThreadCheck";
            case 25:
                return "ErrorReport";
            case 26:
                return "AnrReport";
            case 27:
                return "Monitoring";
            case 28:
                return "ServiceUpdateCompliance";
            case 29:
                return "Megatron";
            case 30:
                return "Elora";
            case 31:
                return "LoginKit";
            case 32:
                return "ChromeCustomTabsPrefetching";
            case 33:
                return "IgnoreAppSwitchToLoggedOut";
            case 34:
                return "BypassAppSwitch";
            case 35:
                return "ShareKit";
            default:
                return "unknown";
        }
    }
}
