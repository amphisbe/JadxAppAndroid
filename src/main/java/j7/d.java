package j7;

import k7.C3782a;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f33434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final short f33435d;

    public d(f fVar, int i7, int i9) {
        super(fVar);
        this.f33434c = (short) i7;
        this.f33435d = (short) i9;
    }

    @Override // j7.f
    public final void a(C3782a c3782a, byte[] bArr) {
        c3782a.b(this.f33434c, this.f33435d);
    }

    public final String toString() {
        short s3 = this.f33435d;
        return "<" + Integer.toBinaryString((1 << s3) | (((1 << s3) - 1) & this.f33434c) | (1 << s3)).substring(1) + '>';
    }
}
