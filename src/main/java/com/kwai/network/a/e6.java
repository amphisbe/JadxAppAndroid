package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwai.network.a.c0;
import java.io.Closeable;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class e6 implements c0 {
    public final void b(String str, @NonNull c0.c cVar, @NonNull c0.b bVar) {
        byte[] bytes = ((u5) cVar).f23370f;
        if (bytes == null) {
            bytes = cVar.c() != null ? cVar.c().getBytes() : null;
        }
        C3139f.a(new S4.f(13, str, (Object) cVar, (Object) bytes, (Object) bVar));
    }

    public final void a(String str, @NonNull c0.c cVar, @NonNull c0.b bVar) {
        C3139f.a(new S4.f(this, cVar, str, bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    public /* synthetic */ void a(c0.c cVar, String str, c0.b bVar) throws Throwable {
        ?? r12;
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        int responseCode;
        String string;
        HttpURLConnection httpURLConnection2;
        u5 u5Var = (u5) cVar;
        ?? Equals = TextUtils.equals(u5Var.f23371g, "HEAD");
        Map<String, String> map = u5Var.f23365a;
        ?? r32 = 0;
        Exception exc = null;
        r32 = 0;
        try {
            try {
                HttpURLConnection httpURLConnection3 = (HttpURLConnection) new URL(str).openConnection();
                try {
                    C3139f.b(httpURLConnection3);
                    C3139f.a(httpURLConnection3, map);
                    httpURLConnection3.setRequestMethod("GET");
                    httpURLConnection3.setRequestProperty("Accept", "application/json");
                    k6.a(httpURLConnection3);
                    responseCode = httpURLConnection3.getResponseCode();
                    StringBuilder sb2 = new StringBuilder();
                    if (Equals != 0) {
                        inputStream = httpURLConnection3.getInputStream();
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i7 = inputStream.read(bArr);
                                if (i7 == -1) {
                                    break;
                                } else {
                                    sb2.append(new String(bArr, 0, i7));
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            exc = e;
                            httpURLConnection = httpURLConnection3;
                            if (exc instanceof SocketTimeoutException) {
                                z5 z5Var = z5.f23868c;
                                int i9 = z5Var.f23870a;
                                string = z5Var.f23871b;
                                responseCode = i9;
                                httpURLConnection2 = httpURLConnection;
                            } else {
                                responseCode = z5.f23869d.f23870a;
                                string = z5.f23869d.f23871b + "/" + s7.a(exc);
                                httpURLConnection2 = httpURLConnection;
                            }
                        }
                    } else {
                        inputStream = null;
                    }
                    string = sb2.toString();
                    httpURLConnection2 = httpURLConnection3;
                } catch (Exception e10) {
                    e = e10;
                    inputStream = null;
                } catch (Throwable th) {
                    th = th;
                    r12 = httpURLConnection3;
                    C3139f.a((URLConnection) r12);
                    C3139f.a((Closeable) r32);
                    throw th;
                }
            } catch (Exception e11) {
                inputStream = null;
                exc = e11;
                httpURLConnection = null;
            } catch (Throwable th2) {
                th = th2;
                r12 = 0;
            }
            C3139f.a(httpURLConnection2);
            C3139f.a(inputStream);
            if (responseCode == 200) {
                bVar.a(cVar, string, new c0.b.a(responseCode));
            } else {
                bVar.a(cVar, exc, new c0.b.a(-1));
            }
        } catch (Throwable th3) {
            th = th3;
            r32 = Equals;
            r12 = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ca  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.net.URLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(java.lang.String r5, com.kwai.network.a.c0.c r6, byte[] r7, com.kwai.network.a.c0.b r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.e6.a(java.lang.String, com.kwai.network.a.c0$c, byte[], com.kwai.network.a.c0$b):void");
    }

    @Override // com.kwai.network.a.c0
    public void a(@NonNull c0.c cVar, @NonNull c0.b bVar) {
        String strA = a6.a(cVar);
        if (TextUtils.equals(((u5) cVar).f23371g, "POST")) {
            b(a6.a(strA, cVar), cVar, bVar);
        } else {
            a(strA, cVar, bVar);
        }
    }
}
