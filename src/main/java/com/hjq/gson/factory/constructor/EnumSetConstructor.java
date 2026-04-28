package com.hjq.gson.factory.constructor;

import c7.m;
import com.google.gson.t;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes3.dex */
public final class EnumSetConstructor<T> implements m {
    private final Type mType;

    public EnumSetConstructor(Type type) {
        this.mType = type;
    }

    @Override // c7.m
    public T construct() {
        Type type = this.mType;
        if (!(type instanceof ParameterizedType)) {
            throw new t("Invalid EnumSet type: " + this.mType.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return (T) EnumSet.noneOf((Class) type2);
        }
        throw new t("Invalid EnumSet type: " + this.mType);
    }
}
