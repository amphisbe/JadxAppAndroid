package y6;

/* JADX INFO: renamed from: y6.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4680E extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39457c;

    public C4680E(String str, String str2, String str3) {
        this.f39455a = str;
        this.f39456b = str2;
        this.f39457c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (this.f39455a.equals(((C4680E) p0Var).f39455a)) {
            C4680E c4680e = (C4680E) p0Var;
            if (this.f39456b.equals(c4680e.f39456b) && this.f39457c.equals(c4680e.f39457c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f39455a.hashCode() ^ 1000003) * 1000003) ^ this.f39456b.hashCode()) * 1000003) ^ this.f39457c.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BuildIdMappingForArch{arch=");
        sb2.append(this.f39455a);
        sb2.append(", libraryName=");
        sb2.append(this.f39456b);
        sb2.append(", buildId=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f39457c, "}");
    }
}
