package n5;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f34984a;

    public r(q qVar) {
        this.f34984a = qVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof D) {
            return this.f34984a.equals(((r) ((D) obj)).f34984a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f34984a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f34984a + "}";
    }
}
