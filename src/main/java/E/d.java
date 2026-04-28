package E;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f2029e = new d(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2033d;

    public d(int i7, int i9, int i10, int i11) {
        this.f2030a = i7;
        this.f2031b = i9;
        this.f2032c = i10;
        this.f2033d = i11;
    }

    public static d a(d dVar, d dVar2) {
        return b(Math.max(dVar.f2030a, dVar2.f2030a), Math.max(dVar.f2031b, dVar2.f2031b), Math.max(dVar.f2032c, dVar2.f2032c), Math.max(dVar.f2033d, dVar2.f2033d));
    }

    public static d b(int i7, int i9, int i10, int i11) {
        return (i7 == 0 && i9 == 0 && i10 == 0 && i11 == 0) ? f2029e : new d(i7, i9, i10, i11);
    }

    public static d c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return c.a(this.f2030a, this.f2031b, this.f2032c, this.f2033d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f2033d == dVar.f2033d && this.f2030a == dVar.f2030a && this.f2032c == dVar.f2032c && this.f2031b == dVar.f2031b;
    }

    public final int hashCode() {
        return (((((this.f2030a * 31) + this.f2031b) * 31) + this.f2032c) * 31) + this.f2033d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f2030a);
        sb2.append(", top=");
        sb2.append(this.f2031b);
        sb2.append(", right=");
        sb2.append(this.f2032c);
        sb2.append(", bottom=");
        return com.mbridge.msdk.video.bt.component.e.h(sb2, this.f2033d, '}');
    }
}
