package com.kuaishou.weapon.p0;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f21221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f21225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f21226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f21227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f21228i = System.currentTimeMillis() + "";
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f21229l;

    public ck(String str, String str2) {
        this.f21222c = str;
        this.f21226g = str2;
    }

    public static String m() {
        try {
            return !TextUtils.isEmpty(WeaponHI.skProductName) ? WeaponHI.skProductName : "UNKNOWN_PRODUCT";
        } catch (Exception unused) {
            return "UNKNOWN_PRODUCT";
        }
    }

    private JSONObject n() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("1", this.f21220a);
            jSONObject.put("2", this.f21221b);
            jSONObject.put("3", this.f21222c);
            jSONObject.put("4", this.f21223d);
            jSONObject.put("5", this.f21224e);
            jSONObject.put("6", this.f21225f);
            jSONObject.put("7", this.f21226g);
            jSONObject.put(PerfUtils.ERRORCODE_ID, this.f21227h);
            jSONObject.put(PerfUtils.EXCEPTION_DESC_ID, this.f21228i);
            jSONObject.put("11", this.j);
            jSONObject.put("12", this.f21229l);
            jSONObject.put("13", "com.kuaishou.weapon");
            jSONObject.put("14", WeaponHI.sKSSdkver);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String a() {
        return this.f21220a;
    }

    public String b() {
        return this.f21221b;
    }

    public String c() {
        return this.f21222c;
    }

    public String d() {
        return this.f21223d;
    }

    public String e() {
        return this.f21224e;
    }

    public String f() {
        return this.f21225f;
    }

    public String g() {
        return this.f21226g;
    }

    public String h() {
        return this.f21227h;
    }

    public String i() {
        return this.f21228i;
    }

    public String j() {
        return this.j;
    }

    public String k() {
        return this.k;
    }

    public String l() {
        return this.f21229l;
    }

    public static String b(Context context) {
        try {
            String str = WeaponHI.sKDeviceId;
            if (!TextUtils.isEmpty(str)) {
                bg.f21114v = 1;
                return str;
            }
        } catch (Exception unused) {
        }
        try {
            h hVarA = h.a(context, "re_po_rt");
            boolean zE = hVarA.e("a1_p_s_p_s");
            boolean zE2 = hVarA.e("a1_p_s_p_s_c_b");
            if (zE || zE2) {
                String str2 = "ANDROID_" + Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (!TextUtils.isEmpty(str2)) {
                    bg.f21114v = 3;
                    return str2;
                }
            }
        } catch (Exception unused2) {
        }
        bg.f21114v = 4;
        return "";
    }

    public JSONObject a(Context context) {
        try {
            a(b(context));
            b(m());
            d(bf.q(context));
            e(bf.r(context));
            f(bf.s(context));
            h("5.4.0");
            j(br.a(context));
            l(WeaponHI.sKSAppkey);
            return n();
        } catch (Throwable unused) {
            return null;
        }
    }

    public void c(String str) {
        this.f21222c = str;
    }

    public void d(String str) {
        this.f21223d = str;
    }

    public void e(String str) {
        this.f21224e = str;
    }

    public void f(String str) {
        this.f21225f = str;
    }

    public void g(String str) {
        this.f21226g = str;
    }

    public void h(String str) {
        this.f21227h = str;
    }

    public void i(String str) {
        this.f21228i = str;
    }

    public void j(String str) {
        this.j = str;
    }

    public void k(String str) {
        this.k = str;
    }

    public void l(String str) {
        this.f21229l = str;
    }

    public void a(String str) {
        this.f21220a = str;
    }

    public void b(String str) {
        this.f21221b = str;
    }
}
