package com.kwai.network.a;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class dr implements d0 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.d0
    public void a(String str, String str2) {
        gc.a("CustomLoggerImpl", "logCustomSdkAdEvent tryReportEvent Json:" + str + " :" + str2);
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        er erVar = new er(str, str2);
        if (TextUtils.isEmpty(erVar.f22034a) || TextUtils.isEmpty(erVar.f22035b)) {
            gc.c("KwaiLogReporter", "reportItem not valid:" + erVar.f22034a + erVar.f22035b);
            return;
        }
        String str3 = erVar.f22034a;
        str3.getClass();
        if (str3.equals("ad_client_apm_log")) {
            cr crVar = new cr();
            fr frVar = cr.f21894a;
            if (frVar.b() >= 1000) {
                frVar.a();
            }
            frVar.f22105a.add(erVar);
            if (frVar.b() >= 10) {
                List<Object> listA = frVar.a(10);
                new br(crVar, w5.f23569d, listA).a(listA);
                return;
            }
            return;
        }
        if (str3.equals("ad_client_error_log")) {
            ir irVar = new ir();
            fr frVar2 = ir.f22385a;
            if (frVar2.b() >= 100) {
                gc.c("ReErrorReport", "report 储存溢出：100");
                frVar2.a();
            }
            gr grVar = new gr(irVar, w5.f23570e, erVar);
            JSONArray jSONArray = grVar.f22464a;
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, "custom_stat_key", erVar.f22034a);
            C3139f.a(jSONObject, "custom_stat_value", erVar.f22035b);
            jSONArray.put(jSONObject);
            grVar.b();
        }
    }
}
