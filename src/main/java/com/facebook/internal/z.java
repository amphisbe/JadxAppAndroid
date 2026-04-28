package com.facebook.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f19769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f19770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f19771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f19772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ z[] f19773e;

    static {
        z zVar = new z("NOT_LOADED", 0);
        f19769a = zVar;
        z zVar2 = new z("LOADING", 1);
        f19770b = zVar2;
        z zVar3 = new z("SUCCESS", 2);
        f19771c = zVar3;
        z zVar4 = new z("ERROR", 3);
        f19772d = zVar4;
        f19773e = new z[]{zVar, zVar2, zVar3, zVar4};
    }

    public static z valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (z) Enum.valueOf(z.class, value);
    }

    public static z[] values() {
        return (z[]) Arrays.copyOf(f19773e, 4);
    }
}
