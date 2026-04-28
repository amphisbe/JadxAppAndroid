package com.facebook.login;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public enum s {
    SUCCESS("success"),
    CANCEL("cancel"),
    ERROR("error");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19902a;

    s(String str) {
        this.f19902a = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static s[] valuesCustom() {
        return (s[]) Arrays.copyOf(values(), 3);
    }
}
