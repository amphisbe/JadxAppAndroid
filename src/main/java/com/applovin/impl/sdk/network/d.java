package com.applovin.impl.sdk.network;

import com.applovin.impl.i4;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f15895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map f15896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f15897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map f15898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i4.a f15899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f15900i;
    private boolean j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f15901l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f15902m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f15903n;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f15904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f15905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f15906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f15907d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f15908e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map f15909f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Map f15910g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private i4.a f15911h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f15912i;
        private boolean j;
        private boolean k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f15913l;

        public b a(String str) {
            this.f15907d = str;
            return this;
        }

        public b b(String str) {
            this.f15904a = str;
            return this;
        }

        public b c(String str) {
            this.f15905b = str;
            return this;
        }

        public b d(String str) {
            this.f15906c = str;
            return this;
        }

        public b a(Map map) {
            this.f15909f = map;
            return this;
        }

        public b b(Map map) {
            this.f15908e = map;
            return this;
        }

        public b c(Map map) {
            this.f15910g = map;
            return this;
        }

        public b d(boolean z3) {
            this.k = z3;
            return this;
        }

        public b a(i4.a aVar) {
            this.f15911h = aVar;
            return this;
        }

        public b b(boolean z3) {
            this.f15913l = z3;
            return this;
        }

        public b c(boolean z3) {
            this.j = z3;
            return this;
        }

        public b a(boolean z3) {
            this.f15912i = z3;
            return this;
        }

        public d a() {
            return new d(this);
        }
    }

    public static b b() {
        return new b();
    }

    public void a() {
        Map map = CollectionUtils.map(this.f15896e);
        map.put("postback_ts", String.valueOf(System.currentTimeMillis()));
        this.f15896e = map;
    }

    public int c() {
        return this.f15903n;
    }

    public String d() {
        return this.f15895d;
    }

    public String e() {
        return this.f15902m;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f15892a.equals(((d) obj).f15892a);
    }

    public i4.a f() {
        return this.f15899h;
    }

    public Map g() {
        return this.f15897f;
    }

    public String h() {
        return this.f15893b;
    }

    public int hashCode() {
        return this.f15892a.hashCode();
    }

    public Map i() {
        return this.f15896e;
    }

    public Map j() {
        return this.f15898g;
    }

    public String k() {
        return this.f15894c;
    }

    public void l() {
        this.f15903n++;
    }

    public boolean m() {
        return this.k;
    }

    public boolean n() {
        return this.f15900i;
    }

    public boolean o() {
        return this.j;
    }

    public boolean p() {
        return this.f15901l;
    }

    public JSONObject q() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uniqueId", this.f15892a);
        jSONObject.put("communicatorRequestId", this.f15902m);
        jSONObject.put("httpMethod", this.f15893b);
        jSONObject.put("targetUrl", this.f15894c);
        jSONObject.put("backupUrl", this.f15895d);
        jSONObject.put("encodingType", this.f15899h);
        jSONObject.put("isEncodingEnabled", this.f15900i);
        jSONObject.put("gzipBodyEncoding", this.j);
        jSONObject.put("isAllowedPreInitEvent", this.k);
        jSONObject.put("attemptNumber", this.f15903n);
        if (this.f15896e != null) {
            jSONObject.put("parameters", new JSONObject(this.f15896e));
        }
        if (this.f15897f != null) {
            jSONObject.put("httpHeaders", new JSONObject(this.f15897f));
        }
        if (this.f15898g != null) {
            jSONObject.put("requestBody", new JSONObject(this.f15898g));
        }
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PostbackRequest{uniqueId='");
        sb2.append(this.f15892a);
        sb2.append("', communicatorRequestId='");
        sb2.append(this.f15902m);
        sb2.append("', httpMethod='");
        sb2.append(this.f15893b);
        sb2.append("', targetUrl='");
        sb2.append(this.f15894c);
        sb2.append("', backupUrl='");
        sb2.append(this.f15895d);
        sb2.append("', attemptNumber=");
        sb2.append(this.f15903n);
        sb2.append(", isEncodingEnabled=");
        sb2.append(this.f15900i);
        sb2.append(", isGzipBodyEncoding=");
        sb2.append(this.j);
        sb2.append(", isAllowedPreInitEvent=");
        sb2.append(this.k);
        sb2.append(", shouldFireInWebView=");
        return Z1.a.o(sb2, this.f15901l, '}');
    }

    public d(JSONObject jSONObject, k kVar) throws JSONException {
        String string = JsonUtils.getString(jSONObject, "uniqueId", UUID.randomUUID().toString());
        String string2 = JsonUtils.getString(jSONObject, "communicatorRequestId", "");
        String string3 = JsonUtils.getString(jSONObject, "httpMethod", "");
        String string4 = jSONObject.getString("targetUrl");
        String string5 = JsonUtils.getString(jSONObject, "backupUrl", "");
        int i7 = jSONObject.getInt("attemptNumber");
        Map mapSynchronizedMap = JsonUtils.valueExists(jSONObject, "parameters") ? Collections.synchronizedMap(JsonUtils.toStringMap(jSONObject.getJSONObject("parameters"))) : new HashMap();
        Map mapSynchronizedMap2 = JsonUtils.valueExists(jSONObject, "httpHeaders") ? Collections.synchronizedMap(JsonUtils.toStringMap(jSONObject.getJSONObject("httpHeaders"))) : new HashMap();
        Map mapSynchronizedMap3 = JsonUtils.valueExists(jSONObject, "requestBody") ? Collections.synchronizedMap(JsonUtils.toStringObjectMap(jSONObject.getJSONObject("requestBody"))) : new HashMap();
        this.f15892a = string;
        this.f15893b = string3;
        this.f15902m = string2;
        this.f15894c = string4;
        this.f15895d = string5;
        this.f15896e = mapSynchronizedMap;
        this.f15897f = mapSynchronizedMap2;
        this.f15898g = mapSynchronizedMap3;
        this.f15899h = i4.a.a(jSONObject.optInt("encodingType", i4.a.DEFAULT.b()));
        this.f15900i = jSONObject.optBoolean("isEncodingEnabled", false);
        this.j = jSONObject.optBoolean("gzipBodyEncoding", false);
        this.k = jSONObject.optBoolean("isAllowedPreInitEvent", false);
        this.f15901l = jSONObject.optBoolean("shouldFireInWebView", false);
        this.f15903n = i7;
    }

    private d(b bVar) {
        this.f15892a = UUID.randomUUID().toString();
        this.f15893b = bVar.f15905b;
        this.f15894c = bVar.f15906c;
        this.f15895d = bVar.f15907d;
        this.f15896e = bVar.f15908e;
        this.f15897f = bVar.f15909f;
        this.f15898g = bVar.f15910g;
        this.f15899h = bVar.f15911h;
        this.f15900i = bVar.f15912i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.f15901l = bVar.f15913l;
        this.f15902m = bVar.f15904a;
        this.f15903n = 0;
    }
}
