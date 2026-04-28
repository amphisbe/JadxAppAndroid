package com.facebook;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f19938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f19939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f19940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ s[] f19941d;

    static {
        s sVar = new s("LOGIN_RECOVERABLE", 0);
        f19938a = sVar;
        s sVar2 = new s("OTHER", 1);
        f19939b = sVar2;
        s sVar3 = new s("TRANSIENT", 2);
        f19940c = sVar3;
        f19941d = new s[]{sVar, sVar2, sVar3};
    }

    public static s valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (s) Enum.valueOf(s.class, value);
    }

    public static s[] values() {
        return (s[]) Arrays.copyOf(f19941d, 3);
    }
}
