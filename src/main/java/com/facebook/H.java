package com.facebook;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f19423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H f19424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final H f19425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final H f19426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final H f19427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final H f19428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final H f19429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ H[] f19430h;

    static {
        H h9 = new H("REQUESTS", 0);
        f19423a = h9;
        H h10 = new H("INCLUDE_ACCESS_TOKENS", 1);
        f19424b = h10;
        H h11 = new H("INCLUDE_RAW_RESPONSES", 2);
        f19425c = h11;
        H h12 = new H("CACHE", 3);
        H h13 = new H("APP_EVENTS", 4);
        f19426d = h13;
        H h14 = new H("DEVELOPER_ERRORS", 5);
        f19427e = h14;
        H h15 = new H("GRAPH_API_DEBUG_WARNING", 6);
        f19428f = h15;
        H h16 = new H("GRAPH_API_DEBUG_INFO", 7);
        f19429g = h16;
        f19430h = new H[]{h9, h10, h11, h12, h13, h14, h15, h16};
    }

    public static H valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (H) Enum.valueOf(H.class, value);
    }

    public static H[] values() {
        return (H[]) Arrays.copyOf(f19430h, 8);
    }
}
