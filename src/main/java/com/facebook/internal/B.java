package com.facebook.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public enum B {
    /* JADX INFO: Fake field, exist only in values array */
    ContextChoose("context_choose"),
    /* JADX INFO: Fake field, exist only in values array */
    JoinTournament("join_tournament");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19619a;

    B(String str) {
        this.f19619a = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static B[] valuesCustom() {
        return (B[]) Arrays.copyOf(values(), 2);
    }
}
