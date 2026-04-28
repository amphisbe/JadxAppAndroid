package qc;

import Pb.J;
import Pb.b0;
import dc.InterfaceC3339j;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f36524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36525b;

    public a(J j, long j9) {
        this.f36524a = j;
        this.f36525b = j9;
    }

    @Override // Pb.b0
    public final long contentLength() {
        return this.f36525b;
    }

    @Override // Pb.b0
    public final J contentType() {
        return this.f36524a;
    }

    @Override // Pb.b0
    public final InterfaceC3339j source() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
