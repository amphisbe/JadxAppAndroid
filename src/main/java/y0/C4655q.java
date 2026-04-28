package y0;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: renamed from: y0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4655q implements InterfaceC4644f {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final C4655q f39162G = new C4655q(new C4654p());
    public static final C4652n H = new C4652n(0);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f39163A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f39164B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f39165C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f39166D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final int f39167E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f39168F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f39174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f39176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f39177i;
    public final F j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f39178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f39179m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List f39180n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C4650l f39181o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f39182p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f39183q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f39184r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f39185s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f39186t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f39187u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final byte[] f39188v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f39189w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C4646h f39190x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f39191y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f39192z;

    public C4655q(C4654p c4654p) {
        this.f39169a = c4654p.f39138a;
        this.f39170b = c4654p.f39139b;
        this.f39171c = A0.A.w(c4654p.f39140c);
        this.f39172d = c4654p.f39141d;
        this.f39173e = c4654p.f39142e;
        int i7 = c4654p.f39143f;
        this.f39174f = i7;
        int i9 = c4654p.f39144g;
        this.f39175g = i9;
        this.f39176h = i9 != -1 ? i9 : i7;
        this.f39177i = c4654p.f39145h;
        this.j = c4654p.f39146i;
        this.k = c4654p.j;
        this.f39178l = c4654p.k;
        this.f39179m = c4654p.f39147l;
        List list = c4654p.f39148m;
        this.f39180n = list == null ? Collections.emptyList() : list;
        C4650l c4650l = c4654p.f39149n;
        this.f39181o = c4650l;
        this.f39182p = c4654p.f39150o;
        this.f39183q = c4654p.f39151p;
        this.f39184r = c4654p.f39152q;
        this.f39185s = c4654p.f39153r;
        int i10 = c4654p.f39154s;
        this.f39186t = i10 == -1 ? 0 : i10;
        float f5 = c4654p.f39155t;
        this.f39187u = f5 == -1.0f ? 1.0f : f5;
        this.f39188v = c4654p.f39156u;
        this.f39189w = c4654p.f39157v;
        this.f39190x = c4654p.f39158w;
        this.f39191y = c4654p.f39159x;
        this.f39192z = c4654p.f39160y;
        this.f39163A = c4654p.f39161z;
        int i11 = c4654p.f39134A;
        this.f39164B = i11 == -1 ? 0 : i11;
        int i12 = c4654p.f39135B;
        this.f39165C = i12 != -1 ? i12 : 0;
        this.f39166D = c4654p.f39136C;
        int i13 = c4654p.f39137D;
        if (i13 != 0 || c4650l == null) {
            this.f39167E = i13;
        } else {
            this.f39167E = 1;
        }
    }

    public final C4654p a() {
        C4654p c4654p = new C4654p();
        c4654p.f39138a = this.f39169a;
        c4654p.f39139b = this.f39170b;
        c4654p.f39140c = this.f39171c;
        c4654p.f39141d = this.f39172d;
        c4654p.f39142e = this.f39173e;
        c4654p.f39143f = this.f39174f;
        c4654p.f39144g = this.f39175g;
        c4654p.f39145h = this.f39177i;
        c4654p.f39146i = this.j;
        c4654p.j = this.k;
        c4654p.k = this.f39178l;
        c4654p.f39147l = this.f39179m;
        c4654p.f39148m = this.f39180n;
        c4654p.f39149n = this.f39181o;
        c4654p.f39150o = this.f39182p;
        c4654p.f39151p = this.f39183q;
        c4654p.f39152q = this.f39184r;
        c4654p.f39153r = this.f39185s;
        c4654p.f39154s = this.f39186t;
        c4654p.f39155t = this.f39187u;
        c4654p.f39156u = this.f39188v;
        c4654p.f39157v = this.f39189w;
        c4654p.f39158w = this.f39190x;
        c4654p.f39159x = this.f39191y;
        c4654p.f39160y = this.f39192z;
        c4654p.f39161z = this.f39163A;
        c4654p.f39134A = this.f39164B;
        c4654p.f39135B = this.f39165C;
        c4654p.f39136C = this.f39166D;
        c4654p.f39137D = this.f39167E;
        return c4654p;
    }

    public final int b() {
        int i7;
        int i9 = this.f39183q;
        if (i9 == -1 || (i7 = this.f39184r) == -1) {
            return -1;
        }
        return i9 * i7;
    }

    public final boolean c(C4655q c4655q) {
        List list = this.f39180n;
        if (list.size() != c4655q.f39180n.size()) {
            return false;
        }
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (!Arrays.equals((byte[]) list.get(i7), (byte[]) c4655q.f39180n.get(i7))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        int i7;
        if (this == obj) {
            return true;
        }
        if (obj == null || C4655q.class != obj.getClass()) {
            return false;
        }
        C4655q c4655q = (C4655q) obj;
        int i9 = this.f39168F;
        if (i9 == 0 || (i7 = c4655q.f39168F) == 0 || i9 == i7) {
            return this.f39172d == c4655q.f39172d && this.f39173e == c4655q.f39173e && this.f39174f == c4655q.f39174f && this.f39175g == c4655q.f39175g && this.f39179m == c4655q.f39179m && this.f39182p == c4655q.f39182p && this.f39183q == c4655q.f39183q && this.f39184r == c4655q.f39184r && this.f39186t == c4655q.f39186t && this.f39189w == c4655q.f39189w && this.f39191y == c4655q.f39191y && this.f39192z == c4655q.f39192z && this.f39163A == c4655q.f39163A && this.f39164B == c4655q.f39164B && this.f39165C == c4655q.f39165C && this.f39166D == c4655q.f39166D && this.f39167E == c4655q.f39167E && Float.compare(this.f39185s, c4655q.f39185s) == 0 && Float.compare(this.f39187u, c4655q.f39187u) == 0 && A0.A.a(this.f39169a, c4655q.f39169a) && A0.A.a(this.f39170b, c4655q.f39170b) && A0.A.a(this.f39177i, c4655q.f39177i) && A0.A.a(this.k, c4655q.k) && A0.A.a(this.f39178l, c4655q.f39178l) && A0.A.a(this.f39171c, c4655q.f39171c) && Arrays.equals(this.f39188v, c4655q.f39188v) && A0.A.a(this.j, c4655q.j) && A0.A.a(this.f39190x, c4655q.f39190x) && A0.A.a(this.f39181o, c4655q.f39181o) && c(c4655q);
        }
        return false;
    }

    public final int hashCode() {
        if (this.f39168F == 0) {
            String str = this.f39169a;
            int iHashCode = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f39170b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f39171c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f39172d) * 31) + this.f39173e) * 31) + this.f39174f) * 31) + this.f39175g) * 31;
            String str4 = this.f39177i;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            F f5 = this.j;
            int iHashCode5 = (iHashCode4 + (f5 == null ? 0 : Arrays.hashCode(f5.f38973a))) * 31;
            String str5 = this.k;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f39178l;
            this.f39168F = ((((((((((((((((Float.floatToIntBits(this.f39187u) + ((((Float.floatToIntBits(this.f39185s) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f39179m) * 31) + ((int) this.f39182p)) * 31) + this.f39183q) * 31) + this.f39184r) * 31)) * 31) + this.f39186t) * 31)) * 31) + this.f39189w) * 31) + this.f39191y) * 31) + this.f39192z) * 31) + this.f39163A) * 31) + this.f39164B) * 31) + this.f39165C) * 31) + this.f39166D) * 31) + this.f39167E;
        }
        return this.f39168F;
    }

    public final String toString() {
        String str = this.f39169a;
        int iG = AbstractC3879d.g(104, str);
        String str2 = this.f39170b;
        int iG2 = AbstractC3879d.g(iG, str2);
        String str3 = this.k;
        int iG3 = AbstractC3879d.g(iG2, str3);
        String str4 = this.f39178l;
        int iG4 = AbstractC3879d.g(iG3, str4);
        String str5 = this.f39177i;
        int iG5 = AbstractC3879d.g(iG4, str5);
        String str6 = this.f39171c;
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(iG5, str6), "Format(", str, ", ", str2);
        AbstractC3879d.w(sbB, ", ", str3, ", ", str4);
        AbstractC3879d.v(sbB, ", ", str5, ", ");
        AbstractC4653o.c(this.f39176h, ", ", str6, ", [", sbB);
        sbB.append(this.f39183q);
        sbB.append(", ");
        sbB.append(this.f39184r);
        sbB.append(", ");
        sbB.append(this.f39185s);
        sbB.append("], [");
        sbB.append(this.f39191y);
        sbB.append(", ");
        return AbstractC3879d.p(sbB, this.f39192z, "])");
    }
}
