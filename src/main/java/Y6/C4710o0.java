package y6;

/* JADX INFO: renamed from: y6.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4710o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f39717c;

    public C4710o0(String str, String str2, boolean z3) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f39715a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f39716b = str2;
        this.f39717c = z3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4710o0)) {
            return false;
        }
        C4710o0 c4710o0 = (C4710o0) obj;
        return this.f39715a.equals(c4710o0.f39715a) && this.f39716b.equals(c4710o0.f39716b) && this.f39717c == c4710o0.f39717c;
    }

    public final int hashCode() {
        return ((((this.f39715a.hashCode() ^ 1000003) * 1000003) ^ this.f39716b.hashCode()) * 1000003) ^ (this.f39717c ? 1231 : 1237);
    }

    public final String toString() {
        return "OsData{osRelease=" + this.f39715a + ", osCodeName=" + this.f39716b + ", isRooted=" + this.f39717c + "}";
    }
}
