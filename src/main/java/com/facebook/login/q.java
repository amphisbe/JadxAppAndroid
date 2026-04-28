package com.facebook.login;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public enum q {
    NATIVE_WITH_FALLBACK(true, true, true, false, true, true),
    /* JADX INFO: Fake field, exist only in values array */
    NATIVE_ONLY(true, true, false, false, false, true),
    /* JADX INFO: Fake field, exist only in values array */
    KATANA_ONLY(false, true, false, false, false, false),
    /* JADX INFO: Fake field, exist only in values array */
    WEB_ONLY(false, false, true, false, true, false),
    /* JADX INFO: Fake field, exist only in values array */
    DIALOG_ONLY(false, true, true, false, true, true),
    /* JADX INFO: Fake field, exist only in values array */
    DEVICE_AUTH(false, false, false, true, false, false);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19881f;

    q(boolean z3, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f19876a = z3;
        this.f19877b = z7;
        this.f19878c = z10;
        this.f19879d = z11;
        this.f19880e = z12;
        this.f19881f = z13;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static q[] valuesCustom() {
        return (q[]) Arrays.copyOf(values(), 6);
    }
}
