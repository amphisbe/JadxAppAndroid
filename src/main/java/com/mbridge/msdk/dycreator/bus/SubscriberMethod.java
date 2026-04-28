package com.mbridge.msdk.dycreator.bus;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
final class SubscriberMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Method f24931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f24932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class<?> f24933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f24934d;

    public SubscriberMethod(Method method, ThreadMode threadMode, Class<?> cls) {
        this.f24931a = method;
        this.f24932b = threadMode;
        this.f24933c = cls;
    }

    private synchronized void a() {
        if (this.f24934d == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f24931a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f24931a.getName());
            sb2.append('(');
            sb2.append(this.f24933c.getName());
            this.f24934d = sb2.toString();
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SubscriberMethod)) {
            return false;
        }
        a();
        return this.f24934d.equals(((SubscriberMethod) obj).f24934d);
    }

    public int hashCode() {
        return this.f24931a.hashCode();
    }
}
