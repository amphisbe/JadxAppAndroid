package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class v {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static JSONObject f21532h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f21533i = "1";
    public static final String j = "2";
    public static final String k = "3";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f21534l = "4";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f21535m = "5";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f21536n = "6";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f21537o = "7";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f21539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f21543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21544g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PackageInfo f21545p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ApplicationInfo f21546q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Context f21547r;

    public v(ApplicationInfo applicationInfo, Context context) {
        this.f21546q = applicationInfo;
        this.f21547r = context;
    }

    public int a() {
        return this.f21538a;
    }

    public String b() {
        return this.f21542e;
    }

    public String c() {
        return this.f21543f;
    }

    public long d() {
        return this.f21539b;
    }

    public String e() {
        return this.f21541d;
    }

    public long f() {
        return this.f21540c;
    }

    public int g() {
        return this.f21544g;
    }

    public void h() {
        PackageInfo packageInfo = this.f21545p;
        if (packageInfo == null && this.f21546q == null) {
            return;
        }
        if (packageInfo == null) {
            try {
                if (this.f21546q != null) {
                    this.f21545p = this.f21547r.getPackageManager().getPackageInfo(this.f21546q.packageName, 0);
                }
            } catch (Exception unused) {
            }
        }
        PackageInfo packageInfo2 = this.f21545p;
        a(packageInfo2 == null ? this.f21546q.packageName : packageInfo2.packageName);
        PackageInfo packageInfo3 = this.f21545p;
        a((packageInfo3 == null ? this.f21546q : packageInfo3.applicationInfo).flags & 1);
        b(j());
        PackageInfo packageInfo4 = this.f21545p;
        if (packageInfo4 != null) {
            a(packageInfo4.firstInstallTime);
            b(this.f21545p.lastUpdateTime);
            c(this.f21545p.versionName);
            b(this.f21545p.versionCode);
        }
    }

    public void i() {
        PackageInfo packageInfo = this.f21545p;
        if (packageInfo == null && this.f21546q == null) {
            return;
        }
        if (packageInfo == null) {
            try {
                if (this.f21546q != null) {
                    this.f21545p = this.f21547r.getPackageManager().getPackageInfo(this.f21546q.packageName, 0);
                }
            } catch (Exception unused) {
            }
        }
        PackageInfo packageInfo2 = this.f21545p;
        a(packageInfo2 == null ? this.f21546q.packageName : packageInfo2.packageName);
        PackageInfo packageInfo3 = this.f21545p;
        a((packageInfo3 == null ? this.f21546q : packageInfo3.applicationInfo).flags & 1);
        PackageInfo packageInfo4 = this.f21545p;
        if (packageInfo4 != null) {
            a(packageInfo4.firstInstallTime);
            b(this.f21545p.lastUpdateTime);
            c(this.f21545p.versionName);
            b(this.f21545p.versionCode);
        }
    }

    public String j() {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageInfo = this.f21545p;
            if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
                ApplicationInfo applicationInfo2 = this.f21546q;
                if (applicationInfo2 != null) {
                    String string = applicationInfo2.loadLabel(this.f21547r.getPackageManager()).toString();
                    if (!TextUtils.isEmpty(string)) {
                        return string;
                    }
                }
            } else {
                String string2 = applicationInfo.loadLabel(this.f21547r.getPackageManager()).toString();
                if (!TextUtils.isEmpty(string2)) {
                    return string2;
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public JSONObject k() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("1", c());
            jSONObject.put("2", b());
            jSONObject.put("3", e());
            jSONObject.put("4", g());
            jSONObject.put("5", a());
            jSONObject.put("6", d());
            jSONObject.put("7", f());
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public v(PackageInfo packageInfo, Context context) {
        this.f21545p = packageInfo;
        this.f21547r = context;
    }

    public void a(int i7) {
        this.f21538a = i7;
    }

    public void b(int i7) {
        this.f21544g = i7;
    }

    public void c(String str) {
        this.f21541d = str;
    }

    public void a(long j9) {
        this.f21539b = j9;
    }

    public void b(long j9) {
        this.f21540c = j9;
    }

    public void a(String str) {
        this.f21542e = str;
    }

    public void b(String str) {
        this.f21543f = str;
    }
}
