package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    public static void a(Context context, int i7, int i9, String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "2000058");
            jSONObject.put("appid", com.mbridge.msdk.foundation.controller.c.m().b());
            jSONObject.put("dl_type", String.valueOf(i7));
            jSONObject.put("dl_link_type", String.valueOf(i9));
            jSONObject.put("rid", str);
            jSONObject.put("rid_n", str2);
            jSONObject.put(BidResponsedEx.KEY_CID, str3);
            jSONObject.put("tgt_v", l0.w(context));
            jSONObject.put("app_v_n", l0.B(context));
            jSONObject.put("app_v_c", l0.A(context));
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("ReportControllerDiff", e2.getMessage());
            }
        }
    }
}
