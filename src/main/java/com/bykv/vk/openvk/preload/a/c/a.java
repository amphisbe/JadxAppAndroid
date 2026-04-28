package com.bykv.vk.openvk.preload.a.c;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<? super T> f16831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Type f16832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16833c;

    public a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        Type typeA = com.bykv.vk.openvk.preload.a.b.a.a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        this.f16832b = typeA;
        this.f16831a = (Class<? super T>) com.bykv.vk.openvk.preload.a.b.a.b(typeA);
        this.f16833c = this.f16832b.hashCode();
    }

    public final Class<? super T> a() {
        return this.f16831a;
    }

    public final Type b() {
        return this.f16832b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && com.bykv.vk.openvk.preload.a.b.a.a(this.f16832b, ((a) obj).f16832b);
    }

    public final int hashCode() {
        return this.f16833c;
    }

    public final String toString() {
        return com.bykv.vk.openvk.preload.a.b.a.c(this.f16832b);
    }

    public static a<?> a(Type type) {
        return new a<>(type);
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls);
    }

    private a(Type type) {
        Type typeA = com.bykv.vk.openvk.preload.a.b.a.a((Type) com.bykv.vk.openvk.preload.falconx.a.a.a(type));
        this.f16832b = typeA;
        this.f16831a = (Class<? super T>) com.bykv.vk.openvk.preload.a.b.a.b(typeA);
        this.f16833c = this.f16832b.hashCode();
    }
}
