package com.facebook.login;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.facebook.login.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3016a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3016a f19814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3016a f19815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC3016a[] f19816c;

    static {
        EnumC3016a enumC3016a = new EnumC3016a("S256", 0);
        f19814a = enumC3016a;
        EnumC3016a enumC3016a2 = new EnumC3016a("PLAIN", 1);
        f19815b = enumC3016a2;
        f19816c = new EnumC3016a[]{enumC3016a, enumC3016a2};
    }

    public static EnumC3016a valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (EnumC3016a) Enum.valueOf(EnumC3016a.class, value);
    }

    public static EnumC3016a[] values() {
        return (EnumC3016a[]) Arrays.copyOf(f19816c, 2);
    }
}
