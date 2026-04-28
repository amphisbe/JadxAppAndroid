package C0;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: C0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0350b extends AbstractC0351c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AssetManager f658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InputStream f660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f662i;

    public C0350b(Context context) {
        super(false);
        this.f658e = context.getAssets();
    }

    @Override // C0.j
    public final long a(m mVar) throws C0349a {
        try {
            Uri uri = mVar.f687a;
            long j = mVar.f692f;
            this.f659f = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            e();
            InputStream inputStreamOpen = this.f658e.open(path, 1);
            this.f660g = inputStreamOpen;
            if (inputStreamOpen.skip(j) < j) {
                throw new C0349a(null, 2008);
            }
            long j9 = mVar.f693g;
            if (j9 != -1) {
                this.f661h = j9;
            } else {
                long jAvailable = this.f660g.available();
                this.f661h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f661h = -1L;
                }
            }
            this.f662i = true;
            f(mVar);
            return this.f661h;
        } catch (C0349a e2) {
            throw e2;
        } catch (IOException e10) {
            throw new C0349a(e10, e10 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // C0.j
    public final void close() {
        this.f659f = null;
        try {
            try {
                InputStream inputStream = this.f660g;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e2) {
                throw new C0349a(e2, 2000);
            }
        } finally {
            this.f660g = null;
            if (this.f662i) {
                this.f662i = false;
                d();
            }
        }
    }

    @Override // C0.j
    public final Uri getUri() {
        return this.f659f;
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) throws C0349a {
        if (i9 == 0) {
            return 0;
        }
        long j = this.f661h;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i9 = (int) Math.min(j, i9);
            } catch (IOException e2) {
                throw new C0349a(e2, 2000);
            }
        }
        InputStream inputStream = this.f660g;
        int i10 = A0.A.f7a;
        int i11 = inputStream.read(bArr, i7, i9);
        if (i11 == -1) {
            return -1;
        }
        long j9 = this.f661h;
        if (j9 != -1) {
            this.f661h = j9 - ((long) i11);
        }
        c(i11);
        return i11;
    }
}
