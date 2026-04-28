package com.facebook.appevents;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f19534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f19535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f19536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f19537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ o[] f19538e;

    static {
        o oVar = new o("EXPLICIT", 0);
        f19534a = oVar;
        o oVar2 = new o("TIMER", 1);
        f19535b = oVar2;
        o oVar3 = new o("SESSION_CHANGE", 2);
        o oVar4 = new o("PERSISTED_EVENTS", 3);
        o oVar5 = new o("EVENT_THRESHOLD", 4);
        f19536c = oVar5;
        o oVar6 = new o("EAGER_FLUSHING_EVENT", 5);
        f19537d = oVar6;
        f19538e = new o[]{oVar, oVar2, oVar3, oVar4, oVar5, oVar6};
    }

    public static o valueOf(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (o) Enum.valueOf(o.class, value);
    }

    public static o[] values() {
        return (o[]) Arrays.copyOf(f19538e, 6);
    }
}
