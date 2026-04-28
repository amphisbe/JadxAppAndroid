package H2;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class f implements B2.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f3744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final URL f3745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public URL f3748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile byte[] f3749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3750h;

    public f(URL url) {
        j jVar = g.f3751a;
        X2.g.c(url, "Argument must not be null");
        this.f3745c = url;
        this.f3746d = null;
        X2.g.c(jVar, "Argument must not be null");
        this.f3744b = jVar;
    }

    @Override // B2.e
    public final void b(MessageDigest messageDigest) {
        if (this.f3749g == null) {
            this.f3749g = c().getBytes(B2.e.f471a);
        }
        messageDigest.update(this.f3749g);
    }

    public final String c() {
        String str = this.f3746d;
        if (str != null) {
            return str;
        }
        URL url = this.f3745c;
        X2.g.c(url, "Argument must not be null");
        return url.toString();
    }

    public final URL d() {
        if (this.f3748f == null) {
            if (TextUtils.isEmpty(this.f3747e)) {
                String string = this.f3746d;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.f3745c;
                    X2.g.c(url, "Argument must not be null");
                    string = url.toString();
                }
                this.f3747e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f3748f = new URL(this.f3747e);
        }
        return this.f3748f;
    }

    @Override // B2.e
    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return c().equals(fVar.c()) && this.f3744b.equals(fVar.f3744b);
    }

    @Override // B2.e
    public final int hashCode() {
        if (this.f3750h == 0) {
            int iHashCode = c().hashCode();
            this.f3750h = iHashCode;
            this.f3750h = this.f3744b.f3754b.hashCode() + (iHashCode * 31);
        }
        return this.f3750h;
    }

    public final String toString() {
        return c();
    }

    public f(String str) {
        j jVar = g.f3751a;
        this.f3745c = null;
        if (!TextUtils.isEmpty(str)) {
            this.f3746d = str;
            X2.g.c(jVar, "Argument must not be null");
            this.f3744b = jVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
