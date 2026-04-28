package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class jm extends xl<u1> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Map<Integer, ln> f22457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final List<io> f22458d;

    public jm(@NonNull ul ulVar, @NonNull Map<Integer, ln> map, @NonNull u1 u1Var) {
        super(ulVar, u1Var);
        this.f22458d = new ArrayList();
        this.f22457c = map;
        a(ulVar, map);
    }

    @Override // com.kwai.network.a.wl
    public boolean a() {
        for (int i7 = 0; i7 < this.f22458d.size(); i7++) {
            this.f22458d.get(i7).a();
        }
        return true;
    }

    @Override // com.kwai.network.a.wl
    public void b() {
        for (int i7 = 0; i7 < this.f22458d.size(); i7++) {
            this.f22458d.get(i7).b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(@NonNull ul ulVar, @NonNull Map<Integer, ln> map) {
        v1[] v1VarArr = ((u1) this.f23714b).f23359a;
        if (v1VarArr == null || v1VarArr.length <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        for (v1 v1Var : ((u1) this.f23714b).f23359a) {
            if (v1Var != null) {
                e2 e2Var = v1Var.f23446a;
                if (e2Var != null) {
                    arrayList.add(e2Var);
                } else {
                    w1 w1Var = v1Var.f23448c;
                    if (w1Var != null) {
                        arrayList2.add(w1Var);
                    } else {
                        q1 q1Var = v1Var.f23447b;
                        if (q1Var != null) {
                            arrayList3.add(q1Var);
                        } else {
                            e1 e1Var = v1Var.f23449d;
                            if (e1Var != null) {
                                arrayList4.add(e1Var);
                            } else {
                                h1 h1Var = v1Var.f23451f;
                                if (h1Var != null) {
                                    arrayList5.add(h1Var);
                                } else {
                                    o1 o1Var = v1Var.f23450e;
                                    if (o1Var != null) {
                                        arrayList6.add(o1Var);
                                    } else {
                                        j1 j1Var = v1Var.f23452g;
                                        if (j1Var != null) {
                                            arrayList7.add(j1Var);
                                        } else {
                                            n0 n0Var = v1Var.f23453h;
                                            if (n0Var != null) {
                                                arrayList8.add(n0Var);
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
        if (arrayList.size() > 0) {
            lo loVar = new lo(this.f23713a, map);
            loVar.f22666d = arrayList;
            this.f22458d.add(loVar);
        }
        if (arrayList2.size() > 0) {
            jo joVar = new jo(this.f23713a, this.f22457c);
            joVar.f22459d = arrayList2;
            this.f22458d.add(joVar);
        }
        if (arrayList3.size() > 0) {
            ho hoVar = new ho(this.f23713a, this.f22457c);
            hoVar.f22319d = arrayList3;
            this.f22458d.add(hoVar);
        }
        if (arrayList4.size() > 0) {
            co coVar = new co(ulVar, map);
            coVar.f21893d = arrayList4;
            this.f22458d.add(coVar);
        }
        if (arrayList5.size() > 0) {
            Cdo cdo = new Cdo(ulVar, map);
            cdo.f21964d = arrayList5;
            this.f22458d.add(cdo);
        }
        if (arrayList6.size() > 0) {
            fo foVar = new fo(ulVar, map);
            foVar.f22099d = arrayList6;
            this.f22458d.add(foVar);
        }
        if (arrayList7.size() > 0) {
            eo eoVar = new eo(ulVar, map);
            eoVar.f22030d = arrayList7;
            this.f22458d.add(eoVar);
        }
        if (arrayList8.size() > 0) {
            bo boVar = new bo(this.f23713a, map);
            boVar.f21839d = arrayList8;
            this.f22458d.add(boVar);
        }
    }
}
