package y6;

import m.AbstractC3879d;

/* JADX INFO: renamed from: y6.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4684b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Double f39583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f39585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f39587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f39588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f39589g;

    public final C4686c0 a() {
        if (this.f39589g == 31) {
            return new C4686c0(this.f39583a, this.f39584b, this.f39585c, this.f39586d, this.f39587e, this.f39588f);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f39589g & 1) == 0) {
            sb2.append(" batteryVelocity");
        }
        if ((this.f39589g & 2) == 0) {
            sb2.append(" proximityOn");
        }
        if ((this.f39589g & 4) == 0) {
            sb2.append(" orientation");
        }
        if ((this.f39589g & 8) == 0) {
            sb2.append(" ramUsed");
        }
        if ((this.f39589g & 16) == 0) {
            sb2.append(" diskUsed");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }
}
