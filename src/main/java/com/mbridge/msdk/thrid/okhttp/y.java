package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.p;
import java.io.Closeable;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final w f28696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final u f28697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f28698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f28699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final o f28700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final p f28701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final z f28702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final y f28703h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final y f28704i;
    final y j;
    final long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final long f28705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile c f28706m;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        w f28707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        u f28708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f28709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f28710d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        o f28711e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        p.a f28712f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        z f28713g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        y f28714h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        y f28715i;
        y j;
        long k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f28716l;

        public a() {
            this.f28709c = -1;
            this.f28712f = new p.a();
        }

        public a a(w wVar) {
            this.f28707a = wVar;
            return this;
        }

        public a b(String str, String str2) {
            this.f28712f.c(str, str2);
            return this;
        }

        public a c(y yVar) {
            if (yVar != null) {
                a("networkResponse", yVar);
            }
            this.f28714h = yVar;
            return this;
        }

        public a d(y yVar) {
            if (yVar != null) {
                b(yVar);
            }
            this.j = yVar;
            return this;
        }

        private void b(y yVar) {
            if (yVar.f28702g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        public a a(u uVar) {
            this.f28708b = uVar;
            return this;
        }

        public a a(int i7) {
            this.f28709c = i7;
            return this;
        }

        public a(y yVar) {
            this.f28709c = -1;
            this.f28707a = yVar.f28696a;
            this.f28708b = yVar.f28697b;
            this.f28709c = yVar.f28698c;
            this.f28710d = yVar.f28699d;
            this.f28711e = yVar.f28700e;
            this.f28712f = yVar.f28701f.a();
            this.f28713g = yVar.f28702g;
            this.f28714h = yVar.f28703h;
            this.f28715i = yVar.f28704i;
            this.j = yVar.j;
            this.k = yVar.k;
            this.f28716l = yVar.f28705l;
        }

        public a a(String str) {
            this.f28710d = str;
            return this;
        }

        public a b(long j) {
            this.k = j;
            return this;
        }

        public a a(o oVar) {
            this.f28711e = oVar;
            return this;
        }

        public a a(String str, String str2) {
            this.f28712f.a(str, str2);
            return this;
        }

        public a a(p pVar) {
            this.f28712f = pVar.a();
            return this;
        }

        public a a(z zVar) {
            this.f28713g = zVar;
            return this;
        }

        public a a(y yVar) {
            if (yVar != null) {
                a("cacheResponse", yVar);
            }
            this.f28715i = yVar;
            return this;
        }

        private void a(String str, y yVar) {
            if (yVar.f28702g == null) {
                if (yVar.f28703h == null) {
                    if (yVar.f28704i == null) {
                        if (yVar.j != null) {
                            throw new IllegalArgumentException(AbstractC3879d.m(str, ".priorResponse != null"));
                        }
                        return;
                    }
                    throw new IllegalArgumentException(AbstractC3879d.m(str, ".cacheResponse != null"));
                }
                throw new IllegalArgumentException(AbstractC3879d.m(str, ".networkResponse != null"));
            }
            throw new IllegalArgumentException(AbstractC3879d.m(str, ".body != null"));
        }

        public a a(long j) {
            this.f28716l = j;
            return this;
        }

        public y a() {
            if (this.f28707a != null) {
                if (this.f28708b != null) {
                    if (this.f28709c >= 0) {
                        if (this.f28710d != null) {
                            return new y(this);
                        }
                        throw new IllegalStateException("message == null");
                    }
                    throw new IllegalStateException("code < 0: " + this.f28709c);
                }
                throw new IllegalStateException("protocol == null");
            }
            throw new IllegalStateException("request == null");
        }
    }

    public y(a aVar) {
        this.f28696a = aVar.f28707a;
        this.f28697b = aVar.f28708b;
        this.f28698c = aVar.f28709c;
        this.f28699d = aVar.f28710d;
        this.f28700e = aVar.f28711e;
        this.f28701f = aVar.f28712f.a();
        this.f28702g = aVar.f28713g;
        this.f28703h = aVar.f28714h;
        this.f28704i = aVar.f28715i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.f28705l = aVar.f28716l;
    }

    public String a(String str, String str2) {
        String strB = this.f28701f.b(str);
        return strB != null ? strB : str2;
    }

    public String b(String str) {
        return a(str, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        z zVar = this.f28702g;
        if (zVar == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        zVar.close();
    }

    public z d() {
        return this.f28702g;
    }

    public c h() {
        c cVar = this.f28706m;
        if (cVar != null) {
            return cVar;
        }
        c cVarA = c.a(this.f28701f);
        this.f28706m = cVarA;
        return cVarA;
    }

    public int k() {
        return this.f28698c;
    }

    public o l() {
        return this.f28700e;
    }

    public p m() {
        return this.f28701f;
    }

    public boolean n() {
        int i7 = this.f28698c;
        return i7 >= 200 && i7 < 300;
    }

    public a o() {
        return new a(this);
    }

    public y p() {
        return this.j;
    }

    public long q() {
        return this.f28705l;
    }

    public w r() {
        return this.f28696a;
    }

    public long s() {
        return this.k;
    }

    public String toString() {
        return "Response{protocol=" + this.f28697b + ", code=" + this.f28698c + ", message=" + this.f28699d + ", url=" + this.f28696a.g() + '}';
    }
}
