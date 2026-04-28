package com.kwai.network.a;

import android.graphics.Bitmap;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class ta implements ra {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap<String, ga> f23295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23297c;

    public ta(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f23296b = i7;
        this.f23295a = new LinkedHashMap<>(0, 0.75f, true);
    }

    @Override // com.kwai.network.a.ra
    public final ga a(String str) {
        ga gaVar;
        C3139f.a(str, "key");
        synchronized (this) {
            gaVar = this.f23295a.get(str);
        }
        return gaVar;
    }

    @Override // com.kwai.network.a.ra
    public final ga b(String str) {
        ga gaVarRemove;
        C3139f.a(str, "key");
        synchronized (this) {
            try {
                gaVarRemove = this.f23295a.remove(str);
                if (gaVarRemove != null) {
                    this.f23297c -= a(gaVarRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gaVarRemove;
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxSize=%d]", Integer.valueOf(this.f23296b));
    }

    @Override // com.kwai.network.a.ra
    public Collection<String> a() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f23295a.keySet());
        }
        return hashSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.f23297c     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L52
            java.util.LinkedHashMap<java.lang.String, com.kwai.network.a.ga> r0 = r3.f23295a     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r3.f23297c     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L52
            goto L14
        L12:
            r4 = move-exception
            goto L71
        L14:
            int r0 = r3.f23297c     // Catch: java.lang.Throwable -> L12
            if (r0 <= r4) goto L50
            java.util.LinkedHashMap<java.lang.String, com.kwai.network.a.ga> r0 = r3.f23295a     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L50
        L21:
            java.util.LinkedHashMap<java.lang.String, com.kwai.network.a.ga> r0 = r3.f23295a     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L34
            goto L50
        L34:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            com.kwai.network.a.ga r0 = (com.kwai.network.a.ga) r0     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<java.lang.String, com.kwai.network.a.ga> r2 = r3.f23295a     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            int r1 = r3.f23297c     // Catch: java.lang.Throwable -> L12
            int r0 = r3.a(r0)     // Catch: java.lang.Throwable -> L12
            int r1 = r1 - r0
            r3.f23297c = r1     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L0
        L50:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L52:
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
        L71:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.ta.a(int):void");
    }

    @Override // com.kwai.network.a.ra
    public final boolean a(String str, ga gaVar) {
        C3139f.a(str, "key");
        C3139f.a(gaVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        synchronized (this) {
            try {
                this.f23297c += a(gaVar);
                ga gaVarPut = this.f23295a.put(str, gaVar);
                if (gaVarPut != null) {
                    this.f23297c -= a(gaVarPut);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a(this.f23296b);
        return true;
    }

    public final int a(ga gaVar) {
        Bitmap bitmap = gaVar.f22155a;
        if (bitmap == null) {
            return 0;
        }
        return gaVar.f22155a.getHeight() * bitmap.getRowBytes();
    }
}
