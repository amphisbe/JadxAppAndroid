package o2;

import J9.h;
import Pb.C;
import Pb.D;
import Pb.X;
import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import u2.g;

/* JADX INFO: renamed from: o2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4099b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f35363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D f35367f;

    public C4099b(dc.D d9) {
        h hVar = h.f4469c;
        this.f35362a = C8.a.k(hVar, new C4098a(this, 0));
        this.f35363b = C8.a.k(hVar, new C4098a(this, 1));
        this.f35364c = Long.parseLong(d9.p(Long.MAX_VALUE));
        this.f35365d = Long.parseLong(d9.p(Long.MAX_VALUE));
        this.f35366e = Integer.parseInt(d9.p(Long.MAX_VALUE)) > 0;
        int i7 = Integer.parseInt(d9.p(Long.MAX_VALUE));
        C c5 = new C(0);
        for (int i9 = 0; i9 < i7; i9++) {
            String strP = d9.p(Long.MAX_VALUE);
            Bitmap.Config[] configArr = g.f37762a;
            int iO = u.O(strP, ':', 0, false, 6);
            if (iO == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(strP).toString());
            }
            String strSubstring = strP.substring(0, iO);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String string = u.s0(strSubstring).toString();
            String strSubstring2 = strP.substring(iO + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            c5.d(string, strSubstring2);
        }
        this.f35367f = c5.e();
    }

    public final void a(dc.C c5) {
        c5.C(this.f35364c);
        c5.writeByte(10);
        c5.C(this.f35365d);
        c5.writeByte(10);
        c5.C(this.f35366e ? 1L : 0L);
        c5.writeByte(10);
        D d9 = this.f35367f;
        c5.C(d9.size());
        c5.writeByte(10);
        int size = d9.size();
        for (int i7 = 0; i7 < size; i7++) {
            c5.A(d9.g(i7));
            c5.A(": ");
            c5.A(d9.j(i7));
            c5.writeByte(10);
        }
    }

    public C4099b(X x3) {
        h hVar = h.f4469c;
        this.f35362a = C8.a.k(hVar, new C4098a(this, 0));
        this.f35363b = C8.a.k(hVar, new C4098a(this, 1));
        this.f35364c = x3.k;
        this.f35365d = x3.f6537l;
        this.f35366e = x3.f6532e != null;
        this.f35367f = x3.f6533f;
    }
}
