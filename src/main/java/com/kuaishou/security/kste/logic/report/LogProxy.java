package com.kuaishou.security.kste.logic.report;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.kuaishou.security.kste.logic.report.KVGuardPerf;
import com.kuaishou.security.kste.logic.util.KWLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class LogProxy {
    public static void nativeReport(int i7, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", i7);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        KWLog.debug("native report here " + jSONObject);
        KVGuardPerf.error(KVGuardPerf.RType.ALL, jSONObject.toString(), 999);
    }
}
