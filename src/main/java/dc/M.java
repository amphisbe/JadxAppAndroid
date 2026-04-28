package dc;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public final class M extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final A f31204e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f31205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f31206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f31207d;

    static {
        String str = A.f31173b;
        f31204e = B8.c.l("/", false);
    }

    public M(A zipPath, n fileSystem, LinkedHashMap entries) {
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.f31205b = zipPath;
        this.f31206c = fileSystem;
        this.f31207d = entries;
    }

    @Override // dc.n
    public final void a(A path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // dc.n
    public final List d(A child) throws IOException {
        Intrinsics.checkNotNullParameter(child, "dir");
        A a3 = f31204e;
        a3.getClass();
        Intrinsics.checkNotNullParameter(child, "child");
        ec.i iVar = (ec.i) this.f31207d.get(ec.c.b(a3, child, true));
        if (iVar != null) {
            List listC1 = K9.t.c1(iVar.f31666h);
            Intrinsics.checkNotNull(listC1);
            return listC1;
        }
        throw new IOException("not a directory: " + child);
    }

    @Override // dc.n
    public final C3342m f(A child) throws Throwable {
        C3342m c3342mE;
        Throwable th;
        Intrinsics.checkNotNullParameter(child, "path");
        A a3 = f31204e;
        a3.getClass();
        Intrinsics.checkNotNullParameter(child, "child");
        ec.i iVar = (ec.i) this.f31207d.get(ec.c.b(a3, child, true));
        Throwable th2 = null;
        if (iVar == null) {
            return null;
        }
        boolean z3 = iVar.f31660b;
        C3342m basicMetadata = new C3342m(!z3, z3, null, z3 ? null : Long.valueOf(iVar.f31662d), null, iVar.f31664f, null);
        long j = iVar.f31665g;
        if (j == -1) {
            return basicMetadata;
        }
        u uVarG = this.f31206c.g(this.f31205b);
        try {
            D d9 = U8.b.d(uVarG.f(j));
            try {
                Intrinsics.checkNotNullParameter(d9, "<this>");
                Intrinsics.checkNotNullParameter(basicMetadata, "basicMetadata");
                c3342mE = ec.l.e(d9, basicMetadata);
                Intrinsics.checkNotNull(c3342mE);
                try {
                    d9.close();
                    th = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                try {
                    d9.close();
                } catch (Throwable th5) {
                    u0.b(th4, th5);
                }
                th = th4;
                c3342mE = null;
            }
        } catch (Throwable th6) {
            if (uVarG != null) {
                try {
                    uVarG.close();
                } catch (Throwable th7) {
                    u0.b(th6, th7);
                }
            }
            c3342mE = null;
            th2 = th6;
        }
        if (th != null) {
            throw th;
        }
        Intrinsics.checkNotNull(c3342mE);
        try {
            uVarG.close();
        } catch (Throwable th8) {
            th2 = th8;
        }
        if (th2 != null) {
            throw th2;
        }
        Intrinsics.checkNotNull(c3342mE);
        return c3342mE;
    }

    @Override // dc.n
    public final u g(A file) {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // dc.n
    public final H h(A file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // dc.n
    public final J i(A child) throws Throwable {
        Throwable th;
        D d9;
        Intrinsics.checkNotNullParameter(child, "file");
        A a3 = f31204e;
        a3.getClass();
        Intrinsics.checkNotNullParameter(child, "child");
        ec.i iVar = (ec.i) this.f31207d.get(ec.c.b(a3, child, true));
        if (iVar == null) {
            throw new FileNotFoundException("no such file: " + child);
        }
        u uVarG = this.f31206c.g(this.f31205b);
        try {
            d9 = U8.b.d(uVarG.f(iVar.f31665g));
            try {
                uVarG.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (uVarG != null) {
                try {
                    uVarG.close();
                } catch (Throwable th4) {
                    u0.b(th3, th4);
                }
            }
            th = th3;
            d9 = null;
        }
        if (th != null) {
            throw th;
        }
        Intrinsics.checkNotNull(d9);
        Intrinsics.checkNotNullParameter(d9, "<this>");
        ec.l.e(d9, null);
        int i7 = iVar.f31663e;
        long j = iVar.f31662d;
        if (i7 == 0) {
            return new ec.f(d9, j, true);
        }
        ec.f source = new ec.f(d9, iVar.f31661c, true);
        Inflater inflater = new Inflater(true);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return new ec.f(new t(U8.b.d(source), inflater), j, false);
    }
}
