package g2;

import dc.A;
import dc.D;
import dc.InterfaceC3339j;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class l extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f32180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dc.n f32181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Closeable f32183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public D f32185f;

    public l(A a3, dc.n nVar, String str, Closeable closeable) {
        this.f32180a = a3;
        this.f32181b = nVar;
        this.f32182c = str;
        this.f32183d = closeable;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f32184e = true;
            D d9 = this.f32185f;
            if (d9 != null) {
                u2.g.a(d9);
            }
            Closeable closeable = this.f32183d;
            if (closeable != null) {
                u2.g.a(closeable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // g2.w
    public final synchronized A d() {
        if (this.f32184e) {
            throw new IllegalStateException("closed");
        }
        return this.f32180a;
    }

    @Override // g2.w
    public final A h() {
        return d();
    }

    @Override // g2.w
    public final J4.i k() {
        return null;
    }

    @Override // g2.w
    public final synchronized InterfaceC3339j l() {
        if (this.f32184e) {
            throw new IllegalStateException("closed");
        }
        D d9 = this.f32185f;
        if (d9 != null) {
            return d9;
        }
        D d10 = U8.b.d(this.f32181b.i(this.f32180a));
        this.f32185f = d10;
        return d10;
    }
}
