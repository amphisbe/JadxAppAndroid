package com.facebook.login;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.login.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3020e {
    NONE(null),
    /* JADX INFO: Fake field, exist only in values array */
    ONLY_ME("only_me"),
    FRIENDS("friends"),
    /* JADX INFO: Fake field, exist only in values array */
    EVERYONE("everyone");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19829a;

    EnumC3020e(String str) {
        this.f19829a = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC3020e[] valuesCustom() {
        return (EnumC3020e[]) Arrays.copyOf(values(), 4);
    }
}
