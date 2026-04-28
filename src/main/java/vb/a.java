package Vb;

import Tb.l;
import dc.C3337h;
import dc.D;
import dc.J;
import dc.L;
import dc.q;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f8059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ca.b f8061c;

    public a(Ca.b bVar) {
        this.f8061c = bVar;
        this.f8059a = new q(((D) bVar.f1043f).f31184a.timeout());
    }

    public final void d() {
        Ca.b bVar = this.f8061c;
        int i7 = bVar.f1040c;
        if (i7 == 6) {
            return;
        }
        if (i7 == 5) {
            Ca.b.i(bVar, this.f8059a);
            bVar.f1040c = 6;
        } else {
            throw new IllegalStateException("state: " + bVar.f1040c);
        }
    }

    @Override // dc.J
    public long read(C3337h sink, long j) throws IOException {
        Ca.b bVar = this.f8061c;
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            return ((D) bVar.f1043f).read(sink, j);
        } catch (IOException e2) {
            ((l) bVar.f1042e).k();
            d();
            throw e2;
        }
    }

    @Override // dc.J
    public final L timeout() {
        return this.f8059a;
    }
}
