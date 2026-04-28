package y6;

/* JADX INFO: renamed from: y6.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4702k0 extends M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39675a;

    public C4702k0(String str) {
        this.f39675a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof M0)) {
            return false;
        }
        return this.f39675a.equals(((C4702k0) ((M0) obj)).f39675a);
    }

    public final int hashCode() {
        return this.f39675a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("User{identifier="), this.f39675a, "}");
    }
}
