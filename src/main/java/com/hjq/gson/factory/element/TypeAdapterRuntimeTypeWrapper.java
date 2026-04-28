package com.hjq.gson.factory.element;

import com.google.gson.H;
import com.google.gson.internal.bind.AbstractC3044m;
import com.google.gson.internal.bind.AbstractC3048q;
import com.google.gson.o;
import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes3.dex */
public class TypeAdapterRuntimeTypeWrapper<T> extends H {
    private final H mDelegate;
    private final o mGson;
    private final Type mType;

    public TypeAdapterRuntimeTypeWrapper(o oVar, H h9, Type type) {
        this.mGson = oVar;
        this.mDelegate = h9;
        this.mType = type;
    }

    private static Type getRuntimeTypeIfMoreSpecific(Type type, Object obj) {
        return obj != null ? ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type : type;
    }

    private static boolean isReflective(H h9) {
        H hA;
        while ((h9 instanceof AbstractC3048q) && (hA = ((AbstractC3048q) h9).a()) != h9) {
            h9 = hA;
        }
        return h9 instanceof AbstractC3044m;
    }

    @Override // com.google.gson.H
    public T read(C3517a c3517a) throws IOException {
        return (T) this.mDelegate.read(c3517a);
    }

    @Override // com.google.gson.H
    public void write(C3519c c3519c, T t10) throws IOException {
        H hD;
        Type runtimeTypeIfMoreSpecific = getRuntimeTypeIfMoreSpecific(this.mType, t10);
        if (runtimeTypeIfMoreSpecific != this.mType) {
            hD = this.mGson.d(new C3471a(runtimeTypeIfMoreSpecific));
            if ((hD instanceof AbstractC3044m) && !isReflective(this.mDelegate)) {
                hD = this.mDelegate;
            }
        } else {
            hD = this.mDelegate;
        }
        hD.write(c3519c, t10);
    }
}
