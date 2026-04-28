package com.mbridge.msdk.click;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.N;
import com.just.agentweb.AgentWebPermissions;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f24484f = "i";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.setting.g f24485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24487c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f24488d = 3145728;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.click.entity.a f24489e;

    public i() {
        com.mbridge.msdk.setting.g gVarH = N.h(com.mbridge.msdk.setting.h.b());
        this.f24485a = gVarH;
        if (gVarH == null) {
            this.f24485a = com.mbridge.msdk.setting.h.b().a();
        }
    }

    public com.mbridge.msdk.click.entity.a a(String str, boolean z3, boolean z7, CampaignEx campaignEx) {
        HttpsURLConnection httpsURLConnection;
        int i7;
        HttpsURLConnection httpsURLConnection2 = null;
        if (!URLUtil.isNetworkUrl(str)) {
            return null;
        }
        String strReplace = str.replace(" ", "%20");
        this.f24489e = new com.mbridge.msdk.click.entity.a();
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(strReplace).openConnection();
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpsURLConnection.setHostnameVerifier(new MBridgeHostnameVerifier(strReplace));
            httpsURLConnection.setRequestMethod("GET");
            if ((!z3 && !z7) || campaignEx == null) {
                httpsURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, l0.i());
            }
            if (z3 && campaignEx != null && campaignEx.getcUA() == 1) {
                httpsURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, l0.i());
            }
            if (z7 && campaignEx != null && campaignEx.getImpUA() == 1) {
                httpsURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, l0.i());
            }
            httpsURLConnection.setRequestProperty("Accept-Encoding", com.kuaishou.weapon.p0.l.f21411a);
            if (this.f24485a.I0() && !TextUtils.isEmpty(this.f24486b)) {
                httpsURLConnection.setRequestProperty("referer", this.f24486b);
            }
            httpsURLConnection.setConnectTimeout(60000);
            httpsURLConnection.setReadTimeout(60000);
            httpsURLConnection.setInstanceFollowRedirects(false);
            httpsURLConnection.connect();
            this.f24489e.f24462a = httpsURLConnection.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
            this.f24489e.f24465d = httpsURLConnection.getHeaderField("Referer");
            this.f24489e.f24467f = httpsURLConnection.getResponseCode();
            this.f24489e.f24463b = httpsURLConnection.getContentType();
            this.f24489e.f24466e = httpsURLConnection.getContentLength();
            this.f24489e.f24464c = httpsURLConnection.getContentEncoding();
            boolean zEqualsIgnoreCase = com.kuaishou.weapon.p0.l.f21411a.equalsIgnoreCase(this.f24489e.f24464c);
            com.mbridge.msdk.click.entity.a aVar = this.f24489e;
            if (aVar.f24467f == 200 && this.f24487c && (i7 = aVar.f24466e) > 0 && i7 < 3145728 && !TextUtils.isEmpty(strReplace)) {
                try {
                    String strA = a(httpsURLConnection.getInputStream(), zEqualsIgnoreCase);
                    if (!TextUtils.isEmpty(strA)) {
                        byte[] bytes = strA.getBytes();
                        if (bytes.length > 0 && bytes.length < 3145728) {
                            this.f24489e.f24468g = strA.trim();
                        }
                    }
                } catch (Throwable th2) {
                    p0.b(f24484f, th2.getMessage());
                }
            }
            this.f24486b = strReplace;
            httpsURLConnection.disconnect();
            return this.f24489e;
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection2 = httpsURLConnection;
            try {
                this.f24489e.f24469h = th.getMessage();
                return this.f24489e;
            } finally {
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0036 A[Catch: all -> 0x000f, TryCatch #5 {all -> 0x000f, blocks: (B:4:0x0008, B:9:0x0013, B:23:0x0032, B:25:0x0036, B:26:0x0043), top: B:45:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e A[Catch: Exception -> 0x002f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x002f, blocks: (B:18:0x002b, B:28:0x004e), top: B:41:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(java.io.InputStream r4, boolean r5) throws java.lang.Throwable {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            if (r5 == 0) goto L13
            java.util.zip.GZIPInputStream r5 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r5.<init>(r4)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r4 = r5
            goto L13
        Lf:
            r4 = move-exception
            goto L60
        L11:
            r4 = move-exception
            goto L32
        L13:
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r2.<init>(r4)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r5.<init>(r2)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
        L1d:
            java.lang.String r4 = r5.readLine()     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            if (r4 == 0) goto L2b
            r0.append(r4)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            goto L1d
        L27:
            r4 = move-exception
            goto L61
        L29:
            r4 = move-exception
            goto L31
        L2b:
            r5.close()     // Catch: java.lang.Exception -> L2f
            goto L5b
        L2f:
            r4 = move-exception
            goto L52
        L31:
            r1 = r5
        L32:
            com.mbridge.msdk.click.entity.a r5 = r3.f24489e     // Catch: java.lang.Throwable -> Lf
            if (r5 != 0) goto L43
            com.mbridge.msdk.click.entity.a r5 = new com.mbridge.msdk.click.entity.a     // Catch: java.lang.Throwable -> Lf
            r5.<init>()     // Catch: java.lang.Throwable -> Lf
            r3.f24489e = r5     // Catch: java.lang.Throwable -> Lf
            java.lang.String r2 = r4.getMessage()     // Catch: java.lang.Throwable -> Lf
            r5.f24469h = r2     // Catch: java.lang.Throwable -> Lf
        L43:
            java.lang.String r5 = com.mbridge.msdk.click.i.f24484f     // Catch: java.lang.Throwable -> Lf
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> Lf
            com.mbridge.msdk.foundation.tools.p0.b(r5, r4)     // Catch: java.lang.Throwable -> Lf
            if (r1 == 0) goto L5b
            r1.close()     // Catch: java.lang.Exception -> L2f
            goto L5b
        L52:
            java.lang.String r5 = com.mbridge.msdk.click.i.f24484f
            java.lang.String r4 = r4.getMessage()
            com.mbridge.msdk.foundation.tools.p0.b(r5, r4)
        L5b:
            java.lang.String r4 = r0.toString()
            return r4
        L60:
            r5 = r1
        L61:
            if (r5 == 0) goto L71
            r5.close()     // Catch: java.lang.Exception -> L67
            goto L71
        L67:
            r5 = move-exception
            java.lang.String r0 = com.mbridge.msdk.click.i.f24484f
            java.lang.String r5 = r5.getMessage()
            com.mbridge.msdk.foundation.tools.p0.b(r0, r5)
        L71:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.i.a(java.io.InputStream, boolean):java.lang.String");
    }
}
