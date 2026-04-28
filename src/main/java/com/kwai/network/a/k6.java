package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class k6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f22488a = "";

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.net.HttpURLConnection r5) {
        /*
            java.lang.String r0 = "User-Agent"
            java.lang.String r1 = ""
            r5.setRequestProperty(r0, r1)
            java.lang.String r0 = "BrowserUa"
            r5.setRequestProperty(r0, r1)
            java.lang.String r0 = com.kwai.network.a.k6.f22488a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L15
            goto L23
        L15:
            java.lang.String r0 = "http.agent"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            com.kwai.network.a.k6.f22488a = r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L26
        L23:
            java.lang.String r0 = com.kwai.network.a.k6.f22488a
            goto L61
        L26:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            java.lang.String r1 = com.kwai.network.a.k6.f22488a
            int r1 = r1.length()
            r2 = 0
        L32:
            if (r2 >= r1) goto L5b
            java.lang.String r3 = com.kwai.network.a.k6.f22488a
            char r3 = r3.charAt(r2)
            r4 = 31
            if (r3 <= r4) goto L47
            r4 = 127(0x7f, float:1.78E-43)
            if (r3 < r4) goto L43
            goto L47
        L43:
            r0.append(r3)
            goto L58
        L47:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "\\u%04x"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r0.append(r3)
        L58:
            int r2 = r2 + 1
            goto L32
        L5b:
            java.lang.String r0 = r0.toString()
            com.kwai.network.a.k6.f22488a = r0
        L61:
            java.lang.String r1 = "SystemUa"
            r5.setRequestProperty(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.k6.a(java.net.HttpURLConnection):void");
    }
}
