package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f25964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f25965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f25966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f25967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile JSONObject f25968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile ConcurrentHashMap<String, Boolean> f25970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile ConcurrentHashMap<String, Integer> f25971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile ConcurrentHashMap<String, String> f25972i;
    private volatile com.mbridge.msdk.setting.g j;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final r0 f25973a = new r0();
    }

    public static r0 a() {
        return b.f25973a;
    }

    private static Integer b(String str, ConcurrentHashMap<String, Integer> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private static String c(String str, ConcurrentHashMap<String, String> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private ConcurrentHashMap<String, String> d() {
        synchronized (this.f25965b) {
            try {
                if (this.f25972i == null) {
                    this.f25972i = new ConcurrentHashMap<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f25972i;
    }

    private boolean e() {
        return this.j.D() == 1;
    }

    private r0() {
        this.f25964a = new Object();
        this.f25965b = new Object();
        this.f25966c = new Object();
        this.f25967d = new Object();
    }

    private int a(String str, String str2, int i7) {
        if (a(true)) {
            return i7;
        }
        try {
            String strOptString = this.f25968e.optString(str, "");
            if (TextUtils.isEmpty(strOptString)) {
                return i7;
            }
            String strA = j0.a(strOptString);
            return TextUtils.isEmpty(strA) ? i7 : new JSONObject(strA).optInt(str2, i7);
        } catch (Exception unused) {
            return i7;
        }
    }

    private ConcurrentHashMap<String, Integer> c() {
        synchronized (this.f25964a) {
            try {
                if (this.f25971h == null) {
                    this.f25971h = new ConcurrentHashMap<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f25971h;
    }

    public int b(String str, int i7) {
        Integer numValueOf;
        try {
            if (TextUtils.isEmpty(str)) {
                return i7;
            }
            ConcurrentHashMap<String, Integer> concurrentHashMapC = c();
            Integer numB = b(str, concurrentHashMapC);
            if (numB != null) {
                return numB.intValue();
            }
            try {
                numValueOf = Integer.valueOf(a(str, i7));
            } catch (Exception unused) {
                numValueOf = Integer.valueOf(i7);
            }
            concurrentHashMapC.put(str, numValueOf);
            return numValueOf.intValue();
        } catch (Exception unused2) {
            return i7;
        }
    }

    private int a(String str, int i7) {
        if (a(true)) {
            return i7;
        }
        try {
            return this.f25968e.optInt(str, i7);
        } catch (Exception unused) {
            return i7;
        }
    }

    public String b(String str, String str2, boolean z3) {
        String strA;
        String strC;
        try {
            if (TextUtils.isEmpty(str)) {
                return str2;
            }
            ConcurrentHashMap<String, String> concurrentHashMapD = d();
            if (z3 && (strC = c(str, concurrentHashMapD)) != null) {
                return strC;
            }
            try {
                strA = a(str, str2, z3);
            } catch (Exception unused) {
                strA = str2;
            }
            concurrentHashMapD.put(str, strA);
            return strA;
        } catch (Exception unused2) {
            return str2;
        }
    }

    private String a(String str, String str2, boolean z3) {
        if (a(z3)) {
            return str2;
        }
        try {
            return this.f25968e.optString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    public boolean a(String str, boolean z3) {
        try {
            return b(str, z3, true);
        } catch (Exception unused) {
            return z3;
        }
    }

    private static Boolean a(String str, ConcurrentHashMap<String, Boolean> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean a(String str, boolean z3, boolean z7) {
        if (a(z7)) {
            return z3;
        }
        try {
            return this.f25968e.optInt(str, z3 ? 1 : 0) != 0;
        } catch (Exception unused) {
            return z3;
        }
    }

    public int b(String str, String str2, int i7) {
        Integer numValueOf;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                String str3 = str + "_" + str2;
                ConcurrentHashMap<String, Integer> concurrentHashMapC = c();
                Integer numB = b(str3, concurrentHashMapC);
                if (numB != null) {
                    return numB.intValue();
                }
                try {
                    numValueOf = Integer.valueOf(a(str, str2, i7));
                } catch (Exception unused) {
                    numValueOf = Integer.valueOf(i7);
                }
                concurrentHashMapC.put(str3, numValueOf);
                return numValueOf.intValue();
            }
            return b(str2, i7);
        } catch (Exception unused2) {
            return i7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a A[Catch: all -> 0x0010, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:21:0x0046, B:23:0x004a, B:24:0x0052, B:12:0x0012, B:14:0x001a, B:16:0x002a, B:17:0x0036, B:20:0x0044), top: B:35:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(boolean r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f25967d
            monitor-enter(r0)
            com.mbridge.msdk.setting.g r1 = r2.j     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto L12
            boolean r1 = r2.e()     // Catch: java.lang.Throwable -> L10
            if (r1 != 0) goto L12
            if (r3 != 0) goto L46
            goto L12
        L10:
            r3 = move-exception
            goto L60
        L12:
            java.lang.String r3 = r2.f25969f     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            if (r3 == 0) goto L36
            com.mbridge.msdk.foundation.controller.c r3 = com.mbridge.msdk.foundation.controller.c.m()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            java.lang.String r3 = r3.b()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            r2.f25969f = r3     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            if (r3 == 0) goto L36
            com.mbridge.msdk.foundation.buffer.sharedperference.a r3 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            java.lang.String r1 = "app_id"
            java.lang.String r3 = r3.a(r1)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            r2.f25969f = r3     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
        L36:
            com.mbridge.msdk.setting.h r3 = com.mbridge.msdk.setting.h.b()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            java.lang.String r1 = r2.f25969f     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            com.mbridge.msdk.setting.g r3 = r3.b(r1)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            r2.j = r3     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            goto L46
        L43:
            r3 = 0
            r2.j = r3     // Catch: java.lang.Throwable -> L10
        L46:
            com.mbridge.msdk.setting.g r3 = r2.j     // Catch: java.lang.Throwable -> L10
            if (r3 == 0) goto L52
            com.mbridge.msdk.setting.g r3 = r2.j     // Catch: java.lang.Throwable -> L10
            org.json.JSONObject r3 = r3.j0()     // Catch: java.lang.Throwable -> L10
            r2.f25968e = r3     // Catch: java.lang.Throwable -> L10
        L52:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            com.mbridge.msdk.setting.g r3 = r2.j
            if (r3 == 0) goto L5e
            org.json.JSONObject r3 = r2.f25968e
            if (r3 != 0) goto L5c
            goto L5e
        L5c:
            r3 = 0
            goto L5f
        L5e:
            r3 = 1
        L5f:
            return r3
        L60:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.r0.a(boolean):boolean");
    }

    public boolean b(String str, boolean z3, boolean z7) {
        Boolean boolValueOf;
        Boolean boolA;
        try {
            if (TextUtils.isEmpty(str)) {
                return z3;
            }
            ConcurrentHashMap<String, Boolean> concurrentHashMapB = b();
            if (z7 && (boolA = a(str, concurrentHashMapB)) != null) {
                return boolA.booleanValue();
            }
            try {
                boolValueOf = Boolean.valueOf(a(str, z3, z7));
            } catch (Exception unused) {
                boolValueOf = Boolean.valueOf(z3);
            }
            concurrentHashMapB.put(str, boolValueOf);
            return boolValueOf.booleanValue();
        } catch (Exception unused2) {
            return z3;
        }
    }

    private ConcurrentHashMap<String, Boolean> b() {
        synchronized (this.f25966c) {
            try {
                if (this.f25970g == null) {
                    this.f25970g = new ConcurrentHashMap<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f25970g;
    }
}
