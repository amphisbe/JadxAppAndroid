package com.kuaishou.weapon.p0;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public class bm {
    public static int a(Context context) {
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            if (sensorManager == null) {
                return 0;
            }
            List<Sensor> sensorList = sensorManager.getSensorList(-1);
            if (sensorList.size() <= 0) {
                return 0;
            }
            ListIterator<Sensor> listIterator = sensorList.listIterator();
            while (listIterator.hasNext()) {
                if (listIterator.next().getType() == 9) {
                    return 0;
                }
            }
            return 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(3:34|3|(3:32|4|5))|(6:40|6|(3:8|(1:47)(3:44|12|48)|45)(1:42)|36|24|25)|13|14|38|15|36|24|25|(1:(0))) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long b() {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L53
            java.lang.String r2 = "cat /proc/uptime"
            java.lang.Process r1 = r1.exec(r2)     // Catch: java.lang.Throwable -> L53
            java.io.DataInputStream r2 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L53
            java.io.InputStream r1 = r1.getInputStream()     // Catch: java.lang.Throwable -> L53
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L53
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L51
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L51
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L51
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L51
            r3 = 0
        L20:
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L41
            java.lang.String r0 = a(r0)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r5 = ";"
            java.lang.String[] r0 = r0.split(r5)     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L20
            int r5 = r0.length     // Catch: java.lang.Throwable -> L4f
            if (r5 == 0) goto L20
            r3 = 0
            r0 = r0[r3]     // Catch: java.lang.Throwable -> L4f
            java.lang.Double r0 = java.lang.Double.valueOf(r0)     // Catch: java.lang.Throwable -> L4f
            double r3 = r0.doubleValue()     // Catch: java.lang.Throwable -> L4f
            goto L20
        L41:
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L4f
            r5 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r3 = r3 * r5
            long r3 = (long) r3
            r2.close()     // Catch: java.io.IOException -> L5d
            goto L5d
        L4f:
            r0 = r2
            goto L54
        L51:
            r1 = r0
            goto L4f
        L53:
            r1 = r0
        L54:
            if (r0 == 0) goto L59
            r0.close()     // Catch: java.io.IOException -> L59
        L59:
            r3 = -1
            if (r1 == 0) goto L60
        L5d:
            r1.close()     // Catch: java.io.IOException -> L60
        L60:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.bm.b():long");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(3:34|3|(3:32|4|5))|(6:30|6|(3:8|(1:47)(3:44|12|48)|45)(1:42)|36|24|25)|13|14|38|15|36|24|25|(1:(0))) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long a() {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L55
            java.lang.String r2 = "cat /proc/uptime"
            java.lang.Process r1 = r1.exec(r2)     // Catch: java.lang.Throwable -> L55
            java.io.DataInputStream r2 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L55
            java.io.InputStream r1 = r1.getInputStream()     // Catch: java.lang.Throwable -> L55
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L55
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L53
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L53
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L53
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L53
            r3 = 0
        L20:
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> L51
            if (r0 == 0) goto L41
            java.lang.String r0 = a(r0)     // Catch: java.lang.Throwable -> L51
            java.lang.String r5 = ";"
            java.lang.String[] r0 = r0.split(r5)     // Catch: java.lang.Throwable -> L51
            if (r0 == 0) goto L20
            int r5 = r0.length     // Catch: java.lang.Throwable -> L51
            if (r5 == 0) goto L20
            r3 = 0
            r0 = r0[r3]     // Catch: java.lang.Throwable -> L51
            java.lang.Double r0 = java.lang.Double.valueOf(r0)     // Catch: java.lang.Throwable -> L51
            double r3 = r0.doubleValue()     // Catch: java.lang.Throwable -> L51
            goto L20
        L41:
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L51
            r7 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r3 = r3 * r7
            long r3 = (long) r3
            long r5 = r5 - r3
            r2.close()     // Catch: java.io.IOException -> L5f
            goto L5f
        L51:
            r0 = r2
            goto L56
        L53:
            r1 = r0
            goto L51
        L55:
            r1 = r0
        L56:
            if (r0 == 0) goto L5b
            r0.close()     // Catch: java.io.IOException -> L5b
        L5b:
            r5 = -1
            if (r1 == 0) goto L62
        L5f:
            r1.close()     // Catch: java.io.IOException -> L62
        L62:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.bm.a():long");
    }

    public static String a(String str) {
        try {
            return str.replace("      ", ";").replace("     ", ";").replace("    ", ";").replace("   ", ";").replace("  ", ";").replace(" ", ";");
        } catch (Throwable unused) {
            return null;
        }
    }
}
