package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwai.network.a.m3;
import com.kwai.network.library.customLogger.intenal.CustomEventRation;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d9 implements b9 {
    @NonNull
    public l3 a() {
        return l3.OTHER;
    }

    public abstract float b();

    public void b(@NonNull String str, @NonNull String str2) {
        gc.d("BaseLogger", str + str2);
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, str, str2);
            b(str, jSONObject);
        } else {
            gc.c(c(), "logCustomEvent failed. eventId:" + str + " message:" + str2);
        }
    }

    @NonNull
    public abstract String c();

    public void a(@NonNull String str, @NonNull String str2) {
        gc.d("BaseLogger", str + str2);
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, str, str2);
            a(str, jSONObject);
        } else {
            gc.c(c(), "logCustomEvent failed. eventId:" + str + " message:" + str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(@androidx.annotation.NonNull java.lang.String r6, @androidx.annotation.NonNull org.json.JSONObject r7) {
        /*
            r5 = this;
            com.kwai.network.a.m3$a r0 = new com.kwai.network.a.m3$a
            java.lang.String r1 = "ad_client_error_log"
            r0.<init>(r1)
            long r1 = com.kwai.network.a.m3.a.f22692l
            r3 = 1
            long r1 = r1 + r3
            com.kwai.network.a.m3.a.f22692l = r1
            r0.f22701i = r1
            java.lang.String r1 = r5.c()
            r0.f22696d = r1
            com.kwai.network.a.n3 r1 = com.kwai.network.a.n3.f22785b
            r0.f22697e = r1
            r0.f22700h = r6
            r0.f22698f = r7
            java.lang.String r7 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
            com.kwai.network.library.customLogger.intenal.CustomEventRation r7 = com.kwai.network.a.k9.f22493a
            if (r7 == 0) goto L32
            java.util.HashMap r7 = r7.f24129a
            if (r7 == 0) goto L32
            java.lang.Object r7 = r7.get(r6)
            java.lang.Double r7 = (java.lang.Double) r7
            goto L33
        L32:
            r7 = 0
        L33:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getRationByKey eventID:"
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r6 = " ration:"
            r1.append(r6)
            r1.append(r7)
            java.lang.String r6 = " defaultRatio:1.0"
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            java.lang.String r1 = "CustomLoggerConfig"
            com.kwai.network.a.gc.a(r1, r6)
            if (r7 == 0) goto L6b
            double r1 = r7.doubleValue()
            r3 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 < 0) goto L6b
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 > 0) goto L6b
            double r6 = r7.doubleValue()
            float r6 = (float) r6
            goto L6d
        L6b:
            r6 = 1065353216(0x3f800000, float:1.0)
        L6d:
            r0.j = r6
            com.kwai.network.a.m3 r6 = r0.a()
            com.kwai.network.a.k3 r7 = com.kwai.network.a.k3.a()
            r7.a(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.d9.b(java.lang.String, org.json.JSONObject):void");
    }

    public void a(@NonNull String key, @NonNull JSONObject jSONObject) {
        HashMap map;
        gc.a("BaseLogger", "eventId:" + key + "msg:" + jSONObject);
        if (TextUtils.isEmpty(key)) {
            gc.c(c(), "logCustomEvent failed. eventId:" + key + " message:" + jSONObject);
            return;
        }
        m3.a aVar = new m3.a("ad_client_apm_log");
        long j = m3.a.k + 1;
        m3.a.k = j;
        aVar.f22701i = j;
        aVar.f22694b = a();
        aVar.f22696d = c();
        aVar.f22697e = n3.f22785b;
        aVar.f22700h = key;
        aVar.f22698f = jSONObject;
        float fB = b();
        Intrinsics.checkNotNullParameter(key, "key");
        CustomEventRation customEventRation = k9.f22493a;
        Double d9 = (customEventRation == null || (map = customEventRation.f24129a) == null) ? null : (Double) map.get(key);
        gc.a("CustomLoggerConfig", "getRationByKey eventID:" + key + " ration:" + d9 + " defaultRatio:" + fB);
        if (d9 != null) {
            double dDoubleValue = d9.doubleValue();
            if (dDoubleValue >= 0.0d && dDoubleValue <= 1.0d) {
                fB = (float) d9.doubleValue();
            }
        }
        aVar.j = fB;
        k3.a().a(aVar.a());
    }
}
