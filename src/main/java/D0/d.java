package D0;

import A0.A;
import C0.D;
import C0.E;
import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d implements C0.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f1153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0.j f1154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f1155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0.j f1156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1157e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f1160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0.m f1161i;
    public C0.m j;
    public C0.j k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f1162l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1163m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f1164n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public v f1165o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1166p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1167q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f1168r;

    public d(u uVar, C0.j jVar, C0.j jVar2, c cVar, int i7) {
        this.f1153a = uVar;
        this.f1154b = jVar2;
        this.f1158f = (i7 & 2) != 0;
        this.f1159g = false;
        if (jVar != null) {
            this.f1156d = jVar;
            this.f1155c = cVar != null ? new D(jVar, cVar) : null;
        } else {
            this.f1156d = C0.r.f720a;
            this.f1155c = null;
        }
    }

    @Override // C0.j
    public final long a(C0.m mVar) {
        u uVar = this.f1153a;
        try {
            String string = mVar.f694h;
            if (string == null) {
                string = mVar.f687a.toString();
            }
            long j = mVar.f692f;
            C0.l lVarA = mVar.a();
            lVarA.f685h = string;
            C0.m mVarA = lVarA.a();
            this.f1161i = mVarA;
            Uri uri = mVarA.f687a;
            byte[] bArr = (byte[]) uVar.i(string).f1208b.get("exo_redir");
            Uri uri2 = null;
            String str = bArr != null ? new String(bArr, g6.d.f32332c) : null;
            if (str != null) {
                uri2 = Uri.parse(str);
            }
            if (uri2 != null) {
                uri = uri2;
            }
            this.f1160h = uri;
            this.f1163m = j;
            boolean z3 = this.f1158f;
            long j9 = mVar.f693g;
            boolean z7 = (z3 && this.f1166p) || (this.f1159g && j9 == -1);
            this.f1167q = z7;
            if (z7) {
                this.f1164n = -1L;
            } else {
                long jA = o.a(uVar.i(string));
                this.f1164n = jA;
                if (jA != -1) {
                    long j10 = jA - j;
                    this.f1164n = j10;
                    if (j10 < 0) {
                        throw new C0.k(2008);
                    }
                }
            }
            if (j9 != -1) {
                long j11 = this.f1164n;
                this.f1164n = j11 == -1 ? j9 : Math.min(j11, j9);
            }
            long j12 = this.f1164n;
            if (j12 > 0 || j12 == -1) {
                d(mVarA, false);
            }
            return j9 != -1 ? j9 : this.f1164n;
        } catch (Throwable th) {
            if (this.k == this.f1154b || (th instanceof a)) {
                this.f1166p = true;
            }
            throw th;
        }
    }

    @Override // C0.j
    public final void b(E e2) {
        e2.getClass();
        this.f1154b.b(e2);
        this.f1156d.b(e2);
    }

    public final void c() {
        u uVar = this.f1153a;
        C0.j jVar = this.k;
        if (jVar == null) {
            return;
        }
        try {
            jVar.close();
        } finally {
            this.j = null;
            this.k = null;
            v vVar = this.f1165o;
            if (vVar != null) {
                uVar.k(vVar);
                this.f1165o = null;
            }
        }
    }

    @Override // C0.j
    public final void close() {
        this.f1161i = null;
        this.f1160h = null;
        this.f1163m = 0L;
        try {
            c();
        } catch (Throwable th) {
            if (this.k == this.f1154b || (th instanceof a)) {
                this.f1166p = true;
            }
            throw th;
        }
    }

    public final void d(C0.m mVar, boolean z3) throws InterruptedIOException {
        v vVarN;
        C0.m mVarA;
        C0.j jVar;
        String str = mVar.f694h;
        int i7 = A.f7a;
        if (this.f1167q) {
            vVarN = null;
        } else if (this.f1157e) {
            try {
                u uVar = this.f1153a;
                long j = this.f1163m;
                long j9 = this.f1164n;
                synchronized (uVar) {
                    uVar.d();
                    while (true) {
                        vVarN = uVar.n(j, j9, str);
                        if (vVarN != null) {
                            break;
                        } else {
                            uVar.wait();
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            vVarN = this.f1153a.n(this.f1163m, this.f1164n, str);
        }
        if (vVarN == null) {
            jVar = this.f1156d;
            C0.l lVarA = mVar.a();
            lVarA.f683f = this.f1163m;
            lVarA.f684g = this.f1164n;
            mVarA = lVarA.a();
        } else if (vVarN.f1178d) {
            Uri uriFromFile = Uri.fromFile(vVarN.f1179e);
            long j10 = vVarN.f1176b;
            long j11 = this.f1163m - j10;
            long jMin = vVarN.f1177c - j11;
            long j12 = this.f1164n;
            if (j12 != -1) {
                jMin = Math.min(jMin, j12);
            }
            C0.l lVarA2 = mVar.a();
            lVarA2.f678a = uriFromFile;
            lVarA2.f679b = j10;
            lVarA2.f683f = j11;
            lVarA2.f684g = jMin;
            mVarA = lVarA2.a();
            jVar = this.f1154b;
        } else {
            long jMin2 = vVarN.f1177c;
            if (jMin2 == -1) {
                jMin2 = this.f1164n;
            } else {
                long j13 = this.f1164n;
                if (j13 != -1) {
                    jMin2 = Math.min(jMin2, j13);
                }
            }
            C0.l lVarA3 = mVar.a();
            lVarA3.f683f = this.f1163m;
            lVarA3.f684g = jMin2;
            mVarA = lVarA3.a();
            jVar = this.f1155c;
            if (jVar == null) {
                jVar = this.f1156d;
                this.f1153a.k(vVarN);
                vVarN = null;
            }
        }
        this.f1168r = (this.f1167q || jVar != this.f1156d) ? Long.MAX_VALUE : this.f1163m + 102400;
        if (z3) {
            A0.b.g(this.k == this.f1156d);
            if (jVar == this.f1156d) {
                return;
            }
            try {
                c();
            } finally {
            }
        }
        if (vVarN != null && !vVarN.f1178d) {
            this.f1165o = vVarN;
        }
        this.k = jVar;
        this.j = mVarA;
        this.f1162l = 0L;
        long jA = jVar.a(mVarA);
        f fVar = new f();
        if (mVarA.f693g == -1 && jA != -1) {
            this.f1164n = jA;
            fVar.a(Long.valueOf(this.f1163m + jA), "exo_len");
        }
        if (!(this.k == this.f1154b)) {
            Uri uri = jVar.getUri();
            this.f1160h = uri;
            Uri uri2 = mVar.f687a.equals(uri) ? null : this.f1160h;
            if (uri2 == null) {
                ((ArrayList) fVar.f1173b).add("exo_redir");
                ((HashMap) fVar.f1172a).remove("exo_redir");
            } else {
                fVar.a(uri2.toString(), "exo_redir");
            }
        }
        if (this.k == this.f1155c) {
            this.f1153a.c(str, fVar);
        }
    }

    @Override // C0.j
    public final Map getResponseHeaders() {
        return !(this.k == this.f1154b) ? this.f1156d.getResponseHeaders() : Collections.emptyMap();
    }

    @Override // C0.j
    public final Uri getUri() {
        return this.f1160h;
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) {
        int i10;
        C0.j jVar = this.f1154b;
        if (i9 == 0) {
            return 0;
        }
        if (this.f1164n == 0) {
            return -1;
        }
        C0.m mVar = this.f1161i;
        mVar.getClass();
        C0.m mVar2 = this.j;
        mVar2.getClass();
        try {
            if (this.f1163m >= this.f1168r) {
                d(mVar, true);
            }
            C0.j jVar2 = this.k;
            jVar2.getClass();
            int i11 = jVar2.read(bArr, i7, i9);
            if (i11 != -1) {
                long j = i11;
                this.f1163m += j;
                this.f1162l += j;
                long j9 = this.f1164n;
                if (j9 != -1) {
                    this.f1164n = j9 - j;
                }
                return i11;
            }
            C0.j jVar3 = this.k;
            if (jVar3 == jVar) {
                i10 = i11;
            } else {
                i10 = i11;
                long j10 = mVar2.f693g;
                if (j10 == -1 || this.f1162l < j10) {
                    String str = mVar.f694h;
                    int i12 = A.f7a;
                    this.f1164n = 0L;
                    if (!(jVar3 == this.f1155c)) {
                        return i10;
                    }
                    f fVar = new f();
                    fVar.a(Long.valueOf(this.f1163m), "exo_len");
                    this.f1153a.c(str, fVar);
                    return i10;
                }
            }
            long j11 = this.f1164n;
            if (j11 <= 0 && j11 != -1) {
                return i10;
            }
            c();
            d(mVar, false);
            return read(bArr, i7, i9);
        } catch (Throwable th) {
            if (this.k == jVar || (th instanceof a)) {
                this.f1166p = true;
            }
            throw th;
        }
    }
}
