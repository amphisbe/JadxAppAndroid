package com.android.billingclient.api;

/* JADX INFO: loaded from: classes.dex */
public final class AccountIdentifiers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12589b;

    public AccountIdentifiers(String str, String str2) {
        this.f12588a = str;
        this.f12589b = str2;
    }

    public String getObfuscatedAccountId() {
        return this.f12588a;
    }

    public String getObfuscatedProfileId() {
        return this.f12589b;
    }
}
