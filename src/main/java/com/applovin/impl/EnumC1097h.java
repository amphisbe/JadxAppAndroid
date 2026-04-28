package com.applovin.impl;

import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;

/* JADX INFO: renamed from: com.applovin.impl.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1097h {
    PUBLISHER_INITIATED("publisher_initiated"),
    SEQUENTIAL_OR_PRECACHE("sequential_or_precache"),
    REFRESH(ToolBar.REFRESH),
    EXPONENTIAL_RETRY("exponential_retry"),
    EXPIRED("expired"),
    NATIVE_AD_PLACER("native_ad_placer");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14035a;

    EnumC1097h(String str) {
        this.f14035a = str;
    }

    public String b() {
        return this.f14035a;
    }
}
