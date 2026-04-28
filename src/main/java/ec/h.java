package ec;

import K9.q;
import K9.r;
import K9.t;
import dc.A;
import dc.C3342m;
import dc.H;
import dc.J;
import dc.n;
import dc.v;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final A f31655e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ClassLoader f31656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f31657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J9.n f31658d;

    static {
        String str = A.f31173b;
        f31655e = B8.c.l("/", false);
    }

    public h(ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        v systemFileSystem = n.f31240a;
        Intrinsics.checkNotNullParameter(systemFileSystem, "systemFileSystem");
        this.f31656b = classLoader;
        this.f31657c = systemFileSystem;
        this.f31658d = C8.a.l(new Ab.f(this, 17));
    }

    @Override // dc.n
    public final void a(A path) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // dc.n
    public final List d(A child) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(child, "dir");
        A a3 = f31655e;
        a3.getClass();
        Intrinsics.checkNotNullParameter(child, "child");
        String strR = c.b(a3, child, true).c(a3).f31174a.r();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z3 = false;
        for (J9.j jVar : (List) this.f31658d.getValue()) {
            n nVar = (n) jVar.f4471a;
            A base = (A) jVar.f4472b;
            try {
                List listD = nVar.d(base.d(strR));
                ArrayList<A> arrayList = new ArrayList();
                for (Object obj : listD) {
                    if (Rb.c.p((A) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(q.k0(arrayList, 10));
                for (A a7 : arrayList) {
                    Intrinsics.checkNotNullParameter(a7, "<this>");
                    Intrinsics.checkNotNullParameter(base, "base");
                    arrayList2.add(a3.d(u.Z(u.X(a7.f31174a.r(), base.f31174a.r()), '\\', '/')));
                }
                r.o0(arrayList2, linkedHashSet);
                z3 = true;
            } catch (IOException unused) {
            }
        }
        if (z3) {
            return t.c1(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + child);
    }

    @Override // dc.n
    public final C3342m f(A child) {
        Intrinsics.checkNotNullParameter(child, "path");
        if (!Rb.c.p(child)) {
            return null;
        }
        A a3 = f31655e;
        a3.getClass();
        Intrinsics.checkNotNullParameter(child, "child");
        String strR = c.b(a3, child, true).c(a3).f31174a.r();
        for (J9.j jVar : (List) this.f31658d.getValue()) {
            C3342m c3342mF = ((n) jVar.f4471a).f(((A) jVar.f4472b).d(strR));
            if (c3342mF != null) {
                return c3342mF;
            }
        }
        return null;
    }

    @Override // dc.n
    public final dc.u g(A child) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(child, "file");
        if (!Rb.c.p(child)) {
            throw new FileNotFoundException("file not found: " + child);
        }
        A a3 = f31655e;
        a3.getClass();
        Intrinsics.checkNotNullParameter(child, "child");
        String strR = c.b(a3, child, true).c(a3).f31174a.r();
        for (J9.j jVar : (List) this.f31658d.getValue()) {
            try {
                return ((n) jVar.f4471a).g(((A) jVar.f4472b).d(strR));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + child);
    }

    @Override // dc.n
    public final H h(A file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // dc.n
    public final J i(A child) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(child, "file");
        if (!Rb.c.p(child)) {
            throw new FileNotFoundException("file not found: " + child);
        }
        A a3 = f31655e;
        a3.getClass();
        Intrinsics.checkNotNullParameter(child, "child");
        InputStream resourceAsStream = this.f31656b.getResourceAsStream(c.b(a3, child, false).c(a3).f31174a.r());
        if (resourceAsStream != null) {
            return U8.b.P(resourceAsStream);
        }
        throw new FileNotFoundException("file not found: " + child);
    }
}
