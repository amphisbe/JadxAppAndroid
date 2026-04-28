package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class mo<T> implements so {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Map<Integer, ln> f22754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final List<wl> f22755b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final uo f22756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ul f22757d;

    public mo(@NonNull ul ulVar, @NonNull Map<Integer, ln> map, @NonNull T t10) {
        this.f22757d = ulVar;
        this.f22754a = map;
        uo uoVar = new uo(t10);
        this.f22756c = uoVar;
        a(uoVar.a());
    }

    public void a(j0[] j0VarArr) {
        wl cmVar;
        List<wl> list;
        c();
        this.f22755b.clear();
        if (j0VarArr == null || j0VarArr.length <= 0) {
            return;
        }
        for (j0 j0Var : j0VarArr) {
            if (j0Var != null) {
                u1 u1Var = j0Var.f22388a;
                if (u1Var != null) {
                    list = this.f22755b;
                    cmVar = new jm(this.f22757d, this.f22754a, u1Var);
                } else {
                    t1 t1Var = j0Var.f22389b;
                    if (t1Var != null) {
                        list = this.f22755b;
                        cmVar = new im(this.f22757d, t1Var);
                    } else if (j0Var.f22404s != null) {
                        t1 t1Var2 = new t1();
                        t1Var2.f23282b = j0Var.f22404s;
                        list = this.f22755b;
                        cmVar = new im(this.f22757d, t1Var2);
                    } else {
                        c2 c2Var = j0Var.f22390c;
                        if (c2Var != null) {
                            list = this.f22755b;
                            cmVar = new nm(this.f22757d, this.f22754a, c2Var);
                        } else {
                            z1 z1Var = j0Var.f22391d;
                            if (z1Var != null) {
                                list = this.f22755b;
                                cmVar = new km(this.f22757d, z1Var);
                            } else {
                                w0 w0Var = j0Var.f22396i;
                                if (w0Var != null) {
                                    list = this.f22755b;
                                    cmVar = new am(this.f22757d, w0Var);
                                } else {
                                    x0 x0Var = j0Var.f22394g;
                                    if (x0Var != null) {
                                        list = this.f22755b;
                                        cmVar = new bm(this.f22757d, x0Var);
                                    } else {
                                        x1 x1Var = j0Var.f22395h;
                                        if (x1Var != null) {
                                            list = this.f22755b;
                                            cmVar = new em(this.f22757d, x1Var);
                                        } else {
                                            q0 q0Var = j0Var.f22393f;
                                            if (q0Var != null) {
                                                list = this.f22755b;
                                                cmVar = new dm(this.f22757d, q0.class, q0Var);
                                            } else {
                                                p0 p0Var = j0Var.f22397l;
                                                if (p0Var != null) {
                                                    list = this.f22755b;
                                                    cmVar = new dm(this.f22757d, p0.class, p0Var);
                                                } else {
                                                    s0 s0Var = j0Var.f22392e;
                                                    if (s0Var != null) {
                                                        list = this.f22755b;
                                                        cmVar = new dm(this.f22757d, s0.class, s0Var);
                                                    } else {
                                                        a2 a2Var = j0Var.k;
                                                        if (a2Var != null) {
                                                            list = this.f22755b;
                                                            cmVar = new lm(this.f22757d, a2Var);
                                                        } else {
                                                            p1 p1Var = j0Var.j;
                                                            if (p1Var != null) {
                                                                list = this.f22755b;
                                                                cmVar = new gm(this.f22757d, p1Var);
                                                            } else {
                                                                m0 m0Var = j0Var.f22399n;
                                                                if (m0Var != null) {
                                                                    list = this.f22755b;
                                                                    cmVar = new yl(this.f22757d, m0Var);
                                                                } else {
                                                                    b2 b2Var = j0Var.f22398m;
                                                                    if (b2Var != null) {
                                                                        list = this.f22755b;
                                                                        cmVar = new mm(this.f22757d, b2Var);
                                                                    } else {
                                                                        g1 g1Var = j0Var.f22400o;
                                                                        if (g1Var != null) {
                                                                            list = this.f22755b;
                                                                            cmVar = new fm(this.f22757d, this.f22754a, g1Var);
                                                                        } else {
                                                                            r0 r0Var = j0Var.f22401p;
                                                                            if (r0Var != null) {
                                                                                list = this.f22755b;
                                                                                cmVar = new zl(this.f22757d, this.f22754a, r0Var);
                                                                            } else {
                                                                                s1 s1Var = j0Var.f22402q;
                                                                                if (s1Var != null) {
                                                                                    list = this.f22755b;
                                                                                    cmVar = new hm(this.f22757d, s1Var);
                                                                                } else {
                                                                                    a1 a1Var = j0Var.f22403r;
                                                                                    if (a1Var != null) {
                                                                                        List<wl> list2 = this.f22755b;
                                                                                        cmVar = new cm(this.f22757d, a1Var);
                                                                                        list = list2;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                list.add(cmVar);
            }
        }
    }

    public void c() {
        Iterator<wl> it = this.f22755b.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public void d() {
        Iterator<wl> it = this.f22755b.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public int e() {
        Object obj = this.f22756c.f23438a;
        if (obj instanceof c1) {
            return ((c1) obj).f21852a;
        }
        if (obj instanceof r1) {
            return ((r1) obj).f23160a;
        }
        if (obj instanceof d1) {
            return ((d1) obj).f21896a;
        }
        if (obj instanceof v0) {
            return ((v0) obj).f23443a;
        }
        if (obj instanceof y0) {
            return ((y0) obj).f23719a;
        }
        return 0;
    }
}
