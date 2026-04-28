package Pb;

import dc.C3337h;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: renamed from: Pb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0595c extends dc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6559b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0595c(dc.J j) {
        super(j);
        this.f6558a = 1;
    }

    @Override // dc.p, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f6558a) {
            case 0:
                ((C0596d) this.f6559b).f6563a.close();
                super.close();
                break;
            case 1:
            default:
                super.close();
                break;
            case 2:
                ((Rb.f) this.f6559b).close();
                super.close();
                break;
        }
    }

    @Override // dc.p, dc.J
    public long read(C3337h c3337h, long j) throws Exception {
        switch (this.f6558a) {
            case 1:
                try {
                    return super.read(c3337h, j);
                } catch (Exception e2) {
                    this.f6559b = e2;
                    throw e2;
                }
            default:
                return super.read(c3337h, j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0595c(dc.J j, Closeable closeable, int i7) {
        super(j);
        this.f6558a = i7;
        this.f6559b = closeable;
    }
}
