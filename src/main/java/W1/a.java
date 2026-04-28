package W1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8080d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8077a == aVar.f8077a && this.f8078b == aVar.f8078b && this.f8079c == aVar.f8079c && this.f8080d == aVar.f8080d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    public final int hashCode() {
        boolean z3 = this.f8078b;
        ?? r12 = this.f8077a;
        int i7 = r12;
        if (z3) {
            i7 = r12 + 16;
        }
        int i9 = i7;
        if (this.f8079c) {
            i9 = i7 + 256;
        }
        return this.f8080d ? i9 + 4096 : i9;
    }

    public final String toString() {
        return "[ Connected=" + this.f8077a + " Validated=" + this.f8078b + " Metered=" + this.f8079c + " NotRoaming=" + this.f8080d + " ]";
    }
}
