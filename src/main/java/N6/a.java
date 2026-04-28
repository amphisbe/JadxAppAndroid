package N6;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5946b;

    public a(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f5945a = str;
        this.f5946b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f5945a.equals(aVar.f5945a) && this.f5946b.equals(aVar.f5946b);
    }

    public final int hashCode() {
        return ((this.f5945a.hashCode() ^ 1000003) * 1000003) ^ this.f5946b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f5945a + ", usedDates=" + this.f5946b + "}";
    }
}
