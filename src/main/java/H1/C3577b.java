package h1;

import A0.A;
import R0.B;

/* JADX INFO: renamed from: h1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3577b implements InterfaceC3583h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3582g f32533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f32535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC3585j f32536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f32538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f32539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f32540h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f32541i;
    public long j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f32542l;

    public C3577b(AbstractC3585j abstractC3585j, long j, long j9, long j10, long j11, boolean z3) {
        A0.b.e(j >= 0 && j9 > j);
        this.f32536d = abstractC3585j;
        this.f32534b = j;
        this.f32535c = j9;
        if (j10 == j9 - j || z3) {
            this.f32538f = j11;
            this.f32537e = 4;
        } else {
            this.f32537e = 0;
        }
        this.f32533a = new C3582g();
    }

    @Override // h1.InterfaceC3583h
    public final B createSeekMap() {
        if (this.f32538f != 0) {
            return new C3576a(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // h1.InterfaceC3583h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long h(R0.k r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.C3577b.h(R0.k):long");
    }

    @Override // h1.InterfaceC3583h
    public final void startSeek(long j) {
        this.f32540h = A.k(j, 0L, this.f32538f - 1);
        this.f32537e = 2;
        this.f32541i = this.f32534b;
        this.j = this.f32535c;
        this.k = 0L;
        this.f32542l = this.f32538f;
    }
}
