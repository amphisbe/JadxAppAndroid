package t;

import Za.J;
import java.util.Arrays;

/* JADX INFO: renamed from: t.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4425c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f37373q = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4427e f37377d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a2.f f37384m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C4424b f37387p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37374a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37375b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37376c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37378e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37379f = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f37381h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean[] f37382i = new boolean[32];
    public int j = 1;
    public int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f37383l = 32;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C4429g[] f37385n = new C4429g[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f37386o = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C4424b[] f37380g = new C4424b[32];

    public C4425c() {
        s();
        a2.f fVar = new a2.f(24, false);
        fVar.f9076b = new L.d();
        fVar.f9077c = new L.d();
        fVar.f9078d = new C4429g[32];
        this.f37384m = fVar;
        C4427e c4427e = new C4427e(fVar);
        c4427e.f37388f = new C4429g[128];
        c4427e.f37389g = new C4429g[128];
        c4427e.f37390h = 0;
        c4427e.f37391i = new J(c4427e);
        this.f37377d = c4427e;
        this.f37387p = new C4424b(fVar);
    }

    public static int n(Object obj) {
        C4429g c4429g = ((v.c) obj).f37921i;
        if (c4429g != null) {
            return (int) (c4429g.f37397e + 0.5f);
        }
        return 0;
    }

    public final C4429g a(int i7) {
        L.d dVar = (L.d) this.f37384m.f9077c;
        int i9 = dVar.f5002b;
        Object obj = null;
        if (i9 > 0) {
            int i10 = i9 - 1;
            Object[] objArr = dVar.f5001a;
            Object obj2 = objArr[i10];
            objArr[i10] = null;
            dVar.f5002b = i10;
            obj = obj2;
        }
        C4429g c4429g = (C4429g) obj;
        if (c4429g == null) {
            c4429g = new C4429g(i7);
            c4429g.f37402l = i7;
        } else {
            c4429g.c();
            c4429g.f37402l = i7;
        }
        int i11 = this.f37386o;
        int i12 = this.f37374a;
        if (i11 >= i12) {
            int i13 = i12 * 2;
            this.f37374a = i13;
            this.f37385n = (C4429g[]) Arrays.copyOf(this.f37385n, i13);
        }
        C4429g[] c4429gArr = this.f37385n;
        int i14 = this.f37386o;
        this.f37386o = i14 + 1;
        c4429gArr[i14] = c4429g;
        return c4429g;
    }

    public final void b(C4429g c4429g, C4429g c4429g2, int i7, float f5, C4429g c4429g3, C4429g c4429g4, int i9, int i10) {
        C4424b c4424bL = l();
        if (c4429g2 == c4429g3) {
            c4424bL.f37371d.g(c4429g, 1.0f);
            c4424bL.f37371d.g(c4429g4, 1.0f);
            c4424bL.f37371d.g(c4429g2, -2.0f);
        } else if (f5 == 0.5f) {
            c4424bL.f37371d.g(c4429g, 1.0f);
            c4424bL.f37371d.g(c4429g2, -1.0f);
            c4424bL.f37371d.g(c4429g3, -1.0f);
            c4424bL.f37371d.g(c4429g4, 1.0f);
            if (i7 > 0 || i9 > 0) {
                c4424bL.f37369b = (-i7) + i9;
            }
        } else if (f5 <= 0.0f) {
            c4424bL.f37371d.g(c4429g, -1.0f);
            c4424bL.f37371d.g(c4429g2, 1.0f);
            c4424bL.f37369b = i7;
        } else if (f5 >= 1.0f) {
            c4424bL.f37371d.g(c4429g4, -1.0f);
            c4424bL.f37371d.g(c4429g3, 1.0f);
            c4424bL.f37369b = -i9;
        } else {
            float f10 = 1.0f - f5;
            c4424bL.f37371d.g(c4429g, f10 * 1.0f);
            c4424bL.f37371d.g(c4429g2, f10 * (-1.0f));
            c4424bL.f37371d.g(c4429g3, (-1.0f) * f5);
            c4424bL.f37371d.g(c4429g4, 1.0f * f5);
            if (i7 > 0 || i9 > 0) {
                c4424bL.f37369b = (i9 * f5) + ((-i7) * f10);
            }
        }
        if (i10 != 8) {
            c4424bL.a(this, i10);
        }
        c(c4424bL);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01b9 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(t.C4424b r17) {
        /*
            Method dump skipped, instruction units count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t.C4425c.c(t.b):void");
    }

    public final void d(C4429g c4429g, int i7) {
        int i9 = c4429g.f37395c;
        if (i9 == -1) {
            c4429g.d(this, i7);
            for (int i10 = 0; i10 < this.f37376c + 1; i10++) {
                C4429g c4429g2 = ((C4429g[]) this.f37384m.f9078d)[i10];
            }
            return;
        }
        if (i9 == -1) {
            C4424b c4424bL = l();
            c4424bL.f37368a = c4429g;
            float f5 = i7;
            c4429g.f37397e = f5;
            c4424bL.f37369b = f5;
            c4424bL.f37372e = true;
            c(c4424bL);
            return;
        }
        C4424b c4424b = this.f37380g[i9];
        if (c4424b.f37372e) {
            c4424b.f37369b = i7;
            return;
        }
        if (c4424b.f37371d.d() == 0) {
            c4424b.f37372e = true;
            c4424b.f37369b = i7;
            return;
        }
        C4424b c4424bL2 = l();
        if (i7 < 0) {
            c4424bL2.f37369b = i7 * (-1);
            c4424bL2.f37371d.g(c4429g, 1.0f);
        } else {
            c4424bL2.f37369b = i7;
            c4424bL2.f37371d.g(c4429g, -1.0f);
        }
        c(c4424bL2);
    }

    public final void e(C4429g c4429g, C4429g c4429g2, int i7, int i9) {
        if (i9 == 8 && c4429g2.f37398f && c4429g.f37395c == -1) {
            c4429g.d(this, c4429g2.f37397e + i7);
            return;
        }
        C4424b c4424bL = l();
        boolean z3 = false;
        if (i7 != 0) {
            if (i7 < 0) {
                i7 *= -1;
                z3 = true;
            }
            c4424bL.f37369b = i7;
        }
        if (z3) {
            c4424bL.f37371d.g(c4429g, 1.0f);
            c4424bL.f37371d.g(c4429g2, -1.0f);
        } else {
            c4424bL.f37371d.g(c4429g, -1.0f);
            c4424bL.f37371d.g(c4429g2, 1.0f);
        }
        if (i9 != 8) {
            c4424bL.a(this, i9);
        }
        c(c4424bL);
    }

    public final void f(C4429g c4429g, C4429g c4429g2, int i7, int i9) {
        C4424b c4424bL = l();
        C4429g c4429gM = m();
        c4429gM.f37396d = 0;
        c4424bL.b(c4429g, c4429g2, c4429gM, i7);
        if (i9 != 8) {
            c4424bL.f37371d.g(j(i9), (int) (c4424bL.f37371d.c(c4429gM) * (-1.0f)));
        }
        c(c4424bL);
    }

    public final void g(C4429g c4429g, C4429g c4429g2, int i7, int i9) {
        C4424b c4424bL = l();
        C4429g c4429gM = m();
        c4429gM.f37396d = 0;
        c4424bL.c(c4429g, c4429g2, c4429gM, i7);
        if (i9 != 8) {
            c4424bL.f37371d.g(j(i9), (int) (c4424bL.f37371d.c(c4429gM) * (-1.0f)));
        }
        c(c4424bL);
    }

    public final void h(C4424b c4424b) {
        int i7;
        if (c4424b.f37372e) {
            c4424b.f37368a.d(this, c4424b.f37369b);
        } else {
            C4424b[] c4424bArr = this.f37380g;
            int i9 = this.k;
            c4424bArr[i9] = c4424b;
            C4429g c4429g = c4424b.f37368a;
            c4429g.f37395c = i9;
            this.k = i9 + 1;
            c4429g.e(this, c4424b);
        }
        if (this.f37375b) {
            int i10 = 0;
            while (i10 < this.k) {
                if (this.f37380g[i10] == null) {
                    System.out.println("WTF");
                }
                C4424b c4424b2 = this.f37380g[i10];
                if (c4424b2 != null && c4424b2.f37372e) {
                    c4424b2.f37368a.d(this, c4424b2.f37369b);
                    ((L.d) this.f37384m.f9076b).b(c4424b2);
                    this.f37380g[i10] = null;
                    int i11 = i10 + 1;
                    int i12 = i11;
                    while (true) {
                        i7 = this.k;
                        if (i11 >= i7) {
                            break;
                        }
                        C4424b[] c4424bArr2 = this.f37380g;
                        int i13 = i11 - 1;
                        C4424b c4424b3 = c4424bArr2[i11];
                        c4424bArr2[i13] = c4424b3;
                        C4429g c4429g2 = c4424b3.f37368a;
                        if (c4429g2.f37395c == i11) {
                            c4429g2.f37395c = i13;
                        }
                        i12 = i11;
                        i11++;
                    }
                    if (i12 < i7) {
                        this.f37380g[i12] = null;
                    }
                    this.k = i7 - 1;
                    i10--;
                }
                i10++;
            }
            this.f37375b = false;
        }
    }

    public final void i() {
        for (int i7 = 0; i7 < this.k; i7++) {
            C4424b c4424b = this.f37380g[i7];
            c4424b.f37368a.f37397e = c4424b.f37369b;
        }
    }

    public final C4429g j(int i7) {
        if (this.j + 1 >= this.f37379f) {
            o();
        }
        C4429g c4429gA = a(4);
        int i9 = this.f37376c + 1;
        this.f37376c = i9;
        this.j++;
        c4429gA.f37394b = i9;
        c4429gA.f37396d = i7;
        ((C4429g[]) this.f37384m.f9078d)[i9] = c4429gA;
        C4427e c4427e = this.f37377d;
        c4427e.f37391i.f8936b = c4429gA;
        float[] fArr = c4429gA.f37400h;
        Arrays.fill(fArr, 0.0f);
        fArr[c4429gA.f37396d] = 1.0f;
        c4427e.j(c4429gA);
        return c4429gA;
    }

    public final C4429g k(Object obj) {
        C4429g c4429g = null;
        if (obj == null) {
            return null;
        }
        if (this.j + 1 >= this.f37379f) {
            o();
        }
        if (obj instanceof v.c) {
            v.c cVar = (v.c) obj;
            c4429g = cVar.f37921i;
            if (c4429g == null) {
                cVar.k();
                c4429g = cVar.f37921i;
            }
            int i7 = c4429g.f37394b;
            a2.f fVar = this.f37384m;
            if (i7 == -1 || i7 > this.f37376c || ((C4429g[]) fVar.f9078d)[i7] == null) {
                if (i7 != -1) {
                    c4429g.c();
                }
                int i9 = this.f37376c + 1;
                this.f37376c = i9;
                this.j++;
                c4429g.f37394b = i9;
                c4429g.f37402l = 1;
                ((C4429g[]) fVar.f9078d)[i9] = c4429g;
            }
        }
        return c4429g;
    }

    public final C4424b l() {
        Object obj;
        a2.f fVar = this.f37384m;
        L.d dVar = (L.d) fVar.f9076b;
        int i7 = dVar.f5002b;
        if (i7 > 0) {
            int i9 = i7 - 1;
            Object[] objArr = dVar.f5001a;
            obj = objArr[i9];
            objArr[i9] = null;
            dVar.f5002b = i9;
        } else {
            obj = null;
        }
        C4424b c4424b = (C4424b) obj;
        if (c4424b == null) {
            return new C4424b(fVar);
        }
        c4424b.f37368a = null;
        c4424b.f37371d.b();
        c4424b.f37369b = 0.0f;
        c4424b.f37372e = false;
        return c4424b;
    }

    public final C4429g m() {
        if (this.j + 1 >= this.f37379f) {
            o();
        }
        C4429g c4429gA = a(3);
        int i7 = this.f37376c + 1;
        this.f37376c = i7;
        this.j++;
        c4429gA.f37394b = i7;
        ((C4429g[]) this.f37384m.f9078d)[i7] = c4429gA;
        return c4429gA;
    }

    public final void o() {
        int i7 = this.f37378e * 2;
        this.f37378e = i7;
        this.f37380g = (C4424b[]) Arrays.copyOf(this.f37380g, i7);
        a2.f fVar = this.f37384m;
        fVar.f9078d = (C4429g[]) Arrays.copyOf((C4429g[]) fVar.f9078d, this.f37378e);
        int i9 = this.f37378e;
        this.f37382i = new boolean[i9];
        this.f37379f = i9;
        this.f37383l = i9;
    }

    public final void p() {
        C4427e c4427e = this.f37377d;
        if (c4427e.e()) {
            i();
            return;
        }
        if (!this.f37381h) {
            q(c4427e);
            return;
        }
        for (int i7 = 0; i7 < this.k; i7++) {
            if (!this.f37380g[i7].f37372e) {
                q(c4427e);
                return;
            }
        }
        i();
    }

    public final void q(C4427e c4427e) {
        int i7 = 0;
        while (true) {
            if (i7 >= this.k) {
                break;
            }
            C4424b c4424b = this.f37380g[i7];
            int i9 = 1;
            if (c4424b.f37368a.f37402l != 1) {
                float f5 = 0.0f;
                if (c4424b.f37369b < 0.0f) {
                    boolean z3 = false;
                    int i10 = 0;
                    while (!z3) {
                        i10 += i9;
                        float f10 = Float.MAX_VALUE;
                        int i11 = -1;
                        int i12 = -1;
                        int i13 = 0;
                        int i14 = 0;
                        while (i13 < this.k) {
                            C4424b c4424b2 = this.f37380g[i13];
                            if (c4424b2.f37368a.f37402l != i9 && !c4424b2.f37372e && c4424b2.f37369b < f5) {
                                int iD = c4424b2.f37371d.d();
                                int i15 = 0;
                                while (i15 < iD) {
                                    C4429g c4429gE = c4424b2.f37371d.e(i15);
                                    float fC = c4424b2.f37371d.c(c4429gE);
                                    if (fC > f5) {
                                        for (int i16 = 0; i16 < 9; i16++) {
                                            float f11 = c4429gE.f37399g[i16] / fC;
                                            if ((f11 < f10 && i16 == i14) || i16 > i14) {
                                                i14 = i16;
                                                i12 = c4429gE.f37394b;
                                                i11 = i13;
                                                f10 = f11;
                                            }
                                        }
                                    }
                                    i15++;
                                    f5 = 0.0f;
                                }
                            }
                            i13++;
                            f5 = 0.0f;
                            i9 = 1;
                        }
                        if (i11 != -1) {
                            C4424b c4424b3 = this.f37380g[i11];
                            c4424b3.f37368a.f37395c = -1;
                            c4424b3.g(((C4429g[]) this.f37384m.f9078d)[i12]);
                            C4429g c4429g = c4424b3.f37368a;
                            c4429g.f37395c = i11;
                            c4429g.e(this, c4424b3);
                        } else {
                            z3 = true;
                        }
                        if (i10 > this.j / 2) {
                            z3 = true;
                        }
                        f5 = 0.0f;
                        i9 = 1;
                    }
                }
            }
            i7++;
        }
        r(c4427e);
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0090 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(t.C4424b r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 0
            r3 = r2
        L6:
            int r4 = r0.j
            if (r3 >= r4) goto L11
            boolean[] r4 = r0.f37382i
            r4[r3] = r2
            int r3 = r3 + 1
            goto L6
        L11:
            r3 = r2
            r4 = r3
        L13:
            if (r3 != 0) goto Lae
            r5 = 1
            int r4 = r4 + r5
            int r6 = r0.j
            int r6 = r6 * 2
            if (r4 < r6) goto L1e
            return
        L1e:
            t.g r6 = r1.f37368a
            if (r6 == 0) goto L28
            boolean[] r7 = r0.f37382i
            int r6 = r6.f37394b
            r7[r6] = r5
        L28:
            boolean[] r6 = r0.f37382i
            t.g r6 = r1.d(r6)
            if (r6 == 0) goto L3b
            boolean[] r7 = r0.f37382i
            int r8 = r6.f37394b
            boolean r9 = r7[r8]
            if (r9 == 0) goto L39
            return
        L39:
            r7[r8] = r5
        L3b:
            if (r6 == 0) goto Laa
            r7 = -1
            r8 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r9 = r2
            r10 = r7
        L43:
            int r11 = r0.k
            if (r9 >= r11) goto L95
            t.b[] r11 = r0.f37380g
            r11 = r11[r9]
            t.g r12 = r11.f37368a
            int r12 = r12.f37402l
            if (r12 != r5) goto L52
            goto L90
        L52:
            boolean r12 = r11.f37372e
            if (r12 == 0) goto L57
            goto L90
        L57:
            t.a r12 = r11.f37371d
            int r13 = r12.f37366h
            r15 = -1
            if (r13 != r15) goto L60
        L5e:
            r14 = 0
            goto L79
        L60:
            r2 = 0
        L61:
            if (r13 == r15) goto L5e
            int r5 = r12.f37359a
            if (r2 >= r5) goto L5e
            int[] r5 = r12.f37363e
            r5 = r5[r13]
            int r14 = r6.f37394b
            if (r5 != r14) goto L71
            r14 = 1
            goto L79
        L71:
            int[] r5 = r12.f37364f
            r13 = r5[r13]
            int r2 = r2 + 1
            r5 = 1
            goto L61
        L79:
            if (r14 == 0) goto L90
            t.a r2 = r11.f37371d
            float r2 = r2.c(r6)
            r5 = 0
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 >= 0) goto L90
            float r5 = r11.f37369b
            float r5 = -r5
            float r5 = r5 / r2
            int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r2 >= 0) goto L90
            r8 = r5
            r10 = r9
        L90:
            int r9 = r9 + 1
            r2 = 0
            r5 = 1
            goto L43
        L95:
            if (r10 <= r7) goto Lab
            t.b[] r2 = r0.f37380g
            r2 = r2[r10]
            t.g r5 = r2.f37368a
            r5.f37395c = r7
            r2.g(r6)
            t.g r5 = r2.f37368a
            r5.f37395c = r10
            r5.e(r0, r2)
            goto Lab
        Laa:
            r3 = 1
        Lab:
            r2 = 0
            goto L13
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t.C4425c.r(t.b):void");
    }

    public final void s() {
        for (int i7 = 0; i7 < this.k; i7++) {
            C4424b c4424b = this.f37380g[i7];
            if (c4424b != null) {
                ((L.d) this.f37384m.f9076b).b(c4424b);
            }
            this.f37380g[i7] = null;
        }
    }

    public final void t() {
        a2.f fVar;
        int i7 = 0;
        while (true) {
            fVar = this.f37384m;
            C4429g[] c4429gArr = (C4429g[]) fVar.f9078d;
            if (i7 >= c4429gArr.length) {
                break;
            }
            C4429g c4429g = c4429gArr[i7];
            if (c4429g != null) {
                c4429g.c();
            }
            i7++;
        }
        L.d dVar = (L.d) fVar.f9077c;
        C4429g[] c4429gArr2 = this.f37385n;
        int length = this.f37386o;
        dVar.getClass();
        if (length > c4429gArr2.length) {
            length = c4429gArr2.length;
        }
        for (int i9 = 0; i9 < length; i9++) {
            C4429g c4429g2 = c4429gArr2[i9];
            int i10 = dVar.f5002b;
            Object[] objArr = dVar.f5001a;
            if (i10 < objArr.length) {
                objArr[i10] = c4429g2;
                dVar.f5002b = i10 + 1;
            }
        }
        this.f37386o = 0;
        Arrays.fill((C4429g[]) fVar.f9078d, (Object) null);
        this.f37376c = 0;
        C4427e c4427e = this.f37377d;
        c4427e.f37390h = 0;
        c4427e.f37369b = 0.0f;
        this.j = 1;
        for (int i11 = 0; i11 < this.k; i11++) {
            C4424b c4424b = this.f37380g[i11];
        }
        s();
        this.k = 0;
        this.f37387p = new C4424b(fVar);
    }
}
