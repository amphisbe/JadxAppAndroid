package com.bytedance.sdk.component.ys.JXf.ZAy;

import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class JXf<K, V> {
    private int CjQ;
    private int HFI;
    private int JXf;
    private final LinkedHashMap<K, SoftReference<V>> ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18262pc;
    private int qQ;
    private int ys;

    public JXf(int i7) {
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
        V v10;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                SoftReference<V> softReference = this.ZAy.get(k);
                if (softReference != null) {
                    v10 = softReference.get();
                    if (v10 != null) {
                        this.qQ++;
                        return v10;
                    }
                    this.ZAy.remove(k);
                } else {
                    v10 = null;
                }
                this.CjQ++;
                V vEd = ed(k);
                if (vEd == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.ys++;
                        SoftReference<V> softReferencePut = this.ZAy.put(k, new SoftReference<>(vEd));
                        if (softReferencePut != null) {
                            v10 = softReferencePut.get();
                        }
                        if (v10 != null) {
                            this.ZAy.put(k, softReferencePut);
                        } else {
                            this.ed += JXf(k, vEd);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (v10 != null) {
                    return v10;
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
        int i9;
        try {
            i7 = this.qQ;
            i9 = this.CjQ + i7;
        } catch (Throwable th) {
            throw th;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.JXf), Integer.valueOf(this.qQ), Integer.valueOf(this.CjQ), Integer.valueOf(i9 != 0 ? (i7 * 100) / i9 : 0));
    }

    public V ed(K k) {
        return null;
    }

    public final V ZAy(K k, V v10) {
        V v11;
        if (k != null && v10 != null) {
            synchronized (this) {
                try {
                    this.f18262pc++;
                    this.ed += JXf(k, v10);
                    SoftReference<V> softReferencePut = this.ZAy.put(k, new SoftReference<>(v10));
                    if (softReferencePut != null) {
                        v11 = softReferencePut.get();
                        if (v11 != null) {
                            this.ed -= JXf(k, v11);
                        }
                    } else {
                        v11 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ZAy(this.JXf);
            return v11;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        android.util.Log.e("LruCache", "oom maybe occured, clear cache. size= " + r3.ed + ", maxSize: " + r4);
        r3.ed = 0;
        r3.ZAy.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        return;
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
            if (r0 < 0) goto L54
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r3.ZAy     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r3.ed     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            goto L54
        L12:
            r4 = move-exception
            goto L7b
        L14:
            int r0 = r3.ed     // Catch: java.lang.Throwable -> L12
            if (r0 > r4) goto L1a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L1a:
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r3.ZAy     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L2e
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L2e:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r2 = r3.ZAy     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L12
            int r2 = r3.ed     // Catch: java.lang.Throwable -> L12
            int r0 = r3.JXf(r1, r0)     // Catch: java.lang.Throwable -> L12
            int r2 = r2 - r0
            r3.ed = r2     // Catch: java.lang.Throwable -> L12
        L4c:
            int r0 = r3.HFI     // Catch: java.lang.Throwable -> L12
            int r0 = r0 + 1
            r3.HFI = r0     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L0
        L54:
            java.lang.String r0 = "LruCache"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = "oom maybe occured, clear cache. size= "
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L12
            int r2 = r3.ed     // Catch: java.lang.Throwable -> L12
            r1.append(r2)     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = ", maxSize: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L12
            r1.append(r4)     // Catch: java.lang.Throwable -> L12
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L12
            android.util.Log.e(r0, r4)     // Catch: java.lang.Throwable -> L12
            r4 = 0
            r3.ed = r4     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r4 = r3.ZAy     // Catch: java.lang.Throwable -> L12
            r4.clear()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L7b:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.ys.JXf.ZAy.JXf.ZAy(int):void");
    }
}
