package I;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f3877b = new m(new n(l.a(new Locale[0])));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f3878a;

    public m(n nVar) {
        this.f3878a = nVar;
    }

    public static m a(String str) {
        if (str == null || str.isEmpty()) {
            return f3877b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i7 = 0; i7 < length; i7++) {
            localeArr[i7] = k.a(strArrSplit[i7]);
        }
        return new m(new n(l.a(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            if (this.f3878a.equals(((m) obj).f3878a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3878a.f3879a.hashCode();
    }

    public final String toString() {
        return this.f3878a.f3879a.toString();
    }
}
