package H2;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3753a;

    public i(String str) {
        this.f3753a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f3753a.equals(((i) obj).f3753a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3753a.hashCode();
    }

    public final String toString() {
        return com.mbridge.msdk.video.bt.component.e.i(new StringBuilder("StringHeaderFactory{value='"), this.f3753a, "'}");
    }
}
