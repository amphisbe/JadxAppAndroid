package Rb;

import W9.l;
import Yb.n;
import dc.C;
import dc.D;
import dc.z;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mb.j;
import mb.u;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Closeable, Flushable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c f7103u = new c(0);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final j f7104v = new j("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f7105w = "CLEAN";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f7106x = "DIRTY";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f7107y = "REMOVE";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f7108z = "READ";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f7109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f7113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f7114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final File f7115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C f7117i;
    public final LinkedHashMap j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7121o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7122p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7123q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f7124r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Sb.b f7125s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final g f7126t;

    public h(File directory, int i7, int i9, long j, Sb.c taskRunner) {
        Xb.a fileSystem = Xb.a.f8578a;
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        this.f7109a = directory;
        this.f7110b = i7;
        this.f7111c = i9;
        this.f7112d = j;
        this.j = new LinkedHashMap(0, 0.75f, true);
        this.f7125s = taskRunner.e();
        this.f7126t = new g(this, com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), Qb.c.f6784g, " Cache"), 0);
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i9 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.f7113e = new File(directory, "journal");
        this.f7114f = new File(directory, "journal.tmp");
        this.f7115g = new File(directory, "journal.bkp");
    }

    public static void w(String str) {
        if (!f7104v.b(str)) {
            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.f('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f7120n && !this.f7121o) {
                Collection collectionValues = this.j.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "lruEntries.values");
                for (e eVar : (e[]) collectionValues.toArray(new e[0])) {
                    G1.b bVar = eVar.f7094g;
                    if (bVar != null) {
                        bVar.d();
                    }
                }
                u();
                C c5 = this.f7117i;
                Intrinsics.checkNotNull(c5);
                c5.close();
                this.f7117i = null;
                this.f7121o = true;
                return;
            }
            this.f7121o = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d() {
        if (this.f7121o) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void e(G1.b editor, boolean z3) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        e eVar = (e) editor.f3228c;
        if (!Intrinsics.areEqual(eVar.f7094g, editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z3 && !eVar.f7092e) {
            int i7 = this.f7111c;
            for (int i9 = 0; i9 < i7; i9++) {
                boolean[] zArr = (boolean[]) editor.f3229d;
                Intrinsics.checkNotNull(zArr);
                if (!zArr[i9]) {
                    editor.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i9);
                }
                File file = (File) eVar.f7091d.get(i9);
                Intrinsics.checkNotNullParameter(file, "file");
                if (!file.exists()) {
                    editor.a();
                    return;
                }
            }
        }
        int i10 = this.f7111c;
        for (int i11 = 0; i11 < i10; i11++) {
            File file2 = (File) eVar.f7091d.get(i11);
            if (!z3 || eVar.f7093f) {
                Intrinsics.checkNotNullParameter(file2, "file");
                if (!file2.delete() && file2.exists()) {
                    throw new IOException("failed to delete " + file2);
                }
            } else {
                Xb.a aVar = Xb.a.f8578a;
                if (aVar.c(file2)) {
                    File file3 = (File) eVar.f7090c.get(i11);
                    aVar.d(file2, file3);
                    long j = eVar.f7089b[i11];
                    Intrinsics.checkNotNullParameter(file3, "file");
                    long length = file3.length();
                    eVar.f7089b[i11] = length;
                    this.f7116h = (this.f7116h - j) + length;
                }
            }
        }
        eVar.f7094g = null;
        if (eVar.f7093f) {
            s(eVar);
            return;
        }
        this.k++;
        C c5 = this.f7117i;
        Intrinsics.checkNotNull(c5);
        if (eVar.f7092e || z3) {
            eVar.f7092e = true;
            c5.A(f7105w);
            c5.writeByte(32);
            c5.A(eVar.f7088a);
            eVar.b(c5);
            c5.writeByte(10);
            if (z3) {
                long j9 = this.f7124r;
                this.f7124r = 1 + j9;
                eVar.f7096i = j9;
            }
        } else {
            this.j.remove(eVar.f7088a);
            c5.A(f7107y);
            c5.writeByte(32);
            c5.A(eVar.f7088a);
            c5.writeByte(10);
        }
        c5.flush();
        if (this.f7116h > this.f7112d || l()) {
            this.f7125s.c(this.f7126t, 0L);
        }
    }

    public final synchronized G1.b f(long j, String key) {
        try {
            Intrinsics.checkNotNullParameter(key, "key");
            k();
            d();
            w(key);
            e eVar = (e) this.j.get(key);
            if (j != -1 && (eVar == null || eVar.f7096i != j)) {
                return null;
            }
            if ((eVar != null ? eVar.f7094g : null) != null) {
                return null;
            }
            if (eVar != null && eVar.f7095h != 0) {
                return null;
            }
            if (!this.f7122p && !this.f7123q) {
                C c5 = this.f7117i;
                Intrinsics.checkNotNull(c5);
                c5.A(f7106x);
                c5.writeByte(32);
                c5.A(key);
                c5.writeByte(10);
                c5.flush();
                if (this.f7118l) {
                    return null;
                }
                if (eVar == null) {
                    eVar = new e(this, key);
                    this.j.put(key, eVar);
                }
                G1.b bVar = new G1.b(this, eVar);
                eVar.f7094g = bVar;
                return bVar;
            }
            this.f7125s.c(this.f7126t, 0L);
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f7120n) {
            d();
            u();
            C c5 = this.f7117i;
            Intrinsics.checkNotNull(c5);
            c5.flush();
        }
    }

    public final synchronized f h(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        k();
        d();
        w(key);
        e eVar = (e) this.j.get(key);
        if (eVar == null) {
            return null;
        }
        f fVarA = eVar.a();
        if (fVarA == null) {
            return null;
        }
        this.k++;
        C c5 = this.f7117i;
        Intrinsics.checkNotNull(c5);
        c5.A(f7108z);
        c5.writeByte(32);
        c5.A(key);
        c5.writeByte(10);
        if (l()) {
            this.f7125s.c(this.f7126t, 0L);
        }
        return fVarA;
    }

    public final synchronized void k() {
        z zVarN;
        boolean z3;
        try {
            byte[] bArr = Qb.c.f6778a;
            if (this.f7120n) {
                return;
            }
            Xb.a aVar = Xb.a.f8578a;
            if (aVar.c(this.f7115g)) {
                if (aVar.c(this.f7113e)) {
                    aVar.a(this.f7115g);
                } else {
                    aVar.d(this.f7115g, this.f7113e);
                }
            }
            File file = this.f7115g;
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(file, "file");
            aVar.getClass();
            Intrinsics.checkNotNullParameter(file, "file");
            try {
                zVarN = U8.b.N(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                zVarN = U8.b.N(file);
            }
            try {
                try {
                    aVar.a(file);
                    u0.e(zVarN, null);
                    z3 = true;
                } finally {
                }
            } catch (IOException unused2) {
                u0.e(zVarN, null);
                aVar.a(file);
                z3 = false;
            }
            this.f7119m = z3;
            File file2 = this.f7113e;
            Intrinsics.checkNotNullParameter(file2, "file");
            if (file2.exists()) {
                try {
                    o();
                    n();
                    this.f7120n = true;
                    return;
                } catch (IOException e2) {
                    n nVar = n.f8716a;
                    n nVar2 = n.f8716a;
                    String str = "DiskLruCache " + this.f7109a + " is corrupt: " + e2.getMessage() + ", removing";
                    nVar2.getClass();
                    n.i(5, str, e2);
                    try {
                        close();
                        Xb.a.f8578a.b(this.f7109a);
                        this.f7121o = false;
                        q();
                        this.f7120n = true;
                    } catch (Throwable th) {
                        this.f7121o = false;
                        throw th;
                    }
                }
            }
            q();
            this.f7120n = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean l() {
        int i7 = this.k;
        return i7 >= 2000 && i7 >= this.j.size();
    }

    public final C m() {
        z zVarA;
        File file = this.f7113e;
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            zVarA = U8.b.a(file);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            zVarA = U8.b.a(file);
        }
        return U8.b.c(new i(zVarA, (l) new Ab.a(this, 9)));
    }

    public final void n() throws IOException {
        File file = this.f7114f;
        Xb.a aVar = Xb.a.f8578a;
        aVar.a(file);
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "i.next()");
            e eVar = (e) next;
            G1.b bVar = eVar.f7094g;
            int i7 = this.f7111c;
            int i9 = 0;
            if (bVar == null) {
                while (i9 < i7) {
                    this.f7116h += eVar.f7089b[i9];
                    i9++;
                }
            } else {
                eVar.f7094g = null;
                while (i9 < i7) {
                    aVar.a((File) eVar.f7090c.get(i9));
                    aVar.a((File) eVar.f7091d.get(i9));
                    i9++;
                }
                it.remove();
            }
        }
    }

    public final void o() {
        File file = this.f7113e;
        Intrinsics.checkNotNullParameter(file, "file");
        D d9 = U8.b.d(U8.b.O(file));
        try {
            String strP = d9.p(Long.MAX_VALUE);
            String strP2 = d9.p(Long.MAX_VALUE);
            String strP3 = d9.p(Long.MAX_VALUE);
            String strP4 = d9.p(Long.MAX_VALUE);
            String strP5 = d9.p(Long.MAX_VALUE);
            if (!Intrinsics.areEqual("libcore.io.DiskLruCache", strP) || !Intrinsics.areEqual("1", strP2) || !Intrinsics.areEqual(String.valueOf(this.f7110b), strP3) || !Intrinsics.areEqual(String.valueOf(this.f7111c), strP4) || strP5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strP + ", " + strP2 + ", " + strP4 + ", " + strP5 + ']');
            }
            int i7 = 0;
            while (true) {
                try {
                    p(d9.p(Long.MAX_VALUE));
                    i7++;
                } catch (EOFException unused) {
                    this.k = i7 - this.j.size();
                    if (d9.d()) {
                        this.f7117i = m();
                    } else {
                        q();
                    }
                    u0.e(d9, null);
                    return;
                }
            }
        } finally {
        }
    }

    public final void p(String str) throws IOException {
        String strSubstring;
        int iO = u.O(str, ' ', 0, false, 6);
        if (iO == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i7 = iO + 1;
        int iO2 = u.O(str, ' ', i7, false, 4);
        LinkedHashMap linkedHashMap = this.j;
        if (iO2 == -1) {
            strSubstring = str.substring(i7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            String str2 = f7107y;
            if (iO == str2.length() && u.g0(str, str2, false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i7, iO2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        e eVar = (e) linkedHashMap.get(strSubstring);
        if (eVar == null) {
            eVar = new e(this, strSubstring);
            linkedHashMap.put(strSubstring, eVar);
        }
        if (iO2 != -1) {
            String str3 = f7105w;
            if (iO == str3.length() && u.g0(str, str3, false)) {
                String strSubstring2 = str.substring(iO2 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                List strings = u.e0(strSubstring2, new char[]{' '});
                eVar.f7092e = true;
                eVar.f7094g = null;
                Intrinsics.checkNotNullParameter(strings, "strings");
                if (strings.size() != eVar.j.f7111c) {
                    throw new IOException("unexpected journal line: " + strings);
                }
                try {
                    int size = strings.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        eVar.f7089b[i9] = Long.parseLong((String) strings.get(i9));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    throw new IOException("unexpected journal line: " + strings);
                }
            }
        }
        if (iO2 == -1) {
            String str4 = f7106x;
            if (iO == str4.length() && u.g0(str, str4, false)) {
                eVar.f7094g = new G1.b(this, eVar);
                return;
            }
        }
        if (iO2 == -1) {
            String str5 = f7108z;
            if (iO == str5.length() && u.g0(str, str5, false)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    public final synchronized void q() {
        z zVarN;
        try {
            C c5 = this.f7117i;
            if (c5 != null) {
                c5.close();
            }
            File file = this.f7114f;
            Intrinsics.checkNotNullParameter(file, "file");
            try {
                zVarN = U8.b.N(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                zVarN = U8.b.N(file);
            }
            C c8 = U8.b.c(zVarN);
            try {
                c8.A("libcore.io.DiskLruCache");
                c8.writeByte(10);
                c8.A("1");
                c8.writeByte(10);
                c8.C(this.f7110b);
                c8.writeByte(10);
                c8.C(this.f7111c);
                c8.writeByte(10);
                c8.writeByte(10);
                for (e eVar : this.j.values()) {
                    if (eVar.f7094g != null) {
                        c8.A(f7106x);
                        c8.writeByte(32);
                        c8.A(eVar.f7088a);
                        c8.writeByte(10);
                    } else {
                        c8.A(f7105w);
                        c8.writeByte(32);
                        c8.A(eVar.f7088a);
                        eVar.b(c8);
                        c8.writeByte(10);
                    }
                }
                u0.e(c8, null);
                Xb.a aVar = Xb.a.f8578a;
                if (aVar.c(this.f7113e)) {
                    aVar.d(this.f7113e, this.f7115g);
                }
                aVar.d(this.f7114f, this.f7113e);
                aVar.a(this.f7115g);
                this.f7117i = m();
                this.f7118l = false;
                this.f7123q = false;
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void s(e entry) {
        C c5;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!this.f7119m) {
            if (entry.f7095h > 0 && (c5 = this.f7117i) != null) {
                c5.A(f7106x);
                c5.writeByte(32);
                c5.A(entry.f7088a);
                c5.writeByte(10);
                c5.flush();
            }
            if (entry.f7095h > 0 || entry.f7094g != null) {
                entry.f7093f = true;
                return;
            }
        }
        G1.b bVar = entry.f7094g;
        if (bVar != null) {
            bVar.d();
        }
        for (int i7 = 0; i7 < this.f7111c; i7++) {
            File file = (File) entry.f7090c.get(i7);
            Intrinsics.checkNotNullParameter(file, "file");
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
            long j = this.f7116h;
            long[] jArr = entry.f7089b;
            this.f7116h = j - jArr[i7];
            jArr[i7] = 0;
        }
        this.k++;
        C c8 = this.f7117i;
        String str = entry.f7088a;
        if (c8 != null) {
            c8.A(f7107y);
            c8.writeByte(32);
            c8.A(str);
            c8.writeByte(10);
        }
        this.j.remove(str);
        if (l()) {
            this.f7125s.c(this.f7126t, 0L);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "toEvict");
        s(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u() {
        /*
            r4 = this;
        L0:
            long r0 = r4.f7116h
            long r2 = r4.f7112d
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L2c
            java.util.LinkedHashMap r0 = r4.j
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r0.next()
            Rb.e r1 = (Rb.e) r1
            boolean r2 = r1.f7093f
            if (r2 != 0) goto L12
            java.lang.String r0 = "toEvict"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.s(r1)
            goto L0
        L2b:
            return
        L2c:
            r0 = 0
            r4.f7122p = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Rb.h.u():void");
    }
}
