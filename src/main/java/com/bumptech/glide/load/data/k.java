package com.bumptech.glide.load.data;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.just.agentweb.AgentWebPermissions;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H2.f f16630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HttpURLConnection f16632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InputStream f16633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f16634e;

    public k(H2.f fVar, int i7) {
        this.f16630a = fVar;
        this.f16631b = i7;
    }

    public static int d(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e2) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e2);
            return -1;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        InputStream inputStream = this.f16633d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f16632c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f16632c = null;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void c(com.bumptech.glide.g gVar, d dVar) {
        StringBuilder sb2;
        H2.f fVar = this.f16630a;
        int i7 = X2.h.f8298b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                dVar.w0(e(fVar.d(), 0, null, fVar.f3744b.b()));
            } catch (IOException e2) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e2);
                }
                dVar.l(e2);
                if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                    return;
                } else {
                    sb2 = new StringBuilder("Finished http url fetcher fetch in ");
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb2 = new StringBuilder("Finished http url fetcher fetch in ");
                sb2.append(X2.h.a(jElapsedRealtimeNanos));
                Log.v("HttpUrlFetcher", sb2.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + X2.h.a(jElapsedRealtimeNanos));
            }
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f16634e = true;
    }

    public final InputStream e(URL url, int i7, URL url2, Map map) throws B2.c {
        if (i7 >= 5) {
            throw new B2.c(-1, null, "Too many (> 5) redirects!");
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new B2.c(-1, null, "In re-direct loop");
                }
            } catch (URISyntaxException unused) {
            }
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            int i9 = this.f16631b;
            httpURLConnection.setConnectTimeout(i9);
            httpURLConnection.setReadTimeout(i9);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.f16632c = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.f16633d = this.f16632c.getInputStream();
                if (this.f16634e) {
                    return null;
                }
                int iD = d(this.f16632c);
                int i10 = iD / 100;
                if (i10 == 2) {
                    HttpURLConnection httpURLConnection2 = this.f16632c;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            this.f16633d = new X2.d(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                            }
                            this.f16633d = httpURLConnection2.getInputStream();
                        }
                        return this.f16633d;
                    } catch (IOException e2) {
                        throw new B2.c(d(httpURLConnection2), e2, "Failed to obtain InputStream");
                    }
                }
                if (i10 != 3) {
                    if (iD == -1) {
                        throw new B2.c(iD, null, "Http request failed");
                    }
                    try {
                        throw new B2.c(iD, null, this.f16632c.getResponseMessage());
                    } catch (IOException e10) {
                        throw new B2.c(iD, e10, "Failed to get a response message");
                    }
                }
                String headerField = this.f16632c.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
                if (TextUtils.isEmpty(headerField)) {
                    throw new B2.c(iD, null, "Received empty or null redirect url");
                }
                try {
                    URL url3 = new URL(url, headerField);
                    a();
                    return e(url3, i7 + 1, url, map);
                } catch (MalformedURLException e11) {
                    throw new B2.c(iD, e11, Z1.a.l("Bad redirect url: ", headerField));
                }
            } catch (IOException e12) {
                throw new B2.c(d(this.f16632c), e12, "Failed to connect or obtain data");
            }
        } catch (IOException e13) {
            throw new B2.c(0, e13, "URL.openConnection threw");
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final int getDataSource() {
        return 2;
    }
}
