package g1;

import A0.u;
import R0.AbstractC0619b;
import y0.H;

/* JADX INFO: renamed from: g1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3501c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f32035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f32036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f32037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f32038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32040i;

    public C3501c(u uVar, u uVar2, boolean z3) throws H {
        this.f32038g = uVar;
        this.f32037f = uVar2;
        this.f32036e = z3;
        uVar2.y(12);
        this.f32032a = uVar2.r();
        uVar.y(12);
        this.f32040i = uVar.r();
        AbstractC0619b.c("first_chunk must be 1", uVar.d() == 1);
        this.f32033b = -1;
    }

    public final boolean a() {
        int i7 = this.f32033b + 1;
        this.f32033b = i7;
        if (i7 == this.f32032a) {
            return false;
        }
        boolean z3 = this.f32036e;
        u uVar = this.f32037f;
        this.f32035d = z3 ? uVar.s() : uVar.p();
        if (this.f32033b == this.f32039h) {
            u uVar2 = this.f32038g;
            this.f32034c = uVar2.r();
            uVar2.z(4);
            int i9 = this.f32040i - 1;
            this.f32040i = i9;
            this.f32039h = i9 > 0 ? uVar2.r() - 1 : -1;
        }
        return true;
    }
}
