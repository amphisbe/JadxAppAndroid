package C0;

import android.net.Uri;
import com.just.agentweb.AgentWebPermissions;
import com.mbridge.msdk.foundation.download.Command;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import m.AbstractC3879d;
import n3.C4015c;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes.dex */
public final class q extends AbstractC0351c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4015c f714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C4015c f715i;
    public HttpURLConnection j;
    public InputStream k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f716l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f717m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f718n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f719o;

    public q(int i7, int i9, boolean z3, C4015c c4015c) {
        super(true);
        this.f712f = i7;
        this.f713g = i9;
        this.f711e = z3;
        this.f714h = c4015c;
        this.f715i = new C4015c(4);
    }

    public static void k(HttpURLConnection httpURLConnection, long j) {
        int i7;
        if (httpURLConnection == null || (i7 = A0.A.f7a) < 19 || i7 > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                superclass.getClass();
                Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01aa  */
    @Override // C0.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long a(C0.m r24) throws C0.x {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.q.a(C0.m):long");
    }

    @Override // C0.j
    public final void close() {
        try {
            InputStream inputStream = this.k;
            if (inputStream != null) {
                long j = this.f718n;
                long j9 = -1;
                if (j != -1) {
                    j9 = j - this.f719o;
                }
                k(this.j, j9);
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    int i7 = A0.A.f7a;
                    throw new x(2000, 3, e2);
                }
            }
        } finally {
            this.k = null;
            g();
            if (this.f716l) {
                this.f716l = false;
                d();
            }
        }
    }

    public final void g() {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e2) {
                A0.b.j("DefaultHttpDataSource", "Unexpected error while disconnecting", e2);
            }
            this.j = null;
        }
    }

    @Override // C0.j
    public final Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.j;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // C0.j
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final URL h(URL url, String str) throws x {
        if (str == null) {
            throw new x("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                String strValueOf = String.valueOf(protocol);
                throw new x(strValueOf.length() != 0 ? "Unsupported protocol redirect: ".concat(strValueOf) : new String("Unsupported protocol redirect: "), 2001);
            }
            if (this.f711e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            String protocol2 = url.getProtocol();
            StringBuilder sbB = AbstractC4653o.b(protocol.length() + AbstractC3879d.g(41, protocol2), "Disallowed cross-protocol redirect (", protocol2, " to ", protocol);
            sbB.append(")");
            throw new x(sbB.toString(), 2001);
        } catch (MalformedURLException e2) {
            throw new x(2001, 1, e2);
        }
    }

    public final HttpURLConnection i(m mVar) throws IOException {
        HttpURLConnection httpURLConnectionJ;
        m mVar2 = mVar;
        URL url = new URL(mVar2.f687a.toString());
        int i7 = 0;
        boolean z3 = (mVar2.f695i & 1) == 1;
        boolean z7 = this.f711e;
        int i9 = mVar2.f689c;
        byte[] bArr = mVar2.f690d;
        long j = mVar2.f692f;
        long j9 = mVar2.f693g;
        if (!z7) {
            return j(url, i9, bArr, j, j9, z3, true, mVar2.f691e);
        }
        URL urlH = url;
        int i10 = i9;
        byte[] bArr2 = bArr;
        while (true) {
            int i11 = i7 + 1;
            if (i7 > 20) {
                throw new x(2001, 1, new NoRouteToHostException(AbstractC4653o.a(31, i11, "Too many redirects: ")));
            }
            Map map = mVar2.f691e;
            long j10 = j9;
            int i12 = i10;
            long j11 = j;
            httpURLConnectionJ = j(urlH, i10, bArr2, j, j9, z3, false, map);
            int responseCode = httpURLConnectionJ.getResponseCode();
            String headerField = httpURLConnectionJ.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
            if ((i12 == 1 || i12 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionJ.disconnect();
                urlH = h(urlH, headerField);
                i10 = i12;
            } else {
                if (i12 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                httpURLConnectionJ.disconnect();
                urlH = h(urlH, headerField);
                bArr2 = null;
                i10 = 1;
            }
            mVar2 = mVar;
            i7 = i11;
            j9 = j10;
            j = j11;
        }
        return httpURLConnectionJ;
    }

    public final HttpURLConnection j(URL url, int i7, byte[] bArr, long j, long j9, boolean z3, boolean z7, Map map) throws IOException {
        String string;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f712f);
        httpURLConnection.setReadTimeout(this.f713g);
        HashMap map2 = new HashMap();
        C4015c c4015c = this.f714h;
        if (c4015c != null) {
            map2.putAll(c4015c.K0());
        }
        map2.putAll(this.f715i.K0());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = z.f725a;
        if (j == 0 && j9 == -1) {
            string = null;
        } else {
            StringBuilder sbR = AbstractC3879d.r(j, "bytes=", "-");
            if (j9 != -1) {
                sbR.append((j + j9) - 1);
            }
            string = sbR.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty(Command.HTTP_HEADER_RANGE, string);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z3 ? com.kuaishou.weapon.p0.l.f21411a : "identity");
        httpURLConnection.setInstanceFollowRedirects(z7);
        httpURLConnection.setDoOutput(bArr != null);
        int i9 = m.j;
        if (i7 == 1) {
            str = "GET";
        } else if (i7 == 2) {
            str = "POST";
        } else {
            if (i7 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr != null) {
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.connect();
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    public final void l(long j) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int iMin = (int) Math.min(j, 4096);
            InputStream inputStream = this.k;
            int i7 = A0.A.f7a;
            int i9 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new x(2000, 1, new InterruptedIOException());
            }
            if (i9 == -1) {
                throw new x(2008);
            }
            j -= (long) i9;
            c(i9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[Catch: IOException -> 0x0033, TRY_LEAVE, TryCatch #0 {IOException -> 0x0033, blocks: (B:4:0x0004, B:6:0x000d, B:9:0x0018, B:10:0x001e, B:13:0x0029), top: B:18:0x0004 }] */
    @Override // y0.InterfaceC4647i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int read(byte[] r7, int r8, int r9) throws C0.x {
        /*
            r6 = this;
            if (r9 != 0) goto L4
            r7 = 0
            goto L32
        L4:
            long r0 = r6.f718n     // Catch: java.io.IOException -> L33
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = -1
            if (r2 == 0) goto L1e
            long r4 = r6.f719o     // Catch: java.io.IOException -> L33
            long r0 = r0 - r4
            r4 = 0
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 != 0) goto L18
        L16:
            r7 = r3
            goto L32
        L18:
            long r4 = (long) r9     // Catch: java.io.IOException -> L33
            long r0 = java.lang.Math.min(r4, r0)     // Catch: java.io.IOException -> L33
            int r9 = (int) r0     // Catch: java.io.IOException -> L33
        L1e:
            java.io.InputStream r0 = r6.k     // Catch: java.io.IOException -> L33
            int r1 = A0.A.f7a     // Catch: java.io.IOException -> L33
            int r7 = r0.read(r7, r8, r9)     // Catch: java.io.IOException -> L33
            if (r7 != r3) goto L29
            goto L16
        L29:
            long r8 = r6.f719o     // Catch: java.io.IOException -> L33
            long r0 = (long) r7     // Catch: java.io.IOException -> L33
            long r8 = r8 + r0
            r6.f719o = r8     // Catch: java.io.IOException -> L33
            r6.c(r7)     // Catch: java.io.IOException -> L33
        L32:
            return r7
        L33:
            r7 = move-exception
            int r8 = A0.A.f7a
            r8 = 2
            C0.x r7 = C0.x.b(r7, r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.q.read(byte[], int, int):int");
    }
}
