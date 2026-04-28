package com.kwai.network.a;

import androidx.core.app.NotificationCompat;
import com.kwai.network.library.crash.report.ReportEvent;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class s8 extends s5 {
    public s8(List<ReportEvent> list) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        C3139f.a(jSONObject2, NotificationCompat.CATEGORY_EVENT, (List<?>) list);
        C3139f.a(jSONObject, "eventList", jSONObject2);
        a(jSONObject.toString());
    }

    @Override // com.kwai.network.a.u5, com.kwai.network.a.c0.c
    public String b() {
        return w5.f23568c;
    }
}
