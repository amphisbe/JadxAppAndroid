package aa;

/* JADX INFO: renamed from: aa.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0710f extends C0708d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0710f f9133d = new C0710f(1, 0, 1);

    @Override // aa.C0708d
    public final boolean equals(Object obj) {
        if (obj instanceof C0710f) {
            if (!isEmpty() || !((C0710f) obj).isEmpty()) {
                C0710f c0710f = (C0710f) obj;
                if (this.f9126a == c0710f.f9126a) {
                    if (this.f9127b == c0710f.f9127b) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // aa.C0708d
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f9126a * 31) + this.f9127b;
    }

    @Override // aa.C0708d
    public final boolean isEmpty() {
        return this.f9126a > this.f9127b;
    }

    @Override // aa.C0708d
    public final String toString() {
        return this.f9126a + ".." + this.f9127b;
    }
}
