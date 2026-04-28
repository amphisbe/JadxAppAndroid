package com.facebook.internal;

import java.util.Arrays;
import java.util.EnumSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public enum I {
    /* JADX INFO: Fake field, exist only in values array */
    None(0),
    Enabled(1),
    RequireConfirm(2);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumSet f19634b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19638a;

    static {
        EnumSet enumSetAllOf = EnumSet.allOf(I.class);
        Intrinsics.checkNotNullExpressionValue(enumSetAllOf, "allOf(SmartLoginOption::class.java)");
        f19634b = enumSetAllOf;
    }

    I(long j) {
        this.f19638a = j;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static I[] valuesCustom() {
        return (I[]) Arrays.copyOf(values(), 3);
    }
}
