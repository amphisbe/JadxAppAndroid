package com.hjq.gson.factory.constructor;

import c7.m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ListConstructor implements m {
    private static final ListConstructor INSTANCE = new ListConstructor();

    public static <T extends m> T getInstance() {
        return INSTANCE;
    }

    @Override // c7.m
    public List<?> construct() {
        return new ArrayList();
    }
}
