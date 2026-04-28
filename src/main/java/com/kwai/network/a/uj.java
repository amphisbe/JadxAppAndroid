package com.kwai.network.a;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.k2;
import com.kwai.network.a.qj;
import com.kwai.network.a.ri;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class uj extends xj<a> implements ri.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final ql f23404h;

    public static class a extends aj {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f23405f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f23406g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f23407h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f23408i;
        public int j;
        public int k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f23409l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f23410m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f23411n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f23412o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f23413p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public Integer f23414q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public TextUtils.TruncateAt f23415r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public List<kj> f23416s;
    }

    public uj(@NonNull qj.b<a> bVar) {
        super(bVar);
        this.f23404h = new ql(this.f23119c.f23131g.f22311b);
    }

    @Override // com.kwai.network.a.vi
    @Nullable
    public View a() {
        return this.f23404h;
    }

    @Override // com.kwai.network.a.qj
    public void b(@NonNull List<k2.a> list) {
        int i7 = this.f23119c.f23131g.f22310a;
        if (u8.a(list)) {
            for (k2.a aVar : list) {
                if (aVar != null && aVar.f22478a == i7) {
                    g2 g2Var = aVar.f22479b;
                    if (g2Var != null) {
                        qj.b<T> bVar = this.f23119c;
                        hj hjVar = bVar.f23131g;
                        bVar.f23126b = u8.a(hjVar.f22311b, bVar.f23132h, hjVar.f22312c, (a) bVar.f23125a, g2Var);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.kwai.network.a.qj
    public void f() {
        qj.b<T> bVar = this.f23119c;
        int i7 = bVar.f23131g.f22310a;
        a((a) bVar.f23125a);
        u8.b(this.f23404h);
        qj.b<T> bVar2 = this.f23119c;
        boolean z3 = bVar2.f23127c != null;
        boolean z7 = ((a) bVar2.f23125a).f23414q != null;
        boolean z10 = bVar2.f23133i.size() > 0;
        if (z3 || z7 || z10) {
            bl blVar = (bl) ((yk) this.f23119c.f23132h).a(bl.class);
            el elVar = (el) ((yk) this.f23119c.f23132h).a(el.class);
            ri riVar = new ri(this.f23119c.f23131g, blVar);
            if (z7) {
                riVar.f23200e = new oi(blVar, this.f23119c.f23131g, this);
            }
            if (z3) {
                qj.b<T> bVar3 = this.f23119c;
                riVar.f23199d = new ni(bVar3.f23127c, bVar3.f23131g, blVar, elVar);
            }
            if (z10) {
                Iterator<dj> it = this.f23119c.f23133i.iterator();
                while (it.hasNext()) {
                    oj ojVar = it.next().f21960a;
                    if (ojVar != null) {
                        riVar.a(new qi(ojVar, this.f23119c.f23131g, blVar, elVar));
                    }
                }
            }
            ql qlVar = this.f23404h;
            pi piVar = new pi(new si(qlVar));
            piVar.f23039g = riVar.f23197b;
            riVar.a(qlVar, piVar);
        }
    }

    @Override // com.kwai.network.a.xj
    @NonNull
    public View k() {
        return this.f23404h;
    }

    public final void a(int i7) {
        if (i7 > 1) {
            this.f23404h.setMaxLines(i7);
        } else {
            this.f23404h.setMaxLines(1);
            this.f23404h.setSingleLine(true);
        }
    }

    @Override // com.kwai.network.a.ri.c
    public void b(boolean z3) {
        a((a) this.f23119c.f23125a);
    }

    @Override // com.kwai.network.a.qj
    public void a(int i7, int i9) {
        this.f23404h.setMaxWidth(u8.b(i7, this.f23119c.f23130f.f22094h));
        this.f23404h.setMaxHeight(u8.b(i9, this.f23119c.f23130f.f22093g));
        a(((a) this.f23119c.f23125a).f23408i);
        this.f23404h.measure(0, 0);
        this.f23118b.f22859a = u8.a(this.f23119c.f23130f.f22092f, this.f23404h.getMeasuredWidth(), i7);
        this.f23118b.f22860b = u8.a(this.f23119c.f23130f.f22091e, this.f23404h.getMeasuredHeight(), i9);
        nj njVar = this.f23118b;
        njVar.f22859a = u8.b(njVar.f22859a, this.f23119c.f23130f.f22094h);
        nj njVar2 = this.f23118b;
        njVar2.f22860b = u8.b(njVar2.f22860b, this.f23119c.f23130f.f22093g);
    }

    @Override // com.kwai.network.a.ri.c
    public void a(boolean z3) {
        if (z3) {
            T t10 = this.f23119c.f23126b;
            if (t10 != 0) {
                a((a) t10);
                return;
            }
            return;
        }
        Integer num = ((a) this.f23119c.f23125a).f23414q;
        if (num != null) {
            this.f23404h.setTextColor(num.intValue());
        }
    }

    @Override // com.kwai.network.a.qj
    public boolean a(@NonNull String str, @Nullable List<Integer> list, @Nullable g2 g2Var) {
        if (!a(list)) {
            return false;
        }
        qj.b<T> bVar = this.f23119c;
        hj hjVar = bVar.f23131g;
        a aVarA = u8.a(hjVar.f22311b, bVar.f23132h, hjVar.f22312c, (a) bVar.f23125a, g2Var);
        if (aVarA == null) {
            return false;
        }
        a(aVarA);
        this.f23119c.f23125a = aVarA;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(@androidx.annotation.NonNull com.kwai.network.a.uj.a r10) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.uj.a(com.kwai.network.a.uj$a):void");
    }
}
