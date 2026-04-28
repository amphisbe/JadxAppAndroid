package n5;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f34983a;

    public q(Integer num) {
        this.f34983a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        Integer num = this.f34983a;
        q qVar = (q) ((C) obj);
        return num == null ? qVar.f34983a == null : num.equals(qVar.f34983a);
    }

    public final int hashCode() {
        Integer num = this.f34983a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f34983a + "}";
    }
}
