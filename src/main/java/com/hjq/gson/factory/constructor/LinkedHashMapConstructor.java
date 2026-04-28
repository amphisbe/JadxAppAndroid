package com.hjq.gson.factory.constructor;

import c7.m;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class LinkedHashMapConstructor implements m {
    private static final LinkedHashMapConstructor INSTANCE = new LinkedHashMapConstructor();

    public static <T extends m> T getInstance() {
        return INSTANCE;
    }

    @Override // c7.m
    public LinkedHashMap<?, ?> construct() {
        return new LinkedHashMap<>();
    }
}
