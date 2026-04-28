package Tb;

import dc.C3337h;
import dc.H;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends dc.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f7620f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, H delegate, long j) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f7620f = eVar;
        this.f7616b = j;
    }

    @Override // dc.o, dc.H
    public final void S(C3337h source, long j) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f7619e) {
            throw new IllegalStateException("closed");
        }
        long j9 = this.f7616b;
        if (j9 != -1 && this.f7618d + j > j9) {
            StringBuilder sbR = AbstractC3879d.r(j9, "expected ", " bytes but received ");
            sbR.append(this.f7618d + j);
            throw new ProtocolException(sbR.toString());
        }
        try {
            super.S(source, j);
            this.f7618d += j;
        } catch (IOException e2) {
            throw a(e2);
        }
    }

    public final IOException a(IOException iOException) {
        if (this.f7617c) {
            return iOException;
        }
        this.f7617c = true;
        return this.f7620f.a(this.f7618d, false, true, iOException);
    }

    @Override // dc.o, dc.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f7619e) {
            return;
        }
        this.f7619e = true;
        long j = this.f7616b;
        if (j != -1 && this.f7618d != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            a(null);
        } catch (IOException e2) {
            throw a(e2);
        }
    }

    @Override // dc.o, dc.H, java.io.Flushable
    public final void flush() throws IOException {
        try {
            super.flush();
        } catch (IOException e2) {
            throw a(e2);
        }
    }
}
