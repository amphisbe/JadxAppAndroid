package y6;

/* JADX INFO: renamed from: y6.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4694g0 extends H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39635b;

    public C4694g0(String str, String str2) {
        this.f39634a = str;
        this.f39635b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof H0)) {
            return false;
        }
        H0 h02 = (H0) obj;
        return this.f39634a.equals(((C4694g0) h02).f39634a) && this.f39635b.equals(((C4694g0) h02).f39635b);
    }

    public final int hashCode() {
        return ((this.f39634a.hashCode() ^ 1000003) * 1000003) ^ this.f39635b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutVariant{rolloutId=");
        sb2.append(this.f39634a);
        sb2.append(", variantId=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f39635b, "}");
    }
}
