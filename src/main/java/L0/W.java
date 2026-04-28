package L0;

import android.net.Uri;
import h6.l0;
import java.util.Collections;
import java.util.List;
import y0.C4640b;
import y0.C4656s;
import y0.C4660w;
import y0.C4661x;
import y0.C4663z;

/* JADX INFO: loaded from: classes.dex */
public final class W extends y0.X {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f5136g = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4663z f5140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C4660w f5141f;

    static {
        C4656s c4656s = new C4656s();
        h6.I i7 = h6.M.f32673b;
        l0 l0Var = l0.f32726e;
        List listEmptyList = Collections.emptyList();
        l0 l0Var2 = l0.f32726e;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new C4661x(uri, null, listEmptyList, l0Var2);
        }
        c4656s.a();
        y0.C c5 = y0.C.f38937G;
    }

    public W(long j, boolean z3, boolean z7, C4663z c4663z) {
        C4660w c4660w = z7 ? c4663z.f39224c : null;
        this.f5137b = j;
        this.f5138c = j;
        this.f5139d = z3;
        c4663z.getClass();
        this.f5140e = c4663z;
        this.f5141f = c4660w;
    }

    @Override // y0.X
    public final int b(Object obj) {
        return f5136g.equals(obj) ? 0 : -1;
    }

    @Override // y0.X
    public final y0.V f(int i7, y0.V v10, boolean z3) {
        A0.b.f(i7, 1);
        Object obj = z3 ? f5136g : null;
        v10.getClass();
        v10.e(null, obj, 0, this.f5137b, 0L, C4640b.f39044f, false);
        return v10;
    }

    @Override // y0.X
    public final int h() {
        return 1;
    }

    @Override // y0.X
    public final Object l(int i7) {
        A0.b.f(i7, 1);
        return f5136g;
    }

    @Override // y0.X
    public final y0.W m(int i7, y0.W w9, long j) {
        A0.b.f(i7, 1);
        w9.b(y0.W.f39008q, this.f5140e, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f5139d, false, this.f5141f, 0L, this.f5138c, 0, 0, 0L);
        return w9;
    }

    @Override // y0.X
    public final int n() {
        return 1;
    }
}
