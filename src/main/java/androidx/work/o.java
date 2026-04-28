package androidx.work;

/* JADX INFO: loaded from: classes.dex */
public final class o extends q {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && o.class == obj.getClass();
    }

    public final int hashCode() {
        return o.class.getName().hashCode();
    }

    public final String toString() {
        return "Retry";
    }
}
