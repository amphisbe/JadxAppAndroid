package a2;

/* JADX INFO: renamed from: a2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0699d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9072b;

    public C0699d(String str, int i7) {
        this.f9071a = str;
        this.f9072b = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0699d)) {
            return false;
        }
        C0699d c0699d = (C0699d) obj;
        if (this.f9072b != c0699d.f9072b) {
            return false;
        }
        return this.f9071a.equals(c0699d.f9071a);
    }

    public final int hashCode() {
        return (this.f9071a.hashCode() * 31) + this.f9072b;
    }
}
