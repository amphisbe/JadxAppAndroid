package y0;

/* JADX INFO: renamed from: y0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4657t implements InterfaceC4644f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4652n f39200f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f39202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f39203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f39205e;

    static {
        new C4656s().a();
        f39200f = new C4652n(3);
    }

    public AbstractC4657t(C4656s c4656s) {
        this.f39201a = c4656s.f39195a;
        this.f39202b = c4656s.f39196b;
        this.f39203c = c4656s.f39197c;
        this.f39204d = c4656s.f39198d;
        this.f39205e = c4656s.f39199e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC4657t)) {
            return false;
        }
        AbstractC4657t abstractC4657t = (AbstractC4657t) obj;
        return this.f39201a == abstractC4657t.f39201a && this.f39202b == abstractC4657t.f39202b && this.f39203c == abstractC4657t.f39203c && this.f39204d == abstractC4657t.f39204d && this.f39205e == abstractC4657t.f39205e;
    }

    public final int hashCode() {
        long j = this.f39201a;
        int i7 = ((int) (j ^ (j >>> 32))) * 31;
        long j9 = this.f39202b;
        return ((((((i7 + ((int) ((j9 >>> 32) ^ j9))) * 31) + (this.f39203c ? 1 : 0)) * 31) + (this.f39204d ? 1 : 0)) * 31) + (this.f39205e ? 1 : 0);
    }
}
