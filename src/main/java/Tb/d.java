package Tb;

import dc.C3337h;
import dc.J;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends dc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f7622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f7626f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, J delegate, long j) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f7626f = eVar;
        this.f7621a = j;
        this.f7623c = true;
        if (j == 0) {
            a(null);
        }
    }

    public final IOException a(IOException iOException) {
        if (this.f7624d) {
            return iOException;
        }
        this.f7624d = true;
        if (iOException == null && this.f7623c) {
            this.f7623c = false;
            e eVar = this.f7626f;
            eVar.f7628b.responseBodyStart(eVar.f7627a);
        }
        return this.f7626f.a(this.f7622b, true, false, iOException);
    }

    @Override // dc.p, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f7625e) {
            return;
        }
        this.f7625e = true;
        try {
            super.close();
            a(null);
        } catch (IOException e2) {
            throw a(e2);
        }
    }

    @Override // dc.p, dc.J
    public final long read(C3337h sink, long j) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.f7625e) {
            throw new IllegalStateException("closed");
        }
        try {
            long j9 = delegate().read(sink, j);
            if (this.f7623c) {
                this.f7623c = false;
                e eVar = this.f7626f;
                eVar.f7628b.responseBodyStart(eVar.f7627a);
            }
            if (j9 == -1) {
                a(null);
                return -1L;
            }
            long j10 = this.f7622b + j9;
            long j11 = this.f7621a;
            if (j11 == -1 || j10 <= j11) {
                this.f7622b = j10;
                if (j10 == j11) {
                    a(null);
                }
                return j9;
            }
            throw new ProtocolException("expected " + j11 + " bytes but received " + j10);
        } catch (IOException e2) {
            throw a(e2);
        }
    }
}
