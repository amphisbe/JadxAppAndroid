package l;

import n.n1;

/* JADX INFO: loaded from: classes.dex */
public final class k extends P4.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f34096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f34099f;

    public k(l lVar) {
        this.f34096c = 0;
        this.f34099f = lVar;
        this.f34097d = false;
        this.f34098e = 0;
    }

    @Override // P4.f, M.InterfaceC0583p0
    public void a() {
        switch (this.f34096c) {
            case 1:
                this.f34097d = true;
                break;
        }
    }

    @Override // P4.f, M.InterfaceC0583p0
    public final void b() {
        switch (this.f34096c) {
            case 0:
                if (!this.f34097d) {
                    this.f34097d = true;
                    P4.f fVar = ((l) this.f34099f).f34103d;
                    if (fVar != null) {
                        fVar.b();
                    }
                    break;
                }
                break;
            default:
                ((n1) this.f34099f).f34780a.setVisibility(0);
                break;
        }
    }

    @Override // M.InterfaceC0583p0
    public final void c() {
        switch (this.f34096c) {
            case 0:
                int i7 = this.f34098e + 1;
                this.f34098e = i7;
                l lVar = (l) this.f34099f;
                if (i7 == lVar.f34100a.size()) {
                    P4.f fVar = lVar.f34103d;
                    if (fVar != null) {
                        fVar.c();
                    }
                    this.f34098e = 0;
                    this.f34097d = false;
                    lVar.f34104e = false;
                }
                break;
            default:
                if (!this.f34097d) {
                    ((n1) this.f34099f).f34780a.setVisibility(this.f34098e);
                }
                break;
        }
    }

    public k(n1 n1Var, int i7) {
        this.f34096c = 1;
        this.f34099f = n1Var;
        this.f34098e = i7;
        this.f34097d = false;
    }
}
