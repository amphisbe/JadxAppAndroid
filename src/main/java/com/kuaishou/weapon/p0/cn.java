package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cn {
    public static void a(Context context, String str) {
        try {
            a(context, str, null, false, true);
        } catch (Throwable unused) {
        }
    }

    public static void a(final Context context, String str, final String str2, final boolean z3, boolean z7) {
        JSONObject jSONObject;
        StringBuilder sb2;
        String str3;
        try {
            String string = cs.f21250a + cs.f21254e;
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
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (z7) {
                jSONObject = new JSONObject();
                String strC = new bl(context).c(str);
                if (!TextUtils.isEmpty(strC)) {
                    jSONObject.put("data", strC);
                }
            } else {
                jSONObject = new JSONObject(str);
            }
            l lVarA = l.a(context);
            m mVar = new m(string, jSONObject);
            mVar.a(WeaponHI.cookieData);
            mVar.b(WeaponHI.encryENV);
            lVarA.b(mVar, new j() { // from class: com.kuaishou.weapon.p0.cn.1
                @Override // com.kuaishou.weapon.p0.j
                public void a(String str4) {
                    dd ddVarA;
                    long jCurrentTimeMillis;
                    String str5;
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    try {
                        if (str2.equals(ci.f21195c)) {
                            dd.a(context).a(System.currentTimeMillis());
                            return;
                        }
                        if (str2.equals(ci.f21196d)) {
                            ddVarA = dd.a(context);
                            jCurrentTimeMillis = System.currentTimeMillis();
                            str5 = dd.bj;
                        } else if (str2.equals(ci.f21197e)) {
                            ddVarA = dd.a(context);
                            jCurrentTimeMillis = System.currentTimeMillis();
                            str5 = dd.bi;
                        } else if (str2.equals(ci.f21200h)) {
                            ddVarA = dd.a(context);
                            jCurrentTimeMillis = System.currentTimeMillis();
                            str5 = dd.bm;
                        } else {
                            if (!str2.equals(ci.f21193a)) {
                                return;
                            }
                            ddVarA = dd.a(context);
                            jCurrentTimeMillis = System.currentTimeMillis();
                            str5 = dd.bh;
                        }
                        ddVarA.a(str5, jCurrentTimeMillis);
                    } catch (Exception unused) {
                    }
                }

                @Override // com.kuaishou.weapon.p0.j
                public void b(String str4) {
                    if (z3) {
                        TextUtils.isEmpty(str2);
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
