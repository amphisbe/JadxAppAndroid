package com.mbridge.msdk.foundation.db.middle;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.g;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.x0;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f25230a = "FrequencyDaoMiddle";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f25231b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f25232c = "FrequencyDaoMiddle";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static JSONArray f25233d = new JSONArray();

    private a() {
        c();
    }

    public static a b() {
        if (f25231b == null) {
            synchronized (a.class) {
                try {
                    if (f25231b == null) {
                        f25231b = new a();
                    }
                } finally {
                }
            }
        }
        return f25231b;
    }

    private void c() {
        try {
            String str = (String) x0.a(c.m().d(), f25232c, f25233d.toString());
            if (TextUtils.isEmpty(str)) {
                return;
            }
            f25233d = new JSONArray(str);
        } catch (Exception e2) {
            p0.b(f25230a, e2.getMessage());
        }
    }

    private void d() {
        try {
            if (f25233d != null) {
                x0.b(c.m().d(), f25232c, f25233d.toString());
            }
        } catch (Exception e2) {
            p0.b(f25230a, e2.getMessage());
        }
    }

    public void a(g gVar) {
        JSONObject jSONObjectA;
        if (gVar == null || (jSONObjectA = a(gVar.a(), gVar.c(), gVar.d(), gVar.f(), gVar.e(), gVar.b())) == null) {
            return;
        }
        if (f25233d == null) {
            f25233d = new JSONArray();
        }
        f25233d.put(jSONObjectA);
        d();
    }

    public void a(String str) {
        if (f25233d != null) {
            JSONArray jSONArray = new JSONArray();
            for (int i7 = 0; i7 < f25233d.length(); i7++) {
                try {
                    JSONObject jSONObject = f25233d.getJSONObject(i7);
                    if (jSONObject != null) {
                        if (jSONObject.optString("id", "").equals(str)) {
                            jSONObject.put("impression_count", jSONObject.optInt("impression_count", 0) + 1);
                            jSONArray.put(jSONObject);
                        } else {
                            jSONArray.put(jSONObject);
                        }
                    }
                } catch (JSONException e2) {
                    p0.b(f25230a, e2.getMessage());
                }
            }
            if (jSONArray.length() > 0) {
                f25233d = jSONArray;
            }
            d();
        }
    }

    public String[] a() {
        ArrayList arrayList = new ArrayList();
        if (f25233d != null) {
            for (int i7 = 0; i7 < f25233d.length(); i7++) {
                try {
                    JSONObject jSONObject = f25233d.getJSONObject(i7);
                    if (jSONObject != null && jSONObject.optInt("fc_a") < jSONObject.optInt("impression_count")) {
                        arrayList.add(jSONObject.optString("id"));
                    }
                } catch (JSONException e2) {
                    p0.b(f25230a, e2.getMessage());
                }
            }
        }
        String[] strArr = new String[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            strArr[i9] = (String) arrayList.get(i9);
        }
        return strArr;
    }

    public void a(long j) {
        if (f25233d != null) {
            JSONArray jSONArray = new JSONArray();
            for (int i7 = 0; i7 < f25233d.length(); i7++) {
                try {
                    JSONObject jSONObject = f25233d.getJSONObject(i7);
                    if (jSONObject != null && jSONObject.optInt(CampaignEx.JSON_KEY_ST_TS) >= j) {
                        jSONArray.put(jSONObject);
                    }
                } catch (JSONException e2) {
                    p0.b(f25230a, e2.getMessage());
                }
            }
            if (jSONArray.length() > 0) {
                f25233d = jSONArray;
            }
        }
        d();
    }

    private JSONObject a(String str, int i7, int i9, long j, int i10, int i11) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("id", str);
                jSONObject.put("fc_a", i7);
                jSONObject.put("fc_b", i9);
                jSONObject.put(CampaignEx.JSON_KEY_ST_TS, j);
                jSONObject.put("impression_count", i10);
                jSONObject.put("click_count", i11);
            } catch (Exception e2) {
                e = e2;
                p0.b(f25230a, e.getMessage());
            }
        } catch (Exception e10) {
            e = e10;
            jSONObject = null;
        }
        return jSONObject;
    }
}
