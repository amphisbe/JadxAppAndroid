package E1;

import com.google.android.gms.ads.AdError;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2072g;

    public b(int i7, String name, String type, String str, boolean z3, int i9) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f2066a = name;
        this.f2067b = type;
        this.f2068c = z3;
        this.f2069d = i7;
        this.f2070e = str;
        this.f2071f = i9;
        int i10 = 5;
        if (type != null) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String upperCase = type.toUpperCase(US);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
            if (u.F(upperCase, "INT", false)) {
                i10 = 3;
            } else if (u.F(upperCase, "CHAR", false) || u.F(upperCase, "CLOB", false) || u.F(upperCase, "TEXT", false)) {
                i10 = 2;
            } else if (!u.F(upperCase, "BLOB", false)) {
                i10 = (u.F(upperCase, "REAL", false) || u.F(upperCase, "FLOA", false) || u.F(upperCase, "DOUB", false)) ? 4 : 1;
            }
        }
        this.f2072g = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f2069d != bVar.f2069d) {
            return false;
        }
        if (!Intrinsics.areEqual(this.f2066a, bVar.f2066a) || this.f2068c != bVar.f2068c) {
            return false;
        }
        int i7 = bVar.f2071f;
        String str = bVar.f2070e;
        String str2 = this.f2070e;
        int i9 = this.f2071f;
        if (i9 == 1 && i7 == 2 && str2 != null && !a.a(str2, str)) {
            return false;
        }
        if (i9 != 2 || i7 != 1 || str == null || a.a(str, str2)) {
            return (i9 == 0 || i9 != i7 || (str2 == null ? str == null : a.a(str2, str))) && this.f2072g == bVar.f2072g;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f2066a.hashCode() * 31) + this.f2072g) * 31) + (this.f2068c ? 1231 : 1237)) * 31) + this.f2069d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Column{name='");
        sb2.append(this.f2066a);
        sb2.append("', type='");
        sb2.append(this.f2067b);
        sb2.append("', affinity='");
        sb2.append(this.f2072g);
        sb2.append("', notNull=");
        sb2.append(this.f2068c);
        sb2.append(", primaryKeyPosition=");
        sb2.append(this.f2069d);
        sb2.append(", defaultValue='");
        String str = this.f2070e;
        if (str == null) {
            str = AdError.UNDEFINED_DOMAIN;
        }
        return com.mbridge.msdk.video.bt.component.e.i(sb2, str, "'}");
    }
}
