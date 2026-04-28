package y6;

import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class Q extends E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f39523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f39524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f39525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f39526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D0 f39527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f39528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39529g;

    public Q(S s3, List list, List list2, Boolean bool, D0 d02, List list3, int i7) {
        this.f39523a = s3;
        this.f39524b = list;
        this.f39525c = list2;
        this.f39526d = bool;
        this.f39527e = d02;
        this.f39528f = list3;
        this.f39529g = i7;
    }

    public final boolean equals(Object obj) {
        List list;
        List list2;
        Boolean bool;
        D0 d02;
        List list3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof E0)) {
            return false;
        }
        Q q10 = (Q) ((E0) obj);
        return this.f39523a.equals(q10.f39523a) && ((list = this.f39524b) != null ? list.equals(q10.f39524b) : q10.f39524b == null) && ((list2 = this.f39525c) != null ? list2.equals(q10.f39525c) : q10.f39525c == null) && ((bool = this.f39526d) != null ? bool.equals(q10.f39526d) : q10.f39526d == null) && ((d02 = this.f39527e) != null ? d02.equals(q10.f39527e) : q10.f39527e == null) && ((list3 = this.f39528f) != null ? list3.equals(q10.f39528f) : q10.f39528f == null) && this.f39529g == q10.f39529g;
    }

    public final int hashCode() {
        int iHashCode = (this.f39523a.hashCode() ^ 1000003) * 1000003;
        List list = this.f39524b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f39525c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f39526d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        D0 d02 = this.f39527e;
        int iHashCode5 = (iHashCode4 ^ (d02 == null ? 0 : d02.hashCode())) * 1000003;
        List list3 = this.f39528f;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.f39529g;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{execution=");
        sb2.append(this.f39523a);
        sb2.append(", customAttributes=");
        sb2.append(this.f39524b);
        sb2.append(", internalKeys=");
        sb2.append(this.f39525c);
        sb2.append(", background=");
        sb2.append(this.f39526d);
        sb2.append(", currentProcessDetails=");
        sb2.append(this.f39527e);
        sb2.append(", appProcessDetails=");
        sb2.append(this.f39528f);
        sb2.append(", uiOrientation=");
        return AbstractC3879d.p(sb2, this.f39529g, "}");
    }
}
