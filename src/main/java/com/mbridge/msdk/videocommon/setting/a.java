package com.mbridge.msdk.videocommon.setting;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Integer> f30446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, com.mbridge.msdk.videocommon.entity.c> f30447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f30448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f30449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f30450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f30451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f30452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f30453h;
    private String j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f30454i = 0;
    private String k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f30455l = "";

    public String a() {
        return this.j;
    }

    public void b(String str) {
        this.j = str;
    }

    public void c(String str) {
        this.f30455l = str;
    }

    public void d(String str) {
        this.k = str;
    }

    public void e(long j) {
        this.f30449d = j;
    }

    public String f() {
        return this.f30455l;
    }

    public Map<String, com.mbridge.msdk.videocommon.entity.c> g() {
        return this.f30447b;
    }

    public long h() {
        return this.f30449d * 1000;
    }

    public long i() {
        return this.f30452g;
    }

    public String j() {
        return this.k;
    }

    public JSONObject k() {
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, Integer> map = this.f30446a;
            if (map != null && map.size() > 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry<String, Integer> entry : this.f30446a.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue().intValue());
                    }
                    jSONObject.put("caplist", jSONObject2);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            Map<String, com.mbridge.msdk.videocommon.entity.c> map2 = this.f30447b;
            if (map2 != null && map2.size() > 0) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, com.mbridge.msdk.videocommon.entity.c> entry2 : this.f30447b.entrySet()) {
                        JSONObject jSONObject3 = new JSONObject();
                        String key = entry2.getKey();
                        com.mbridge.msdk.videocommon.entity.c value = entry2.getValue();
                        if (value != null) {
                            jSONObject3.put("name", value.c());
                            jSONObject3.put("amount", value.a());
                            jSONObject3.put("id", key);
                        }
                        jSONArray.put(jSONObject3);
                    }
                    jSONObject.put("reward", jSONArray);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            jSONObject.put("getpf", this.f30448c);
            jSONObject.put("ruct", this.f30449d);
            jSONObject.put(CampaignEx.JSON_KEY_PLCT, this.f30450e);
            jSONObject.put("dlct", this.f30451f);
            jSONObject.put("vcct", this.f30452g);
            jSONObject.put("current_time", this.f30453h);
            jSONObject.put("vtag", this.k);
            jSONObject.put("isDefault", this.f30454i);
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    public void a(long j) {
        this.f30453h = j;
    }

    public void b(long j) {
        this.f30451f = j;
    }

    public void c(long j) {
        this.f30448c = j;
    }

    public long d() {
        return this.f30448c * 1000;
    }

    public long e() {
        return this.f30450e * 1000;
    }

    public void f(long j) {
        this.f30452g = j;
    }

    public void a(Map<String, Integer> map) {
        this.f30446a = map;
    }

    public long b() {
        return this.f30453h;
    }

    public long c() {
        return this.f30451f;
    }

    public void d(long j) {
        this.f30450e = j;
    }

    public void a(int i7) {
        this.f30454i = i7;
    }

    public void b(Map<String, com.mbridge.msdk.videocommon.entity.c> map) {
        this.f30447b = map;
    }

    public static a a(String str) {
        a aVar = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                a aVar2 = new a();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("caplist");
                    aVar2.b(jSONObject.optString("ab_id", ""));
                    aVar2.c(jSONObject.optString("rid", ""));
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                        HashMap map = new HashMap();
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys != null && itKeys.hasNext()) {
                            String next = itKeys.next();
                            int iOptInt = jSONObjectOptJSONObject.optInt(next, 1000);
                            if (!TextUtils.isEmpty(next)) {
                                if (!TextUtils.isEmpty(next) && iOptInt == 0) {
                                    map.put(next, 1000);
                                } else {
                                    map.put(next, Integer.valueOf(iOptInt));
                                }
                            }
                        }
                        aVar2.a(map);
                    }
                    aVar2.b(com.mbridge.msdk.videocommon.entity.c.a(jSONObject.optJSONArray("reward")));
                    aVar2.c(jSONObject.optLong("getpf", 43200L));
                    aVar2.e(jSONObject.optLong("ruct", 5400L));
                    aVar2.d(jSONObject.optLong(CampaignEx.JSON_KEY_PLCT, 3600L));
                    aVar2.b(jSONObject.optLong("dlct", 3600L));
                    aVar2.f(jSONObject.optLong("vcct", 5L));
                    aVar2.a(jSONObject.optLong("current_time"));
                    aVar2.d(jSONObject.optString("vtag", ""));
                    return aVar2;
                } catch (Exception e2) {
                    e = e2;
                    aVar = aVar2;
                    e.printStackTrace();
                    return aVar;
                }
            } catch (Exception e10) {
                e = e10;
            }
        }
        return aVar;
    }
}
