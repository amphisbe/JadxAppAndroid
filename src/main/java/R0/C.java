package R0;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C f6788c = new C(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6790b;

    public C(long j, long j9) {
        this.f6789a = j;
        this.f6790b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C.class != obj.getClass()) {
            return false;
        }
        C c5 = (C) obj;
        return this.f6789a == c5.f6789a && this.f6790b == c5.f6790b;
    }

    public final int hashCode() {
        return (((int) this.f6789a) * 31) + ((int) this.f6790b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append("[timeUs=");
        sb2.append(this.f6789a);
        sb2.append(", position=");
        return Z1.a.g(this.f6790b, "]", sb2);
    }
}
