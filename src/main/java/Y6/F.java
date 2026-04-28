package y6;

/* JADX INFO: loaded from: classes3.dex */
public final class F extends r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39459b;

    public F(String str, String str2) {
        this.f39458a = str;
        this.f39459b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return this.f39458a.equals(((F) r0Var).f39458a) && this.f39459b.equals(((F) r0Var).f39459b);
    }

    public final int hashCode() {
        return ((this.f39458a.hashCode() ^ 1000003) * 1000003) ^ this.f39459b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CustomAttribute{key=");
        sb2.append(this.f39458a);
        sb2.append(", value=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f39459b, "}");
    }
}
