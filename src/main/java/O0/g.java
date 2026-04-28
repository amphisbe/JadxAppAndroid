package O0;

import A0.u;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6029b;

    public /* synthetic */ g(int i7, long j) {
        this.f6028a = i7;
        this.f6029b = j;
    }

    public static g a(R0.k kVar, u uVar) {
        kVar.peekFully(uVar.f70c, 0, 8, false);
        uVar.y(0);
        return new g(uVar.d(), uVar.g());
    }
}
