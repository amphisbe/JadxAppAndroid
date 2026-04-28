package Da;

import Ja.AbstractC0495b;
import Ja.AbstractC0502i;
import Ja.AbstractC0507n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Da.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0379b extends AbstractC0502i implements Ja.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC0380c f1768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f1771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1773h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1774i;
    public C0384g j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1775l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1776m;

    public static C0379b f() {
        C0379b c0379b = new C0379b();
        c0379b.f1768c = EnumC0380c.BYTE;
        c0379b.j = C0384g.f1845g;
        c0379b.k = Collections.emptyList();
        return c0379b;
    }

    @Override // Ja.AbstractC0502i
    public final AbstractC0495b a() {
        C0381d c0381dE = e();
        if (c0381dE.isInitialized()) {
            return c0381dE;
        }
        throw new A0.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    @Override // Ja.AbstractC0502i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Ja.AbstractC0502i b(H0.v r3, Ja.C0500g r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r0 = 0
            Da.a r1 = Da.C0381d.f1801q     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            Da.d r1 = new Da.d     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ja.q -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ja.b r4 = r3.f4565a     // Catch: java.lang.Throwable -> Lf
            Da.d r4 = (Da.C0381d) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Da.C0379b.b(H0.v, Ja.g):Ja.i");
    }

    @Override // Ja.AbstractC0502i
    public final /* bridge */ /* synthetic */ AbstractC0502i c(AbstractC0507n abstractC0507n) {
        g((C0381d) abstractC0507n);
        return this;
    }

    public final Object clone() {
        C0379b c0379bF = f();
        c0379bF.g(e());
        return c0379bF;
    }

    public final C0381d e() {
        C0381d c0381d = new C0381d(this);
        int i7 = this.f1767b;
        int i9 = (i7 & 1) != 1 ? 0 : 1;
        c0381d.f1804c = this.f1768c;
        if ((i7 & 2) == 2) {
            i9 |= 2;
        }
        c0381d.f1805d = this.f1769d;
        if ((i7 & 4) == 4) {
            i9 |= 4;
        }
        c0381d.f1806e = this.f1770e;
        if ((i7 & 8) == 8) {
            i9 |= 8;
        }
        c0381d.f1807f = this.f1771f;
        if ((i7 & 16) == 16) {
            i9 |= 16;
        }
        c0381d.f1808g = this.f1772g;
        if ((i7 & 32) == 32) {
            i9 |= 32;
        }
        c0381d.f1809h = this.f1773h;
        if ((i7 & 64) == 64) {
            i9 |= 64;
        }
        c0381d.f1810i = this.f1774i;
        if ((i7 & 128) == 128) {
            i9 |= 128;
        }
        c0381d.j = this.j;
        if ((i7 & 256) == 256) {
            this.k = Collections.unmodifiableList(this.k);
            this.f1767b &= -257;
        }
        c0381d.k = this.k;
        if ((i7 & 512) == 512) {
            i9 |= 256;
        }
        c0381d.f1811l = this.f1775l;
        if ((i7 & 1024) == 1024) {
            i9 |= 512;
        }
        c0381d.f1812m = this.f1776m;
        c0381d.f1803b = i9;
        return c0381d;
    }

    public final void g(C0381d c0381d) {
        C0384g c0384g;
        if (c0381d == C0381d.f1800p) {
            return;
        }
        if ((c0381d.f1803b & 1) == 1) {
            EnumC0380c enumC0380c = c0381d.f1804c;
            enumC0380c.getClass();
            this.f1767b = 1 | this.f1767b;
            this.f1768c = enumC0380c;
        }
        int i7 = c0381d.f1803b;
        if ((i7 & 2) == 2) {
            long j = c0381d.f1805d;
            this.f1767b |= 2;
            this.f1769d = j;
        }
        if ((i7 & 4) == 4) {
            float f5 = c0381d.f1806e;
            this.f1767b = 4 | this.f1767b;
            this.f1770e = f5;
        }
        if ((i7 & 8) == 8) {
            double d9 = c0381d.f1807f;
            this.f1767b |= 8;
            this.f1771f = d9;
        }
        if ((i7 & 16) == 16) {
            int i9 = c0381d.f1808g;
            this.f1767b = 16 | this.f1767b;
            this.f1772g = i9;
        }
        if ((i7 & 32) == 32) {
            int i10 = c0381d.f1809h;
            this.f1767b = 32 | this.f1767b;
            this.f1773h = i10;
        }
        if ((i7 & 64) == 64) {
            int i11 = c0381d.f1810i;
            this.f1767b = 64 | this.f1767b;
            this.f1774i = i11;
        }
        if ((i7 & 128) == 128) {
            C0384g c0384g2 = c0381d.j;
            if ((this.f1767b & 128) != 128 || (c0384g = this.j) == C0384g.f1845g) {
                this.j = c0384g2;
            } else {
                C0383f c0383f = new C0383f(0);
                c0383f.f1841d = Collections.emptyList();
                c0383f.k(c0384g);
                c0383f.k(c0384g2);
                this.j = c0383f.f();
            }
            this.f1767b |= 128;
        }
        if (!c0381d.k.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = c0381d.k;
                this.f1767b &= -257;
            } else {
                if ((this.f1767b & 256) != 256) {
                    this.k = new ArrayList(this.k);
                    this.f1767b |= 256;
                }
                this.k.addAll(c0381d.k);
            }
        }
        int i12 = c0381d.f1803b;
        if ((i12 & 256) == 256) {
            int i13 = c0381d.f1811l;
            this.f1767b |= 512;
            this.f1775l = i13;
        }
        if ((i12 & 512) == 512) {
            int i14 = c0381d.f1812m;
            this.f1767b |= 1024;
            this.f1776m = i14;
        }
        this.f4552a = this.f4552a.c(c0381d.f1802a);
    }
}
