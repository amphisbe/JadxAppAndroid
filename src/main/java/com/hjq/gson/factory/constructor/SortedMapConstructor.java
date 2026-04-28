package com.hjq.gson.factory.constructor;

import c7.m;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class SortedMapConstructor implements m {
    private static final SortedMapConstructor INSTANCE = new SortedMapConstructor();

    public static <T extends m> T getInstance() {
        return INSTANCE;
    }

    @Override // c7.m
    public SortedMap<?, ?> construct() {
        return new TreeMap();
    }
}
