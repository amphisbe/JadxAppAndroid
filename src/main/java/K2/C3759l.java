package k2;

import android.content.Context;
import f2.C3429c;
import java.util.ArrayList;
import q2.C4249f;

/* JADX INFO: renamed from: k2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3759l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p2.h f33781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f33782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p2.h f33784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4249f f33785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3429c f33786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f33787g;

    public C3759l(p2.h hVar, ArrayList arrayList, int i7, p2.h hVar2, C4249f c4249f, C3429c c3429c, boolean z3) {
        this.f33781a = hVar;
        this.f33782b = arrayList;
        this.f33783c = i7;
        this.f33784d = hVar2;
        this.f33785e = c4249f;
        this.f33786f = c3429c;
        this.f33787g = z3;
    }

    public final void a(p2.h hVar, InterfaceC3757j interfaceC3757j) {
        Context context = hVar.f35868a;
        p2.h hVar2 = this.f33781a;
        if (context != hVar2.f35868a) {
            throw new IllegalStateException(("Interceptor '" + interfaceC3757j + "' cannot modify the request's context.").toString());
        }
        if (hVar.f35869b == p2.j.f35892b) {
            throw new IllegalStateException(("Interceptor '" + interfaceC3757j + "' cannot set the request's data to null.").toString());
        }
        if (hVar.f35870c != hVar2.f35870c) {
            throw new IllegalStateException(("Interceptor '" + interfaceC3757j + "' cannot modify the request's target.").toString());
        }
        if (hVar.f35883r != hVar2.f35883r) {
            throw new IllegalStateException(("Interceptor '" + interfaceC3757j + "' cannot modify the request's lifecycle.").toString());
        }
        if (hVar.f35884s == hVar2.f35884s) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + interfaceC3757j + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(p2.h r13, P9.c r14) throws java.lang.Throwable {
        /*
            r12 = this;
            boolean r0 = r14 instanceof k2.C3758k
            if (r0 == 0) goto L13
            r0 = r14
            k2.k r0 = (k2.C3758k) r0
            int r1 = r0.f33780e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33780e = r1
            goto L18
        L13:
            k2.k r0 = new k2.k
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f33778c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f33780e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            k2.j r13 = r0.f33777b
            k2.l r0 = r0.f33776a
            I4.d.u(r14)
            goto L6f
        L2b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L33:
            I4.d.u(r14)
            java.util.ArrayList r6 = r12.f33782b
            int r14 = r12.f33783c
            if (r14 <= 0) goto L47
            int r2 = r14 + (-1)
            java.lang.Object r2 = r6.get(r2)
            k2.j r2 = (k2.InterfaceC3757j) r2
            r12.a(r13, r2)
        L47:
            java.lang.Object r2 = r6.get(r14)
            k2.j r2 = (k2.InterfaceC3757j) r2
            int r7 = r14 + 1
            k2.l r14 = new k2.l
            p2.h r5 = r12.f33781a
            f2.c r10 = r12.f33786f
            q2.f r9 = r12.f33785e
            boolean r11 = r12.f33787g
            r4 = r14
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r0.f33776a = r12
            r0.f33777b = r2
            r0.f33780e = r3
            r13 = r2
            k2.i r13 = (k2.C3756i) r13
            java.lang.Object r14 = r13.d(r14, r0)
            if (r14 != r1) goto L6e
            return r1
        L6e:
            r0 = r12
        L6f:
            p2.i r14 = (p2.i) r14
            p2.h r1 = r14.b()
            r0.a(r1, r13)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C3759l.b(p2.h, P9.c):java.lang.Object");
    }
}
