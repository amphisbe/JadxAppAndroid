package com.bytedance.applog.event;

/* JADX INFO: loaded from: classes.dex */
public class AutoTrackEventType {
    public static final int ALL = Integer.MAX_VALUE;
    public static final int CLICK = 4;
    public static final int PAGE = 2;
    public static final int PAGE_LEAVE = 8;

    public static boolean a(int i7, int i9) {
        return (i7 & i9) != 0;
    }
}
