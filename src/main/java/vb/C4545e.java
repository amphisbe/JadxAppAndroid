package vb;

import ob.AbstractC4167w;
import tb.AbstractC4469g;
import tb.u;

/* JADX INFO: renamed from: vb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4545e extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4545e f38380b = new C4545e(k.f38388c, k.f38389d, k.f38390e, k.f38386a);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // ob.AbstractC4167w
    public final AbstractC4167w limitedParallelism(int i7, String str) {
        AbstractC4469g.c(i7);
        return i7 >= k.f38388c ? str != null ? new u(this, str) : this : super.limitedParallelism(i7, str);
    }

    @Override // ob.AbstractC4167w
    public final String toString() {
        return "Dispatchers.Default";
    }
}
