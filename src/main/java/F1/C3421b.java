package f1;

import A0.o;
import R0.A;
import R0.C;

/* JADX INFO: renamed from: f1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3421b implements InterfaceC3425f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f31703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f31704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f31705d;

    public C3421b(long j, long j9, long j10) {
        this.f31705d = j;
        this.f31702a = j10;
        o oVar = new o(0);
        this.f31703b = oVar;
        o oVar2 = new o(0);
        this.f31704c = oVar2;
        oVar.e(0L);
        oVar2.e(j9);
    }

    @Override // f1.InterfaceC3425f
    public final long a() {
        return this.f31702a;
    }

    public final boolean b(long j) {
        o oVar = this.f31703b;
        return j - oVar.m(oVar.f52b - 1) < 100000;
    }

    @Override // R0.B
    public final long getDurationUs() {
        return this.f31705d;
    }

    @Override // R0.B
    public final A getSeekPoints(long j) {
        o oVar = this.f31703b;
        int iD = A0.A.d(oVar, j);
        long jM = oVar.m(iD);
        o oVar2 = this.f31704c;
        C c5 = new C(jM, oVar2.m(iD));
        if (jM == j || iD == oVar.f52b - 1) {
            return new A(c5, c5);
        }
        int i7 = iD + 1;
        return new A(c5, new C(oVar.m(i7), oVar2.m(i7)));
    }

    @Override // f1.InterfaceC3425f
    public final long getTimeUs(long j) {
        return this.f31703b.m(A0.A.d(this.f31704c, j));
    }

    @Override // R0.B
    public final boolean isSeekable() {
        return true;
    }
}
