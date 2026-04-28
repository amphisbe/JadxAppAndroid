package y6;

/* JADX INFO: renamed from: y6.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4688d0 extends G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39610a;

    public C4688d0(String str) {
        this.f39610a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof G0)) {
            return false;
        }
        return this.f39610a.equals(((C4688d0) ((G0) obj)).f39610a);
    }

    public final int hashCode() {
        return this.f39610a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("Log{content="), this.f39610a, "}");
    }
}
