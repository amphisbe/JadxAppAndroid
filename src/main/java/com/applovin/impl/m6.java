package com.applovin.impl;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.utils.StringUtils;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class m6 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f14707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f14708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f14709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f14710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f14711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f14712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f14713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f14714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f14715i;
    private String j;

    public m6(com.applovin.impl.sdk.k kVar) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.applovin.impl.sdk.k.o());
        this.f14708b = defaultSharedPreferences;
        this.f14707a = kVar;
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.f14709c = a(n4.f15116s.a());
        this.f14710d = a(n4.f15117t.a());
        this.f14711e = h();
        this.f14712f = (String) o4.a(n4.f15119v, (Object) null, defaultSharedPreferences, false);
        this.f14713g = (String) o4.a(n4.f15120w, (Object) null, defaultSharedPreferences, false);
        this.f14714h = (String) o4.a(n4.f15121x, (Object) null, defaultSharedPreferences, false);
        this.f14715i = (String) o4.a(n4.f15123z, (Object) null, defaultSharedPreferences, false);
        this.j = (String) o4.a(n4.f15090B, (Object) null, defaultSharedPreferences, false);
        b(this.f14713g);
    }

    private Integer h() {
        String strA = n4.f15118u.a();
        if (this.f14708b.contains(strA)) {
            Integer num = (Integer) o4.a(strA, null, Integer.class, this.f14708b, false);
            if (num != null) {
                if (num.intValue() == 1 || num.intValue() == 0) {
                    return num;
                }
                this.f14707a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14707a.O().b("TcfManager", "Integer value (" + num + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Long l9 = (Long) o4.a(strA, null, Long.class, this.f14708b, false);
            if (l9 != null) {
                if (l9.longValue() == 1 || l9.longValue() == 0) {
                    return Integer.valueOf(l9.intValue());
                }
                this.f14707a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14707a.O().b("TcfManager", "Long value (" + l9 + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Boolean bool = (Boolean) o4.a(strA, null, Boolean.class, this.f14708b, false);
            if (bool != null) {
                return Integer.valueOf(bool.booleanValue() ? 1 : 0);
            }
            String str = (String) o4.a(strA, null, String.class, this.f14708b, false);
            if (str != null) {
                if ("1".equals(str) || "true".equals(str)) {
                    return 1;
                }
                if ("0".equals(str) || "false".equals(str)) {
                    return 0;
                }
                this.f14707a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14707a.O().b("TcfManager", AbstractC4549a.i("String value (", str, ") for ", strA, " is invalid - setting GDPR Applies to null"));
                }
                return null;
            }
        }
        return null;
    }

    public Boolean a(int i7) {
        return p6.a(i7, this.f14713g);
    }

    public boolean b() {
        return p6.a(this.f14713g);
    }

    public String c() {
        return this.f14713g;
    }

    public String d() {
        return k6.a(this.f14709c);
    }

    public Integer e() {
        return this.f14709c;
    }

    public Integer f() {
        return this.f14710d;
    }

    public Integer g() {
        return this.f14711e;
    }

    public String i() {
        return a("CMP Name", d()) + a("CMP SDK ID", this.f14709c) + a("CMP SDK Version", this.f14710d) + a(n4.f15118u.a(), this.f14711e) + a(n4.f15119v.a(), this.f14712f) + a(n4.f15120w.a(), this.f14713g);
    }

    public String j() {
        return this.f14712f;
    }

    public String k() {
        return this.f14714h;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null) {
            this.f14707a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f14707a.O().a("TcfManager", "SharedPreferences are cleared - setting all stored TC data to null");
            }
            a();
            return;
        }
        if (str.equals(n4.f15116s.a())) {
            this.f14709c = a(str);
            this.f14707a.O();
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVarO = this.f14707a.O();
                StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("SharedPreferences entry updated - key: ", str, ", value: ");
                sbK.append(this.f14709c);
                oVarO.a("TcfManager", sbK.toString());
            }
            this.f14707a.R0();
            return;
        }
        if (str.equals(n4.f15117t.a())) {
            this.f14710d = a(str);
            this.f14707a.O();
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVarO2 = this.f14707a.O();
                StringBuilder sbK2 = com.mbridge.msdk.video.bt.component.e.k("SharedPreferences entry updated - key: ", str, ", value: ");
                sbK2.append(this.f14710d);
                oVarO2.a("TcfManager", sbK2.toString());
                return;
            }
            return;
        }
        if (str.equals(n4.f15118u.a())) {
            this.f14711e = h();
            this.f14707a.O();
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVarO3 = this.f14707a.O();
                StringBuilder sbK3 = com.mbridge.msdk.video.bt.component.e.k("SharedPreferences entry updated - key: ", str, ", value: ");
                sbK3.append(this.f14711e);
                oVarO3.a("TcfManager", sbK3.toString());
                return;
            }
            return;
        }
        if (str.equals(n4.f15119v.a())) {
            this.f14712f = (String) o4.a(str, (Object) null, String.class, sharedPreferences);
            this.f14707a.O();
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVarO4 = this.f14707a.O();
                StringBuilder sbK4 = com.mbridge.msdk.video.bt.component.e.k("SharedPreferences entry updated - key: ", str, ", value: ");
                sbK4.append(this.f14712f);
                oVarO4.a("TcfManager", sbK4.toString());
            }
            this.f14707a.R0();
            return;
        }
        if (str.equals(n4.f15120w.a())) {
            this.f14713g = (String) o4.a(str, (Object) null, String.class, sharedPreferences);
            this.f14707a.O();
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVarO5 = this.f14707a.O();
                StringBuilder sbK5 = com.mbridge.msdk.video.bt.component.e.k("SharedPreferences entry updated - key: ", str, ", value: ");
                sbK5.append(this.f14713g);
                oVarO5.a("TcfManager", sbK5.toString());
            }
            b(this.f14713g);
            return;
        }
        if (str.equals(n4.f15121x.a())) {
            this.f14714h = (String) o4.a(str, (Object) null, String.class, sharedPreferences);
            this.f14707a.O();
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVarO6 = this.f14707a.O();
                StringBuilder sbK6 = com.mbridge.msdk.video.bt.component.e.k("SharedPreferences entry updated - key: ", str, ", value: ");
                sbK6.append(this.f14714h);
                oVarO6.a("TcfManager", sbK6.toString());
                return;
            }
            return;
        }
        if (str.equals(n4.f15122y.a())) {
            String str2 = (String) o4.a(str, (Object) null, String.class, sharedPreferences);
            this.f14707a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f14707a.O().a("TcfManager", AbstractC4549a.h("SharedPreferences entry updated - key: ", str, ", value: ", str2));
                return;
            }
            return;
        }
        if (str.equals(n4.f15123z.a())) {
            this.f14715i = (String) o4.a(str, (Object) null, String.class, sharedPreferences);
            this.f14707a.O();
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVarO7 = this.f14707a.O();
                StringBuilder sbK7 = com.mbridge.msdk.video.bt.component.e.k("SharedPreferences entry updated - key: ", str, ", value: ");
                sbK7.append(this.f14715i);
                oVarO7.a("TcfManager", sbK7.toString());
                return;
            }
            return;
        }
        if (str.equals(n4.f15089A.a())) {
            String str3 = (String) o4.a(str, (Object) null, String.class, sharedPreferences);
            this.f14707a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f14707a.O().a("TcfManager", AbstractC4549a.h("SharedPreferences entry updated - key: ", str, ", value: ", str3));
                return;
            }
            return;
        }
        if (!str.equals(n4.f15090B.a())) {
            if (str.contains("IABTCF_PublisherRestrictions")) {
                String str4 = (String) o4.a(str, (Object) null, String.class, sharedPreferences);
                this.f14707a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14707a.O().a("TcfManager", AbstractC4549a.h("SharedPreferences entry updated - key: ", str, ", value: ", str4));
                    return;
                }
                return;
            }
            return;
        }
        this.j = (String) o4.a(str, (Object) null, String.class, sharedPreferences);
        this.f14707a.O();
        if (com.applovin.impl.sdk.o.a()) {
            com.applovin.impl.sdk.o oVarO8 = this.f14707a.O();
            StringBuilder sbK8 = com.mbridge.msdk.video.bt.component.e.k("SharedPreferences entry updated - key: ", str, ", value: ");
            sbK8.append(this.j);
            oVarO8.a("TcfManager", sbK8.toString());
        }
    }

    private Integer a(String str) {
        if (this.f14708b.contains(str)) {
            Integer num = (Integer) o4.a(str, null, Integer.class, this.f14708b, false);
            if (num != null) {
                return num;
            }
            Long l9 = (Long) o4.a(str, null, Long.class, this.f14708b, false);
            if (l9 != null && l9.longValue() >= -2147483648L && l9.longValue() <= 2147483647L) {
                return Integer.valueOf(l9.intValue());
            }
            String str2 = (String) o4.a(str, null, String.class, this.f14708b, false);
            if (str2 != null) {
                if (StringUtils.isNumeric(str2)) {
                    return Integer.valueOf(Integer.parseInt(str2));
                }
                this.f14707a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14707a.O().b("TcfManager", AbstractC4549a.i("String value (", str2, ") for ", str, " is not numeric - storing value as null"));
                }
            }
        }
        return null;
    }

    public Boolean b(int i7) {
        String str = this.f14715i;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(p6.a(str, i7 - 1));
    }

    public Boolean c(int i7) {
        String str = this.j;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(p6.a(str, i7 - 1));
    }

    public Boolean d(int i7) {
        String str = this.f14714h;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(p6.a(str, i7 - 1));
    }

    private void b(String str) {
        this.f14707a.O();
        if (com.applovin.impl.sdk.o.a()) {
            Z1.a.y("Attempting to update consent from Additional Consent string: ", str, this.f14707a.O(), "TcfManager");
        }
        Boolean boolA = p6.a(1301, str);
        if (boolA != null) {
            if (boolA.booleanValue()) {
                this.f14707a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14707a.O().a("TcfManager", "Found AppLovin ID in the list of consented ATP IDs - setting user consent to true");
                }
                AbstractC1106l0.b(true, com.applovin.impl.sdk.k.o());
            } else {
                this.f14707a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f14707a.O().a("TcfManager", "Could not find AppLovin ID in the list of consented ATP IDs - setting user consent to false");
                }
                AbstractC1106l0.b(false, com.applovin.impl.sdk.k.o());
            }
            this.f14707a.R0();
            return;
        }
        this.f14707a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f14707a.O().a("TcfManager", "AC string is not valid or AppLovin was not listed on the CMP flow - no consent update");
        }
    }

    private void a() {
        this.f14709c = null;
        this.f14711e = null;
        this.f14712f = null;
        this.f14713g = null;
        this.f14714h = null;
    }

    private String a(String str, Object obj) {
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("\n", str, " - ");
        sbK.append(obj != null ? obj.toString() : "No value set");
        return sbK.toString();
    }
}
