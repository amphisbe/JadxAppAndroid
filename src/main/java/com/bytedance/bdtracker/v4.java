package com.bytedance.bdtracker;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static i4<SharedPreferences> f18025a = new a();

    public static class a extends i4<SharedPreferences> {
        @Override // com.bytedance.bdtracker.i4
        public SharedPreferences a(Object[] objArr) {
            return f4.a((Context) objArr[0], "ug_install_settings_pref", 0);
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f18026a;

        public b(Context context) {
            this.f18026a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            v4.f18025a.b(this.f18026a).edit().putBoolean("_install_started_v2", true).apply();
        }
    }

    public static boolean a() {
        return true;
    }

    public static void a(Context context) {
        x.f18048a.submit(new b(context));
    }
}
