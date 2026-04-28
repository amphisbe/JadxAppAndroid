package com.applovin.impl.sdk;

import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f15928a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f15929b = new Object();

    public void a(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f15929b) {
            try {
                if (b() <= 25) {
                    this.f15928a.offer(appLovinAdImpl);
                } else {
                    o.h("AppLovinSdk", "Maximum queue capacity reached - discarding ad...");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int b() {
        int size;
        synchronized (this.f15929b) {
            size = this.f15928a.size();
        }
        return size;
    }

    public boolean c() {
        boolean z3;
        synchronized (this.f15929b) {
            z3 = b() == 0;
        }
        return z3;
    }

    public AppLovinAdImpl d() {
        AppLovinAdImpl appLovinAdImpl;
        synchronized (this.f15929b) {
            appLovinAdImpl = (AppLovinAdImpl) this.f15928a.peek();
        }
        return appLovinAdImpl;
    }

    public void b(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f15929b) {
            this.f15928a.remove(appLovinAdImpl);
        }
    }

    public AppLovinAdImpl a() {
        AppLovinAdImpl appLovinAdImpl;
        synchronized (this.f15929b) {
            try {
                appLovinAdImpl = !c() ? (AppLovinAdImpl) this.f15928a.poll() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return appLovinAdImpl;
    }
}
