package com.hjq.gson.factory.constructor;

import a.AbstractC0687a;
import c7.m;
import com.google.gson.o;
import e7.c;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class ReflectCreatorConstructor<T> implements m {
    private final Constructor<? super T> mConstructor;
    private final m mKotlinDataClassDefaultValueConstructor;

    public ReflectCreatorConstructor(MainConstructor mainConstructor, o oVar, Class<? super T> cls, Constructor<? super T> constructor) {
        this.mConstructor = constructor;
        this.mKotlinDataClassDefaultValueConstructor = new KotlinDataClassDefaultValueConstructor(mainConstructor, oVar, cls);
    }

    @Override // c7.m
    public T construct() {
        T t10 = (T) this.mKotlinDataClassDefaultValueConstructor.construct();
        if (t10 != null) {
            return t10;
        }
        try {
            return this.mConstructor.newInstance(null);
        } catch (IllegalAccessException e2) {
            AbstractC0687a abstractC0687a = c.f31467a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
        } catch (InstantiationException e10) {
            throw new RuntimeException("Failed to invoke constructor '" + c.b(this.mConstructor) + "' with no args", e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException("Failed to invoke constructor '" + c.b(this.mConstructor) + "' with no args", e11.getCause());
        }
    }
}
