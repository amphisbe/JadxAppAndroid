package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.core.Factory;

/* JADX INFO: renamed from: com.kwai.network.a.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3142i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class<? extends T> f22322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Factory<? extends T> f22323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22324c;

    public C3142i(Class<? extends T> cls, Factory<? extends T> factory, int i7) {
        if (cls == null || factory == null) {
            throw new IllegalArgumentException("class or factory is null");
        }
        this.f22322a = cls;
        this.f22323b = factory;
        this.f22324c = i7;
    }

    public synchronized T a() {
        T tNewInstance;
        T factory = this.f22323b.getInstance();
        tNewInstance = null;
        if (factory == null) {
            Class<? extends T> cls = this.f22322a;
            factory = cls != null ? (T) k.a(cls) : null;
        }
        if (factory == null) {
            try {
                Class<? extends T> cls2 = this.f22322a;
                if (cls2 != null) {
                    tNewInstance = cls2.newInstance();
                }
            } catch (IllegalAccessException | InstantiationException e2) {
                e2.printStackTrace();
                tNewInstance = factory;
            }
        } else {
            tNewInstance = factory;
        }
        return tNewInstance;
    }
}
