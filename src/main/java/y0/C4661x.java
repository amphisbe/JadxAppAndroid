package y0;

import android.net.Uri;
import java.util.List;

/* JADX INFO: renamed from: y0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4661x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f39218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f39219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h6.M f39220c;

    public C4661x(Uri uri, C8.a aVar, List list, h6.M m3) {
        this.f39218a = uri;
        this.f39219b = list;
        this.f39220c = m3;
        h6.H hM = h6.M.m();
        for (int i7 = 0; i7 < m3.size(); i7++) {
            ((C4662y) m3.get(i7)).getClass();
            hM.c(new C4662y());
        }
        hM.f();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4661x)) {
            return false;
        }
        C4661x c4661x = (C4661x) obj;
        return this.f39218a.equals(c4661x.f39218a) && A0.A.a(null, null) && A0.A.a(null, null) && A0.A.a(null, null) && this.f39219b.equals(c4661x.f39219b) && A0.A.a(null, null) && this.f39220c.equals(c4661x.f39220c) && A0.A.a(null, null);
    }

    public final int hashCode() {
        return (this.f39220c.hashCode() + ((this.f39219b.hashCode() + (this.f39218a.hashCode() * 923521)) * 961)) * 31;
    }
}
