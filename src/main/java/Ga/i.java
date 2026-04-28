package Ga;

import A0.x;
import Da.C0378a;
import H0.v;
import Ja.AbstractC0498e;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.C0497d;
import Ja.q;
import Ja.u;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends AbstractC0507n {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i f3370m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0378a f3371n = new C0378a(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0498e f3372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f3377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f3378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f3380i;
    public int j;
    public byte k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3381l;

    static {
        i iVar = new i();
        f3370m = iVar;
        iVar.f3374c = 1;
        iVar.f3375d = 0;
        iVar.f3376e = "";
        iVar.f3377f = h.NONE;
        iVar.f3378g = Collections.emptyList();
        iVar.f3380i = Collections.emptyList();
    }

    public i() {
        this.f3379h = -1;
        this.j = -1;
        this.k = (byte) -1;
        this.f3381l = -1;
        this.f3372a = AbstractC0498e.f4544a;
    }

    @Override // Ja.AbstractC0495b
    public final int a() {
        AbstractC0498e uVar;
        int i7 = this.f3381l;
        if (i7 != -1) {
            return i7;
        }
        int iB = (this.f3373b & 1) == 1 ? x.b(1, this.f3374c) : 0;
        if ((this.f3373b & 2) == 2) {
            iB += x.b(2, this.f3375d);
        }
        if ((this.f3373b & 8) == 8) {
            iB += x.a(3, this.f3377f.f3369a);
        }
        int iC = 0;
        for (int i9 = 0; i9 < this.f3378g.size(); i9++) {
            iC += x.c(((Integer) this.f3378g.get(i9)).intValue());
        }
        int iC2 = iB + iC;
        if (!this.f3378g.isEmpty()) {
            iC2 = iC2 + 1 + x.c(iC);
        }
        this.f3379h = iC;
        int iC3 = 0;
        for (int i10 = 0; i10 < this.f3380i.size(); i10++) {
            iC3 += x.c(((Integer) this.f3380i.get(i10)).intValue());
        }
        int size = iC2 + iC3;
        if (!this.f3380i.isEmpty()) {
            size = size + 1 + x.c(iC3);
        }
        this.j = iC3;
        if ((this.f3373b & 4) == 4) {
            Object obj = this.f3376e;
            if (obj instanceof String) {
                try {
                    uVar = new u(((String) obj).getBytes("UTF-8"));
                    this.f3376e = uVar;
                } catch (UnsupportedEncodingException e2) {
                    throw new RuntimeException("UTF-8 not supported?", e2);
                }
            } else {
                uVar = (AbstractC0498e) obj;
            }
            size += uVar.size() + x.h(uVar.size()) + x.j(6);
        }
        int size2 = this.f3372a.size() + size;
        this.f3381l = size2;
        return size2;
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i b() {
        return g.f();
    }

    @Override // Ja.AbstractC0495b
    public final AbstractC0502i c() {
        g gVarF = g.f();
        gVarF.g(this);
        return gVarF;
    }

    @Override // Ja.AbstractC0495b
    public final void d(x xVar) throws IOException {
        AbstractC0498e uVar;
        a();
        if ((this.f3373b & 1) == 1) {
            xVar.s(1, this.f3374c);
        }
        if ((this.f3373b & 2) == 2) {
            xVar.s(2, this.f3375d);
        }
        if ((this.f3373b & 8) == 8) {
            xVar.r(3, this.f3377f.f3369a);
        }
        if (this.f3378g.size() > 0) {
            xVar.B(34);
            xVar.B(this.f3379h);
        }
        for (int i7 = 0; i7 < this.f3378g.size(); i7++) {
            xVar.t(((Integer) this.f3378g.get(i7)).intValue());
        }
        if (this.f3380i.size() > 0) {
            xVar.B(42);
            xVar.B(this.j);
        }
        for (int i9 = 0; i9 < this.f3380i.size(); i9++) {
            xVar.t(((Integer) this.f3380i.get(i9)).intValue());
        }
        if ((this.f3373b & 4) == 4) {
            Object obj = this.f3376e;
            if (obj instanceof String) {
                try {
                    uVar = new u(((String) obj).getBytes("UTF-8"));
                    this.f3376e = uVar;
                } catch (UnsupportedEncodingException e2) {
                    throw new RuntimeException("UTF-8 not supported?", e2);
                }
            } else {
                uVar = (AbstractC0498e) obj;
            }
            xVar.D(6, 2);
            xVar.B(uVar.size());
            xVar.x(uVar);
        }
        xVar.x(this.f3372a);
    }

    @Override // Ja.v
    public final boolean isInitialized() {
        byte b8 = this.k;
        if (b8 == 1) {
            return true;
        }
        if (b8 == 0) {
            return false;
        }
        this.k = (byte) 1;
        return true;
    }

    public i(v vVar) {
        h hVar;
        this.f3379h = -1;
        this.j = -1;
        this.k = (byte) -1;
        this.f3381l = -1;
        this.f3374c = 1;
        boolean z3 = false;
        this.f3375d = 0;
        this.f3376e = "";
        h hVar2 = h.NONE;
        this.f3377f = hVar2;
        this.f3378g = Collections.emptyList();
        this.f3380i = Collections.emptyList();
        C0497d c0497d = new C0497d();
        x xVarN = x.n(c0497d, 1);
        int i7 = 0;
        while (!z3) {
            try {
                try {
                    int iQ = vVar.q();
                    if (iQ != 0) {
                        if (iQ == 8) {
                            this.f3373b |= 1;
                            this.f3374c = vVar.n();
                        } else if (iQ == 16) {
                            this.f3373b |= 2;
                            this.f3375d = vVar.n();
                        } else if (iQ == 24) {
                            int iN = vVar.n();
                            if (iN == 0) {
                                hVar = hVar2;
                            } else if (iN != 1) {
                                hVar = iN != 2 ? null : h.DESC_TO_CLASS_ID;
                            } else {
                                hVar = h.INTERNAL_TO_CLASS_ID;
                            }
                            if (hVar == null) {
                                xVarN.B(iQ);
                                xVarN.B(iN);
                            } else {
                                this.f3373b |= 8;
                                this.f3377f = hVar;
                            }
                        } else if (iQ == 32) {
                            if ((i7 & 16) != 16) {
                                this.f3378g = new ArrayList();
                                i7 |= 16;
                            }
                            this.f3378g.add(Integer.valueOf(vVar.n()));
                        } else if (iQ == 34) {
                            int iG = vVar.g(vVar.n());
                            if ((i7 & 16) != 16 && vVar.d() > 0) {
                                this.f3378g = new ArrayList();
                                i7 |= 16;
                            }
                            while (vVar.d() > 0) {
                                this.f3378g.add(Integer.valueOf(vVar.n()));
                            }
                            vVar.f(iG);
                        } else if (iQ == 40) {
                            if ((i7 & 32) != 32) {
                                this.f3380i = new ArrayList();
                                i7 |= 32;
                            }
                            this.f3380i.add(Integer.valueOf(vVar.n()));
                        } else if (iQ == 42) {
                            int iG2 = vVar.g(vVar.n());
                            if ((i7 & 32) != 32 && vVar.d() > 0) {
                                this.f3380i = new ArrayList();
                                i7 |= 32;
                            }
                            while (vVar.d() > 0) {
                                this.f3380i.add(Integer.valueOf(vVar.n()));
                            }
                            vVar.f(iG2);
                        } else if (iQ != 50) {
                            if (!vVar.t(iQ, xVarN)) {
                            }
                        } else {
                            u uVarH = vVar.h();
                            this.f3373b |= 4;
                            this.f3376e = uVarH;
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
                if ((i7 & 16) == 16) {
                    this.f3378g = Collections.unmodifiableList(this.f3378g);
                }
                if ((i7 & 32) == 32) {
                    this.f3380i = Collections.unmodifiableList(this.f3380i);
                }
                try {
                    xVarN.l();
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f3372a = c0497d.h();
                    throw th2;
                }
                this.f3372a = c0497d.h();
                throw th;
            }
        }
        if ((i7 & 16) == 16) {
            this.f3378g = Collections.unmodifiableList(this.f3378g);
        }
        if ((i7 & 32) == 32) {
            this.f3380i = Collections.unmodifiableList(this.f3380i);
        }
        try {
            xVarN.l();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f3372a = c0497d.h();
            throw th3;
        }
        this.f3372a = c0497d.h();
    }

    public i(g gVar) {
        this.f3379h = -1;
        this.j = -1;
        this.k = (byte) -1;
        this.f3381l = -1;
        this.f3372a = gVar.f4552a;
    }
}
