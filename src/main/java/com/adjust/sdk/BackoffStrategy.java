package com.adjust.sdk;

import com.kuaishou.weapon.p0.bg;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.signals.SignalManager;

/* JADX INFO: loaded from: classes.dex */
public enum BackoffStrategy {
    LONG_WAIT(1, UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, SignalManager.TWENTY_FOUR_HOURS_MILLIS, 0.5d, 1.0d),
    SHORT_WAIT(1, 200, bg.f21111s, 0.5d, 1.0d),
    TEST_WAIT(1, 200, 1000, 0.5d, 1.0d),
    NO_WAIT(100, 1, 1000, 1.0d, 1.0d);

    double maxRange;
    long maxWait;
    long milliSecondMultiplier;
    double minRange;
    int minRetries;

    BackoffStrategy(int i7, long j, long j9, double d9, double d10) {
        this.minRetries = i7;
        this.milliSecondMultiplier = j;
        this.maxWait = j9;
        this.minRange = d9;
        this.maxRange = d10;
    }
}
