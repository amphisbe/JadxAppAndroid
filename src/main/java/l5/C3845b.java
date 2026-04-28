package l5;

/* JADX INFO: renamed from: l5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3845b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34141a;

    public C3845b(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f34141a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3845b)) {
            return false;
        }
        return this.f34141a.equals(((C3845b) obj).f34141a);
    }

    public final int hashCode() {
        return this.f34141a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("Encoding{name=\""), this.f34141a, "\"}");
    }
}
