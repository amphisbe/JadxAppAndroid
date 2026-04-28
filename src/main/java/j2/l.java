package j2;

import J9.n;
import Pb.C0600h;
import Pb.J;
import Pb.P;
import Pb.Q;
import android.webkit.MimeTypeMap;
import dc.A;
import dc.D;
import h2.C3589c;
import h2.C3593g;
import h2.C3594h;
import java.io.IOException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import mb.u;
import o2.C4099b;
import y6.u0;

/* JADX INFO: loaded from: classes.dex */
public final class l implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0600h f33396f = new C0600h(true, true, -1, -1, false, false, false, -1, -1, false, false, false, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0600h f33397g = new C0600h(true, false, -1, -1, false, false, false, -1, -1, true, false, false, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p2.l f33399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f33400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f33401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33402e;

    public l(String str, p2.l lVar, n nVar, n nVar2, boolean z3) {
        this.f33398a = str;
        this.f33399b = lVar;
        this.f33400c = nVar;
        this.f33401d = nVar2;
        this.f33402e = z3;
    }

    public static String d(String str, J j) {
        String strB;
        String str2 = j != null ? j.f6424a : null;
        if ((str2 == null || u.g0(str2, "text/plain", false)) && (strB = u2.g.b(MimeTypeMap.getSingleton(), str)) != null) {
            return strB;
        }
        if (str2 != null) {
            return u.m0(str2, ';');
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x020b A[Catch: Exception -> 0x0208, TryCatch #2 {Exception -> 0x0208, blocks: (B:93:0x01d7, B:95:0x01dd, B:99:0x0204, B:103:0x020b, B:104:0x0210), top: B:115:0x01d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d A[Catch: Exception -> 0x00d2, TRY_ENTER, TryCatch #3 {Exception -> 0x00d2, blocks: (B:105:0x0211, B:106:0x0214, B:67:0x0155, B:107:0x0215, B:108:0x021a, B:36:0x009d, B:38:0x00a7, B:47:0x00d6, B:49:0x00da, B:53:0x00f3, B:63:0x013b, B:55:0x0109, B:57:0x0115, B:58:0x011e, B:41:0x00bc, B:43:0x00c4, B:60:0x0126, B:61:0x012d, B:62:0x012e), top: B:116:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012e A[Catch: Exception -> 0x00d2, TryCatch #3 {Exception -> 0x00d2, blocks: (B:105:0x0211, B:106:0x0214, B:67:0x0155, B:107:0x0215, B:108:0x021a, B:36:0x009d, B:38:0x00a7, B:47:0x00d6, B:49:0x00da, B:53:0x00f3, B:63:0x013b, B:55:0x0109, B:57:0x0115, B:58:0x011e, B:41:0x00bc, B:43:0x00c4, B:60:0x0126, B:61:0x012d, B:62:0x012e), top: B:116:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01dd A[Catch: Exception -> 0x0208, TryCatch #2 {Exception -> 0x0208, blocks: (B:93:0x01d7, B:95:0x01dd, B:99:0x0204, B:103:0x020b, B:104:0x0210), top: B:115:0x01d7 }] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v6, types: [h2.g] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [j2.l] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r18v0, types: [j2.l] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v16, types: [J9.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18, types: [j2.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v6, types: [J9.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [J9.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v10, types: [h2.g] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16 */
    @Override // j2.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(N9.d r19) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.l.a(N9.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(Pb.Q r5, P9.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof j2.j
            if (r0 == 0) goto L13
            r0 = r6
            j2.j r0 = (j2.j) r0
            int r1 = r0.f33389c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33389c = r1
            goto L18
        L13:
            j2.j r0 = new j2.j
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f33387a
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f33389c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            I4.d.u(r6)
            goto L99
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            I4.d.u(r6)
            android.graphics.Bitmap$Config[] r6 = u2.g.f37762a
            android.os.Looper r6 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            J9.n r2 = r4.f33400c
            if (r6 == 0) goto L65
            p2.l r6 = r4.f33399b
            int r6 = r6.f35906o
            boolean r6 = m.AbstractC3879d.c(r6)
            if (r6 != 0) goto L5f
            java.lang.Object r6 = r2.getValue()
            Pb.i r6 = (Pb.InterfaceC0601i) r6
            Pb.N r6 = (Pb.N) r6
            Tb.j r5 = r6.b(r5)
            Pb.X r5 = r5.e()
            goto L9c
        L5f:
            android.os.NetworkOnMainThreadException r5 = new android.os.NetworkOnMainThreadException
            r5.<init>()
            throw r5
        L65:
            java.lang.Object r6 = r2.getValue()
            Pb.i r6 = (Pb.InterfaceC0601i) r6
            Pb.N r6 = (Pb.N) r6
            Tb.j r5 = r6.b(r5)
            r0.f33389c = r3
            ob.k r6 = new ob.k
            N9.d r2 = fc.a.t(r0)
            r6.<init>(r3, r2)
            r6.s()
            Aa.a r2 = new Aa.a
            r3 = 4
            r2.<init>(r3, r5, r6)
            r5.c(r2)
            r6.u(r2)
            java.lang.Object r6 = r6.r()
            if (r6 != r1) goto L96
            java.lang.String r5 = "frame"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r5)
        L96:
            if (r6 != r1) goto L99
            return r1
        L99:
            r5 = r6
            Pb.X r5 = (Pb.X) r5
        L9c:
            boolean r6 = r5.h()
            if (r6 != 0) goto Lc6
            r6 = 304(0x130, float:4.26E-43)
            int r0 = r5.f6531d
            if (r0 == r6) goto Lc6
            Pb.b0 r6 = r5.f6534g
            if (r6 == 0) goto Laf
            u2.g.a(r6)
        Laf:
            A0.f r6 = new A0.f
            java.lang.String r1 = "HTTP "
            java.lang.String r2 = ": "
            java.lang.StringBuilder r0 = m.AbstractC3879d.q(r0, r1, r2)
            java.lang.String r5 = r5.f6530c
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            throw r6
        Lc6:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.l.b(Pb.Q, P9.c):java.lang.Object");
    }

    public final dc.n c() {
        Object value = this.f33401d.getValue();
        Intrinsics.checkNotNull(value);
        return ((C3594h) value).f32618a;
    }

    public final Q e() {
        P p7 = new P();
        p7.j(this.f33398a);
        p2.l lVar = this.f33399b;
        p7.e(lVar.j);
        for (Map.Entry entry : lVar.k.f35917a.entrySet()) {
            Object key = entry.getKey();
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            p7.i((Class) key, entry.getValue());
        }
        int i7 = lVar.f35905n;
        boolean zC = AbstractC3879d.c(i7);
        boolean zC2 = AbstractC3879d.c(lVar.f35906o);
        if (!zC2 && zC) {
            p7.c(C0600h.f6589o);
        } else if (!zC2 || zC) {
            if (!zC2 && !zC) {
                p7.c(f33397g);
            }
        } else if (AbstractC3879d.d(i7)) {
            p7.c(C0600h.f6588n);
        } else {
            p7.c(f33396f);
        }
        return p7.b();
    }

    public final C4099b f(C3593g c3593g) throws Throwable {
        Throwable th;
        C4099b c4099b;
        try {
            dc.n nVarC = c();
            C3589c c3589c = c3593g.f32617a;
            if (c3589c.f32598b) {
                throw new IllegalStateException("snapshot is closed");
            }
            D d9 = U8.b.d(nVarC.i((A) c3589c.f32597a.f32590c.get(0)));
            try {
                c4099b = new C4099b(d9);
                try {
                    d9.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    d9.close();
                } catch (Throwable th4) {
                    u0.b(th3, th4);
                }
                th = th3;
                c4099b = null;
            }
            if (th != null) {
                throw th;
            }
            Intrinsics.checkNotNull(c4099b);
            return c4099b;
        } catch (IOException unused) {
            return null;
        }
    }

    public final g2.l g(C3593g c3593g) {
        C3589c c3589c = c3593g.f32617a;
        if (c3589c.f32598b) {
            throw new IllegalStateException("snapshot is closed");
        }
        A a3 = (A) c3589c.f32597a.f32590c.get(1);
        dc.n nVarC = c();
        String str = this.f33399b.f35902i;
        if (str == null) {
            str = this.f33398a;
        }
        return new g2.l(a3, nVarC, str, c3593g);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final h2.C3593g h(h2.C3593g r5, Pb.Q r6, Pb.X r7, o2.C4099b r8) {
        /*
            Method dump skipped, instruction units count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.l.h(h2.g, Pb.Q, Pb.X, o2.b):h2.g");
    }
}
