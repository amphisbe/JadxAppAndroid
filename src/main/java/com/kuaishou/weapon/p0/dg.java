package com.kuaishou.weapon.p0;

import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class dg {
    public static String a() {
        try {
            return b(String.format(" lsof -p %1$s ", Integer.valueOf(Process.myPid())));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b() throws Throwable {
        try {
            String strA = a(" pidof adbd ");
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            return strA.length() > 10 ? strA.substring(0, 10) : strA;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|42|3|4|5|(6:40|6|(3:8|(1:51)(3:47|14|52)|48)(1:44)|34|28|29)|17|(3:36|19|20)|34|28|29|(1:(0))) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Set c() throws java.lang.Throwable {
        /*
            r0 = 0
            java.util.HashSet r1 = new java.util.HashSet     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L56
            r1.<init>()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L56
            java.lang.String r2 = " netstat -nap "
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L56
            java.lang.Process r2 = r3.exec(r2)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L56
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L56
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L56
            java.io.InputStream r2 = r2.getInputStream()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L56
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L56
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L56
        L1e:
            java.lang.String r2 = r3.readLine()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L57
            if (r2 == 0) goto L42
            java.lang.String r4 = "tcp"
            boolean r4 = r2.contains(r4)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L57
            if (r4 == 0) goto L1e
            java.lang.String r4 = "ESTABLISHED"
            boolean r4 = r2.contains(r4)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L57
            if (r4 == 0) goto L1e
            java.lang.String r4 = ":5555 "
            boolean r4 = r2.contains(r4)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L57
            if (r4 == 0) goto L1e
            r1.add(r2)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L57
            goto L1e
        L40:
            r0 = move-exception
            goto L4c
        L42:
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L57
            if (r2 <= 0) goto L59
            r3.close()     // Catch: java.lang.Exception -> L4b
        L4b:
            return r1
        L4c:
            r1 = r0
            r0 = r3
            goto L50
        L4f:
            r1 = move-exception
        L50:
            if (r0 == 0) goto L55
            r0.close()     // Catch: java.lang.Exception -> L55
        L55:
            throw r1
        L56:
            r3 = r0
        L57:
            if (r3 == 0) goto L5c
        L59:
            r3.close()     // Catch: java.lang.Exception -> L5c
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.dg.c():java.util.Set");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int d() throws java.lang.Throwable {
        /*
            java.lang.String r0 = " netstat -apn | grep scrcpy "
            r1 = 0
            r2 = 0
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            java.lang.Process r0 = r3.exec(r0)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3e
        L1a:
            java.lang.String r0 = r3.readLine()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L35
            if (r0 == 0) goto L2f
            java.lang.String r2 = "scrcpy"
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L35
            if (r0 == 0) goto L1a
            r3.close()     // Catch: java.lang.Exception -> L2b
        L2b:
            r0 = 1
            return r0
        L2d:
            r0 = move-exception
            goto L33
        L2f:
            r3.close()     // Catch: java.lang.Exception -> L32
        L32:
            return r1
        L33:
            r2 = r3
            goto L38
        L35:
            r2 = r3
            goto L3e
        L37:
            r0 = move-exception
        L38:
            if (r2 == 0) goto L3d
            r2.close()     // Catch: java.lang.Exception -> L3d
        L3d:
            throw r0
        L3e:
            if (r2 == 0) goto L43
            r2.close()     // Catch: java.lang.Exception -> L43
        L43:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.dg.d():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005e A[Catch: all -> 0x0035, Exception -> 0x0097, TryCatch #8 {Exception -> 0x0097, all -> 0x0035, blocks: (B:4:0x001b, B:5:0x0020, B:7:0x0026, B:10:0x002e, B:15:0x0037, B:17:0x003d, B:21:0x004c, B:22:0x0050, B:25:0x005a, B:26:0x005e, B:29:0x0069, B:32:0x0074, B:18:0x0042, B:20:0x0048, B:35:0x007f), top: B:63:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0058 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject e() throws java.lang.Throwable {
        /*
            java.lang.String r0 = "/"
            java.lang.String r1 = " netstat -an "
            r2 = 0
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L96
            java.lang.Process r1 = r3.exec(r1)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L96
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L96
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L96
            java.io.InputStream r1 = r1.getInputStream()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L96
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L96
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L96
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            r1.<init>()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
        L20:
            java.lang.String r4 = r3.readLine()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            if (r4 == 0) goto L7f
            boolean r5 = r4.contains(r0)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            java.lang.String r6 = "@"
            if (r5 != 0) goto L37
            boolean r5 = r4.contains(r6)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            if (r5 == 0) goto L20
            goto L37
        L35:
            r0 = move-exception
            goto L8d
        L37:
            boolean r5 = r4.contains(r0)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            if (r5 == 0) goto L42
            int r5 = r4.indexOf(r0)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            goto L4c
        L42:
            boolean r5 = r4.contains(r6)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            if (r5 == 0) goto L50
            int r5 = r4.indexOf(r6)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
        L4c:
            java.lang.String r4 = r4.substring(r5)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
        L50:
            java.lang.String r5 = "/ddy"
            boolean r5 = r4.contains(r5)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            if (r5 == 0) goto L5e
            java.lang.String r5 = "0"
        L5a:
            r1.put(r5, r4)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            goto L20
        L5e:
            java.lang.String r5 = "scrcpy"
            boolean r5 = r4.contains(r5)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            if (r5 == 0) goto L69
            java.lang.String r5 = "1"
            goto L5a
        L69:
            java.lang.String r5 = "supersu"
            boolean r5 = r4.contains(r5)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            if (r5 == 0) goto L74
            java.lang.String r5 = "2"
            goto L5a
        L74:
            java.lang.String r5 = "/adbd"
            boolean r5 = r4.contains(r5)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            if (r5 == 0) goto L20
            java.lang.String r5 = "3"
            goto L5a
        L7f:
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L97
            if (r0 <= 0) goto L89
            r3.close()     // Catch: java.lang.Exception -> L88
        L88:
            return r1
        L89:
            r3.close()     // Catch: java.lang.Exception -> L8c
        L8c:
            return r2
        L8d:
            r2 = r3
            goto L90
        L8f:
            r0 = move-exception
        L90:
            if (r2 == 0) goto L95
            r2.close()     // Catch: java.lang.Exception -> L95
        L95:
            throw r0
        L96:
            r3 = r2
        L97:
            if (r3 == 0) goto L9c
            r3.close()     // Catch: java.lang.Exception -> L9c
        L9c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.dg.e():org.json.JSONObject");
    }

    public static String a(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(str).getInputStream()));
            try {
                String line = bufferedReader2.readLine();
                String str2 = line != null ? line : "";
                try {
                    bufferedReader2.close();
                } catch (Exception unused) {
                }
                return str2;
            } catch (Exception unused2) {
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                }
                return "";
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String b(String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(str).getInputStream()));
            ArrayList arrayList = new ArrayList();
            do {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.contains("TCP") && !line.contains(":443")) {
                    arrayList.add(line);
                }
            } while (arrayList.size() <= 5);
            bufferedReader.close();
            if (arrayList.size() > 0) {
                return arrayList.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
