package h2;

import com.facebook.appevents.i;
import dc.A;
import dc.C;
import dc.D;
import dc.H;
import dc.v;
import dc.x;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import mb.j;
import mb.u;
import ob.AbstractC4133C;
import tb.C4465c;
import vb.ExecutorC4544d;
import y6.u0;

/* JADX INFO: renamed from: h2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3592f implements Closeable, Flushable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final j f32602q = new j("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f32603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f32605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A f32606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A f32607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f32608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4465c f32609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f32610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32611i;
    public C j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f32612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f32613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f32614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f32615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C3590d f32616p;

    public C3592f(long j, v vVar, A a3, ExecutorC4544d executorC4544d) {
        this.f32603a = a3;
        this.f32604b = j;
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f32605c = a3.d("journal");
        this.f32606d = a3.d("journal.tmp");
        this.f32607e = a3.d("journal.bkp");
        this.f32608f = new LinkedHashMap(0, 0.75f, true);
        this.f32609g = AbstractC4133C.b(i.s(AbstractC4133C.e(), executorC4544d.limitedParallelism(1)));
        this.f32616p = new C3590d(vVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0121 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:11:0x0018, B:13:0x0020, B:15:0x0030, B:23:0x003f, B:25:0x0057, B:29:0x0079, B:31:0x0089, B:33:0x0090, B:26:0x005d, B:28:0x006d, B:37:0x00b0, B:39:0x00b7, B:42:0x00bc, B:44:0x00cd, B:47:0x00d2, B:52:0x010d, B:54:0x0118, B:58:0x0121, B:48:0x00ea, B:50:0x00ff, B:51:0x010a, B:36:0x00a0, B:61:0x0126, B:62:0x012d), top: B:65:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(h2.C3592f r9, G1.b r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.C3592f.a(h2.f, G1.b, boolean):void");
    }

    public static void s(String str) {
        if (!f32602q.b(str)) {
            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.f('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    public final synchronized G1.b c(String str) {
        try {
            if (this.f32613m) {
                throw new IllegalStateException("cache is closed");
            }
            s(str);
            h();
            C3588b c3588b = (C3588b) this.f32608f.get(str);
            if ((c3588b != null ? c3588b.f32594g : null) != null) {
                return null;
            }
            if (c3588b != null && c3588b.f32595h != 0) {
                return null;
            }
            if (!this.f32614n && !this.f32615o) {
                C c5 = this.j;
                Intrinsics.checkNotNull(c5);
                c5.A("DIRTY");
                c5.writeByte(32);
                c5.A(str);
                c5.writeByte(10);
                c5.flush();
                if (this.k) {
                    return null;
                }
                if (c3588b == null) {
                    c3588b = new C3588b(this, str);
                    this.f32608f.put(str, c3588b);
                }
                G1.b bVar = new G1.b(this, c3588b);
                c3588b.f32594g = bVar;
                return bVar;
            }
            k();
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f32612l && !this.f32613m) {
                for (C3588b c3588b : (C3588b[]) this.f32608f.values().toArray(new C3588b[0])) {
                    G1.b bVar = c3588b.f32594g;
                    if (bVar != null) {
                        C3588b c3588b2 = (C3588b) bVar.f3228c;
                        if (Intrinsics.areEqual(c3588b2.f32594g, bVar)) {
                            c3588b2.f32593f = true;
                        }
                    }
                }
                q();
                AbstractC4133C.i(this.f32609g);
                C c5 = this.j;
                Intrinsics.checkNotNull(c5);
                c5.close();
                this.j = null;
                this.f32613m = true;
                return;
            }
            this.f32613m = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized C3589c d(String str) {
        C3589c c3589cA;
        if (this.f32613m) {
            throw new IllegalStateException("cache is closed");
        }
        s(str);
        h();
        C3588b c3588b = (C3588b) this.f32608f.get(str);
        if (c3588b != null && (c3589cA = c3588b.a()) != null) {
            boolean z3 = true;
            this.f32611i++;
            C c5 = this.j;
            Intrinsics.checkNotNull(c5);
            c5.A("READ");
            c5.writeByte(32);
            c5.A(str);
            c5.writeByte(10);
            if (this.f32611i < 2000) {
                z3 = false;
            }
            if (z3) {
                k();
            }
            return c3589cA;
        }
        return null;
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f32612l) {
            if (this.f32613m) {
                throw new IllegalStateException("cache is closed");
            }
            q();
            C c5 = this.j;
            Intrinsics.checkNotNull(c5);
            c5.flush();
        }
    }

    public final synchronized void h() {
        try {
            if (this.f32612l) {
                return;
            }
            this.f32616p.b(this.f32606d);
            if (this.f32616p.c(this.f32607e)) {
                if (this.f32616p.c(this.f32605c)) {
                    this.f32616p.b(this.f32607e);
                } else {
                    this.f32616p.j(this.f32607e, this.f32605c);
                }
            }
            if (this.f32616p.c(this.f32605c)) {
                try {
                    n();
                    m();
                    this.f32612l = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        Yb.d.S(this.f32616p, this.f32603a);
                        this.f32613m = false;
                        u();
                        this.f32612l = true;
                    } catch (Throwable th) {
                        this.f32613m = false;
                        throw th;
                    }
                }
            }
            u();
            this.f32612l = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void k() {
        AbstractC4133C.w(this.f32609g, null, null, new C3591e(this, null), 3);
    }

    public final C l() {
        C3590d c3590d = this.f32616p;
        c3590d.getClass();
        A file = this.f32605c;
        Intrinsics.checkNotNullParameter(file, "file");
        c3590d.getClass();
        Intrinsics.checkNotNullParameter(file, "file");
        C3590d.k(file, "appendingSink", "file");
        c3590d.f32600b.getClass();
        Intrinsics.checkNotNullParameter(file, "file");
        File fileE = file.e();
        Logger logger = x.f31261a;
        Intrinsics.checkNotNullParameter(fileE, "<this>");
        return U8.b.c(new Rb.i((H) U8.b.M(new FileOutputStream(fileE, true)), new Ab.a(this, 15)));
    }

    public final void m() {
        Iterator it = this.f32608f.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            C3588b c3588b = (C3588b) it.next();
            int i7 = 0;
            if (c3588b.f32594g == null) {
                while (i7 < 2) {
                    j += c3588b.f32589b[i7];
                    i7++;
                }
            } else {
                c3588b.f32594g = null;
                while (i7 < 2) {
                    A a3 = (A) c3588b.f32590c.get(i7);
                    C3590d c3590d = this.f32616p;
                    c3590d.b(a3);
                    c3590d.b((A) c3588b.f32591d.get(i7));
                    i7++;
                }
                it.remove();
            }
        }
        this.f32610h = j;
    }

    public final void n() throws Throwable {
        J9.A a3;
        D d9 = U8.b.d(this.f32616p.i(this.f32605c));
        Throwable th = null;
        try {
            String strP = d9.p(Long.MAX_VALUE);
            String strP2 = d9.p(Long.MAX_VALUE);
            String strP3 = d9.p(Long.MAX_VALUE);
            String strP4 = d9.p(Long.MAX_VALUE);
            String strP5 = d9.p(Long.MAX_VALUE);
            if (!Intrinsics.areEqual("libcore.io.DiskLruCache", strP) || !Intrinsics.areEqual("1", strP2) || !Intrinsics.areEqual(String.valueOf(1), strP3) || !Intrinsics.areEqual(String.valueOf(2), strP4) || strP5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strP + ", " + strP2 + ", " + strP3 + ", " + strP4 + ", " + strP5 + ']');
            }
            int i7 = 0;
            while (true) {
                try {
                    o(d9.p(Long.MAX_VALUE));
                    i7++;
                } catch (EOFException unused) {
                    this.f32611i = i7 - this.f32608f.size();
                    if (d9.d()) {
                        this.j = l();
                    } else {
                        u();
                    }
                    a3 = J9.A.f4453a;
                    try {
                        d9.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        } catch (Throwable th3) {
            try {
                d9.close();
            } catch (Throwable th4) {
                u0.b(th3, th4);
            }
            th = th3;
            a3 = null;
        }
        if (th != null) {
            throw th;
        }
        Intrinsics.checkNotNull(a3);
    }

    public final void o(String str) throws IOException {
        String strSubstring;
        int iO = u.O(str, ' ', 0, false, 6);
        if (iO == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i7 = iO + 1;
        int iO2 = u.O(str, ' ', i7, false, 4);
        LinkedHashMap linkedHashMap = this.f32608f;
        if (iO2 == -1) {
            strSubstring = str.substring(i7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (iO == 6 && u.g0(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i7, iO2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        Object c3588b = linkedHashMap.get(strSubstring);
        if (c3588b == null) {
            c3588b = new C3588b(this, strSubstring);
            linkedHashMap.put(strSubstring, c3588b);
        }
        C3588b c3588b2 = (C3588b) c3588b;
        if (iO2 == -1 || iO != 5 || !u.g0(str, "CLEAN", false)) {
            if (iO2 == -1 && iO == 5 && u.g0(str, "DIRTY", false)) {
                c3588b2.f32594g = new G1.b(this, c3588b2);
                return;
            } else {
                if (iO2 != -1 || iO != 4 || !u.g0(str, "READ", false)) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String strSubstring2 = str.substring(iO2 + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
        List listE0 = u.e0(strSubstring2, new char[]{' '});
        c3588b2.f32592e = true;
        c3588b2.f32594g = null;
        int size = listE0.size();
        c3588b2.f32596i.getClass();
        if (size != 2) {
            throw new IOException("unexpected journal line: " + listE0);
        }
        try {
            int size2 = listE0.size();
            for (int i9 = 0; i9 < size2; i9++) {
                c3588b2.f32589b[i9] = Long.parseLong((String) listE0.get(i9));
            }
        } catch (NumberFormatException unused) {
            throw new IOException("unexpected journal line: " + listE0);
        }
    }

    public final void p(C3588b c3588b) {
        C c5;
        int i7 = c3588b.f32595h;
        String str = c3588b.f32588a;
        if (i7 > 0 && (c5 = this.j) != null) {
            c5.A("DIRTY");
            c5.writeByte(32);
            c5.A(str);
            c5.writeByte(10);
            c5.flush();
        }
        if (c3588b.f32595h > 0 || c3588b.f32594g != null) {
            c3588b.f32593f = true;
            return;
        }
        for (int i9 = 0; i9 < 2; i9++) {
            this.f32616p.b((A) c3588b.f32590c.get(i9));
            long j = this.f32610h;
            long[] jArr = c3588b.f32589b;
            this.f32610h = j - jArr[i9];
            jArr[i9] = 0;
        }
        this.f32611i++;
        C c8 = this.j;
        if (c8 != null) {
            c8.A("REMOVE");
            c8.writeByte(32);
            c8.A(str);
            c8.writeByte(10);
        }
        this.f32608f.remove(str);
        if (this.f32611i >= 2000) {
            k();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        p(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q() {
        /*
            r4 = this;
        L0:
            long r0 = r4.f32610h
            long r2 = r4.f32604b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L27
            java.util.LinkedHashMap r0 = r4.f32608f
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            h2.b r1 = (h2.C3588b) r1
            boolean r2 = r1.f32593f
            if (r2 != 0) goto L12
            r4.p(r1)
            goto L0
        L26:
            return
        L27:
            r0 = 0
            r4.f32614n = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.C3592f.q():void");
    }

    public final synchronized void u() {
        J9.A a3;
        try {
            C c5 = this.j;
            if (c5 != null) {
                c5.close();
            }
            C c8 = U8.b.c(this.f32616p.h(this.f32606d));
            Throwable th = null;
            try {
                c8.A("libcore.io.DiskLruCache");
                c8.writeByte(10);
                c8.A("1");
                c8.writeByte(10);
                c8.C(1);
                c8.writeByte(10);
                c8.C(2);
                c8.writeByte(10);
                c8.writeByte(10);
                for (C3588b c3588b : this.f32608f.values()) {
                    if (c3588b.f32594g != null) {
                        c8.A("DIRTY");
                        c8.writeByte(32);
                        c8.A(c3588b.f32588a);
                        c8.writeByte(10);
                    } else {
                        c8.A("CLEAN");
                        c8.writeByte(32);
                        c8.A(c3588b.f32588a);
                        for (long j : c3588b.f32589b) {
                            c8.writeByte(32);
                            c8.C(j);
                        }
                        c8.writeByte(10);
                    }
                }
                a3 = J9.A.f4453a;
                try {
                    c8.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    c8.close();
                } catch (Throwable th4) {
                    u0.b(th3, th4);
                }
                a3 = null;
                th = th3;
            }
            if (th != null) {
                throw th;
            }
            Intrinsics.checkNotNull(a3);
            if (this.f32616p.c(this.f32605c)) {
                this.f32616p.j(this.f32605c, this.f32607e);
                this.f32616p.j(this.f32606d, this.f32605c);
                this.f32616p.b(this.f32607e);
            } else {
                this.f32616p.j(this.f32606d, this.f32605c);
            }
            this.j = l();
            this.f32611i = 0;
            this.k = false;
            this.f32615o = false;
        } catch (Throwable th5) {
            throw th5;
        }
    }
}
