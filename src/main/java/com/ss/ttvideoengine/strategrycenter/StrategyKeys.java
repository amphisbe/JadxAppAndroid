package com.ss.ttvideoengine.strategrycenter;

/* JADX INFO: loaded from: classes4.dex */
public class StrategyKeys {
    public static int mInteractionBlockDurationNonPreloaded = 800;
    public static int mInteractionBlockDurationPreloaded = 400;

    public static void setIntValue(int i7, int i9) {
        if (i7 == 120) {
            mInteractionBlockDurationPreloaded = i9;
        } else {
            if (i7 != 121) {
                return;
            }
            mInteractionBlockDurationNonPreloaded = i9;
        }
    }
}
