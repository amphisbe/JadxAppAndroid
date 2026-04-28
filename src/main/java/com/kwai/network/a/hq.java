package com.kwai.network.a;

import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import com.kwai.network.library.datamonitor.bean.DataCheckRuleMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class hq implements v7<DataCheckRuleMap> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        DataCheckRuleMap dataCheckRuleMap = (DataCheckRuleMap) u7Var;
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("commonRules");
        dataCheckRuleMap.f24133a = new HashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                CheckPointRuleMap checkPointRuleMap = new CheckPointRuleMap();
                checkPointRuleMap.parseJson(jSONObjectOptJSONObject.optJSONObject(next));
                dataCheckRuleMap.f24133a.put(next, checkPointRuleMap);
            } catch (Exception unused) {
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("checkPoint");
        dataCheckRuleMap.f24134b = new HashMap();
        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            try {
                CheckPointRuleMap checkPointRuleMap2 = new CheckPointRuleMap();
                checkPointRuleMap2.parseJson(jSONObjectOptJSONObject2.optJSONObject(next2));
                dataCheckRuleMap.f24134b.put(next2, checkPointRuleMap2);
            } catch (Exception unused2) {
            }
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        DataCheckRuleMap dataCheckRuleMap = (DataCheckRuleMap) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C3139f.a(jSONObject, "commonRules", (Map) dataCheckRuleMap.f24133a);
        C3139f.a(jSONObject, "checkPoint", (Map) dataCheckRuleMap.f24134b);
        return jSONObject;
    }
}
