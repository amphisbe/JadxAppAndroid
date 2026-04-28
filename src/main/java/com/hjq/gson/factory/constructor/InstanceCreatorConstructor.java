package com.hjq.gson.factory.constructor;

import c7.m;
import com.google.gson.q;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public final class InstanceCreatorConstructor<T> implements m {
    private final q mInstanceCreator;
    private final Type mType;

    public InstanceCreatorConstructor(q qVar, Type type) {
        this.mType = type;
    }

    @Override // c7.m
    public T construct() {
        throw null;
    }
}
