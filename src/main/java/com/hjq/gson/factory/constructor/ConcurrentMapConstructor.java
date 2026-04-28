package com.hjq.gson.factory.constructor;

import c7.m;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
public final class ConcurrentMapConstructor implements m {
    private static final ConcurrentMapConstructor INSTANCE = new ConcurrentMapConstructor();

    public static <T extends m> T getInstance() {
        return INSTANCE;
    }

    @Override // c7.m
    public ConcurrentMap<?, ?> construct() {
        return new ConcurrentHashMap();
    }
}
