package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.p0;
import com.vungle.ads.internal.model.Cookie;

/* JADX INFO: loaded from: classes3.dex */
public class e implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25185a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25186b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25187c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25188d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25189e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f25190f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f25191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f25192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f25193i;
    private boolean j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f25194l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final SharedPreferences f25195m;

    public interface a {
        void a();
    }

    public e(Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext());
        this.f25195m = defaultSharedPreferences;
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        }
        a();
    }

    private void a() {
        SharedPreferences sharedPreferences = this.f25195m;
        if (sharedPreferences != null) {
            d(sharedPreferences.getString("IABTCF_TCString", ""));
            a(this.f25195m.getInt(Cookie.IABTCF_GDPR_APPLIES, 0));
            c(this.f25195m.getString("IABTCF_PurposeConsents", ""));
            e(this.f25195m.getString("IABTCF_VendorConsents", ""));
            b(this.f25195m.getString("IABTCF_AddtlConsent", ""));
        }
    }

    public String b() {
        return this.f25185a;
    }

    public void c(String str) {
        this.f25191g = a(str, 1);
        this.f25192h = a(str, 2);
        this.f25186b = str;
    }

    public void d(String str) {
        this.f25185a = str;
    }

    public void e(String str) {
        this.f25193i = a(str, 867);
        this.f25187c = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSharedPreferenceChanged(android.content.SharedPreferences r12, java.lang.String r13) {
        /*
            r11 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r13)     // Catch: java.lang.Throwable -> L25
            if (r0 != 0) goto L8e
            int r0 = r13.hashCode()     // Catch: java.lang.Throwable -> L25
            r1 = 2
            java.lang.String r2 = "IABTCF_PurposeConsents"
            r3 = 1
            java.lang.String r4 = "IABTCF_gdprApplies"
            r5 = 0
            java.lang.String r6 = "IABTCF_TCString"
            r7 = 4
            java.lang.String r8 = "IABTCF_AddtlConsent"
            r9 = 3
            java.lang.String r10 = "IABTCF_VendorConsents"
            switch(r0) {
                case -2004976699: goto L40;
                case 83641339: goto L38;
                case 1218895378: goto L30;
                case 1342914771: goto L28;
                case 1450203731: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L48
        L1d:
            boolean r13 = r13.equals(r10)     // Catch: java.lang.Throwable -> L25
            if (r13 == 0) goto L48
            r13 = r9
            goto L49
        L25:
            r12 = move-exception
            goto L85
        L28:
            boolean r13 = r13.equals(r8)     // Catch: java.lang.Throwable -> L25
            if (r13 == 0) goto L48
            r13 = r7
            goto L49
        L30:
            boolean r13 = r13.equals(r6)     // Catch: java.lang.Throwable -> L25
            if (r13 == 0) goto L48
            r13 = r5
            goto L49
        L38:
            boolean r13 = r13.equals(r4)     // Catch: java.lang.Throwable -> L25
            if (r13 == 0) goto L48
            r13 = r3
            goto L49
        L40:
            boolean r13 = r13.equals(r2)     // Catch: java.lang.Throwable -> L25
            if (r13 == 0) goto L48
            r13 = r1
            goto L49
        L48:
            r13 = -1
        L49:
            java.lang.String r0 = ""
            if (r13 == 0) goto L76
            if (r13 == r3) goto L6e
            if (r13 == r1) goto L66
            if (r13 == r9) goto L5e
            if (r13 == r7) goto L56
            goto L7d
        L56:
            java.lang.String r12 = r12.getString(r8, r0)     // Catch: java.lang.Throwable -> L25
            r11.b(r12)     // Catch: java.lang.Throwable -> L25
            goto L7d
        L5e:
            java.lang.String r12 = r12.getString(r10, r0)     // Catch: java.lang.Throwable -> L25
            r11.e(r12)     // Catch: java.lang.Throwable -> L25
            goto L7d
        L66:
            java.lang.String r12 = r12.getString(r2, r0)     // Catch: java.lang.Throwable -> L25
            r11.c(r12)     // Catch: java.lang.Throwable -> L25
            goto L7d
        L6e:
            int r12 = r12.getInt(r4, r5)     // Catch: java.lang.Throwable -> L25
            r11.a(r12)     // Catch: java.lang.Throwable -> L25
            goto L7d
        L76:
            java.lang.String r12 = r12.getString(r6, r0)     // Catch: java.lang.Throwable -> L25
            r11.d(r12)     // Catch: java.lang.Throwable -> L25
        L7d:
            com.mbridge.msdk.foundation.controller.e$a r12 = r11.f25194l     // Catch: java.lang.Throwable -> L25
            if (r12 == 0) goto L8e
            r12.a()     // Catch: java.lang.Throwable -> L25
            goto L8e
        L85:
            java.lang.String r12 = r12.getMessage()
            java.lang.String r13 = "TCStringManager"
            com.mbridge.msdk.foundation.tools.p0.b(r13, r12)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.controller.e.onSharedPreferenceChanged(android.content.SharedPreferences, java.lang.String):void");
    }

    public void b(String str) {
        this.f25188d = str;
        if (TextUtils.isEmpty(str)) {
            this.j = true;
            return;
        }
        if (MBridgeConstans.GOOGLE_ATP_ID == -1) {
            this.k = false;
            return;
        }
        this.k = true;
        try {
            String[] strArrSplit = str.split("~");
            if (strArrSplit.length > 1) {
                if (TextUtils.isEmpty(strArrSplit[1])) {
                    this.j = false;
                } else {
                    this.j = str.contains(String.valueOf(MBridgeConstans.GOOGLE_ATP_ID));
                }
            }
        } catch (Throwable th) {
            p0.b("TCStringManager", th.getMessage());
        }
    }

    public boolean c() {
        if (this.f25189e == 0) {
            a(true);
            return this.f25190f;
        }
        if (MBridgeConstans.VERIFY_ATP_CONSENT) {
            a((this.f25193i || (this.k && this.j)) && this.f25191g && this.f25192h);
        } else {
            a(this.f25193i && this.f25191g && this.f25192h);
        }
        return this.f25190f;
    }

    public void a(a aVar) {
        if (aVar != null) {
            this.f25194l = aVar;
        }
    }

    public void a(int i7) {
        this.f25189e = i7;
    }

    public void a(boolean z3) {
        this.f25190f = z3;
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("[01]+");
    }

    private boolean a(String str, int i7) {
        return a(str) && i7 <= str.length() && i7 >= 1 && '1' == str.charAt(i7 - 1);
    }
}
