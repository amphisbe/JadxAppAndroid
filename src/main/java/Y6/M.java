package y6;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f39492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f39494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f39495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f39496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f39497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f39498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f39499i;
    public byte j;

    public final N a() {
        String str;
        String str2;
        String str3;
        if (this.j == 63 && (str = this.f39492b) != null && (str2 = this.f39498h) != null && (str3 = this.f39499i) != null) {
            return new N(this.f39491a, str, this.f39493c, this.f39494d, this.f39495e, this.f39496f, this.f39497g, str2, str3);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.j & 1) == 0) {
            sb2.append(" arch");
        }
        if (this.f39492b == null) {
            sb2.append(" model");
        }
        if ((this.j & 2) == 0) {
            sb2.append(" cores");
        }
        if ((this.j & 4) == 0) {
            sb2.append(" ram");
        }
        if ((this.j & 8) == 0) {
            sb2.append(" diskSpace");
        }
        if ((this.j & 16) == 0) {
            sb2.append(" simulator");
        }
        if ((this.j & 32) == 0) {
            sb2.append(" state");
        }
        if (this.f39498h == null) {
            sb2.append(" manufacturer");
        }
        if (this.f39499i == null) {
            sb2.append(" modelClass");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }
}
