package s1;

import L0.K;
import R0.E;
import R0.k;
import R0.n;
import R0.o;
import com.facebook.appevents.g;

/* JADX INFO: renamed from: s1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4404d implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K f37218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E f37219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC4402b f37220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f37222e;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    @Override // R0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(R0.o r17, R0.q r18) throws y0.H, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instruction units count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.C4404d.b(R0.o, R0.q):int");
    }

    @Override // R0.n
    public final boolean c(o oVar) {
        return g.z((k) oVar) != null;
    }

    @Override // R0.n
    public final void d(K k) {
        this.f37218a = k;
        this.f37219b = k.track(0, 1);
        k.endTracks();
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        InterfaceC4402b interfaceC4402b = this.f37220c;
        if (interfaceC4402b != null) {
            interfaceC4402b.c(j9);
        }
    }
}
