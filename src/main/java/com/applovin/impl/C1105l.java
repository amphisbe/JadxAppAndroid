package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1105l extends k2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1107m f14231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C1109n f14232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final v7 f14233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f14234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f14235i;
    private final List j;
    private final List k;

    /* JADX INFO: renamed from: com.applovin.impl.l$a */
    public enum a {
        INFO,
        BIDDERS,
        WATERFALL,
        COUNT
    }

    /* JADX INFO: renamed from: com.applovin.impl.l$b */
    public class b extends o3 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final v7 f14241p;

        public b(v7 v7Var, String str, boolean z3) {
            super(v7Var.b().d(), C1105l.this.f14214a);
            this.f14241p = v7Var;
            this.f14130c = StringUtils.createSpannedString(v7Var.b().a(), -16777216, 18, 1);
            this.f14131d = !TextUtils.isEmpty(str) ? new SpannedString(str) : null;
            this.f14129b = z3;
        }

        @Override // com.applovin.impl.j2
        public int g() {
            return -12303292;
        }

        @Override // com.applovin.impl.o3, com.applovin.impl.j2
        public boolean o() {
            return this.f14129b;
        }

        public v7 v() {
            return this.f14241p;
        }
    }

    public C1105l(C1107m c1107m, C1109n c1109n, v7 v7Var, Context context) {
        super(context);
        this.f14231e = c1107m;
        this.f14233g = v7Var;
        this.f14232f = c1109n != null ? c1109n : c1107m.f();
        this.f14234h = c1109n != null ? c1109n.c() : c1107m.d();
        this.f14235i = h();
        this.j = e();
        this.k = l();
        notifyDataSetChanged();
    }

    private j2 f() {
        return j2.a().d("AB Test Experiment Name").c(j().b()).a();
    }

    private j2 g() {
        return j2.a().d("ID").c(this.f14231e.c()).a();
    }

    private List h() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(g());
        arrayList.add(d());
        if (this.f14232f.b() != null) {
            arrayList.add(f());
        }
        if (this.f14233g != null) {
            arrayList.add(i());
        }
        return arrayList;
    }

    private j2 i() {
        return j2.a().d("Selected Network").c(this.f14233g.b().a()).a();
    }

    private List l() {
        v7 v7Var = this.f14233g;
        if (v7Var != null && v7Var.d()) {
            return new ArrayList();
        }
        List<v7> listE = this.f14232f.e();
        ArrayList arrayList = new ArrayList(listE.size());
        for (v7 v7Var2 : listE) {
            v7 v7Var3 = this.f14233g;
            if (v7Var3 == null || v7Var3.b().c().equals(v7Var2.b().c())) {
                arrayList.add(new b(v7Var2, null, this.f14233g == null));
                for (p3 p3Var : v7Var2.c()) {
                    arrayList.add(j2.a().d(p3Var.a()).c(p3Var.b()).b(true).a());
                }
            }
        }
        return arrayList;
    }

    @Override // com.applovin.impl.k2
    public int b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.k2
    public List c(int i7) {
        return i7 == a.INFO.ordinal() ? this.f14235i : i7 == a.BIDDERS.ordinal() ? this.j : this.k;
    }

    @Override // com.applovin.impl.k2
    public int d(int i7) {
        return i7 == a.INFO.ordinal() ? this.f14235i.size() : i7 == a.BIDDERS.ordinal() ? this.j.size() : this.k.size();
    }

    @Override // com.applovin.impl.k2
    public j2 e(int i7) {
        return i7 == a.INFO.ordinal() ? new j4("INFO") : i7 == a.BIDDERS.ordinal() ? new j4("BIDDERS") : new j4("WATERFALL");
    }

    public C1109n j() {
        return this.f14232f;
    }

    public String k() {
        return this.f14234h;
    }

    private j2 d() {
        return j2.a().d("Ad Format").c(this.f14231e.b()).a();
    }

    private List e() {
        v7 v7Var = this.f14233g;
        if (v7Var != null && !v7Var.d()) {
            return new ArrayList();
        }
        List<v7> listA = this.f14232f.a();
        ArrayList arrayList = new ArrayList(listA.size());
        for (v7 v7Var2 : listA) {
            v7 v7Var3 = this.f14233g;
            if (v7Var3 == null || v7Var3.b().c().equals(v7Var2.b().c())) {
                arrayList.add(new b(v7Var2, v7Var2.a() != null ? v7Var2.a().a() : "", this.f14233g == null));
            }
        }
        return arrayList;
    }
}
