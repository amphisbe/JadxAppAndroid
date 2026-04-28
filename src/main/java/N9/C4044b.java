package n9;

/* JADX INFO: renamed from: n9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4044b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35039a;

    public C4044b(String str, boolean z3) {
        this.f35039a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4044b)) {
            return false;
        }
        return this.f35039a.equals(((C4044b) obj).f35039a);
    }

    public final String toString() {
        return this.f35039a;
    }
}
