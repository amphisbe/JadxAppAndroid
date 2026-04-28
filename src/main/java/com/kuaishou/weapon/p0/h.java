package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f21399a = "re_po_rt";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h f21400e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences f21401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences.Editor f21402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f21403d;

    public h(Context context) {
        try {
            this.f21403d = context;
            SharedPreferences sharedPreferences = context.getSharedPreferences("re_po_rt", 4);
            this.f21401b = sharedPreferences;
            this.f21402c = sharedPreferences.edit();
        } catch (Throwable unused) {
        }
    }

    public long a(String str, long j) {
        return this.f21401b.getLong(str, j);
    }

    public int b(String str) {
        try {
            return this.f21401b.getInt(str, 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    public int c(String str) {
        try {
            return this.f21401b.getInt(str, 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    public long d(String str) {
        return this.f21401b.getLong(str, 0L);
    }

    public boolean e(String str) {
        return this.f21401b.getBoolean(str, false);
    }

    public h(Context context, String str) {
        try {
            this.f21403d = context;
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 4);
            this.f21401b = sharedPreferences;
            this.f21402c = sharedPreferences.edit();
        } catch (Throwable unused) {
        }
    }

    public static h a() {
        return f21400e;
    }

    public int b(String str, int i7) {
        try {
            return this.f21401b.getInt(str, i7);
        } catch (Exception unused) {
            return i7;
        }
    }

    public int c(String str, int i7) {
        try {
            return this.f21401b.getInt(str, i7);
        } catch (Exception unused) {
            return i7;
        }
    }

    public void d(String str, int i7) {
        this.f21402c.putInt(str, i7);
        this.f21402c.apply();
    }

    public static synchronized h a(Context context, String str) {
        try {
            if (f21400e == null) {
                synchronized (h.class) {
                    try {
                        if (f21400e == null) {
                            f21400e = new h(context, str);
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f21400e;
    }

    public Context b() {
        return this.f21403d;
    }

    public void c() {
        try {
            this.f21402c.apply();
        } catch (Throwable unused) {
        }
    }

    public String a(String str) {
        return this.f21401b.getString(str, "");
    }

    public String b(String str, String str2) {
        return this.f21401b.getString(str, str2);
    }

    public void c(String str, String str2) {
        try {
            this.f21402c.putString(str, str2);
            this.f21402c.apply();
        } catch (Exception unused) {
        }
    }

    public void a(Context context) {
        this.f21403d = context;
    }

    public String b(String str, String str2, boolean z3) {
        String strB = b(str, "");
        return !TextUtils.isEmpty(strB) ? z3 ? c.b(strB, 2) : strB : str2;
    }

    public void c(String str, String str2, boolean z3) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            if (z3) {
                str2 = c.b(str2.getBytes(), 2);
            }
            this.f21402c.putString(str, str2);
            this.f21402c.apply();
        } catch (Throwable unused) {
        }
    }

    public void a(String str, int i7) {
        try {
            this.f21402c.putInt(str, i7);
            this.f21402c.apply();
        } catch (Throwable unused) {
        }
    }

    public void b(String str, long j) {
        this.f21402c.putLong(str, j);
        this.f21402c.apply();
    }

    public void a(String str, int i7, boolean z3) {
        try {
            this.f21402c.putInt(str, i7);
            if (z3) {
                this.f21402c.apply();
            }
        } catch (Throwable unused) {
        }
    }

    public void a(String str, Boolean bool) {
        this.f21402c.putBoolean(str, bool.booleanValue());
        this.f21402c.apply();
    }

    public void a(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            this.f21402c.putString(str, str2);
            this.f21402c.apply();
        } catch (Throwable unused) {
        }
    }

    public void a(String str, String str2, boolean z3) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            this.f21402c.putString(str, str2);
            if (z3) {
                this.f21402c.apply();
            }
        } catch (Throwable unused) {
        }
    }
}
