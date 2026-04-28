package com.kwai.network.a;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class r7 {
    public static String a(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        int length = str2.length();
        int i7 = -1;
        while (true) {
            if (length >= str.length()) {
                length = -1;
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt < '0' || cCharAt > '9') {
                if (i7 != -1) {
                    break;
                }
            } else if (i7 == -1) {
                i7 = length;
            }
            length++;
        }
        if (i7 == -1) {
            return null;
        }
        return length == -1 ? str.substring(i7) : str.substring(i7, length);
    }

    public static boolean a(Context context, @NonNull String... strArr) {
        if (context == null) {
            return false;
        }
        try {
            for (String str : strArr) {
                if (context.checkPermission(str, Process.myPid(), Process.myUid()) == -1) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    public static boolean a(int i7) {
        return Build.VERSION.SDK_INT >= i7;
    }

    @Nullable
    public static String a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object objA;
        if (TextUtils.isEmpty(n7.f22823a)) {
            String str = "";
            String processName = Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : "";
            n7.f22823a = processName;
            if (TextUtils.isEmpty(processName)) {
                try {
                    objA = j7.a(Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()), "currentProcessName", new Object[0]);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                String str2 = objA instanceof String ? (String) objA : "";
                n7.f22823a = str2;
                if (TextUtils.isEmpty(str2)) {
                    if (context != null) {
                        int iMyPid = Process.myPid();
                        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                ActivityManager.RunningAppProcessInfo next = it.next();
                                if (next.pid == iMyPid) {
                                    str = next.processName;
                                    break;
                                }
                            }
                        }
                    }
                    n7.f22823a = str;
                    return str;
                }
            }
        }
        return n7.f22823a;
    }
}
