package y6;

import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class U extends y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f39541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y0 f39542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39543e;

    public U(String str, String str2, List list, y0 y0Var, int i7) {
        this.f39539a = str;
        this.f39540b = str2;
        this.f39541c = list;
        this.f39542d = y0Var;
        this.f39543e = i7;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        if (this.f39539a.equals(((U) y0Var).f39539a) && ((str = this.f39540b) != null ? str.equals(((U) y0Var).f39540b) : ((U) y0Var).f39540b == null)) {
            U u10 = (U) y0Var;
            if (this.f39541c.equals(u10.f39541c)) {
                y0 y0Var2 = u10.f39542d;
                y0 y0Var3 = this.f39542d;
                if (y0Var3 != null ? y0Var3.equals(y0Var2) : y0Var2 == null) {
                    if (this.f39543e == u10.f39543e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f39539a.hashCode() ^ 1000003) * 1000003;
        String str = this.f39540b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f39541c.hashCode()) * 1000003;
        y0 y0Var = this.f39542d;
        return ((iHashCode2 ^ (y0Var != null ? y0Var.hashCode() : 0)) * 1000003) ^ this.f39543e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Exception{type=");
        sb2.append(this.f39539a);
        sb2.append(", reason=");
        sb2.append(this.f39540b);
        sb2.append(", frames=");
        sb2.append(this.f39541c);
        sb2.append(", causedBy=");
        sb2.append(this.f39542d);
        sb2.append(", overflowCount=");
        return AbstractC3879d.p(sb2, this.f39543e, "}");
    }
}
