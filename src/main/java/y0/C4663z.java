package y0;

import android.net.Uri;
import h6.l0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: y0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4663z implements InterfaceC4644f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4652n f39221f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4661x f39223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4660w f39224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f39225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4658u f39226e;

    static {
        C4656s c4656s = new C4656s();
        h6.I i7 = h6.M.f32673b;
        l0 l0Var = l0.f32726e;
        Collections.emptyList();
        l0 l0Var2 = l0.f32726e;
        new C4658u(c4656s);
        new C4660w(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);
        C c5 = C.f38937G;
        f39221f = new C4652n(2);
    }

    public C4663z(String str, C4658u c4658u, C4661x c4661x, C4660w c4660w, C c5) {
        this.f39222a = str;
        this.f39223b = c4661x;
        this.f39224c = c4660w;
        this.f39225d = c5;
        this.f39226e = c4658u;
    }

    public static C4663z a(Uri uri) {
        C4656s c4656s = new C4656s();
        h6.I i7 = h6.M.f32673b;
        l0 l0Var = l0.f32726e;
        return new C4663z("", new C4658u(c4656s), uri != null ? new C4661x(uri, null, Collections.emptyList(), l0.f32726e) : null, new C4660w(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), C.f38937G);
    }

    public static C4663z b(String str) {
        C4656s c4656s = new C4656s();
        h6.I i7 = h6.M.f32673b;
        l0 l0Var = l0.f32726e;
        List listEmptyList = Collections.emptyList();
        l0 l0Var2 = l0.f32726e;
        Uri uri = str == null ? null : Uri.parse(str);
        return new C4663z("", new C4658u(c4656s), uri != null ? new C4661x(uri, null, listEmptyList, l0Var2) : null, new C4660w(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), C.f38937G);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4663z)) {
            return false;
        }
        C4663z c4663z = (C4663z) obj;
        return A0.A.a(this.f39222a, c4663z.f39222a) && this.f39226e.equals(c4663z.f39226e) && A0.A.a(this.f39223b, c4663z.f39223b) && this.f39224c.equals(c4663z.f39224c) && A0.A.a(this.f39225d, c4663z.f39225d);
    }

    public final int hashCode() {
        int iHashCode = this.f39222a.hashCode() * 31;
        C4661x c4661x = this.f39223b;
        return this.f39225d.hashCode() + ((this.f39226e.hashCode() + ((this.f39224c.hashCode() + ((iHashCode + (c4661x != null ? c4661x.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
