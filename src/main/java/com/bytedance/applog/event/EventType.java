package com.bytedance.applog.event;

/* JADX INFO: loaded from: classes.dex */
public class EventType {
    public static final int EVENT_ALL = Integer.MAX_VALUE;
    public static final int EVENT_CLICK = 8;
    public static final int EVENT_PAGE = 4;
    public static final int EVENT_PROFILE = 2;
    public static final int USER_EVENT = 1;

    public static boolean a(int i7, int i9) {
        return (i7 & i9) != 0;
    }
}
