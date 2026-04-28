package com.bytedance.sdk.component.ys.pc.JXf.ZAy;

import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class JXf<K, V> {
    private final LinkedHashMap<K, SoftReference<V>> ZAy = new LinkedHashMap<>(0, 0.75f, true);
    private int ed;

    public JXf(int i7) {
        this.ed = i7;
    }

    public synchronized V ZAy(K k) {
        V v10 = null;
        if (k == null) {
            return null;
        }
        if (this.ed <= 0) {
            return null;
        }
        SoftReference<V> softReference = this.ZAy.get(k);
        if (softReference != null) {
            v10 = softReference.get();
            if (v10 != null) {
                return v10;
            }
            this.ZAy.remove(k);
        }
        return v10;
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxCount=%d,size=%d]", Integer.valueOf(this.ed), Integer.valueOf(this.ZAy.size()));
    }

    public synchronized void ZAy(K k, V v10) {
        if (this.ed <= 0) {
            return;
        }
        if (k == null || v10 == null) {
            return;
        }
        this.ZAy.put(k, new SoftReference<>(v10));
        int size = this.ZAy.size();
        int i7 = this.ed;
        if (size > i7) {
            ZAy((int) (((double) i7) * 0.7d));
        }
    }

    public synchronized void ZAy(int i7) {
        int size = this.ZAy.size() - i7;
        if (size > 0) {
            Iterator<Map.Entry<K, SoftReference<V>>> it = this.ZAy.entrySet().iterator();
            for (int i9 = 0; i9 < size; i9++) {
                it.next();
                it.remove();
            }
        }
        if (i7 == 0) {
            return;
        }
        Iterator<Map.Entry<K, SoftReference<V>>> it2 = this.ZAy.entrySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().getValue().get() == null) {
                it2.remove();
            }
        }
    }
}
