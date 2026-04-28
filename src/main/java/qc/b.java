package qc;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f36527b;

    public b(String str, Object obj) {
        this.f36526a = str;
        this.f36527b = obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return ((b) obj).f36526a.equals(this.f36526a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f36526a.hashCode();
    }
}
