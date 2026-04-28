package com.mbridge.msdk.videocommon.entity;

import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f30435c;

    public b(int i7, int i9, a aVar) {
        this.f30433a = i7;
        this.f30434b = i9;
        this.f30435c = aVar;
    }

    public int a() {
        return this.f30433a;
    }

    public int b() {
        return this.f30434b;
    }

    public static List<b> a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                    int iOptInt = jSONObjectOptJSONObject.optInt("id");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("timeout");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(MetricsSQLiteCacheKt.METRICS_PARAMS);
                    arrayList.add(new b(iOptInt, iOptInt2, jSONObjectOptJSONObject2 != null ? a.a(jSONObjectOptJSONObject2) : null));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return arrayList;
        }
        return null;
    }
}
