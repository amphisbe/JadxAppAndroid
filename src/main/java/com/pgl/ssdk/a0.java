package com.pgl.ssdk;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Display;

/* JADX INFO: loaded from: classes3.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile DisplayManager.DisplayListener f30582a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f30583b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f30584c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f30585d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f30586e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile boolean f30587f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile boolean f30588g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static DisplayManager f30589h;

    public static class a implements DisplayManager.DisplayListener {
        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i7) {
            a0.b(i7, 1);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i7) {
            a0.b(i7, 3);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i7) {
            a0.b(i7, 2);
        }
    }

    public static void b(Context context) {
        Handler handlerB;
        if (f30583b) {
            return;
        }
        if (f30582a == null) {
            f30582a = new a();
        }
        if (f30589h == null) {
            f30589h = (DisplayManager) context.getSystemService("display");
        }
        if (f30589h == null || (handlerB = r0.b()) == null) {
            return;
        }
        try {
            f30589h.registerDisplayListener(f30582a, handlerB);
            f30583b = true;
        } catch (Exception unused) {
        }
    }

    private static String a(Display display) {
        String name = display.getName();
        boolean z3 = false;
        Object objA = v0.a(display, display.getClass(), "getType", new Class[0], new Object[0]);
        Object objA2 = v0.a(display, display.getClass(), "getOwnerPackageName", new Class[0], new Object[0]);
        Object objA3 = v0.a(null, display.getClass(), "TYPE_VIRTUAL", null);
        if (objA != null && objA3 != null && ((Integer) objA).intValue() == ((Integer) objA3).intValue()) {
            z3 = true;
        }
        return String.format("%s#%s#%b", objA2, name, Boolean.valueOf(z3));
    }

    private static String a(int i7) {
        Display display = f30589h.getDisplay(i7);
        return display != null ? a(display) : "pd";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(int i7, int i9) {
        if (i7 == 0) {
            return;
        }
        try {
            String strA = a(i7);
            if (i9 == 1) {
                if (strA.equals(f30584c)) {
                    return;
                }
                f30584c = strA;
            } else {
                if (i9 != 2) {
                    if (i9 != 3 || strA.equals(f30586e)) {
                        return;
                    }
                    f30586e = strA;
                    return;
                }
                if (strA.equals(f30585d)) {
                    return;
                }
                f30585d = strA;
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a(Context context) {
        Display[] displays;
        if (f30583b && (f30584c != null || f30585d != null || f30586e != null)) {
            return true;
        }
        if (f30583b && f30587f) {
            return f30588g;
        }
        int i7 = 0;
        if (context == null) {
            return false;
        }
        if (f30589h == null) {
            f30589h = (DisplayManager) context.getSystemService("display");
        }
        DisplayManager displayManager = f30589h;
        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
            int length = displays.length;
            while (true) {
                if (i7 < length) {
                    Display display = displays[i7];
                    if (display != null && display.getDisplayId() != 0) {
                        f30588g = true;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
        }
        f30587f = true;
        return f30588g;
    }
}
