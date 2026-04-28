package j2;

import g2.w;
import kotlin.jvm.internal.Intrinsics;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class m extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f33403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33405c;

    public m(w wVar, String str, int i7) {
        this.f33403a = wVar;
        this.f33404b = str;
        this.f33405c = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (Intrinsics.areEqual(this.f33403a, mVar.f33403a) && Intrinsics.areEqual(this.f33404b, mVar.f33404b) && this.f33405c == mVar.f33405c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f33403a.hashCode() * 31;
        String str = this.f33404b;
        return AbstractC4428f.d(this.f33405c) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }
}
