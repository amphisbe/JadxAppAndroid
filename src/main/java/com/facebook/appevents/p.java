package com.facebook.appevents;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f19539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f19540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f19541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p[] f19542d;

    static {
        p pVar = new p("SUCCESS", 0);
        f19539a = pVar;
        p pVar2 = new p("SERVER_ERROR", 1);
        f19540b = pVar2;
        p pVar3 = new p("NO_CONNECTIVITY", 2);
        f19541c = pVar3;
        f19542d = new p[]{pVar, pVar2, pVar3, new p("UNKNOWN_ERROR", 3)};
    }

    public static p valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (p) Enum.valueOf(p.class, value);
    }

    public static p[] values() {
        return (p[]) Arrays.copyOf(f19542d, 4);
    }
}
