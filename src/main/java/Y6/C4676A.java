package y6;

import m.AbstractC3879d;

/* JADX INFO: renamed from: y6.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4676A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f39416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f39417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f39419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f39420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f39421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f39422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f39423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f39424i;
    public J j;
    public G k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C4679D f39425l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f39426m;

    public final C4677B a() {
        if (this.f39426m == 1 && this.f39416a != null && this.f39417b != null && this.f39419d != null && this.f39423h != null && this.f39424i != null) {
            return new C4677B(this.f39416a, this.f39417b, this.f39418c, this.f39419d, this.f39420e, this.f39421f, this.f39422g, this.f39423h, this.f39424i, this.j, this.k, this.f39425l);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f39416a == null) {
            sb2.append(" sdkVersion");
        }
        if (this.f39417b == null) {
            sb2.append(" gmpAppId");
        }
        if ((1 & this.f39426m) == 0) {
            sb2.append(" platform");
        }
        if (this.f39419d == null) {
            sb2.append(" installationUuid");
        }
        if (this.f39423h == null) {
            sb2.append(" buildVersion");
        }
        if (this.f39424i == null) {
            sb2.append(" displayVersion");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }
}
