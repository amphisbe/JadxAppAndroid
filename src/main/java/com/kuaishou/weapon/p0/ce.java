package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ce {
    public static void a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("result", 0) == 1) {
                JSONObject jSONObject2 = new JSONObject(new bl(context).a(jSONObject.getString("dataRsp")));
                String string = jSONObject2.getString("conjure");
                if (jSONObject2.getInt(NotificationCompat.CATEGORY_STATUS) == 1) {
                    bv.a(context, string);
                    bv.b(context, string);
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void a(final Context context, String str, String str2, boolean z3) {
        JSONObject jSONObject;
        StringBuilder sb2;
        String str3;
        try {
            String string = cs.f21250a + cs.f21255f;
            String strA = ct.a(context);
            if (!TextUtils.isEmpty(strA)) {
                if (!cs.a() || str2 == null) {
                    sb2 = new StringBuilder();
                    sb2.append(string);
                    str3 = "?";
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(string);
                    sb2.append("?logId=");
                    sb2.append(str2);
                    str3 = "&";
                }
                sb2.append(str3);
                sb2.append(strA);
                string = sb2.toString();
            }
            String str4 = string;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (z3) {
                jSONObject = new JSONObject();
                String strC = new bl(context).c(str);
                if (!TextUtils.isEmpty(strC)) {
                    jSONObject.put("data", strC);
                }
            } else {
                jSONObject = new JSONObject(str);
            }
            n.a().a(new k(context, WeaponHI.cookieData, WeaponHI.encryENV, str4, jSONObject, new j() { // from class: com.kuaishou.weapon.p0.ce.1
                @Override // com.kuaishou.weapon.p0.j
                public void a(String str5) {
                    ce.a(context, str5);
                }

                @Override // com.kuaishou.weapon.p0.j
                public void b(String str5) {
                }
            }));
        } catch (Exception unused) {
        }
    }
}
