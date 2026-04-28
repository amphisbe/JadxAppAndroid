package x6;

/* JADX INFO: renamed from: x6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4593b extends AbstractC4604m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f38748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f38750f;

    public C4593b(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f38746b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f38747c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f38748d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f38749e = str4;
        this.f38750f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4604m)) {
            return false;
        }
        AbstractC4604m abstractC4604m = (AbstractC4604m) obj;
        if (this.f38746b.equals(((C4593b) abstractC4604m).f38746b)) {
            C4593b c4593b = (C4593b) abstractC4604m;
            if (this.f38747c.equals(c4593b.f38747c) && this.f38748d.equals(c4593b.f38748d) && this.f38749e.equals(c4593b.f38749e) && this.f38750f == c4593b.f38750f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f38746b.hashCode() ^ 1000003) * 1000003) ^ this.f38747c.hashCode()) * 1000003) ^ this.f38748d.hashCode()) * 1000003) ^ this.f38749e.hashCode()) * 1000003;
        long j = this.f38750f;
        return iHashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f38746b);
        sb2.append(", parameterKey=");
        sb2.append(this.f38747c);
        sb2.append(", parameterValue=");
        sb2.append(this.f38748d);
        sb2.append(", variantId=");
        sb2.append(this.f38749e);
        sb2.append(", templateVersion=");
        return Z1.a.g(this.f38750f, "}", sb2);
    }
}
