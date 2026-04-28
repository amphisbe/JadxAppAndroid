package y6;

/* JADX INFO: renamed from: y6.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4706m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f39693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.viewpager.widget.b f39695f;

    public C4706m0(String str, String str2, String str3, String str4, int i7, androidx.viewpager.widget.b bVar) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f39690a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f39691b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f39692c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f39693d = str4;
        this.f39694e = i7;
        this.f39695f = bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4706m0)) {
            return false;
        }
        C4706m0 c4706m0 = (C4706m0) obj;
        return this.f39690a.equals(c4706m0.f39690a) && this.f39691b.equals(c4706m0.f39691b) && this.f39692c.equals(c4706m0.f39692c) && this.f39693d.equals(c4706m0.f39693d) && this.f39694e == c4706m0.f39694e && this.f39695f.equals(c4706m0.f39695f);
    }

    public final int hashCode() {
        return ((((((((((this.f39690a.hashCode() ^ 1000003) * 1000003) ^ this.f39691b.hashCode()) * 1000003) ^ this.f39692c.hashCode()) * 1000003) ^ this.f39693d.hashCode()) * 1000003) ^ this.f39694e) * 1000003) ^ this.f39695f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.f39690a + ", versionCode=" + this.f39691b + ", versionName=" + this.f39692c + ", installUuid=" + this.f39693d + ", deliveryMechanism=" + this.f39694e + ", developmentPlatformProvider=" + this.f39695f + "}";
    }
}
