package a2;

import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9083b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f9083b != iVar.f9083b) {
            return false;
        }
        return this.f9082a.equals(iVar.f9082a);
    }

    public final int hashCode() {
        return AbstractC4428f.d(this.f9083b) + (this.f9082a.hashCode() * 31);
    }
}
