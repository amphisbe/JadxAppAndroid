package Ga;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import Ja.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends AbstractC0502i implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f3362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f3363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f3364h;

    public static g f() {
        g gVar = new g();
        gVar.f3359c = 1;
        gVar.f3361e = "";
        gVar.f3362f = h.NONE;
        gVar.f3363g = Collections.emptyList();
        gVar.f3364h = Collections.emptyList();
        return gVar;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        i iVarE = e();
        if (iVarE.isInitialized()) {
            return iVarE;
        }
        throw new A0.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    @Override // Ja.AbstractC0502i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Ja.AbstractC0502i b(H0.v r2, Ja.C0500g r3) throws java.lang.Throwable {
        /*
            r1 = this;
            r3 = 0
            Da.a r0 = Ga.i.f3371n     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r0.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Ga.i r0 = new Ga.i     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.g(r0)
            return r1
        Lf:
            r2 = move-exception
            goto L19
        L11:
            r2 = move-exception
            Ja.b r0 = r2.f4565a     // Catch: java.lang.Throwable -> Lf
            Ga.i r0 = (Ga.i) r0     // Catch: java.lang.Throwable -> Lf
            throw r2     // Catch: java.lang.Throwable -> L17
        L17:
            r2 = move-exception
            r3 = r0
        L19:
            if (r3 == 0) goto L1e
            r1.g(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Ga.g.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((i) abstractC0507n);
        return this;
    }

    public final Object clone() {
        g gVarF = f();
        gVarF.g(e());
        return gVarF;
    }

    public final i e() {
        i iVar = new i(this);
        int i7 = this.f3358b;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        iVar.f3374c = this.f3359c;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        iVar.f3375d = this.f3360d;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        iVar.f3376e = this.f3361e;
        if ((i7 & 8) == 8) {
            i9 |= 8;
        }
        iVar.f3377f = this.f3362f;
        if ((i7 & 16) == 16) {
            this.f3363g = Collections.unmodifiableList(this.f3363g);
            this.f3358b &= -17;
        }
        iVar.f3378g = this.f3363g;
        if ((this.f3358b & 32) == 32) {
            this.f3364h = Collections.unmodifiableList(this.f3364h);
            this.f3358b &= -33;
        }
        iVar.f3380i = this.f3364h;
        iVar.f3373b = i9;
        return iVar;
    }

    public final void g(i iVar) {
        if (iVar == i.f3370m) {
            return;
        }
        int i7 = iVar.f3373b;
        if ((i7 & 1) == 1) {
            int i9 = iVar.f3374c;
            this.f3358b = 1 | this.f3358b;
            this.f3359c = i9;
        }
        if ((i7 & 2) == 2) {
            int i10 = iVar.f3375d;
            this.f3358b = 2 | this.f3358b;
            this.f3360d = i10;
        }
        if ((i7 & 4) == 4) {
            this.f3358b |= 4;
            this.f3361e = iVar.f3376e;
        }
        if ((i7 & 8) == 8) {
            h hVar = iVar.f3377f;
            hVar.getClass();
            this.f3358b = 8 | this.f3358b;
            this.f3362f = hVar;
        }
        if (!iVar.f3378g.isEmpty()) {
            if (this.f3363g.isEmpty()) {
                this.f3363g = iVar.f3378g;
                this.f3358b &= -17;
            } else {
                if ((this.f3358b & 16) != 16) {
                    this.f3363g = new ArrayList(this.f3363g);
                    this.f3358b |= 16;
                }
                this.f3363g.addAll(iVar.f3378g);
            }
        }
        if (!iVar.f3380i.isEmpty()) {
            if (this.f3364h.isEmpty()) {
                this.f3364h = iVar.f3380i;
                this.f3358b &= -33;
            } else {
                if ((this.f3358b & 32) != 32) {
                    this.f3364h = new ArrayList(this.f3364h);
                    this.f3358b |= 32;
                }
                this.f3364h.addAll(iVar.f3380i);
            }
        }
        this.f4552a = this.f4552a.c(iVar.f3372a);
    }
}
