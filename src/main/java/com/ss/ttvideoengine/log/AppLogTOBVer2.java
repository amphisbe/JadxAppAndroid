package com.ss.ttvideoengine.log;

import com.bytedance.applog.AppLog;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.vodsetting.Module;
import com.pandora.common.applog.AppLogWrapper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AppLogTOBVer2 implements IVideoEventUploader {
    public static final String APPLOGWRAPPE_CLASS_NAME = "com.pandora.common.applog.AppLogWrapper";
    public static final String APPLOG_CLASS_NAME = "com.bytedance.applog.AppLog";
    private static final String TAG = "AppLogTOBVer2";
    private static Class<?> sAppLogClass;
    private static Class<?> sAppLogWrapperClass;
    private static AppLogTOBVer2 sInstance;

    private AppLogTOBVer2() {
    }

    private static Class<?> getAppLogClass() throws ClassNotFoundException {
        Class<?> cls;
        synchronized (AppLogTOBVer2.class) {
            try {
                if (sAppLogClass == null) {
                    IAppLogInstance iAppLogInstance = AppLog.f17258a;
                    sAppLogClass = AppLog.class;
                }
                cls = sAppLogClass;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cls;
    }

    private static Class<?> getAppLogWrapperClass() throws ClassNotFoundException {
        Class<?> cls;
        synchronized (AppLogTOBVer2.class) {
            try {
                if (sAppLogWrapperClass == null) {
                    int i7 = AppLogWrapper.f30576a;
                    sAppLogWrapperClass = AppLogWrapper.class;
                }
                cls = sAppLogWrapperClass;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cls;
    }

    public static String getDeviceID() {
        try {
            Class<?> appLogWrapperClass = getAppLogWrapperClass();
            Method declaredMethod = appLogWrapperClass.getDeclaredMethod("getDid", null);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(appLogWrapperClass, null);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static synchronized AppLogTOBVer2 instance() {
        try {
            if (sInstance == null) {
                sInstance = new AppLogTOBVer2();
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    public static boolean isAppLogVer2Exist() {
        try {
            if (getAppLogClass() != null) {
                return getAppLogWrapperClass() != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventUploader
    public void onUplaod(String str, JSONObject jSONObject) {
        try {
            Class<?> appLogWrapperClass = getAppLogWrapperClass();
            Method declaredMethod = appLogWrapperClass.getDeclaredMethod(Module.UPLOAD, String.class, JSONObject.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(appLogWrapperClass, str, jSONObject);
            TTVideoEngineLog.d(TAG, "onUpload " + str + " " + jSONObject);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
