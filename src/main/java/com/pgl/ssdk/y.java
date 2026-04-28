package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.input.InputManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.InputDevice;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f30733a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f30734b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f30735c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f30736d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f30737e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f30738f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f30739g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f30740h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static InputManager f30741i;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f30742a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f30743b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f30744c;

        public a(String str, Context context, int i7) {
            this.f30742a = str;
            this.f30743b = context;
            this.f30744c = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y.f30739g) {
                com.pgl.ssdk.ces.a.meta(171, null, this.f30742a);
            }
            InputManager inputManagerB = y.b(this.f30743b);
            if (inputManagerB == null) {
                return;
            }
            InputDevice inputDevice = inputManagerB.getInputDevice(this.f30744c);
            y.h();
            if (inputDevice == null) {
                y.b();
                y.c();
                y.c("nihc");
            } else if (inputDevice.isVirtual()) {
                y.d();
                y.e();
                y.c("vihc");
            } else {
                if (Build.VERSION.SDK_INT < 29 || !inputDevice.isExternal()) {
                    return;
                }
                y.f();
                y.g();
                y.c("eihc");
            }
        }
    }

    public static /* synthetic */ int b() {
        int i7 = f30735c;
        f30735c = i7 + 1;
        return i7;
    }

    public static /* synthetic */ int c() {
        int i7 = f30738f;
        f30738f = i7 + 1;
        return i7;
    }

    public static /* synthetic */ int d() {
        int i7 = f30733a;
        f30733a = i7 + 1;
        return i7;
    }

    public static /* synthetic */ int e() {
        int i7 = f30736d;
        f30736d = i7 + 1;
        return i7;
    }

    public static /* synthetic */ int f() {
        int i7 = f30734b;
        f30734b = i7 + 1;
        return i7;
    }

    public static /* synthetic */ int g() {
        int i7 = f30737e;
        f30737e = i7 + 1;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h() {
        if (f30740h) {
            return;
        }
        try {
            SharedPreferences sharedPreferencesA = x0.a(z.b());
            if (sharedPreferencesA != null) {
                f30738f = sharedPreferencesA.getInt("nihc", 0);
                f30737e = sharedPreferencesA.getInt("eihc", 0);
                f30736d = sharedPreferencesA.getInt("vihc", 0);
                f30740h = true;
            }
        } catch (Throwable unused) {
        }
    }

    public static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        h();
        str.getClass();
        switch (str) {
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str) {
        try {
            SharedPreferences sharedPreferencesA = x0.a(z.b());
            if (sharedPreferencesA != null) {
                sharedPreferencesA.edit().putInt(str, sharedPreferencesA.getInt(str, 0) + 1).apply();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.view.MotionEvent r2, android.content.Context r3) {
        /*
            if (r2 == 0) goto L4f
            if (r3 == 0) goto L4f
            boolean r0 = com.pgl.ssdk.y.f30739g
            if (r0 == 0) goto L42
            r0 = 0
            int r0 = r2.getToolType(r0)     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L1c
            int r0 = r2.getSource()     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L1c
            int r0 = r2.getSource()     // Catch: java.lang.Throwable -> L42
            r1 = 2
            if (r0 != r1) goto L42
        L1c:
            java.lang.Exception r0 = new java.lang.Exception     // Catch: java.lang.Throwable -> L42
            r0.<init>()     // Catch: java.lang.Throwable -> L42
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()     // Catch: java.lang.Throwable -> L42
            java.lang.String r0 = java.util.Arrays.toString(r0)     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = "android.view.InputEventReceiver"
            boolean r1 = r0.contains(r1)     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L42
            java.lang.String r1 = "android.view.ViewRootImpl$WindowInputEventReceiver"
            boolean r1 = r0.contains(r1)     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L42
            java.lang.String r1 = "android.view.ViewRootImpl$InputStage"
            boolean r1 = r0.contains(r1)     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L42
            goto L43
        L42:
            r0 = 0
        L43:
            int r2 = r2.getDeviceId()
            com.pgl.ssdk.y$a r1 = new com.pgl.ssdk.y$a
            r1.<init>(r0, r3, r2)
            com.pgl.ssdk.r0.b(r1)
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.y.a(android.view.MotionEvent, android.content.Context):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputManager b(Context context) {
        if (f30741i == null) {
            f30741i = (InputManager) context.getSystemService("input");
        }
        return f30741i;
    }

    public static void a(JSONObject jSONObject) {
        h();
        try {
            jSONObject.put("vihc", f30736d);
            jSONObject.put("eihc", f30737e);
            jSONObject.put("nihc", f30738f);
            jSONObject.put("vic", f30733a);
            jSONObject.put("nic", f30735c);
            jSONObject.put("eic", f30734b);
        } catch (JSONException unused) {
        }
    }
}
