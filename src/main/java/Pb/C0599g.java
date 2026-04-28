package Pb;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import kotlin.jvm.internal.Intrinsics;
import y6.u0;

/* JADX INFO: renamed from: Pb.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0599g implements Closeable, Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rb.h f6587a;

    public C0599g(File directory, long j) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Xb.a fileSystem = Xb.a.f8578a;
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        this.f6587a = new Rb.h(directory, 201105, 2, j, Sb.c.f7393h);
    }

    public final void a(Q request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Rb.h hVar = this.f6587a;
        String key = u0.x(request.f6504a);
        synchronized (hVar) {
            Intrinsics.checkNotNullParameter(key, "key");
            hVar.k();
            hVar.d();
            Rb.h.w(key);
            Rb.e eVar = (Rb.e) hVar.j.get(key);
            if (eVar == null) {
                return;
            }
            hVar.s(eVar);
            if (hVar.f7116h <= hVar.f7112d) {
                hVar.f7122p = false;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f6587a.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.f6587a.flush();
    }
}
