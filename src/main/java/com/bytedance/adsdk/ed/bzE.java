package com.bytedance.adsdk.ed;

import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class bzE<K, V> {
    private int CjQ;
    private int HFI;
    private int JXf;
    private final LinkedHashMap<K, V> ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f17187pc;
    private int qQ;
    private int ys;

    public bzE(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.JXf = i7;
        this.ZAy = new LinkedHashMap<>(0, 0.75f, true);
    }

    private int JXf(K k, V v10) {
        int iEd = ed(k, v10);
        if (iEd >= 0) {
            return iEd;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v10);
    }

    public final V ZAy(K k) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                V v10 = this.ZAy.get(k);
                if (v10 != null) {
                    this.qQ++;
                    return v10;
                }
                this.CjQ++;
                V vEd = ed(k);
                if (vEd == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.ys++;
                        vPut = this.ZAy.put(k, vEd);
                        if (vPut != null) {
                            this.ZAy.put(k, vPut);
                        } else {
                            this.ed += JXf(k, vEd);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (vPut != null) {
                    return vPut;
                }
                ZAy(this.JXf);
                return vEd;
            } finally {
            }
        }
    }

    public int ed(K k, V v10) {
        return 1;
    }

    public final synchronized String toString() {
        int i7;
        try {
            int i9 = this.qQ;
            int i10 = this.CjQ + i9;
            i7 = i10 != 0 ? (i9 * 100) / i10 : 0;
            Locale locale = Locale.US;
        } catch (Throwable th) {
            throw th;
        }
        return "LruCache[maxSize=" + this.JXf + ",hits=" + this.qQ + ",misses=" + this.CjQ + ",hitRate=" + i7 + "%]";
    }

    public V ed(K k) {
        return null;
    }

    public final V ZAy(K k, V v10) {
        V vPut;
        if (k != null && v10 != null) {
            synchronized (this) {
                try {
                    this.f17187pc++;
                    this.ed += JXf(k, v10);
                    vPut = this.ZAy.put(k, v10);
                    if (vPut != null) {
                        this.ed -= JXf(k, vPut);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ZAy(this.JXf);
            return vPut;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.ed     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L51
            java.util.LinkedHashMap<K, V> r0 = r3.ZAy     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r3.ed     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L51
            goto L14
        L12:
            r4 = move-exception
            goto L70
        L14:
            int r0 = r3.ed     // Catch: java.lang.Throwable -> L12
            if (r0 <= r4) goto L4f
            java.util.LinkedHashMap<K, V> r0 = r3.ZAy     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L4f
        L21:
            java.util.LinkedHashMap<K, V> r0 = r3.ZAy     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, V> r2 = r3.ZAy     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            int r2 = r3.ed     // Catch: java.lang.Throwable -> L12
            int r0 = r3.JXf(r1, r0)     // Catch: java.lang.Throwable -> L12
            int r2 = r2 - r0
            r3.ed = r2     // Catch: java.lang.Throwable -> L12
            int r0 = r3.HFI     // Catch: java.lang.Throwable -> L12
            int r0 = r0 + 1
            r3.HFI = r0     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L0
        L4f:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L51:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.Class r1 = r3.getClass()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r4     // Catch: java.lang.Throwable -> L12
        L70:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ed.bzE.ZAy(int):void");
    }
}
