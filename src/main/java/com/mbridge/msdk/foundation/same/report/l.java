package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.p0;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f25726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25727b;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, String> f25728a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f25729b;

        public b(String str) {
            this.f25729b = str;
        }

        public l a() {
            return new l(this);
        }
    }

    private void a(Map<String, String> map, JSONObject jSONObject) {
        if (map == null || map.isEmpty() || jSONObject == null) {
            return;
        }
        try {
            for (String str : map.keySet()) {
                jSONObject.put(str, a(map.get(str)));
            }
        } catch (Exception e2) {
            p0.b("SameCommonReporter", e2.getMessage());
        }
    }

    public void b(String str) {
        if (TextUtils.isEmpty(this.f25727b)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", this.f25727b);
            a(this.f25726a, jSONObject);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
        } catch (Throwable th) {
            p0.b("SameCommonReporter", th.getMessage());
        }
    }

    private l(b bVar) {
        this.f25727b = bVar.f25729b;
        this.f25726a = bVar.f25728a;
    }

    private String a(String str) {
        try {
            return URLEncoder.encode(str, "utf-8");
        } catch (Exception unused) {
            return str;
        }
    }
}
