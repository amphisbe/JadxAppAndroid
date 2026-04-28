package com.hjq.gson.factory.constructor;

import c7.m;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class SetConstructor implements m {
    private static final SetConstructor INSTANCE = new SetConstructor();

    public static <T extends m> T getInstance() {
        return INSTANCE;
    }

    @Override // c7.m
    public Set<?> construct() {
        return new LinkedHashSet();
    }
}
