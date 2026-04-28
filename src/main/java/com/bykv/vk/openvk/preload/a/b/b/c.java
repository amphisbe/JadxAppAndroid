package com.bykv.vk.openvk.preload.a.b.b;

import com.bykv.vk.openvk.preload.a.j;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
final class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Class f16785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f16786b = b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Field f16787c = c();

    private boolean b(AccessibleObject accessibleObject) {
        if (this.f16786b == null || this.f16787c == null) {
            return false;
        }
        try {
            Long l9 = (Long) f16785a.getMethod("objectFieldOffset", Field.class).invoke(this.f16786b, this.f16787c);
            l9.longValue();
            f16785a.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f16786b, accessibleObject, l9, Boolean.TRUE);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static Field c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.b.b.b
    public final void a(AccessibleObject accessibleObject) {
        if (b(accessibleObject)) {
            return;
        }
        try {
            accessibleObject.setAccessible(true);
        } catch (SecurityException e2) {
            throw new j("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e2);
        }
    }

    private static Object b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f16785a = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
