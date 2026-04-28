package D2;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class t implements B2.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f1376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class f1377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final B2.e f1378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final X2.c f1379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B2.h f1380i;
    public int j;

    public t(Object obj, B2.e eVar, int i7, int i9, X2.c cVar, Class cls, Class cls2, B2.h hVar) {
        X2.g.c(obj, "Argument must not be null");
        this.f1373b = obj;
        this.f1378g = eVar;
        this.f1374c = i7;
        this.f1375d = i9;
        X2.g.c(cVar, "Argument must not be null");
        this.f1379h = cVar;
        X2.g.c(cls, "Resource class must not be null");
        this.f1376e = cls;
        X2.g.c(cls2, "Transcode class must not be null");
        this.f1377f = cls2;
        X2.g.c(hVar, "Argument must not be null");
        this.f1380i = hVar;
    }

    @Override // B2.e
    public final void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // B2.e
    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f1373b.equals(tVar.f1373b) && this.f1378g.equals(tVar.f1378g) && this.f1375d == tVar.f1375d && this.f1374c == tVar.f1374c && this.f1379h.equals(tVar.f1379h) && this.f1376e.equals(tVar.f1376e) && this.f1377f.equals(tVar.f1377f) && this.f1380i.equals(tVar.f1380i);
    }

    @Override // B2.e
    public final int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.f1373b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = ((((this.f1378g.hashCode() + (iHashCode * 31)) * 31) + this.f1374c) * 31) + this.f1375d;
            this.j = iHashCode2;
            int iHashCode3 = this.f1379h.hashCode() + (iHashCode2 * 31);
            this.j = iHashCode3;
            int iHashCode4 = this.f1376e.hashCode() + (iHashCode3 * 31);
            this.j = iHashCode4;
            int iHashCode5 = this.f1377f.hashCode() + (iHashCode4 * 31);
            this.j = iHashCode5;
            this.j = this.f1380i.f477b.hashCode() + (iHashCode5 * 31);
        }
        return this.j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f1373b + ", width=" + this.f1374c + ", height=" + this.f1375d + ", resourceClass=" + this.f1376e + ", transcodeClass=" + this.f1377f + ", signature=" + this.f1378g + ", hashCode=" + this.j + ", transformations=" + this.f1379h + ", options=" + this.f1380i + '}';
    }
}
