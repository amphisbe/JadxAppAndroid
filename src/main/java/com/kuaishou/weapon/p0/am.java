package com.kuaishou.weapon.p0;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f21052a = "tun";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f21053b = "ppp";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f21054c;

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|40|3|(2:36|4)|(2:32|5)|(5:6|(2:8|(4:46|12|49|47)(2:48|47))(1:44)|34|26|27)|13|(2:16|14)|38|18|34|26|27|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|40|3|36|4|(2:32|5)|(5:6|(2:8|(4:46|12|49|47)(2:48|47))(1:44)|34|26|27)|13|(2:16|14)|38|18|34|26|27|(1:(0))) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONArray a() {
        /*
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            r1 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L69
            java.lang.String r3 = "cat /proc/net/route"
            java.lang.Process r2 = r2.exec(r3)     // Catch: java.lang.Throwable -> L69
            java.io.DataInputStream r3 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L69
            java.io.InputStream r2 = r2.getInputStream()     // Catch: java.lang.Throwable -> L69
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L69
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L67
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L67
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L67
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L67
            java.util.HashSet r1 = new java.util.HashSet     // Catch: java.lang.Throwable -> L65
            r1.<init>()     // Catch: java.lang.Throwable -> L65
        L28:
            java.lang.String r4 = r2.readLine()     // Catch: java.lang.Throwable -> L65
            if (r4 == 0) goto L4f
            java.lang.String r4 = com.kuaishou.weapon.p0.bm.a(r4)     // Catch: java.lang.Throwable -> L65
            java.lang.String r5 = "tun"
            boolean r5 = r4.contains(r5)     // Catch: java.lang.Throwable -> L65
            if (r5 != 0) goto L42
            java.lang.String r5 = "ppp"
            boolean r5 = r4.contains(r5)     // Catch: java.lang.Throwable -> L65
            if (r5 == 0) goto L28
        L42:
            java.lang.String r5 = "\t"
            java.lang.String[] r4 = r4.split(r5)     // Catch: java.lang.Throwable -> L65
            r5 = 0
            r4 = r4[r5]     // Catch: java.lang.Throwable -> L65
            r1.add(r4)     // Catch: java.lang.Throwable -> L65
            goto L28
        L4f:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L65
        L53:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> L65
            if (r4 == 0) goto L61
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L65
            r0.put(r4)     // Catch: java.lang.Throwable -> L65
            goto L53
        L61:
            r3.close()     // Catch: java.io.IOException -> L71
            goto L71
        L65:
            r1 = r3
            goto L6a
        L67:
            r2 = r1
            goto L65
        L69:
            r2 = r1
        L6a:
            if (r1 == 0) goto L6f
            r1.close()     // Catch: java.io.IOException -> L6f
        L6f:
            if (r2 == 0) goto L74
        L71:
            r2.close()     // Catch: java.io.IOException -> L74
        L74:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.am.a():org.json.JSONArray");
    }

    public static String b() {
        String property = System.getProperty("http.proxyHost");
        return TextUtils.isEmpty(property) ? "" : property;
    }

    public static int c() {
        return f21054c;
    }

    public static String d() {
        StringBuilder sb2 = new StringBuilder();
        try {
            f21054c = 0;
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            if (keyStore != null) {
                keyStore.load(null, null);
                Enumeration<String> enumerationAliases = keyStore.aliases();
                while (enumerationAliases.hasMoreElements()) {
                    f21054c++;
                    X509Certificate x509Certificate = (X509Certificate) keyStore.getCertificate(enumerationAliases.nextElement());
                    if (x509Certificate.getIssuerDN().getName().contains("2022") || x509Certificate.getIssuerDN().getName().contains("2023") || x509Certificate.getIssuerDN().getName().contains("HttpCanary") || x509Certificate.getIssuerDN().getName().contains("macbook") || x509Certificate.getIssuerDN().getName().contains("proxy") || x509Certificate.getIssuerDN().getName().contains("Proxy") || x509Certificate.getIssuerDN().getName().contains("local") || x509Certificate.getIssuerDN().getName().contains("github")) {
                        sb2.append(x509Certificate.getIssuerDN().getName());
                        sb2.append("|");
                    }
                }
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
        } catch (Throwable unused) {
        }
        return sb2.toString();
    }

    public static boolean a(Context context) {
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(4);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String b(Context context) {
        JSONArray jSONArrayA;
        try {
            jSONArrayA = a();
        } catch (Throwable unused) {
        }
        return jSONArrayA != null ? jSONArrayA.toString() : a(context) ? "[\"con\"]" : "";
    }
}
