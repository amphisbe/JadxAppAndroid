package y6;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f39550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f39551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f39552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f39553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f39555f;

    public final Y a() {
        String str;
        if (this.f39555f == 7 && (str = this.f39551b) != null) {
            return new Y(this.f39550a, str, this.f39552c, this.f39553d, this.f39554e);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f39555f & 1) == 0) {
            sb2.append(" pc");
        }
        if (this.f39551b == null) {
            sb2.append(" symbol");
        }
        if ((this.f39555f & 2) == 0) {
            sb2.append(" offset");
        }
        if ((this.f39555f & 4) == 0) {
            sb2.append(" importance");
        }
        throw new IllegalStateException(AbstractC3879d.o("Missing required properties:", sb2));
    }
}
