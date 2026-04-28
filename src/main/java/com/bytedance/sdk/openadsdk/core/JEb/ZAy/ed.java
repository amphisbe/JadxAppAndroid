package com.bytedance.sdk.openadsdk.core.JEb.ZAy;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.util.ArrayMap;
import androidx.core.app.NotificationCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static volatile ed ZAy;
    private final ArrayList<String> ed = new ArrayList<>();
    private final AtomicBoolean JXf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f18479pc = System.currentTimeMillis();
    private long ys = 0;
    private long HFI = 0;
    private String qQ = "";
    private String CjQ = "";
    private String JEb = "";
    private boolean cMH = false;
    private boolean par = false;

    public static ed ZAy(Application application) {
        if (ZAy == null) {
            synchronized (ed.class) {
                try {
                    if (ZAy == null) {
                        ed edVar = new ed();
                        ZAy = edVar;
                        edVar.cMH = ZAy((Context) application);
                        ZAy.par = ZAy(application.getApplicationContext(), "android.permission.SYSTEM_ALERT_WINDOW") == 0;
                        ZAy.ZAy();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public void ed(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.ed.contains(localClassName)) {
            this.ed.remove(localClassName);
        }
        if (this.ed.size() == 0) {
            this.f18479pc = System.currentTimeMillis();
            this.JXf.set(true);
            this.CjQ = localClassName;
        }
    }

    private static int ZAy(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        } catch (Throwable unused) {
            return -1;
        }
    }

    private static boolean ZAy(Context context) {
        ApplicationInfo applicationInfo;
        return (context == null || (applicationInfo = context.getApplicationInfo()) == null || (applicationInfo.flags & 1) <= 0) ? false : true;
    }

    public void ZAy(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.ed.size() == 0) {
            this.qQ = localClassName;
            this.ys = System.currentTimeMillis();
            this.HFI = System.currentTimeMillis() - this.f18479pc;
            this.JXf.set(false);
        }
        if (!this.ed.contains(localClassName)) {
            this.ed.add(localClassName);
        }
        if (localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity") || localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity")) {
            return;
        }
        this.JEb = localClassName;
    }

    private void ZAy() {
        int size;
        boolean z3 = true;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objInvoke);
            if (arrayMap != null && (size = arrayMap.size()) > 0) {
                Class<?> cls2 = Class.forName("android.app.ActivityThread$ActivityClientRecord");
                Field declaredField2 = cls2.getDeclaredField("stopped");
                declaredField2.setAccessible(true);
                Field declaredField3 = cls2.getDeclaredField("activity");
                declaredField3.setAccessible(true);
                for (int i7 = 0; i7 < size; i7++) {
                    Object objValueAt = arrayMap.valueAt(i7);
                    if (!((Boolean) declaredField2.get(objValueAt)).booleanValue()) {
                        String localClassName = ((Activity) declaredField3.get(objValueAt)).getLocalClassName();
                        if (!this.ed.contains(localClassName)) {
                            this.ed.add(localClassName);
                        }
                    }
                }
                AtomicBoolean atomicBoolean = this.JXf;
                if (this.ed.size() > 0) {
                    z3 = false;
                }
                atomicBoolean.set(z3);
            }
        } catch (Throwable unused) {
        }
    }

    public String ZAy(String str, long j, int i7) {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j9 = jCurrentTimeMillis - this.ys;
        long j10 = jCurrentTimeMillis - j;
        int i9 = j10 < 500 ? 1 : 0;
        if (this.JXf.get() && this.par) {
            i9 |= 2;
        }
        if (!this.JXf.get() && this.HFI >= 5000 && j9 < 1000) {
            i9 = this.CjQ.equals(this.JEb) ? i9 | 4 : i9 | 8;
        }
        try {
            string = new JSONObject().put("rst", i9).put("adtag", str).put("bakdur", this.HFI).put("rit", i7).put("poptime", j9).put("unlocktime", j10).put("bakground", this.JXf).put("alert", this.par).put(NotificationCompat.CATEGORY_SYSTEM, this.cMH).put("actsize", this.ed.size()).put("mutiproc", com.bytedance.sdk.openadsdk.multipro.ed.JXf()).toString();
        } catch (JSONException unused) {
            string = "";
        }
        this.qQ = "";
        this.HFI = 0L;
        this.ys = 0L;
        this.f18479pc = System.currentTimeMillis();
        return string;
    }
}
