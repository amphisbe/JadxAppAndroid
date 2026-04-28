package com.bykv.vk.openvk.preload.a.b.b;

import com.bykv.vk.openvk.preload.a.b.d;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f16784a;

    static {
        f16784a = d.a() < 9 ? new a() : new c();
    }

    public static b a() {
        return f16784a;
    }

    public abstract void a(AccessibleObject accessibleObject);
}
