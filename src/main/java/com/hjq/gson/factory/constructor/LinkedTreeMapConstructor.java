package com.hjq.gson.factory.constructor;

import c7.l;
import c7.m;

/* JADX INFO: loaded from: classes3.dex */
public final class LinkedTreeMapConstructor implements m {
    private static final LinkedTreeMapConstructor INSTANCE = new LinkedTreeMapConstructor();

    public static <T extends m> T getInstance() {
        return INSTANCE;
    }

    @Override // c7.m
    public l construct() {
        return new l(true);
    }
}
