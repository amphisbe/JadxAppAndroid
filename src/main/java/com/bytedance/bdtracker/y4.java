package com.bytedance.bdtracker;

import android.os.SystemProperties;
import com.bytedance.applog.log.LoggerImpl;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class y4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Object f18079b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f18080a = Collections.singletonList("SystemPropertiesProxy");

    public final Object a() {
        if (f18079b == null) {
            synchronized (y4.class) {
                try {
                    if (f18079b == null) {
                        f18079b = Class.forName("android.os.SystemProperties").newInstance();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                } finally {
                }
            }
        }
        return f18079b;
    }

    public String a(String str) {
        try {
            return SystemProperties.get(str);
        } catch (Throwable th) {
            LoggerImpl.global().error(this.f18080a, "Get key:{} value failed", th, str);
            try {
                Object objA = a();
                return (String) objA.getClass().getMethod("get", String.class).invoke(objA, str);
            } catch (Throwable th2) {
                LoggerImpl.global().error(this.f18080a, "Get key:{} value by reflection failed", th2, str);
                return "";
            }
        }
    }
}
