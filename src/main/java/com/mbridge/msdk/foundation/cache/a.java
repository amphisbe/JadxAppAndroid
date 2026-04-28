package com.mbridge.msdk.foundation.cache;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.j;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.j0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f25100e = "BaseCandidateCache";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f25101f = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.mbridge.msdk.foundation.db.c f25102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONArray f25103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f25104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25105d;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.cache.a$a, reason: collision with other inner class name */
    public class C0208a implements Comparator<b> {
        public C0208a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return Double.compare(bVar.f25108b, bVar2.f25108b);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.foundation.cache.b f25107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f25108b;

        public b(double d9, com.mbridge.msdk.foundation.cache.b bVar) {
            this.f25108b = d9;
            this.f25107a = bVar;
        }

        public com.mbridge.msdk.foundation.cache.b a() {
            return this.f25107a;
        }
    }

    public void a(int i7) {
        com.mbridge.msdk.foundation.db.c cVar = this.f25102a;
        if (cVar != null) {
            cVar.a(this.f25105d, i7);
            a(f25101f, 1, null, true, "", "", i7, this.f25105d);
        }
    }

    public double b(String str) {
        c cVarA = a(str);
        if (cVarA != null && cVarA.g() != c.k && cVarA.g() != c.f25118i) {
            try {
                String[] strArrSplit = j0.a(str.split("_")[3]).split("\\|");
                if (strArrSplit.length > 0) {
                    return Double.parseDouble(strArrSplit[0]);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return -1.0d;
    }

    public JSONObject c(String str) {
        JSONArray jSONArray = this.f25103b;
        if (jSONArray == null) {
            return null;
        }
        if (jSONArray.length() <= 1) {
            return this.f25103b.optJSONObject(0);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (int i7 = 0; i7 < this.f25103b.length(); i7++) {
            try {
                JSONObject jSONObjectOptJSONObject = this.f25103b.optJSONObject(i7);
                if (jSONObjectOptJSONObject != null && str.equals(jSONObjectOptJSONObject.getString("g"))) {
                    this.f25104c = jSONObjectOptJSONObject;
                    return jSONObjectOptJSONObject;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public String d(String str) {
        c cVarA = a(str);
        if (cVarA != null && cVarA.g() != c.k && cVarA.g() != c.f25118i) {
            String[] strArrSplit = j0.a(str.split("_")[3]).split("\\|");
            if (strArrSplit.length > 1) {
                return strArrSplit[1];
            }
        }
        return "";
    }

    public void e(String str) {
        this.f25105d = str;
    }

    public c a(String str) {
        c cVar = new c();
        if (!TextUtils.isEmpty(str) && str.split("_").length > 3 && !TextUtils.isEmpty(str.split("_")[3])) {
            JSONArray jSONArray = this.f25103b;
            if (jSONArray != null && jSONArray.length() != 0) {
                String strA = j0.a(str.split("_")[3]);
                if (TextUtils.isEmpty(strA)) {
                    cVar.d("bid token exception:decode error");
                    cVar.a(c.f25118i);
                    return cVar;
                }
                String[] strArrSplit = strA.split("\\|");
                if (strArrSplit.length == 0) {
                    cVar.d("bid token can not get bid price");
                    cVar.a(c.f25118i);
                    return cVar;
                }
                if (strArrSplit.length > 0) {
                    try {
                        Double.parseDouble(strArrSplit[0]);
                    } catch (Exception unused) {
                        cVar.d("bid token can not cast bid price");
                        cVar.a(c.f25118i);
                        return cVar;
                    }
                }
                if (TextUtils.isEmpty(this.f25105d)) {
                    cVar.d("unitId is empty");
                    cVar.a(c.k);
                }
                return cVar;
            }
            cVar.d("config is empty");
            cVar.a(c.f25118i);
            return cVar;
        }
        cVar.d("bid token exception");
        cVar.a(c.f25118i);
        return cVar;
    }

    private List<Map<Integer, String>> b(List<Map<Integer, String>> list, int i7, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < list.size(); i9++) {
            Map<Integer, String> map = list.get(i9);
            if (map != null && map.size() > 0) {
                for (Map.Entry<Integer, String> entry : map.entrySet()) {
                    map.put(entry.getKey(), a(entry.getValue(), i7, str, str2));
                }
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    public void a(JSONArray jSONArray) {
        this.f25103b = jSONArray;
    }

    public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str, int i7, String str2, int i9, double d9) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        CampaignEx campaignEx = list.get(i10);
                        campaignEx.setReadyState(0);
                        if (cVar != null) {
                            campaignEx.setNLRid(cVar.o());
                        }
                        campaignEx.setNRid(str);
                        campaignEx.setReasond(str2);
                        campaignEx.setTyped(i7);
                        String strB = j0.b(d9 + "");
                        campaignEx.setNoticeUrl(a(campaignEx.getNoticeUrl(), i9, str, strB));
                        campaignEx.setClickURL(a(campaignEx.getClickURL(), i9, str, strB));
                        campaignEx.setImpressionURL(a(campaignEx.getImpressionURL(), i9, str, strB));
                        campaignEx.setOnlyImpressionURL(a(campaignEx.getOnlyImpressionURL(), i9, str, strB));
                        campaignEx.setAdvImp(a(campaignEx.getAdvImpList(), i9, str, strB));
                        j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                        if (nativeVideoTracking != null) {
                            nativeVideoTracking.d(a(nativeVideoTracking.d(), i9, str, strB));
                            nativeVideoTracking.c(a(nativeVideoTracking.c(), i9, str, strB));
                            nativeVideoTracking.k(a(nativeVideoTracking.k(), i9, str, strB));
                            nativeVideoTracking.s(a(nativeVideoTracking.t(), i9, str, strB));
                            nativeVideoTracking.a(a(nativeVideoTracking.a(), i9, str, strB));
                            nativeVideoTracking.b(a(nativeVideoTracking.b(), i9, str, strB));
                            nativeVideoTracking.e(a(nativeVideoTracking.e(), i9, str, strB));
                            nativeVideoTracking.t(a(nativeVideoTracking.u(), i9, str, strB));
                            nativeVideoTracking.u(a(nativeVideoTracking.u(), i9, str, strB));
                            nativeVideoTracking.v(a(nativeVideoTracking.w(), i9, str, strB));
                            nativeVideoTracking.f(a(nativeVideoTracking.f(), i9, str, strB));
                            nativeVideoTracking.g(a(nativeVideoTracking.g(), i9, str, strB));
                            nativeVideoTracking.h(a(nativeVideoTracking.h(), i9, str, strB));
                            nativeVideoTracking.i(a(nativeVideoTracking.i(), i9, str, strB));
                            nativeVideoTracking.j(a(nativeVideoTracking.j(), i9, str, strB));
                            nativeVideoTracking.l(a(nativeVideoTracking.l(), i9, str, strB));
                            nativeVideoTracking.q(a(nativeVideoTracking.r(), i9, str, strB));
                            nativeVideoTracking.m(a(nativeVideoTracking.m(), i9, str, strB));
                            nativeVideoTracking.r(a(nativeVideoTracking.s(), i9, str, strB));
                            nativeVideoTracking.n(a(nativeVideoTracking.n(), i9, str, strB));
                            nativeVideoTracking.a(b(nativeVideoTracking.o(), i9, str, strB));
                            nativeVideoTracking.p(a(nativeVideoTracking.q(), i9, str, strB));
                            nativeVideoTracking.o(a(nativeVideoTracking.p(), i9, str, strB));
                            campaignEx.setNativeVideoTracking(nativeVideoTracking);
                            campaignEx.setNativeVideoTrackingString(CampaignEx.object2TrackingStr(nativeVideoTracking));
                        }
                        campaignEx.setPv_urls(a(campaignEx.getPv_urls(), i9, str, strB));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public c a() {
        JSONArray jSONArray;
        c cVar = new c();
        try {
            jSONArray = this.f25103b;
        } catch (Exception unused) {
            cVar.d("checkConfigAndDB exception");
            cVar.a(c.k);
        }
        if (jSONArray != null && jSONArray.length() != 0) {
            if (this.f25102a == null) {
                cVar.d("db error");
                cVar.a(c.k);
                return cVar;
            }
            return cVar;
        }
        cVar.d("setting config is null");
        cVar.a(c.f25118i);
        return cVar;
    }

    public List<com.mbridge.msdk.foundation.cache.b> a(int i7, long j) {
        if (i7 >= 0) {
            a(i7);
        }
        com.mbridge.msdk.foundation.db.c cVar = this.f25102a;
        if (cVar != null) {
            return cVar.a(this.f25105d, j);
        }
        return null;
    }

    public void a(List<b> list, int i7) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    Collections.sort(list, new C0208a());
                    int size = list.size() - i7;
                    if (size > 0) {
                        List<b> listSubList = list.subList(0, size);
                        if (this.f25102a == null || listSubList.size() <= 0) {
                            return;
                        }
                        for (int i9 = 0; i9 < listSubList.size(); i9++) {
                            com.mbridge.msdk.foundation.cache.b bVar = listSubList.get(i9).f25107a;
                            this.f25102a.a(this.f25105d, bVar.e(), bVar.d());
                            a(f25101f, 1, null, true, bVar.e(), bVar.d(), -1, this.f25105d);
                        }
                    }
                }
            } catch (Exception e2) {
                p0.a(f25100e, e2);
            }
        }
    }

    private String a(String str, int i7, String str2, String str3) {
        if (TextUtils.isEmpty(str) || str.contains("ca_sce") || str.contains("real_rid") || str.contains("real_bp")) {
            return str;
        }
        if (b1.c(str) > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("&ca_sce=");
            sb2.append(i7);
            sb2.append("&real_rid=");
            sb2.append(str2);
            return e.i(sb2, "&real_bp=", str3);
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append("?ca_sce=");
        sb3.append(i7);
        sb3.append("&real_rid=");
        sb3.append(str2);
        return e.i(sb3, "&real_bp=", str3);
    }

    private String a(Map<Integer, String> map, int i7, String str, String str2) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                String value = entry.getValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(CampaignEx.JSON_AD_IMP_KEY, entry.getKey());
                jSONObject.put("url", a(value, i7, str, str2));
                jSONArray.put(jSONObject);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray.toString();
    }

    private String[] a(String[] strArr, int i7, String str, String str2) {
        if (strArr == null || strArr.length == 0) {
            return strArr;
        }
        String[] strArr2 = new String[strArr.length];
        for (int i9 = 0; i9 < strArr.length; i9++) {
            strArr2[i9] = a(strArr[i9], i7, str, str2);
        }
        return strArr2;
    }

    private List<String> a(List<String> list, int i7, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < list.size(); i9++) {
            arrayList.add(a(list.get(i9), i7, str, str2));
        }
        return arrayList;
    }

    public long a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return 0L;
        }
        String ecppv = list.get(0).getEcppv();
        if (TextUtils.isEmpty(ecppv)) {
            return 0L;
        }
        String strA = j0.a(ecppv);
        if (TextUtils.isEmpty(strA)) {
            return 0L;
        }
        try {
            if (Double.parseDouble(strA) <= 0.0d) {
                return 0L;
            }
            JSONObject jSONObjectC = c(d(str));
            int iOptInt = jSONObjectC != null ? jSONObjectC.optInt("max_cache_num", 20) : 20;
            com.mbridge.msdk.foundation.db.c cVar = this.f25102a;
            if (cVar == null || iOptInt <= 0) {
                return -1L;
            }
            return cVar.a(list, this.f25105d);
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1L;
        }
    }

    public void a(String str, String str2, int i7, String str3) {
        try {
            if (this.f25102a == null || TextUtils.isEmpty(str3)) {
                return;
            }
            if (i7 == 1) {
                this.f25102a.a(str2, str, this.f25105d, i7);
                a(f25101f, 3, null, true, str2, str, -1, this.f25105d);
            } else if (i7 == 2) {
                this.f25102a.a(this.f25105d, str2, str);
                a(f25101f, 1, null, true, str2, str, -1, this.f25105d);
            } else if (i7 == 3) {
                this.f25102a.b(str2, str, this.f25105d);
                a(f25101f, 4, null, true, str2, str, -1, this.f25105d);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(int i7, int i9, List<CampaignEx> list, boolean z3, String str, String str2, int i10, String str3) {
        String str4;
        String currentLocalRid;
        com.mbridge.msdk.foundation.db.c cVar;
        JSONArray jSONArray;
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        try {
            eVar.a("type", i9 + "");
            eVar.a("result", z3 ? "1" : "2");
            eVar.a("max_usage_limit", i10 + "");
            eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, str3 + "");
            eVar.a("scene", "db");
            JSONObject jSONObject = this.f25104c;
            if (jSONObject != null) {
                eVar.a("config", jSONObject.toString());
            }
            if (i9 == 1 && TextUtils.isEmpty(str2) && (cVar = this.f25102a) != null) {
                try {
                    List<com.mbridge.msdk.foundation.cache.b> listA = cVar.a(str3, -1, -1L);
                    JSONArray jSONArray2 = new JSONArray();
                    if (listA != null && listA.size() > 0) {
                        int i11 = 0;
                        while (i11 < listA.size()) {
                            com.mbridge.msdk.foundation.cache.b bVar = listA.get(i11);
                            if (bVar != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("rid", bVar.e());
                                jSONObject2.put(CampaignEx.JSON_KEY_ST_TS, bVar.h());
                                jSONObject2.put("lrid", bVar.d());
                                jSONObject2.put("ecppv", j0.b(bVar.b() + ""));
                                jSONObject2.put("state", bVar.g());
                                jSONObject2.put("showCount", bVar.f());
                                jSONObject2.put("interval_ts", bVar.c());
                                jSONArray = jSONArray2;
                                jSONArray.put(jSONObject2);
                            } else {
                                jSONArray = jSONArray2;
                            }
                            i11++;
                            jSONArray2 = jSONArray;
                        }
                    }
                    eVar.a("cache", jSONArray2.toString());
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = null;
            if (list == null || list.size() <= 0) {
                str4 = str;
                currentLocalRid = str2;
            } else {
                try {
                    JSONArray jSONArray3 = new JSONArray();
                    CampaignEx campaignEx = list.get(0);
                    if (campaignEx != null) {
                        currentLocalRid = campaignEx.getCurrentLocalRid();
                        try {
                            cVar2 = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(currentLocalRid);
                        } catch (JSONException e10) {
                            e = e10;
                            e.printStackTrace();
                        }
                    } else {
                        currentLocalRid = str2;
                    }
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        CampaignEx campaignEx2 = list.get(i12);
                        if (campaignEx2 != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("rid", campaignEx2.getRequestId());
                            jSONObject3.put("rid_n", campaignEx2.getRequestIdNotice());
                            jSONArray3.put(jSONObject3);
                        }
                    }
                    eVar.a("c_info", jSONArray3.toString());
                } catch (JSONException e11) {
                    e = e11;
                    currentLocalRid = str2;
                }
                str4 = str;
            }
            eVar.a("rid", str4);
            eVar.a("lrid", currentLocalRid);
            if (cVar2 == null) {
                cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            cVar2.n(str3);
            cVar2.a("m_candidate_db", eVar);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_candidate_db", cVar2);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
