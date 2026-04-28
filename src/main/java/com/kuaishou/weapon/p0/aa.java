package com.kuaishou.weapon.p0;

import java.io.BufferedInputStream;

/* JADX INFO: loaded from: classes3.dex */
public class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile aa f21009a;

    public static synchronized aa a() {
        try {
            if (f21009a == null) {
                synchronized (aa.class) {
                    try {
                        if (f21009a == null) {
                            f21009a = new aa();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f21009a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String b(java.lang.String r6) throws java.lang.Throwable {
        /*
            r5 = this;
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L5d
            java.lang.String r2 = "sh"
            java.lang.Process r1 = r1.exec(r2)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L5d
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L5e
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L5e
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L5e
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L46
            java.io.InputStream r4 = r1.getInputStream()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L46
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L46
            byte[] r6 = r6.getBytes()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L60
            r2.write(r6)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L60
            r6 = 10
            r2.write(r6)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L60
            r2.flush()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L60
            r2.close()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L60
            r1.waitFor()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L60
            java.lang.String r6 = a(r3)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L60
            r2.close()     // Catch: java.io.IOException -> L39
        L39:
            r3.close()     // Catch: java.io.IOException -> L3c
        L3c:
            r1.destroy()
            return r6
        L40:
            r6 = move-exception
        L41:
            r0 = r2
            goto L4d
        L43:
            r6 = move-exception
            r3 = r0
            goto L41
        L46:
            r3 = r0
            goto L60
        L48:
            r6 = move-exception
            goto L4c
        L4a:
            r6 = move-exception
            r1 = r0
        L4c:
            r3 = r0
        L4d:
            if (r0 == 0) goto L52
            r0.close()     // Catch: java.io.IOException -> L52
        L52:
            if (r3 == 0) goto L57
            r3.close()     // Catch: java.io.IOException -> L57
        L57:
            if (r1 == 0) goto L5c
            r1.destroy()
        L5c:
            throw r6
        L5d:
            r1 = r0
        L5e:
            r2 = r0
            r3 = r2
        L60:
            if (r2 == 0) goto L65
            r2.close()     // Catch: java.io.IOException -> L65
        L65:
            if (r3 == 0) goto L6a
            r3.close()     // Catch: java.io.IOException -> L6a
        L6a:
            if (r1 == 0) goto L6f
            r1.destroy()
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.aa.b(java.lang.String):java.lang.String");
    }

    public static String a(BufferedInputStream bufferedInputStream) {
        int i7;
        if (bufferedInputStream == null) {
            return "";
        }
        byte[] bArr = new byte[512];
        StringBuilder sb2 = new StringBuilder();
        do {
            try {
                i7 = bufferedInputStream.read(bArr);
                if (i7 > 0) {
                    sb2.append(new String(bArr, 0, i7));
                }
            } catch (Exception unused) {
            }
        } while (i7 >= 512);
        return sb2.toString();
    }

    public String a(String str) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
