package ec;

import dc.C3337h;
import dc.J;
import dc.p;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f31653c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(J delegate, long j, boolean z3) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f31651a = j;
        this.f31652b = z3;
    }

    @Override // dc.p, dc.J
    public final long read(C3337h sink, long j) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j9 = this.f31653c;
        long j10 = this.f31651a;
        if (j9 > j10) {
            j = 0;
        } else if (this.f31652b) {
            long j11 = j10 - j9;
            if (j11 == 0) {
                return -1L;
            }
            j = Math.min(j, j11);
        }
        long j12 = super.read(sink, j);
        if (j12 != -1) {
            this.f31653c += j12;
        }
        long j13 = this.f31653c;
        if ((j13 >= j10 || j12 != -1) && j13 <= j10) {
            return j12;
        }
        if (j12 > 0 && j13 > j10) {
            long j14 = sink.f31223b - (j13 - j10);
            C3337h c3337h = new C3337h();
            c3337h.B(sink);
            sink.S(c3337h, j14);
            c3337h.k();
        }
        StringBuilder sbR = AbstractC3879d.r(j10, "expected ", " bytes but got ");
        sbR.append(this.f31653c);
        throw new IOException(sbR.toString());
    }
}
