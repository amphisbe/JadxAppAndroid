package com.mbridge.msdk.dycreator.viewobserver;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends com.mbridge.msdk.dycreator.observable.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Object> f25061a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ConcurrentHashMap<Integer, Object> f25062b = new ConcurrentHashMap<>();

    public synchronized void a(Object obj, int i7) {
        if (obj != null) {
            ConcurrentHashMap<Integer, Object> concurrentHashMap = this.f25062b;
            if (concurrentHashMap != null && !concurrentHashMap.containsValue(obj)) {
                this.f25062b.put(Integer.valueOf(i7), obj);
            }
        }
    }

    public synchronized void a() {
        this.f25062b.clear();
    }
}
