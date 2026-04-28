package Rb;

import dc.C3333d;
import dc.p;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f7086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f7087c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(C3333d c3333d, h hVar, e eVar) {
        super(c3333d);
        this.f7086b = hVar;
        this.f7087c = eVar;
    }

    @Override // dc.p, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        if (this.f7085a) {
            return;
        }
        this.f7085a = true;
        h hVar = this.f7086b;
        e eVar = this.f7087c;
        synchronized (hVar) {
            int i7 = eVar.f7095h - 1;
            eVar.f7095h = i7;
            if (i7 == 0 && eVar.f7093f) {
                hVar.s(eVar);
            }
        }
    }
}
