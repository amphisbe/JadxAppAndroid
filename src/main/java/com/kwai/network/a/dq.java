package com.kwai.network.a;

import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import com.kwai.network.library.datamonitor.bean.ReportCheckDataRule;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class dq implements v7<CheckPointRuleMap> {
    @Override // com.kwai.network.a.v7
    public void a(u7 u7Var, JSONObject jSONObject) {
        CheckPointRuleMap checkPointRuleMap = (CheckPointRuleMap) u7Var;
        if (jSONObject == null) {
            return;
        }
        checkPointRuleMap.f24130a = jSONObject.optDouble("checkRate", new Double("1.0").doubleValue());
        checkPointRuleMap.f24131b = jSONObject.optString("appendScript");
        if (JSONObject.NULL.toString().equals(checkPointRuleMap.f24131b)) {
            checkPointRuleMap.f24131b = "";
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ruleMap");
        checkPointRuleMap.f24132c = new HashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                ReportCheckDataRule reportCheckDataRule = new ReportCheckDataRule();
                reportCheckDataRule.parseJson(jSONObjectOptJSONObject.optJSONObject(next));
                checkPointRuleMap.f24132c.put(next, reportCheckDataRule);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.kwai.network.a.v7
    public JSONObject b(u7 u7Var, JSONObject jSONObject) {
        CheckPointRuleMap checkPointRuleMap = (CheckPointRuleMap) u7Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C3139f.a(jSONObject, "checkRate", checkPointRuleMap.f24130a);
        String str = checkPointRuleMap.f24131b;
        if (str != null && !str.equals("")) {
            C3139f.a(jSONObject, "appendScript", checkPointRuleMap.f24131b);
        }
        C3139f.a(jSONObject, "ruleMap", (Map) checkPointRuleMap.f24132c);
        return jSONObject;
    }
}
