package D2;

import c3.C1034b;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import n3.C4015c;

/* JADX INFO: loaded from: classes.dex */
public final class C implements h, com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f1235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f1236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1238d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B2.e f1239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f1240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile H2.p f1242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f1243i;
    public D j;

    public C(i iVar, k kVar) {
        this.f1236b = iVar;
        this.f1235a = kVar;
    }

    @Override // D2.h
    public final boolean a() {
        List list;
        ArrayList arrayListC;
        ArrayList arrayListA = this.f1236b.a();
        boolean z3 = false;
        if (arrayListA.isEmpty()) {
            return false;
        }
        i iVar = this.f1236b;
        C1034b c1034b = iVar.f1281c.f16575b;
        Class<?> cls = iVar.f1282d.getClass();
        Class cls2 = iVar.f1285g;
        Class cls3 = iVar.k;
        C4015c c4015c = (C4015c) c1034b.f11999h;
        X2.k kVar = (X2.k) ((AtomicReference) c4015c.f34895b).getAndSet(null);
        if (kVar == null) {
            kVar = new X2.k(cls, cls2, cls3);
        } else {
            kVar.f8304a = cls;
            kVar.f8305b = cls2;
            kVar.f8306c = cls3;
        }
        synchronized (((r.e) c4015c.f34896c)) {
            list = (List) ((r.e) c4015c.f34896c).getOrDefault(kVar, null);
        }
        ((AtomicReference) c4015c.f34895b).set(kVar);
        List list2 = list;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            H2.t tVar = (H2.t) c1034b.f11992a;
            synchronized (tVar) {
                arrayListC = tVar.f3770a.c(cls);
            }
            Iterator it = arrayListC.iterator();
            while (it.hasNext()) {
                for (Class cls4 : ((qc.c) c1034b.f11994c).q((Class) it.next(), cls2)) {
                    if (!((P2.c) c1034b.f11997f).b(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            C4015c c4015c2 = (C4015c) c1034b.f11999h;
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            synchronized (((r.e) c4015c2.f34896c)) {
                ((r.e) c4015c2.f34896c).put(new X2.k(cls, cls2, cls3), listUnmodifiableList);
            }
            list2 = arrayList;
        }
        if (list2.isEmpty()) {
            if (File.class.equals(this.f1236b.k)) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f1236b.f1282d.getClass() + " to " + this.f1236b.k);
        }
        while (true) {
            List list3 = this.f1240f;
            if (list3 != null && this.f1241g < list3.size()) {
                this.f1242h = null;
                while (!z3 && this.f1241g < this.f1240f.size()) {
                    List list4 = this.f1240f;
                    int i7 = this.f1241g;
                    this.f1241g = i7 + 1;
                    H2.q qVar = (H2.q) list4.get(i7);
                    File file = this.f1243i;
                    i iVar2 = this.f1236b;
                    this.f1242h = qVar.b(file, iVar2.f1283e, iVar2.f1284f, iVar2.f1287i);
                    if (this.f1242h != null && this.f1236b.c(this.f1242h.f3768c.b()) != null) {
                        this.f1242h.f3768c.c(this.f1236b.f1291o, this);
                        z3 = true;
                    }
                }
                return z3;
            }
            int i9 = this.f1238d + 1;
            this.f1238d = i9;
            if (i9 >= list2.size()) {
                int i10 = this.f1237c + 1;
                this.f1237c = i10;
                if (i10 >= arrayListA.size()) {
                    return false;
                }
                this.f1238d = 0;
            }
            B2.e eVar = (B2.e) arrayListA.get(this.f1237c);
            Class cls5 = (Class) list2.get(this.f1238d);
            B2.l lVarE = this.f1236b.e(cls5);
            i iVar3 = this.f1236b;
            this.j = new D(iVar3.f1281c.f16574a, eVar, iVar3.f1290n, iVar3.f1283e, iVar3.f1284f, lVarE, cls5, iVar3.f1287i);
            File fileH = iVar3.f1286h.a().h(this.j);
            this.f1243i = fileH;
            if (fileH != null) {
                this.f1239e = eVar;
                this.f1240f = this.f1236b.f1281c.f16575b.h(fileH);
                this.f1241g = 0;
            }
        }
    }

    @Override // D2.h
    public final void cancel() {
        H2.p pVar = this.f1242h;
        if (pVar != null) {
            pVar.f3768c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void l(Exception exc) {
        this.f1235a.b(this.j, exc, this.f1242h.f3768c, 4);
    }

    @Override // com.bumptech.glide.load.data.d
    public final void w0(Object obj) {
        this.f1235a.c(this.f1239e, obj, this.f1242h.f3768c, 4, this.j);
    }
}
