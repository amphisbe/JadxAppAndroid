package Y9;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends e implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8666h;

    @Override // Y9.e
    public final int a(int i7) {
        return ((-i7) >> 31) & (b() >>> (32 - i7));
    }

    @Override // Y9.e
    public final int b() {
        int i7 = this.f8661c;
        int i9 = i7 ^ (i7 >>> 2);
        this.f8661c = this.f8662d;
        this.f8662d = this.f8663e;
        this.f8663e = this.f8664f;
        int i10 = this.f8665g;
        this.f8664f = i10;
        int i11 = ((i9 ^ (i9 << 1)) ^ i10) ^ (i10 << 4);
        this.f8665g = i11;
        int i12 = this.f8666h + 362437;
        this.f8666h = i12;
        return i11 + i12;
    }
}
