package com.facebook.appevents;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f19519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f19520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ j[] f19521c;

    static {
        j jVar = new j("AUTO", 0);
        f19519a = jVar;
        j jVar2 = new j("EXPLICIT_ONLY", 1);
        f19520b = jVar2;
        f19521c = new j[]{jVar, jVar2};
    }

    public static j valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (j) Enum.valueOf(j.class, value);
    }

    public static j[] values() {
        return (j[]) Arrays.copyOf(f19521c, 2);
    }
}
