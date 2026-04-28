package com.apm.insight.i;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.apm.insight.runtime.o;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile UUID f13045a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f13046b = "";

    private a(Context context) {
        String string;
        if (f13045a == null) {
            synchronized (a.class) {
                if (f13045a == null) {
                    String strC = o.a().c();
                    if (strC != null) {
                        f13045a = UUID.fromString(strC);
                    } else {
                        try {
                            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                        } catch (Throwable unused) {
                            string = null;
                        }
                        try {
                            if (string != null) {
                                f13045a = UUID.nameUUIDFromBytes(string.getBytes("utf8"));
                            } else {
                                f13045a = UUID.randomUUID();
                            }
                        } catch (Throwable unused2) {
                        }
                        try {
                            o.a().b(f13045a.toString());
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        }
    }

    public static synchronized String a(Context context) {
        try {
            if (TextUtils.isEmpty(f13046b)) {
                new a(context);
                UUID uuid = f13045a;
                if (uuid != null) {
                    f13046b = uuid.toString();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f13046b;
    }
}
