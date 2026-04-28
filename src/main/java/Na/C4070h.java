package na;

import Za.Z;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3816k;
import ka.InterfaceC3817l;
import ka.InterfaceC3819n;
import ka.InterfaceC3827v;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4070h extends AbstractC4081s implements InterfaceC3816k {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final boolean f35111D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4070h(InterfaceC3811f interfaceC3811f, InterfaceC3816k interfaceC3816k, InterfaceC3861h interfaceC3861h, boolean z3, EnumC3808c enumC3808c, InterfaceC3803S interfaceC3803S) {
        super(Ia.h.f4123e, enumC3808c, interfaceC3811f, interfaceC3816k, interfaceC3803S, interfaceC3861h);
        if (interfaceC3811f == null) {
            t0(0);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(1);
            throw null;
        }
        if (enumC3808c == null) {
            t0(2);
            throw null;
        }
        if (interfaceC3803S == null) {
            t0(3);
            throw null;
        }
        this.f35111D = z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void t0(int r8) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: na.C4070h.t0(int):void");
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3809d
    public final InterfaceC3809d G(InterfaceC3811f interfaceC3811f, EnumC3786A enumC3786A, C3821p c3821p) {
        return (C4070h) F0(interfaceC3811f, enumC3786A, c3821p);
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3817l
    public final Object J(InterfaceC3819n interfaceC3819n, Object obj) {
        return interfaceC3819n.p(this, obj);
    }

    @Override // ka.InterfaceC3816k
    public final boolean Q() {
        return this.f35111D;
    }

    @Override // na.AbstractC4081s
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public C4070h H0(Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3817l interfaceC3817l, InterfaceC3827v interfaceC3827v, InterfaceC3803S interfaceC3803S, InterfaceC3861h interfaceC3861h) {
        if (interfaceC3817l == null) {
            t0(23);
            throw null;
        }
        if (enumC3808c == null) {
            t0(24);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(25);
            throw null;
        }
        EnumC3808c enumC3808c2 = EnumC3808c.f33990a;
        if (enumC3808c == enumC3808c2 || enumC3808c == EnumC3808c.f33993d) {
            return new C4070h((InterfaceC3811f) interfaceC3817l, this, interfaceC3861h, this.f35111D, enumC3808c2, interfaceC3803S);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC3817l + "\nkind: " + enumC3808c);
    }

    @Override // ka.InterfaceC3816k
    public final InterfaceC3811f R() {
        InterfaceC3811f interfaceC3811fD = d();
        if (interfaceC3811fD != null) {
            return interfaceC3811fD;
        }
        t0(18);
        throw null;
    }

    @Override // na.AbstractC4075m, ka.InterfaceC3817l
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC3811f d() {
        InterfaceC3811f interfaceC3811f = (InterfaceC3811f) super.d();
        if (interfaceC3811f != null) {
            return interfaceC3811f;
        }
        t0(17);
        throw null;
    }

    @Override // na.AbstractC4081s, na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C4070h a() {
        C4070h c4070h = (C4070h) super.a();
        if (c4070h != null) {
            return c4070h;
        }
        t0(19);
        throw null;
    }

    public final void T0(List list, C3821p c3821p) {
        if (list == null) {
            t0(13);
            throw null;
        }
        if (c3821p != null) {
            U0(list, c3821p, d().g());
        } else {
            t0(14);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U0(java.util.List r12, ka.C3821p r13, java.util.List r14) {
        /*
            r11 = this;
            r0 = 0
            if (r12 == 0) goto L63
            if (r13 == 0) goto L5d
            if (r14 == 0) goto L57
            ka.f r1 = r11.d()
            boolean r2 = r1.q()
            if (r2 == 0) goto L21
            ka.l r1 = r1.d()
            boolean r2 = r1 instanceof ka.InterfaceC3811f
            if (r2 == 0) goto L21
            ka.f r1 = (ka.InterfaceC3811f) r1
            na.t r1 = r1.s0()
            r4 = r1
            goto L22
        L21:
            r4 = r0
        L22:
            ka.f r1 = r11.d()
            java.util.List r2 = r1.M()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L3e
            java.util.List r1 = r1.M()
            if (r1 == 0) goto L38
        L36:
            r5 = r1
            goto L45
        L38:
            r12 = 15
            t0(r12)
            throw r0
        L3e:
            java.util.List r1 = java.util.Collections.emptyList()
            if (r1 == 0) goto L51
            goto L36
        L45:
            ka.A r9 = ka.EnumC3786A.f33962b
            r3 = 0
            r8 = 0
            r2 = r11
            r6 = r14
            r7 = r12
            r10 = r13
            r2.K0(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        L51:
            r12 = 16
            t0(r12)
            throw r0
        L57:
            r12 = 12
            t0(r12)
            throw r0
        L5d:
            r12 = 11
            t0(r12)
            throw r0
        L63:
            r12 = 10
            t0(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: na.C4070h.U0(java.util.List, ka.p, java.util.List):void");
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3827v, ka.InterfaceC3805U
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public final C4070h b(Z z3) {
        if (z3 != null) {
            return (C4070h) super.b(z3);
        }
        t0(20);
        throw null;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3809d, ka.InterfaceC3807b
    public final Collection e() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        t0(21);
        throw null;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3809d
    public final void l0(Collection collection) {
        if (collection != null) {
            return;
        }
        t0(22);
        throw null;
    }
}
