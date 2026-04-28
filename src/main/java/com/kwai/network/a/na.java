package com.kwai.network.a;

import android.graphics.Bitmap;
import com.kwai.network.a.q6;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class na implements ka {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Bitmap.CompressFormat f22827f = Bitmap.CompressFormat.PNG;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q6 f22828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oa f22829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22830c = 32768;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bitmap.CompressFormat f22831d = f22827f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22832e = 100;

    public na(File file, File file2, oa oaVar, long j, int i7) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("cacheDir argument must be not null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("cacheMaxSize argument must be positive number");
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("cacheMaxFileCount argument must be positive number");
        }
        if (oaVar == null) {
            throw new IllegalArgumentException("fileNameGenerator argument must be not null");
        }
        long j9 = j == 0 ? Long.MAX_VALUE : j;
        i7 = i7 == 0 ? Integer.MAX_VALUE : i7;
        this.f22829b = oaVar;
        a(file, file2, j9, i7);
    }

    public final void a(File file, File file2, long j, int i7) throws IOException {
        try {
            this.f22828a = q6.a(file, 1, 1, j, i7);
        } catch (IOException e2) {
            cc.a(e2);
            if (file2 != null) {
                a(file2, null, j, i7);
            }
            if (this.f22828a == null) {
                throw e2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.Closeable] */
    @Override // com.kwai.network.a.ka
    public File a(String str) throws Throwable {
        Throwable th;
        q6.f fVarA;
        File file = null;
        try {
            try {
                fVarA = this.f22828a.a(this.f22829b.a(str));
                if (fVarA != null) {
                    try {
                        file = fVarA.f23093a[0];
                    } catch (IOException e2) {
                        e = e2;
                        cc.a(e);
                        C3139f.a(fVarA);
                        return null;
                    }
                }
                C3139f.a(fVarA);
                return file;
            } catch (IOException e10) {
                e = e10;
                fVarA = null;
            } catch (Throwable th2) {
                th = th2;
                str = 0;
                C3139f.a((Closeable) str);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            C3139f.a((Closeable) str);
            throw th;
        }
    }

    @Override // com.kwai.network.a.ka
    public boolean a(String str, Bitmap bitmap) {
        q6.d dVarA = this.f22828a.a(this.f22829b.a(str), -1L);
        if (dVarA == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(dVarA.a(0), this.f22830c);
        try {
            boolean zCompress = bitmap.compress(this.f22831d, this.f22832e, bufferedOutputStream);
            if (zCompress) {
                dVarA.b();
            } else {
                dVarA.a();
            }
            return zCompress;
        } finally {
            C3139f.a(bufferedOutputStream);
        }
    }

    @Override // com.kwai.network.a.ka
    public boolean a(String str, InputStream inputStream, ja jaVar) {
        q6.d dVarA = this.f22828a.a(this.f22829b.a(str), -1L);
        if (dVarA == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(dVarA.a(0), this.f22830c);
        try {
            boolean zA = u8.a(inputStream, bufferedOutputStream, jaVar, this.f22830c);
            C3139f.a(bufferedOutputStream);
            if (zA) {
                dVarA.b();
            } else {
                dVarA.a();
            }
            return zA;
        } catch (Throwable th) {
            C3139f.a(bufferedOutputStream);
            dVarA.a();
            throw th;
        }
    }
}
