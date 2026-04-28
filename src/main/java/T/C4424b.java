package t;

import java.util.ArrayList;

/* JADX INFO: renamed from: t.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4424b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4423a f37371d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4429g f37368a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f37369b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f37370c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37372e = false;

    public C4424b(a2.f fVar) {
        this.f37371d = new C4423a(this, fVar);
    }

    public final void a(C4425c c4425c, int i7) {
        this.f37371d.g(c4425c.j(i7), 1.0f);
        this.f37371d.g(c4425c.j(i7), -1.0f);
    }

    public final void b(C4429g c4429g, C4429g c4429g2, C4429g c4429g3, int i7) {
        boolean z3 = false;
        if (i7 != 0) {
            if (i7 < 0) {
                i7 *= -1;
                z3 = true;
            }
            this.f37369b = i7;
        }
        if (z3) {
            this.f37371d.g(c4429g, 1.0f);
            this.f37371d.g(c4429g2, -1.0f);
            this.f37371d.g(c4429g3, -1.0f);
        } else {
            this.f37371d.g(c4429g, -1.0f);
            this.f37371d.g(c4429g2, 1.0f);
            this.f37371d.g(c4429g3, 1.0f);
        }
    }

    public final void c(C4429g c4429g, C4429g c4429g2, C4429g c4429g3, int i7) {
        boolean z3 = false;
        if (i7 != 0) {
            if (i7 < 0) {
                i7 *= -1;
                z3 = true;
            }
            this.f37369b = i7;
        }
        if (z3) {
            this.f37371d.g(c4429g, 1.0f);
            this.f37371d.g(c4429g2, -1.0f);
            this.f37371d.g(c4429g3, 1.0f);
        } else {
            this.f37371d.g(c4429g, -1.0f);
            this.f37371d.g(c4429g2, 1.0f);
            this.f37371d.g(c4429g3, -1.0f);
        }
    }

    public C4429g d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.f37368a == null && this.f37369b == 0.0f && this.f37371d.d() == 0;
    }

    public final C4429g f(boolean[] zArr, C4429g c4429g) {
        int i7;
        int iD = this.f37371d.d();
        C4429g c4429g2 = null;
        float f5 = 0.0f;
        for (int i9 = 0; i9 < iD; i9++) {
            float f10 = this.f37371d.f(i9);
            if (f10 < 0.0f) {
                C4429g c4429gE = this.f37371d.e(i9);
                if ((zArr == null || !zArr[c4429gE.f37394b]) && c4429gE != c4429g && (((i7 = c4429gE.f37402l) == 3 || i7 == 4) && f10 < f5)) {
                    f5 = f10;
                    c4429g2 = c4429gE;
                }
            }
        }
        return c4429g2;
    }

    public final void g(C4429g c4429g) {
        C4429g c4429g2 = this.f37368a;
        if (c4429g2 != null) {
            this.f37371d.g(c4429g2, -1.0f);
            this.f37368a.f37395c = -1;
            this.f37368a = null;
        }
        float fH = this.f37371d.h(c4429g, true) * (-1.0f);
        this.f37368a = c4429g;
        if (fH == 1.0f) {
            return;
        }
        this.f37369b /= fH;
        C4423a c4423a = this.f37371d;
        int i7 = c4423a.f37366h;
        for (int i9 = 0; i7 != -1 && i9 < c4423a.f37359a; i9++) {
            float[] fArr = c4423a.f37365g;
            fArr[i7] = fArr[i7] / fH;
            i7 = c4423a.f37364f[i7];
        }
    }

    public final void h(C4425c c4425c, C4429g c4429g, boolean z3) {
        if (c4429g == null || !c4429g.f37398f) {
            return;
        }
        float fC = this.f37371d.c(c4429g);
        this.f37369b = (c4429g.f37397e * fC) + this.f37369b;
        this.f37371d.h(c4429g, z3);
        if (z3) {
            c4429g.b(this);
        }
        if (this.f37371d.d() == 0) {
            this.f37372e = true;
            c4425c.f37375b = true;
        }
    }

    public void i(C4425c c4425c, C4424b c4424b, boolean z3) {
        C4423a c4423a = this.f37371d;
        c4423a.getClass();
        float fC = c4423a.c(c4424b.f37368a);
        c4423a.h(c4424b.f37368a, z3);
        C4423a c4423a2 = c4424b.f37371d;
        int iD = c4423a2.d();
        for (int i7 = 0; i7 < iD; i7++) {
            C4429g c4429gE = c4423a2.e(i7);
            c4423a.a(c4429gE, c4423a2.c(c4429gE) * fC, z3);
        }
        this.f37369b = (c4424b.f37369b * fC) + this.f37369b;
        if (z3) {
            c4424b.f37368a.b(this);
        }
        if (this.f37368a == null || this.f37371d.d() != 0) {
            return;
        }
        this.f37372e = true;
        c4425c.f37375b = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            t.g r0 = r10.f37368a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            t.g r1 = r10.f37368a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = m.AbstractC3879d.m(r0, r1)
            float r1 = r10.f37369b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L35
            java.lang.StringBuilder r0 = t.AbstractC4428f.b(r0)
            float r1 = r10.f37369b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r3
            goto L36
        L35:
            r1 = r4
        L36:
            t.a r5 = r10.f37371d
            int r5 = r5.d()
        L3c:
            if (r4 >= r5) goto L9c
            t.a r6 = r10.f37371d
            t.g r6 = r6.e(r4)
            if (r6 != 0) goto L47
            goto L99
        L47:
            t.a r7 = r10.f37371d
            float r7 = r7.f(r4)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L52
            goto L99
        L52:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L66
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L76
            java.lang.String r1 = "- "
            java.lang.String r0 = m.AbstractC3879d.m(r0, r1)
        L64:
            float r7 = r7 * r9
            goto L76
        L66:
            if (r8 <= 0) goto L6f
            java.lang.String r1 = " + "
            java.lang.String r0 = m.AbstractC3879d.m(r0, r1)
            goto L76
        L6f:
            java.lang.String r1 = " - "
            java.lang.String r0 = m.AbstractC3879d.m(r0, r1)
            goto L64
        L76:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L81
            java.lang.String r0 = m.AbstractC3879d.m(r0, r6)
            goto L98
        L81:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L98:
            r1 = r3
        L99:
            int r4 = r4 + 1
            goto L3c
        L9c:
            if (r1 != 0) goto La4
            java.lang.String r1 = "0.0"
            java.lang.String r0 = m.AbstractC3879d.m(r0, r1)
        La4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: t.C4424b.toString():java.lang.String");
    }
}
