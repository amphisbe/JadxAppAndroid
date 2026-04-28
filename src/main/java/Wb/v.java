package Wb;

import dc.C3337h;
import dc.H;
import dc.L;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class v implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3337h f8249b = new C3337h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f8251d;

    public v(y yVar, boolean z3) {
        this.f8251d = yVar;
        this.f8248a = z3;
    }

    @Override // dc.H
    public final void S(C3337h source, long j) {
        Intrinsics.checkNotNullParameter(source, "source");
        byte[] bArr = Qb.c.f6778a;
        C3337h c3337h = this.f8249b;
        c3337h.S(source, j);
        while (c3337h.f31223b >= 16384) {
            a(false);
        }
    }

    public final void a(boolean z3) {
        long jMin;
        boolean z7;
        y yVar = this.f8251d;
        synchronized (yVar) {
            yVar.f8268l.h();
            while (yVar.f8263e >= yVar.f8264f && !this.f8248a && !this.f8250c) {
                try {
                    synchronized (yVar) {
                        EnumC0635b enumC0635b = yVar.f8269m;
                        if (enumC0635b != null) {
                            break;
                        } else {
                            yVar.k();
                        }
                    }
                } finally {
                    yVar.f8268l.k();
                }
            }
            yVar.f8268l.k();
            yVar.b();
            jMin = Math.min(yVar.f8264f - yVar.f8263e, this.f8249b.f31223b);
            yVar.f8263e += jMin;
            z7 = z3 && jMin == this.f8249b.f31223b;
        }
        this.f8251d.f8268l.h();
        try {
            y yVar2 = this.f8251d;
            yVar2.f8260b.i(yVar2.f8259a, z7, this.f8249b, jMin);
        } finally {
            yVar = this.f8251d;
        }
    }

    @Override // dc.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z3;
        y yVar = this.f8251d;
        byte[] bArr = Qb.c.f6778a;
        synchronized (yVar) {
            if (this.f8250c) {
                return;
            }
            synchronized (yVar) {
                z3 = yVar.f8269m == null;
            }
            y yVar2 = this.f8251d;
            if (!yVar2.j.f8248a) {
                if (this.f8249b.f31223b > 0) {
                    while (this.f8249b.f31223b > 0) {
                        a(true);
                    }
                } else if (z3) {
                    yVar2.f8260b.i(yVar2.f8259a, true, null, 0L);
                }
            }
            synchronized (this.f8251d) {
                this.f8250c = true;
            }
            this.f8251d.f8260b.flush();
            this.f8251d.a();
        }
    }

    @Override // dc.H, java.io.Flushable
    public final void flush() {
        y yVar = this.f8251d;
        byte[] bArr = Qb.c.f6778a;
        synchronized (yVar) {
            yVar.b();
        }
        while (this.f8249b.f31223b > 0) {
            a(false);
            this.f8251d.f8260b.flush();
        }
    }

    @Override // dc.H
    public final L timeout() {
        return this.f8251d.f8268l;
    }
}
