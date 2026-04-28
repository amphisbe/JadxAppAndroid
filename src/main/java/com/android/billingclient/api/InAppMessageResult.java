package com.android.billingclient.api;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class InAppMessageResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12640b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface InAppMessageResponseCode {
        public static final int NO_ACTION_NEEDED = 0;
        public static final int SUBSCRIPTION_STATUS_UPDATED = 1;
    }

    public InAppMessageResult(int i7, String str) {
        this.f12639a = i7;
        this.f12640b = str;
    }

    public String getPurchaseToken() {
        return this.f12640b;
    }

    public int getResponseCode() {
        return this.f12639a;
    }
}
