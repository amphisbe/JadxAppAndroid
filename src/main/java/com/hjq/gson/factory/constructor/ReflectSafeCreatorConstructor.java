package com.hjq.gson.factory.constructor;

import c7.m;
import c7.u;
import com.google.gson.o;

/* JADX INFO: loaded from: classes3.dex */
public final class ReflectSafeCreatorConstructor<T> implements m {
    private final m mKotlinDataClassDefaultValueConstructor;
    private final Class<? super T> mRawType;

    public ReflectSafeCreatorConstructor(MainConstructor mainConstructor, o oVar, Class<? super T> cls) {
        this.mRawType = cls;
        this.mKotlinDataClassDefaultValueConstructor = new KotlinDataClassDefaultValueConstructor(mainConstructor, oVar, cls);
    }

    @Override // c7.m
    public T construct() {
        T t10 = (T) this.mKotlinDataClassDefaultValueConstructor.construct();
        if (t10 != null) {
            return t10;
        }
        try {
            return (T) u.f12219a.a(this.mRawType);
        } catch (Exception e2) {
            throw new RuntimeException("Unable to create instance of " + this.mRawType + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e2);
        }
    }
}
