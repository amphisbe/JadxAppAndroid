package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
public class dn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f21372a = "plc001_t_re";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f21373b = "wlpauct2";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f21374c = "plc001_pd_ptip_pi";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f21375d = "wiipaot";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f21376e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f21377f = "a1_p_s_p_s";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f21378g = "a1_p_s_p_s_c_b";
    public static dn j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SharedPreferences f21379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SharedPreferences.Editor f21380i;

    public dn(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(bg.f21110r, 4);
            this.f21379h = sharedPreferences;
            this.f21380i = sharedPreferences.edit();
        } catch (Throwable unused) {
        }
    }

    public int a(String str, int i7) {
        try {
            return this.f21379h.getInt(str, i7);
        } catch (Throwable unused) {
            return i7;
        }
    }

    public void b(String str, String str2) {
        try {
            this.f21380i.putString(str, str2);
            this.f21380i.apply();
        } catch (Exception unused) {
        }
    }

    public long a(String str) {
        return this.f21379h.getLong(str, 0L);
    }

    public boolean b(String str) {
        return this.f21379h.getBoolean(str, false);
    }

    public static dn a() {
        return j;
    }

    public static synchronized dn a(Context context) {
        try {
            if (j == null) {
                j = new dn(context);
            }
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }

    public String a(String str, String str2) {
        return this.f21379h.getString(str, str2);
    }

    public void a(String str, int i7, boolean z3) {
        try {
            this.f21380i.putInt(str, i7);
            if (z3) {
                this.f21380i.apply();
            }
        } catch (Throwable unused) {
        }
    }

    public void a(String str, long j9, boolean z3) {
        try {
            this.f21380i.putLong(str, j9);
            if (z3) {
                this.f21380i.apply();
            }
        } catch (Throwable unused) {
        }
    }

    public void a(String str, Boolean bool, boolean z3) {
        try {
            SharedPreferences.Editor editor = this.f21380i;
            if (editor != null) {
                editor.putBoolean(str, bool.booleanValue());
                if (z3) {
                    this.f21380i.apply();
                }
            }
        } catch (Exception unused) {
        }
    }
}
