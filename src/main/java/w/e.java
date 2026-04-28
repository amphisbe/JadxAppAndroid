package w;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f38411d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f38413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f38414g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f38408a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f38409b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f38410c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38412e = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f38415h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f38416i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f38417l = new ArrayList();

    public e(n nVar) {
        this.f38411d = nVar;
    }

    @Override // w.d
    public final void a(d dVar) {
        ArrayList<e> arrayList = this.f38417l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((e) it.next()).j) {
                return;
            }
        }
        this.f38410c = true;
        n nVar = this.f38408a;
        if (nVar != null) {
            nVar.a(this);
        }
        if (this.f38409b) {
            this.f38411d.a(this);
            return;
        }
        e eVar = null;
        int i7 = 0;
        for (e eVar2 : arrayList) {
            if (!(eVar2 instanceof f)) {
                i7++;
                eVar = eVar2;
            }
        }
        if (eVar != null && i7 == 1 && eVar.j) {
            f fVar = this.f38416i;
            if (fVar != null) {
                if (!fVar.j) {
                    return;
                } else {
                    this.f38413f = this.f38415h * fVar.f38414g;
                }
            }
            d(eVar.f38414g + this.f38413f);
        }
        n nVar2 = this.f38408a;
        if (nVar2 != null) {
            nVar2.a(this);
        }
    }

    public final void b(n nVar) {
        this.k.add(nVar);
        if (this.j) {
            nVar.a(nVar);
        }
    }

    public final void c() {
        this.f38417l.clear();
        this.k.clear();
        this.j = false;
        this.f38414g = 0;
        this.f38410c = false;
        this.f38409b = false;
    }

    public void d(int i7) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.f38414g = i7;
        for (d dVar : this.k) {
            dVar.a(dVar);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f38411d.f38430b.f37962h0);
        sb2.append(":");
        switch (this.f38412e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb2.append(str);
        sb2.append("(");
        sb2.append(this.j ? Integer.valueOf(this.f38414g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f38417l.size());
        sb2.append(":d=");
        sb2.append(this.k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
