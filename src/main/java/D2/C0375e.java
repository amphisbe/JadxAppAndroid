package D2;

import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: D2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0375e implements h, com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f1268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f1269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0377g f1270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1271d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B2.e f1272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f1273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile H2.p f1275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f1276i;

    public C0375e(List list, i iVar, InterfaceC0377g interfaceC0377g) {
        this.f1268a = list;
        this.f1269b = iVar;
        this.f1270c = interfaceC0377g;
    }

    @Override // D2.h
    public final boolean a() {
        while (true) {
            List list = this.f1273f;
            boolean z3 = false;
            if (list != null && this.f1274g < list.size()) {
                this.f1275h = null;
                while (!z3 && this.f1274g < this.f1273f.size()) {
                    List list2 = this.f1273f;
                    int i7 = this.f1274g;
                    this.f1274g = i7 + 1;
                    H2.q qVar = (H2.q) list2.get(i7);
                    File file = this.f1276i;
                    i iVar = this.f1269b;
                    this.f1275h = qVar.b(file, iVar.f1283e, iVar.f1284f, iVar.f1287i);
                    if (this.f1275h != null && this.f1269b.c(this.f1275h.f3768c.b()) != null) {
                        this.f1275h.f3768c.c(this.f1269b.f1291o, this);
                        z3 = true;
                    }
                }
                return z3;
            }
            int i9 = this.f1271d + 1;
            this.f1271d = i9;
            if (i9 >= this.f1268a.size()) {
                return false;
            }
            B2.e eVar = (B2.e) this.f1268a.get(this.f1271d);
            i iVar2 = this.f1269b;
            File fileH = iVar2.f1286h.a().h(new C0376f(eVar, iVar2.f1290n));
            this.f1276i = fileH;
            if (fileH != null) {
                this.f1272e = eVar;
                this.f1273f = this.f1269b.f1281c.f16575b.h(fileH);
                this.f1274g = 0;
            }
        }
    }

    @Override // D2.h
    public final void cancel() {
        H2.p pVar = this.f1275h;
        if (pVar != null) {
            pVar.f3768c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void l(Exception exc) {
        this.f1270c.b(this.f1272e, exc, this.f1275h.f3768c, 3);
    }

    @Override // com.bumptech.glide.load.data.d
    public final void w0(Object obj) {
        this.f1270c.c(this.f1272e, obj, this.f1275h.f3768c, 3, this.f1272e);
    }
}
