package com.ss.ttvideoengine.utils;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.j;
import com.google.gson.o;

/* JADX INFO: loaded from: classes4.dex */
public final class Utils {
    private static Object sGson;
    private static boolean sGsonNotFound;

    private Utils() {
    }

    @Nullable
    public static String toJson(Object obj) {
        if (obj == null || sGsonNotFound) {
            return null;
        }
        if (sGson == null) {
            try {
                j jVar = o.f20653u;
                sGson = o.class.newInstance();
                sGsonNotFound = false;
            } catch (Throwable unused) {
                sGsonNotFound = true;
            }
        }
        Object obj2 = sGson;
        if (obj2 != null) {
            try {
                Object objInvoke = obj2.getClass().getDeclaredMethod("toJson", Object.class).invoke(sGson, obj);
                if (objInvoke instanceof String) {
                    return String.valueOf(objInvoke);
                }
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static String toString(Object obj) {
        String json = toJson(obj);
        return !TextUtils.isEmpty(json) ? json : String.valueOf(obj);
    }
}
