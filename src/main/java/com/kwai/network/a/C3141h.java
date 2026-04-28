package com.kwai.network.a;

import java.util.Map;

/* JADX INFO: renamed from: com.kwai.network.a.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3141h<Base> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3143j<Base> f22223a;

    public C3141h(Map<Class<? extends Base>, C3142i<? extends Base>> map) {
        this.f22223a = new C3143j<>(map);
    }

    public boolean a(Class<? extends Base> cls, C3142i<? extends Base> c3142i) {
        C3142i<? extends Base> c3142i2;
        C3143j<Base> c3143j = this.f22223a;
        c3143j.getClass();
        return c3142i != null && ((c3142i2 = c3143j.f22386a.get(cls)) == null || c3142i2.f22324c <= c3142i.f22324c) && c3143j.f22386a.put(cls, c3142i) != null;
    }
}
