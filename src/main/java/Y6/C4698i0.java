package y6;

import m.AbstractC3879d;

/* JADX INFO: renamed from: y6.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4698i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f39648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f39649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f39650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f39651e;

    public final C4700j0 a() {
        String str;
        String str2;
        if (this.f39651e == 3 && (str = this.f39648b) != null && (str2 = this.f39649c) != null) {
            return new C4700j0(str, this.f39647a, str2, this.f39650d);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f39651e & 1) == 0) {
            sb2.append(" platform");
        }
        if (this.f39648b == null) {
            sb2.append(" version");
        }
        if (this.f39649c == null) {
            sb2.append(" buildVersion");
        }
        if ((this.f39651e & 2) == 0) {
            sb2.append(" jailbroken");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }
}
