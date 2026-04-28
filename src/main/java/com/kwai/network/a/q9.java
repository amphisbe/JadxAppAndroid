package com.kwai.network.a;

import com.kwai.network.a.da;
import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import com.kwai.network.library.datamonitor.bean.ReportCheckDataRule;
import com.kwai.network.library.datamonitor.bean.VersionRule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class q9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W9.q f23095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, CheckPointRuleMap> f23096b;

    public q9(W9.q qVar, HashMap<String, CheckPointRuleMap> map) {
        this.f23095a = qVar;
        this.f23096b = map;
    }

    public final int a(String str, String str2) {
        if (str.length() == 0 || str2.length() == 0) {
            return 1;
        }
        List listD0 = mb.u.d0(str, new String[]{"."}, 0, 6);
        List listD02 = mb.u.d0(str2, new String[]{"."}, 0, 6);
        int iMax = Math.max(listD0.size(), listD02.size());
        int i7 = 0;
        while (i7 < iMax) {
            int iG = i7 < listD0.size() ? C3139f.g((String) listD0.get(i7)) : 0;
            int iG2 = i7 < listD02.size() ? C3139f.g((String) listD02.get(i7)) : 0;
            if (iG != iG2) {
                return iG > iG2 ? 1 : -1;
            }
            i7++;
        }
        return 0;
    }

    public final JSONObject a(List<? extends JSONObject> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i7 = 0;
        for (Object obj : list) {
            int i9 = i7 + 1;
            if (i7 < 0) {
                K9.p.j0();
                throw null;
            }
            JSONObject isNotEmpty = (JSONObject) obj;
            if (isNotEmpty != null) {
                Intrinsics.checkNotNullParameter(isNotEmpty, "$this$isNotEmpty");
                if (isNotEmpty.length() != 0) {
                    jSONObject.put("Object" + i7, isNotEmpty);
                }
            }
            i7 = i9;
        }
        return jSONObject;
    }

    public static /* synthetic */ JSONObject a(q9 q9Var, Object obj, CheckPointRuleMap ruleMap, JSONObject jSONObject, int i7) {
        if ((i7 & 4) != 0) {
            jSONObject = null;
        }
        q9Var.getClass();
        Intrinsics.checkNotNullParameter(ruleMap, "ruleMap");
        if (obj == null) {
            return new JSONObject();
        }
        if (obj instanceof Collection) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Collection) obj) {
                gc.a("ConditionDataParser", "start parseDataObject data:" + obj2);
                arrayList.add(q9Var.a(obj2, ruleMap, jSONObject));
                gc.a("ConditionDataParser", "end parseDataObject data:" + obj2);
            }
            return q9Var.a(arrayList);
        }
        return q9Var.a(obj, ruleMap, jSONObject);
    }

    public final JSONObject a(Object obj, CheckPointRuleMap checkPointRuleMap, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        StringBuilder sb2;
        if (obj == null) {
            return new JSONObject();
        }
        ArrayList<JSONObject> arrayList = new ArrayList();
        HashMap map = checkPointRuleMap.f24132c;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = checkPointRuleMap.f24131b;
                JSONObject jSONObject3 = null;
                if (str.length() > 0) {
                    jSONObject2 = new aa(obj, null, null).a(str).f21924a;
                    jSONObject2.remove("script");
                    u8.a(jSONObject2, jSONObject);
                } else {
                    jSONObject2 = jSONObject;
                }
                String str2 = (String) entry.getKey();
                ReportCheckDataRule reportCheckDataRule = (ReportCheckDataRule) entry.getValue();
                gc.a("ConditionDataParser", "start verify:" + obj + ", script:" + reportCheckDataRule.f24135a);
                Random random = ca.f21867a;
                if (ca.f21867a.nextFloat() <= reportCheckDataRule.f24136b) {
                    VersionRule versionRule = reportCheckDataRule.f24138d;
                    if (versionRule == null || (a("", versionRule.f24139a) >= 0 && a(versionRule.f24140b, "") >= 0)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        da daVarA = new aa(obj, this.f23096b, this.f23095a).a(reportCheckDataRule.f24135a);
                        if ((daVarA instanceof da.b) || reportCheckDataRule.f24137c) {
                            gc.a("ConditionDataParser", "end verify MisMatch");
                        } else {
                            jSONObject3 = new JSONObject();
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            jSONObject4.put("script_value", daVarA.f21924a);
                            gc.a("ConditionDataParser", "end verify Match:" + jSONObject4);
                            W9.q qVar = this.f23095a;
                            if (qVar != null) {
                            }
                            jSONObject3.put(str2, jSONObject4);
                        }
                        arrayList.add(jSONObject3);
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(str2);
                        sb2.append(" not in version control");
                    }
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str2);
                    sb2.append(" not hit data monitor");
                }
                gc.a("ConditionDataParser", sb2.toString());
                arrayList.add(jSONObject3);
            }
        }
        gc.a("ConditionDataParser", "start mergeResult");
        JSONObject jSONObject5 = new JSONObject();
        for (JSONObject jSONObject6 : arrayList) {
            if (jSONObject6 != null) {
                u8.a(jSONObject5, jSONObject6);
            }
        }
        gc.a("ConditionDataParser", "end mergeResult :" + jSONObject5);
        return jSONObject5;
    }
}
