package y6;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f39509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f39510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Q f39511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C4686c0 f39512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C4688d0 f39513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C4696h0 f39514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f39515g;

    public final P a() {
        String str;
        Q q10;
        C4686c0 c4686c0;
        if (this.f39515g == 1 && (str = this.f39510b) != null && (q10 = this.f39511c) != null && (c4686c0 = this.f39512d) != null) {
            return new P(this.f39509a, str, q10, c4686c0, this.f39513e, this.f39514f);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((1 & this.f39515g) == 0) {
            sb2.append(" timestamp");
        }
        if (this.f39510b == null) {
            sb2.append(" type");
        }
        if (this.f39511c == null) {
            sb2.append(" app");
        }
        if (this.f39512d == null) {
            sb2.append(" device");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }
}
