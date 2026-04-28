package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.applog.log.LogUtils;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f30678a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f30680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f30683f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HttpURLConnection f30679b = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30684g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f30685h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f30686i = 10000;
    private int j = 0;
    private int k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f30687l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Runnable f30688m = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m0.this.c() || m0.this.j >= m0.this.k) {
                return;
            }
            m0.c(m0.this);
            r0.a(this);
        }
    }

    public m0(Context context) {
        this.f30680c = context;
    }

    public static /* synthetic */ int c(m0 m0Var) {
        int i7 = m0Var.j;
        m0Var.j = i7 + 1;
        return i7;
    }

    public abstract String a();

    public abstract void a(int i7, byte[] bArr);

    public static synchronized void a(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(f30678a)) {
            f30678a = str;
        }
    }

    private void b() {
        Object obj;
        if (this.f30679b == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(f30678a)) {
                jSONObject.put("ipv6", f30678a);
            }
            if (!TextUtils.isEmpty(com.pgl.ssdk.ces.b.f())) {
                jSONObject.put("gaid", com.pgl.ssdk.ces.b.f());
            }
            jSONObject.put(TtmlNode.TAG_REGION, n0.a());
            Pair<Integer, String> pairA = q0.a(jSONObject.toString());
            if (pairA == null || (obj = pairA.first) == null || pairA.second == null) {
                return;
            }
            this.f30679b.addRequestProperty("cypher", String.valueOf(obj));
            this.f30679b.addRequestProperty("transfer-param", (String) pairA.second);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6 A[Catch: all -> 0x00ca, PHI: r0
  0x00b6: PHI (r0v14 java.io.InputStream) = (r0v13 java.io.InputStream), (r0v20 java.io.InputStream) binds: [B:30:0x00b3, B:27:0x00af] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x00ca, blocks: (B:3:0x0004, B:5:0x0010, B:10:0x001f, B:12:0x0038, B:14:0x0040, B:15:0x0044, B:17:0x004d, B:19:0x0060, B:21:0x007d, B:23:0x0080, B:24:0x0096, B:33:0x00b9, B:32:0x00b6, B:18:0x0058), top: B:48:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c() {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.m0.c():boolean");
    }

    private void a(int i7) throws ProtocolException {
        this.f30679b.setRequestMethod(i7 != 1 ? i7 != 3 ? i7 != 4 ? i7 != 5 ? i7 != 6 ? "GET" : LogUtils.EVENT_TYPE_TRACE : "HEAD" : "DELETE" : "PUT" : "POST");
    }

    private byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i7 = inputStream.read(bArr, 0, 1024);
            if (i7 > 0) {
                byteArrayOutputStream.write(bArr, 0, i7);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public void a(int i7, int i9, byte[] bArr) {
        b(i7, i9, bArr);
        r0.a(this.f30688m);
    }

    private void b(int i7) {
        String str = i7 != 1 ? i7 != 2 ? "" : "application/octet-stream" : "application/json; charset=utf-8";
        if (!str.isEmpty()) {
            this.f30679b.addRequestProperty(CommonGatewayClient.HEADER_CONTENT_TYPE, str);
        }
        String strB = n0.b();
        if (strB != null) {
            this.f30679b.addRequestProperty("x-pangle-target-idc", strB);
        }
        b();
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                this.f30679b.addRequestProperty("Accept-Language", Locale.getDefault().toString() + "," + language + ";q=0.9");
                return;
            }
            this.f30679b.addRequestProperty("Accept-Language", Locale.getDefault().toString() + "," + language + ";q=0.9,en-US;q=0.6,en;q=0.4");
        } catch (Throwable unused) {
        }
    }

    private void b(int i7, int i9, byte[] bArr) {
        this.f30681d = i7;
        this.f30682e = i9;
        this.f30683f = bArr;
    }
}
