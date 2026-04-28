package com.hjq.gson.factory.constructor;

import c7.m;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
public final class QueueConstructor implements m {
    private static final QueueConstructor INSTANCE = new QueueConstructor();

    public static <T extends m> T getInstance() {
        return INSTANCE;
    }

    @Override // c7.m
    public Queue<?> construct() {
        return new ArrayDeque();
    }
}
