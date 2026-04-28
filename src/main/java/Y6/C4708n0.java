package y6;

/* JADX INFO: renamed from: y6.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4708n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f39705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f39706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f39707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f39709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f39710i;

    public C4708n0(int i7, String str, int i9, long j, long j9, boolean z3, int i10, String str2, String str3) {
        this.f39702a = i7;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f39703b = str;
        this.f39704c = i9;
        this.f39705d = j;
        this.f39706e = j9;
        this.f39707f = z3;
        this.f39708g = i10;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f39709h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f39710i = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4708n0)) {
            return false;
        }
        C4708n0 c4708n0 = (C4708n0) obj;
        return this.f39702a == c4708n0.f39702a && this.f39703b.equals(c4708n0.f39703b) && this.f39704c == c4708n0.f39704c && this.f39705d == c4708n0.f39705d && this.f39706e == c4708n0.f39706e && this.f39707f == c4708n0.f39707f && this.f39708g == c4708n0.f39708g && this.f39709h.equals(c4708n0.f39709h) && this.f39710i.equals(c4708n0.f39710i);
    }

    public final int hashCode() {
        int iHashCode = (((((this.f39702a ^ 1000003) * 1000003) ^ this.f39703b.hashCode()) * 1000003) ^ this.f39704c) * 1000003;
        long j = this.f39705d;
        int i7 = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j9 = this.f39706e;
        return ((((((((i7 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ (this.f39707f ? 1231 : 1237)) * 1000003) ^ this.f39708g) * 1000003) ^ this.f39709h.hashCode()) * 1000003) ^ this.f39710i.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceData{arch=");
        sb2.append(this.f39702a);
        sb2.append(", model=");
        sb2.append(this.f39703b);
        sb2.append(", availableProcessors=");
        sb2.append(this.f39704c);
        sb2.append(", totalRam=");
        sb2.append(this.f39705d);
        sb2.append(", diskSpace=");
        sb2.append(this.f39706e);
        sb2.append(", isEmulator=");
        sb2.append(this.f39707f);
        sb2.append(", state=");
        sb2.append(this.f39708g);
        sb2.append(", manufacturer=");
        sb2.append(this.f39709h);
        sb2.append(", modelClass=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f39710i, "}");
    }
}
