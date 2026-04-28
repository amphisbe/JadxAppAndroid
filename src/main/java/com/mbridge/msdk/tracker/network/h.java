package com.mbridge.msdk.tracker.network;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.p0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h<T> extends t<T> {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected static final String f28870B = "h";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f28871A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f28872w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Map<String, String> f28873x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Map<String, String> f28874y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private x f28875z;

    public h(int i7, String str, int i9, String str2, long j) {
        super(i7, str, i9, str2);
        this.f28871A = false;
        if (j > 0) {
            this.f28872w = j;
        } else {
            this.f28872w = 60000L;
        }
    }

    public void a(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        if (this.f28873x == null) {
            this.f28873x = new HashMap();
        }
        try {
            this.f28873x.putAll(map);
        } catch (Exception e2) {
            p0.b(f28870B, "addParams error: " + e2.getMessage());
        }
    }

    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f28874y == null) {
            this.f28874y = new HashMap();
        }
        try {
            this.f28874y.put(str, str2);
        } catch (Exception e2) {
            p0.b(f28870B, "addHeader error: " + e2.getMessage());
        }
    }

    public void d(boolean z3) {
        this.f28871A = z3;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public Map<String, String> f() {
        if (this.f28874y == null) {
            this.f28874y = new HashMap();
        }
        this.f28874y.put("Charset", "UTF-8");
        return this.f28874y;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public Map<String, String> i() {
        if (this.f28873x == null) {
            this.f28873x = new HashMap();
        }
        return this.f28873x;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public x o() {
        if (this.f28875z == null) {
            this.f28875z = new e(30000, this.f28872w, 3);
        }
        return this.f28875z;
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public boolean a() {
        return this.f28871A && com.mbridge.msdk.foundation.same.d.a(p(), t());
    }
}
