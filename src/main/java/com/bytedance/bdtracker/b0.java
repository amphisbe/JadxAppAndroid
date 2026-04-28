package com.bytedance.bdtracker;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.applog.IActiveCustomParamsCallback;
import com.bytedance.applog.Level;
import com.bytedance.applog.UriConfig;
import com.bytedance.applog.util.SensitiveUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.kuaishou.weapon.p0.bg;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b0 extends c0 {
    public b0(e0 e0Var) {
        super(e0Var);
    }

    @Override // com.bytedance.bdtracker.c0
    public boolean c() {
        String str;
        Map<String, String> params;
        s1 s1Var = this.f17427e.f17529i;
        boolean z3 = false;
        if (s1Var.h() != 0) {
            UriConfig uriConfigE = this.f17427e.e();
            JSONObject jSONObjectE = s1Var.e();
            if (jSONObjectE != null) {
                String strA = this.f17428f.j.a(s1Var.e(), uriConfigE.getActiveUri(), true, Level.L0);
                o3 o3Var = this.f17428f.k;
                o3Var.f17848b.f17455D.debug(11, "Start to active to uri:{} with request:{}...", strA, jSONObjectE);
                StringBuilder sb2 = new StringBuilder(strA);
                q3 q3Var = o3Var.f17848b.j;
                String str2 = null;
                o3.a(sb2, "google_aid", (String) q3Var.a(jSONObjectE, "google_aid", (Object) null, (Class<Object>) String.class));
                float rawOffset = (TimeZone.getDefault().getRawOffset() * 1.0f) / 3600000.0f;
                if (rawOffset < -12.0f) {
                    rawOffset = -12.0f;
                }
                if (rawOffset > 12.0f) {
                    rawOffset = 12.0f;
                }
                o3.a(sb2, "timezone", rawOffset + "");
                IActiveCustomParamsCallback activeCustomParams = o3Var.f17848b.getActiveCustomParams();
                if (activeCustomParams != null && (params = activeCustomParams.getParams()) != null && !params.isEmpty()) {
                    for (Map.Entry<String, String> entry : params.entrySet()) {
                        if (entry != null) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                                o3.a(sb2, "custom_" + key, value);
                            }
                        }
                    }
                }
                String str3 = (String) q3Var.a(jSONObjectE, "real_package_name", (Object) null, (Class<Object>) String.class);
                if (!TextUtils.isEmpty(str3)) {
                    o3.a(sb2, "package", (String) q3Var.a(jSONObjectE, "package", (Object) null, (Class<Object>) String.class));
                    o3.a(sb2, "real_package_name", str3);
                }
                o3.a(sb2, "carrier", (String) q3Var.a(jSONObjectE, "carrier", (Object) null, (Class<Object>) String.class));
                o3.a(sb2, "mcc_mnc", (String) q3Var.a(jSONObjectE, "mcc_mnc", (Object) null, (Class<Object>) String.class));
                o3.a(sb2, "sim_region", (String) q3Var.a(jSONObjectE, "sim_region", (Object) null, (Class<Object>) String.class));
                o3.a(sb2, "app_version_minor", (String) q3Var.a(jSONObjectE, "app_version_minor", (Object) null, (Class<Object>) String.class));
                SensitiveUtils.addSensitiveParamsForUrlQuery(q3Var, sb2, jSONObjectE);
                String strA2 = g5.a((JSONObject) q3Var.a(jSONObjectE, "oaid", (Object) null, (Class<Object>) JSONObject.class));
                if (!TextUtils.isEmpty(strA2)) {
                    o3.a(sb2, "oaid", strA2);
                }
                o3.a(sb2, "click_id", (String) q3Var.a(jSONObjectE, "click_id", (Object) null, (Class<Object>) String.class));
                o3.a(sb2, "click_id_nature", (String) q3Var.a(jSONObjectE, "click_id_nature", (Object) null, (Class<Object>) String.class));
                o3.a(sb2, "client_tun", (String) q3Var.a(jSONObjectE, "client_tun", (Object) null, (Class<Object>) String.class));
                o3.a(sb2, "client_anpi", (String) q3Var.a(jSONObjectE, "client_anpi", (Object) null, (Class<Object>) String.class));
                String string = sb2.toString();
                String strA3 = w4.a();
                try {
                    if (!TextUtils.isEmpty("req_id") && !TextUtils.isEmpty(strA3)) {
                        string = Uri.parse(string).buildUpon().appendQueryParameter("req_id", strA3).build().toString();
                    }
                } catch (Throwable th) {
                    o3Var.f17848b.f17455D.error(11, "addQuery", th, new Object[0]);
                }
                try {
                    str = new String(o3Var.f17848b.getNetClient().execute((byte) 0, o3Var.f17849c.a(string), null, o3Var.a(), (byte) 0, true, 60000));
                    try {
                        o3Var.f17848b.f17455D.debug(11, "request active success: {}", str);
                    } catch (Exception e2) {
                        e = e2;
                        str2 = str;
                        o3Var.f17848b.f17455D.error(11, "request active error", e, new Object[0]);
                        str = str2;
                    }
                } catch (Exception e10) {
                    e = e10;
                }
                JSONObject jSONObjectA = o3Var.a(str);
                if (jSONObjectA != null && "success".equals(jSONObjectA.optString(PglCryptUtils.KEY_MESSAGE, ""))) {
                    z3 = true;
                }
            } else {
                this.f17427e.f17524d.f17455D.error("Device header is null", new Object[0]);
            }
        }
        if (z3) {
            this.f17426d = true;
        }
        return z3;
    }

    @Override // com.bytedance.bdtracker.c0
    public String d() {
        return "Activator";
    }

    @Override // com.bytedance.bdtracker.c0
    public long[] e() {
        return h0.f17582g;
    }

    @Override // com.bytedance.bdtracker.c0
    public boolean f() {
        return true;
    }

    @Override // com.bytedance.bdtracker.c0
    public long g() {
        return bg.f21111s;
    }
}
