package g2;

import dc.A;
import dc.C;
import dc.D;
import dc.InterfaceC3339j;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import y6.u0;

/* JADX INFO: loaded from: classes.dex */
public final class z extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J4.i f32223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f32224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC3339j f32225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lambda f32226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public A f32227e;

    /* JADX WARN: Multi-variable type inference failed */
    public z(InterfaceC3339j interfaceC3339j, W9.a aVar, J4.i iVar) {
        this.f32223a = iVar;
        this.f32225c = interfaceC3339j;
        this.f32226d = (Lambda) aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f32224b = true;
            InterfaceC3339j interfaceC3339j = this.f32225c;
            if (interfaceC3339j != null) {
                u2.g.a(interfaceC3339j);
            }
            A path = this.f32227e;
            if (path != null) {
                dc.v vVar = dc.n.f31240a;
                vVar.getClass();
                Intrinsics.checkNotNullParameter(path, "path");
                vVar.a(path);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [W9.a, java.lang.Object, kotlin.jvm.internal.Lambda] */
    @Override // g2.w
    public final synchronized A d() {
        Throwable th;
        Long lValueOf;
        if (this.f32224b) {
            throw new IllegalStateException("closed");
        }
        A a3 = this.f32227e;
        if (a3 != null) {
            return a3;
        }
        ?? r02 = this.f32226d;
        Intrinsics.checkNotNull(r02);
        File file = (File) r02.invoke();
        if (!file.isDirectory()) {
            throw new IllegalStateException("cacheDirectory must be a directory.");
        }
        String str = A.f31173b;
        A aN = B8.c.n(File.createTempFile("tmp", null, file));
        C c5 = U8.b.c(dc.n.f31240a.h(aN));
        try {
            InterfaceC3339j interfaceC3339j = this.f32225c;
            Intrinsics.checkNotNull(interfaceC3339j);
            lValueOf = Long.valueOf(c5.B(interfaceC3339j));
            try {
                c5.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            try {
                c5.close();
            } catch (Throwable th4) {
                u0.b(th3, th4);
            }
            th = th3;
            lValueOf = null;
        }
        if (th != null) {
            throw th;
        }
        Intrinsics.checkNotNull(lValueOf);
        this.f32225c = null;
        this.f32227e = aN;
        this.f32226d = null;
        return aN;
    }

    @Override // g2.w
    public final synchronized A h() {
        if (this.f32224b) {
            throw new IllegalStateException("closed");
        }
        return this.f32227e;
    }

    @Override // g2.w
    public final J4.i k() {
        return this.f32223a;
    }

    @Override // g2.w
    public final synchronized InterfaceC3339j l() {
        if (this.f32224b) {
            throw new IllegalStateException("closed");
        }
        InterfaceC3339j interfaceC3339j = this.f32225c;
        if (interfaceC3339j != null) {
            return interfaceC3339j;
        }
        dc.v vVar = dc.n.f31240a;
        A a3 = this.f32227e;
        Intrinsics.checkNotNull(a3);
        D d9 = U8.b.d(vVar.i(a3));
        this.f32225c = d9;
        return d9;
    }
}
