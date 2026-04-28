package Vb;

import dc.C;
import dc.C3337h;
import dc.H;
import dc.L;
import dc.q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f8062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ca.b f8064c;

    public b(Ca.b bVar) {
        this.f8064c = bVar;
        this.f8062a = new q(((C) bVar.f1044g).f31181a.timeout());
    }

    @Override // dc.H
    public final void S(C3337h source, long j) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f8063b) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return;
        }
        Ca.b bVar = this.f8064c;
        C c5 = (C) bVar.f1044g;
        if (c5.f31183c) {
            throw new IllegalStateException("closed");
        }
        c5.f31182b.X(j);
        c5.h();
        C c8 = (C) bVar.f1044g;
        c8.A("\r\n");
        c8.S(source, j);
        c8.A("\r\n");
    }

    @Override // dc.H, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f8063b) {
            return;
        }
        this.f8063b = true;
        ((C) this.f8064c.f1044g).A("0\r\n\r\n");
        Ca.b.i(this.f8064c, this.f8062a);
        this.f8064c.f1040c = 3;
    }

    @Override // dc.H, java.io.Flushable
    public final synchronized void flush() {
        if (this.f8063b) {
            return;
        }
        ((C) this.f8064c.f1044g).flush();
    }

    @Override // dc.H
    public final L timeout() {
        return this.f8062a;
    }
}
