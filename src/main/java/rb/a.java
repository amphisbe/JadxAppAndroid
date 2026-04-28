package Rb;

import D0.m;
import dc.C;
import dc.C3337h;
import dc.InterfaceC3339j;
import dc.J;
import dc.L;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3339j f7079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C f7080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7081e;

    public /* synthetic */ a(InterfaceC3339j interfaceC3339j, Object obj, C c5, int i7) {
        this.f7077a = i7;
        this.f7079c = interfaceC3339j;
        this.f7081e = obj;
        this.f7080d = c5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f7077a) {
            case 0:
                if (!this.f7078b && !Qb.c.g(this, TimeUnit.MILLISECONDS)) {
                    this.f7078b = true;
                    ((m) this.f7081e).a();
                }
                this.f7079c.close();
                break;
            default:
                if (!this.f7078b && !Qb.c.g(this, TimeUnit.MILLISECONDS)) {
                    this.f7078b = true;
                    ((m) this.f7081e).a();
                }
                this.f7079c.close();
                break;
        }
    }

    @Override // dc.J
    public final long read(C3337h sink, long j) throws Throwable {
        switch (this.f7077a) {
            case 0:
                Intrinsics.checkNotNullParameter(sink, "sink");
                try {
                    long j9 = this.f7079c.read(sink, j);
                    C c5 = this.f7080d;
                    if (j9 != -1) {
                        sink.m(c5.f31182b, sink.f31223b - j9, j9);
                        c5.h();
                        return j9;
                    }
                    if (!this.f7078b) {
                        this.f7078b = true;
                        c5.close();
                    }
                    return -1L;
                } catch (IOException e2) {
                    if (!this.f7078b) {
                        this.f7078b = true;
                        ((m) this.f7081e).a();
                    }
                    throw e2;
                }
            default:
                try {
                    long j10 = this.f7079c.read(sink, j);
                    C c8 = this.f7080d;
                    if (j10 != -1) {
                        sink.m(c8.f31182b, sink.f31223b - j10, j10);
                        c8.h();
                        return j10;
                    }
                    if (!this.f7078b) {
                        this.f7078b = true;
                        c8.close();
                    }
                    return -1L;
                } catch (IOException e10) {
                    if (!this.f7078b) {
                        this.f7078b = true;
                        ((m) this.f7081e).a();
                    }
                    throw e10;
                }
        }
    }

    @Override // dc.J
    public final L timeout() {
        switch (this.f7077a) {
        }
        return this.f7079c.timeout();
    }
}
