package C0;

import android.net.Uri;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public final class v extends AbstractC0351c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RandomAccessFile f721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f724h;

    @Override // C0.j
    public final long a(m mVar) throws u {
        Uri uri = mVar.f687a;
        long j = mVar.f692f;
        this.f722f = uri;
        e();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f721e = randomAccessFile;
            try {
                randomAccessFile.seek(j);
                long length = mVar.f693g;
                if (length == -1) {
                    length = this.f721e.length() - j;
                }
                this.f723g = length;
                if (length < 0) {
                    throw new u(null, null, 2008);
                }
                this.f724h = true;
                f(mVar);
                return this.f723g;
            } catch (IOException e2) {
                throw new u(e2, 2000);
            }
        } catch (FileNotFoundException e10) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new u(e10, (A0.A.f7a < 21 || !s.b(e10.getCause())) ? 2005 : 2006);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder sbQ = Z1.a.q("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            sbQ.append(fragment);
            throw new u(sbQ.toString(), e10, 1004);
        } catch (SecurityException e11) {
            throw new u(e11, 2006);
        } catch (RuntimeException e12) {
            throw new u(e12, 2000);
        }
    }

    @Override // C0.j
    public final void close() {
        this.f722f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f721e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e2) {
                throw new u(e2, 2000);
            }
        } finally {
            this.f721e = null;
            if (this.f724h) {
                this.f724h = false;
                d();
            }
        }
    }

    @Override // C0.j
    public final Uri getUri() {
        return this.f722f;
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) throws u {
        if (i9 == 0) {
            return 0;
        }
        long j = this.f723g;
        if (j == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f721e;
            int i10 = A0.A.f7a;
            int i11 = randomAccessFile.read(bArr, i7, (int) Math.min(j, i9));
            if (i11 > 0) {
                this.f723g -= (long) i11;
                c(i11);
            }
            return i11;
        } catch (IOException e2) {
            throw new u(e2, 2000);
        }
    }
}
