package y6;

import m.AbstractC3879d;

/* JADX INFO: renamed from: y6.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4690e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4694g0 f39614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f39615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f39616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f39617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f39618e;

    public final C4692f0 a() {
        C4694g0 c4694g0;
        String str;
        String str2;
        if (this.f39618e == 1 && (c4694g0 = this.f39614a) != null && (str = this.f39615b) != null && (str2 = this.f39616c) != null) {
            return new C4692f0(c4694g0, str, str2, this.f39617d);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f39614a == null) {
            sb2.append(" rolloutVariant");
        }
        if (this.f39615b == null) {
            sb2.append(" parameterKey");
        }
        if (this.f39616c == null) {
            sb2.append(" parameterValue");
        }
        if ((1 & this.f39618e) == 0) {
            sb2.append(" templateVersion");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }
}
