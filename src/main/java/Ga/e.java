package Ga;

import A0.x;
import Da.C0378a;
import H0.v;
import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.C0497d;
import Ja.C0500g;
import Ja.q;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends AbstractC0507n {
    public static final e j;
    public static final C0378a k = new C0378a(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f3346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f3348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f3349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f3350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f3351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f3352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f3353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3354i;

    static {
        e eVar = new e();
        j = eVar;
        eVar.f3348c = b.f3324g;
        c cVar = c.f3332g;
        eVar.f3349d = cVar;
        eVar.f3350e = cVar;
        eVar.f3351f = cVar;
        eVar.f3352g = cVar;
    }

    public e() {
        this.f3353h = (byte) -1;
        this.f3354i = -1;
        this.f3346a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        int i7 = this.f3354i;
        if (i7 != -1) {
            return i7;
        }
        int iE = (this.f3347b & 1) == 1 ? x.e(1, this.f3348c) : 0;
        if ((this.f3347b & 2) == 2) {
            iE += x.e(2, this.f3349d);
        }
        if ((this.f3347b & 4) == 4) {
            iE += x.e(3, this.f3350e);
        }
        if ((this.f3347b & 8) == 8) {
            iE += x.e(4, this.f3351f);
        }
        if ((this.f3347b & 16) == 16) {
            iE += x.e(5, this.f3352g);
        }
        int size = this.f3346a.size() + iE;
        this.f3354i = size;
        return size;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return d.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        d dVarF = d.f();
        dVarF.g(this);
        return dVarF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(x xVar) throws IOException {
        a();
        if ((this.f3347b & 1) == 1) {
            xVar.u(1, this.f3348c);
        }
        if ((this.f3347b & 2) == 2) {
            xVar.u(2, this.f3349d);
        }
        if ((this.f3347b & 4) == 4) {
            xVar.u(3, this.f3350e);
        }
        if ((this.f3347b & 8) == 8) {
            xVar.u(4, this.f3351f);
        }
        if ((this.f3347b & 16) == 16) {
            xVar.u(5, this.f3352g);
        }
        xVar.x(this.f3346a);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.f3353h;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        this.f3353h = (byte) 1;
        return true;
    }

    public e(v vVar, C0500g c0500g) {
        this.f3353h = (byte) -1;
        this.f3354i = -1;
        this.f3348c = b.f3324g;
        c cVar = c.f3332g;
        this.f3349d = cVar;
        this.f3350e = cVar;
        this.f3351f = cVar;
        this.f3352g = cVar;
        C0497d c0497d = new C0497d();
        x xVarN = x.n(c0497d, 1);
        boolean z3 = false;
        while (!z3) {
            try {
                try {
                    int iQ = vVar.q();
                    if (iQ != 0) {
                        a aVarG = null;
                        if (iQ == 10) {
                            if ((this.f3347b & 1) == 1) {
                                b bVar = this.f3348c;
                                bVar.getClass();
                                aVarG = new a(0);
                                aVarG.g(bVar);
                            }
                            b bVar2 = (b) vVar.j(b.f3325h, c0500g);
                            this.f3348c = bVar2;
                            if (aVarG != null) {
                                aVarG.g(bVar2);
                                this.f3348c = aVarG.e();
                            }
                            this.f3347b |= 1;
                        } else if (iQ == 18) {
                            if ((this.f3347b & 2) == 2) {
                                c cVar2 = this.f3349d;
                                cVar2.getClass();
                                aVarG = c.g(cVar2);
                            }
                            c cVar3 = (c) vVar.j(c.f3333h, c0500g);
                            this.f3349d = cVar3;
                            if (aVarG != null) {
                                aVarG.h(cVar3);
                                this.f3349d = aVarG.f();
                            }
                            this.f3347b |= 2;
                        } else if (iQ == 26) {
                            if ((this.f3347b & 4) == 4) {
                                c cVar4 = this.f3350e;
                                cVar4.getClass();
                                aVarG = c.g(cVar4);
                            }
                            c cVar5 = (c) vVar.j(c.f3333h, c0500g);
                            this.f3350e = cVar5;
                            if (aVarG != null) {
                                aVarG.h(cVar5);
                                this.f3350e = aVarG.f();
                            }
                            this.f3347b |= 4;
                        } else if (iQ == 34) {
                            if ((this.f3347b & 8) == 8) {
                                c cVar6 = this.f3351f;
                                cVar6.getClass();
                                aVarG = c.g(cVar6);
                            }
                            c cVar7 = (c) vVar.j(c.f3333h, c0500g);
                            this.f3351f = cVar7;
                            if (aVarG != null) {
                                aVarG.h(cVar7);
                                this.f3351f = aVarG.f();
                            }
                            this.f3347b |= 8;
                        } else if (iQ != 42) {
                            if (!vVar.t(iQ, xVarN)) {
                            }
                        } else {
                            if ((this.f3347b & 16) == 16) {
                                c cVar8 = this.f3352g;
                                cVar8.getClass();
                                aVarG = c.g(cVar8);
                            }
                            c cVar9 = (c) vVar.j(c.f3333h, c0500g);
                            this.f3352g = cVar9;
                            if (aVarG != null) {
                                aVarG.h(cVar9);
                                this.f3352g = aVarG.f();
                            }
                            this.f3347b |= 16;
                        }
                    }
                    z3 = true;
                } catch (q e2) {
                    e2.f4565a = this;
                    throw e2;
                } catch (IOException e10) {
                    q qVar = new q(e10.getMessage());
                    qVar.f4565a = this;
                    throw qVar;
                }
            } catch (Throwable th) {
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f3346a = c0497d.h();
                    throw th2;
                }
                this.f3346a = c0497d.h();
                throw th;
            }
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f3346a = c0497d.h();
            throw th3;
        }
        this.f3346a = c0497d.h();
    }

    public e(d dVar) {
        this.f3353h = (byte) -1;
        this.f3354i = -1;
        this.f3346a = dVar.f4552a;
    }
}
