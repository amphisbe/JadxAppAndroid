package A0;

import D2.F;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f40a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F f41b = new F(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f42c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f43d;

    public m(Object obj) {
        this.f40a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        return this.f40a.equals(((m) obj).f40a);
    }

    public final int hashCode() {
        return this.f40a.hashCode();
    }
}
