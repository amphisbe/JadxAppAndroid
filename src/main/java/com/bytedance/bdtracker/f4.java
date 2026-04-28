package com.bytedance.bdtracker;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.util.HardwareUtils;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class f4 extends u3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static f4 f17560f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f17561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f17562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17563e;

    public interface a {
    }

    public f4(Context context, String str, String str2) {
        this.f17563e = false;
        this.f17561c = a(context, str, 0);
        this.f17562d = a(context, str2, 0);
    }

    public static SharedPreferences a(Context context, String str, int i7) {
        Context contextCreateDeviceProtectedStorageContext;
        Throwable th;
        try {
            contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        } catch (Throwable th2) {
            contextCreateDeviceProtectedStorageContext = context;
            th = th2;
        }
        try {
            if (!contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, str)) {
                LoggerImpl.global().warn(Collections.singletonList("SharedPreferenceCacheHelper"), "Failed to migrate shared preferences.", new Object[0]);
            }
        } catch (Throwable th3) {
            th = th3;
            LoggerImpl.global().error(Collections.singletonList("SharedPreferenceCacheHelper"), "Create protected storage context failed", th, new Object[0]);
        }
        return contextCreateDeviceProtectedStorageContext.getSharedPreferences(str, i7);
    }

    @Override // com.bytedance.bdtracker.u3
    public String b(String str) {
        return c(str).getString(str, null);
    }

    public SharedPreferences c(String str) {
        SharedPreferences sharedPreferences;
        return (!"device_id".equals(str) || (sharedPreferences = this.f17562d) == null) ? this.f17561c : sharedPreferences;
    }

    public f4(Context context, String str, boolean z3) {
        this.f17563e = false;
        this.f17561c = a(context, str, 0);
        this.f17563e = z3;
    }

    public static synchronized f4 a(Context context) {
        try {
            if (f17560f == null) {
                f17560f = new f4(context, "_global_cache", true);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f17560f;
    }

    @Override // com.bytedance.bdtracker.u3
    public void a(String str) {
        SharedPreferences sharedPreferencesC = c(str);
        if (sharedPreferencesC != null && sharedPreferencesC.contains(str)) {
            c(str).edit().remove(str).apply();
        }
        super.a(str);
    }

    @Override // com.bytedance.bdtracker.u3
    public void a(String str, String str2) {
        if (this.f17563e || !TextUtils.isEmpty(str2)) {
            SharedPreferences.Editor editorEdit = c(str).edit();
            if (this.f17563e && str2 == null) {
                str2 = "";
            }
            editorEdit.putString(str, str2);
            editorEdit.apply();
        }
    }

    public synchronized String a(String str, a aVar) {
        if (c(str).contains(str)) {
            return c(str).getString(str, null);
        }
        String strA = aVar != null ? ((HardwareUtils.a) aVar).a() : null;
        a(str, strA);
        return strA;
    }
}
