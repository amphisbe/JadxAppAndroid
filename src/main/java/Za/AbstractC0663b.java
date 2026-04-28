package Za;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;

/* JADX INFO: renamed from: Za.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0663b extends AbstractC0671j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0663b(Ya.o oVar) {
        super(oVar);
        if (oVar != null) {
        } else {
            n(0);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void n(int r9) {
        /*
            r0 = 4
            r1 = 3
            r2 = 1
            if (r9 == r2) goto Lc
            if (r9 == r1) goto Lc
            if (r9 == r0) goto Lc
            java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Le
        Lc:
            java.lang.String r3 = "@NotNull method %s.%s must not return null"
        Le:
            r4 = 2
            if (r9 == r2) goto L17
            if (r9 == r1) goto L17
            if (r9 == r0) goto L17
            r5 = r1
            goto L18
        L17:
            r5 = r4
        L18:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor"
            r7 = 0
            if (r9 == r2) goto L2f
            if (r9 == r4) goto L2a
            if (r9 == r1) goto L2f
            if (r9 == r0) goto L2f
            java.lang.String r8 = "storageManager"
            r5[r7] = r8
            goto L31
        L2a:
            java.lang.String r8 = "classifier"
            r5[r7] = r8
            goto L31
        L2f:
            r5[r7] = r6
        L31:
            if (r9 == r2) goto L3f
            if (r9 == r1) goto L3a
            if (r9 == r0) goto L3a
            r5[r2] = r6
            goto L43
        L3a:
            java.lang.String r6 = "getAdditionalNeighboursInSupertypeGraph"
            r5[r2] = r6
            goto L43
        L3f:
            java.lang.String r6 = "getBuiltIns"
            r5[r2] = r6
        L43:
            if (r9 == r2) goto L54
            if (r9 == r4) goto L50
            if (r9 == r1) goto L54
            if (r9 == r0) goto L54
            java.lang.String r6 = "<init>"
            r5[r4] = r6
            goto L54
        L50:
            java.lang.String r6 = "isSameClassifier"
            r5[r4] = r6
        L54:
            java.lang.String r3 = java.lang.String.format(r3, r5)
            if (r9 == r2) goto L64
            if (r9 == r1) goto L64
            if (r9 == r0) goto L64
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r3)
            goto L69
        L64:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r3)
        L69:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.AbstractC0663b.n(int):void");
    }

    @Override // Za.P
    public final ha.i c() {
        ha.i iVarE = Pa.e.e(d());
        if (iVarE != null) {
            return iVarE;
        }
        n(1);
        throw null;
    }

    @Override // Za.AbstractC0671j
    public final AbstractC0685y g() {
        InterfaceC3811f interfaceC3811fD = d();
        if (interfaceC3811fD == null) {
            ha.i.a(108);
            throw null;
        }
        Ia.f fVar = ha.i.f32836e;
        if (ha.i.b(interfaceC3811fD, ha.o.f32887a) || ha.i.b(interfaceC3811fD, ha.o.f32889b)) {
            return null;
        }
        return c().e();
    }

    @Override // Za.AbstractC0671j
    public final Collection h(boolean z3) {
        InterfaceC3817l interfaceC3817lD = d().d();
        if (!(interfaceC3817lD instanceof InterfaceC3811f)) {
            List listEmptyList = Collections.emptyList();
            if (listEmptyList != null) {
                return listEmptyList;
            }
            n(3);
            throw null;
        }
        jb.g gVar = new jb.g();
        InterfaceC3811f interfaceC3811f = (InterfaceC3811f) interfaceC3817lD;
        gVar.add(interfaceC3811f.f());
        InterfaceC3811f interfaceC3811fY = interfaceC3811f.Y();
        if (z3 && interfaceC3811fY != null) {
            gVar.add(interfaceC3811fY.f());
        }
        return gVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        r6 = true;
     */
    @Override // Za.AbstractC0671j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k(ka.InterfaceC3814i r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ka.InterfaceC3811f
            r1 = 0
            if (r0 == 0) goto L78
            ka.f r0 = r5.d()
            java.lang.String r2 = "first"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            java.lang.String r2 = "second"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            Ia.f r2 = r0.getName()
            Ia.f r3 = r6.getName()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            r3 = 1
            if (r2 != 0) goto L24
        L22:
            r6 = r1
            goto L75
        L24:
            ka.l r0 = r0.d()
            ka.l r6 = r6.d()
        L2c:
            if (r0 == 0) goto L74
            if (r6 == 0) goto L74
            boolean r2 = r0 instanceof ka.InterfaceC3787B
            if (r2 == 0) goto L37
            boolean r6 = r6 instanceof ka.InterfaceC3787B
            goto L75
        L37:
            boolean r2 = r6 instanceof ka.InterfaceC3787B
            if (r2 == 0) goto L3c
            goto L22
        L3c:
            boolean r2 = r0 instanceof ka.InterfaceC3792G
            if (r2 == 0) goto L57
            boolean r2 = r6 instanceof ka.InterfaceC3792G
            if (r2 == 0) goto L22
            ka.G r0 = (ka.InterfaceC3792G) r0
            na.B r0 = (na.AbstractC4046B) r0
            ka.G r6 = (ka.InterfaceC3792G) r6
            na.B r6 = (na.AbstractC4046B) r6
            Ia.c r0 = r0.f35045e
            Ia.c r6 = r6.f35045e
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 == 0) goto L22
            goto L74
        L57:
            boolean r2 = r6 instanceof ka.InterfaceC3792G
            if (r2 == 0) goto L5c
            goto L22
        L5c:
            Ia.f r2 = r0.getName()
            Ia.f r4 = r6.getName()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 != 0) goto L6b
            goto L22
        L6b:
            ka.l r0 = r0.d()
            ka.l r6 = r6.d()
            goto L2c
        L74:
            r6 = r3
        L75:
            if (r6 == 0) goto L78
            r1 = r3
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Za.AbstractC0663b.k(ka.i):boolean");
    }

    @Override // Za.P
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public abstract InterfaceC3811f d();
}
