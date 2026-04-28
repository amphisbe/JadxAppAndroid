package com.facebook.login;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public enum D {
    FACEBOOK("facebook"),
    INSTAGRAM("instagram");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19798a;

    D(String str) {
        this.f19798a = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static D[] valuesCustom() {
        return (D[]) Arrays.copyOf(values(), 2);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f19798a;
    }
}
