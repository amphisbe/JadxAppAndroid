package Wb;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends Sb.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f8203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f8205g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, q qVar, int i7, long j) {
        super(str, true);
        this.f8203e = qVar;
        this.f8204f = i7;
        this.f8205g = j;
    }

    @Override // Sb.a
    public final long a() {
        q qVar = this.f8203e;
        try {
            qVar.f8227w.j(this.f8204f, this.f8205g);
            return -1L;
        } catch (IOException e2) {
            qVar.c(e2);
            return -1L;
        }
    }
}
