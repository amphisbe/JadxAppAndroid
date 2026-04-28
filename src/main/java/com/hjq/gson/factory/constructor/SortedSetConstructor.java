package com.hjq.gson.factory.constructor;

import c7.m;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class SortedSetConstructor implements m {
    private static final SortedSetConstructor INSTANCE = new SortedSetConstructor();

    public static <T extends m> T getInstance() {
        return INSTANCE;
    }

    @Override // c7.m
    public SortedSet<?> construct() {
        return new TreeSet();
    }
}
