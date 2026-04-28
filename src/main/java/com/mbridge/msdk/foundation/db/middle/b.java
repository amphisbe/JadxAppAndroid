package com.mbridge.msdk.foundation.db.middle;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.k;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.buffer.a f25234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f25235b;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.same.buffer.a f25237b;

        public a(boolean z3, com.mbridge.msdk.foundation.same.buffer.a aVar) {
            this.f25236a = z3;
            this.f25237b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f25236a || b.this.f25235b == null) {
                return;
            }
            for (String str : this.f25237b.a()) {
                b.this.f25235b.a(str, b.this.f25234a.a(str));
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.middle.b$b, reason: collision with other inner class name */
    public static class C0213b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static b f25239a = new b(null);
    }

    public /* synthetic */ b(a aVar) {
        this();
    }

    private b() {
        this.f25234a = new com.mbridge.msdk.foundation.same.buffer.a(1000);
        try {
            k kVarA = k.a(g.a(c.m().d()));
            this.f25235b = kVarA;
            a(kVarA.a(), false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void a(JSONObject jSONObject, boolean z3) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            com.mbridge.msdk.foundation.same.buffer.a aVar = new com.mbridge.msdk.foundation.same.buffer.a(100);
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                this.f25234a.a(next, jSONObjectOptJSONObject);
                aVar.a(next, jSONObjectOptJSONObject);
            }
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(z3, aVar));
        }
    }

    public JSONArray b() {
        return new JSONArray((Collection) this.f25234a.a());
    }

    public static b a() {
        return C0213b.f25239a;
    }

    public JSONObject a(String str) {
        k kVar;
        JSONObject jSONObjectA = this.f25234a.a(str);
        if (jSONObjectA != null || (kVar = this.f25235b) == null) {
            return jSONObjectA;
        }
        JSONObject jSONObjectB = kVar.b(str);
        if (jSONObjectB != null) {
            this.f25234a.a(str, jSONObjectB);
        }
        return jSONObjectB;
    }
}
