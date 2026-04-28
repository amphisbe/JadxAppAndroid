package Wb;

import dc.C3334e;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends C3334e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ y f8258m;

    public x(y yVar) {
        this.f8258m = yVar;
    }

    @Override // dc.C3334e
    public final void j() {
        this.f8258m.e(EnumC0635b.CANCEL);
        q qVar = this.f8258m.f8260b;
        synchronized (qVar) {
            long j = qVar.f8218n;
            long j9 = qVar.f8217m;
            if (j < j9) {
                return;
            }
            qVar.f8217m = j9 + 1;
            qVar.f8219o = System.nanoTime() + ((long) 1000000000);
            qVar.f8214h.c(new Rb.g(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), qVar.f8209c, " ping"), qVar, 3), 0L);
        }
    }

    public final void k() {
        if (i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
