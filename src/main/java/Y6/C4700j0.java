package y6;

/* JADX INFO: renamed from: y6.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4700j0 extends L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39666d;

    public C4700j0(String str, int i7, String str2, boolean z3) {
        this.f39663a = i7;
        this.f39664b = str;
        this.f39665c = str2;
        this.f39666d = z3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof L0)) {
            return false;
        }
        L0 l0 = (L0) obj;
        if (this.f39663a == ((C4700j0) l0).f39663a) {
            C4700j0 c4700j0 = (C4700j0) l0;
            if (this.f39664b.equals(c4700j0.f39664b) && this.f39665c.equals(c4700j0.f39665c) && this.f39666d == c4700j0.f39666d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f39663a ^ 1000003) * 1000003) ^ this.f39664b.hashCode()) * 1000003) ^ this.f39665c.hashCode()) * 1000003) ^ (this.f39666d ? 1231 : 1237);
    }

    public final String toString() {
        return "OperatingSystem{platform=" + this.f39663a + ", version=" + this.f39664b + ", buildVersion=" + this.f39665c + ", jailbroken=" + this.f39666d + "}";
    }
}
