package Gb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends Yb.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z5.e f3413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f3414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f3415e;

    public b(o oVar, String str) {
        this.f3414d = oVar;
        this.f3415e = str;
        this.f3413c = oVar.f3435b.f3082b;
    }

    @Override // Yb.l, Db.d
    public final void D(int i7) {
        d0(Integer.toUnsignedString(i7));
    }

    @Override // Db.d
    public final Z5.e a() {
        return this.f3413c;
    }

    public final void d0(String s3) {
        Intrinsics.checkNotNullParameter(s3, "s");
        this.f3414d.N(new Fb.q(s3, false), this.f3415e);
    }

    @Override // Yb.l, Db.d
    public final void g(byte b8) {
        d0(String.valueOf(b8 & 255));
    }

    @Override // Yb.l, Db.d
    public final void q(long j) {
        d0(Long.toUnsignedString(j));
    }

    @Override // Yb.l, Db.d
    public final void u(short s3) {
        d0(String.valueOf(s3 & 65535));
    }
}
