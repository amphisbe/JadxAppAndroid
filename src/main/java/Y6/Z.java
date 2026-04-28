package y6;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f39561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f39564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f39565e;

    public final C4682a0 a() {
        String str;
        if (this.f39565e == 7 && (str = this.f39561a) != null) {
            return new C4682a0(this.f39562b, this.f39563c, str, this.f39564d);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f39561a == null) {
            sb2.append(" processName");
        }
        if ((this.f39565e & 1) == 0) {
            sb2.append(" pid");
        }
        if ((this.f39565e & 2) == 0) {
            sb2.append(" importance");
        }
        if ((this.f39565e & 4) == 0) {
            sb2.append(" defaultProcess");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }
}
