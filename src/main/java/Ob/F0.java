package ob;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class F0 {
    public static final Object a(D0 d02, W9.p pVar) throws Throwable {
        Object c4164t;
        Object objN;
        AbstractC4133C.t(d02, new C4158m(AbstractC4133C.o(d02.f37689d.getContext()).e(d02.f35571e, d02, d02.f35606c), 1));
        try {
            c4164t = !(pVar instanceof P9.a) ? fc.a.E(pVar, d02, d02) : ((W9.p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(pVar, 2)).invoke(d02, d02);
        } catch (Throwable th) {
            c4164t = new C4164t(false, th);
        }
        O9.a aVar = O9.a.f6161a;
        if (c4164t == aVar || (objN = d02.N(c4164t)) == AbstractC4133C.f35563e) {
            return aVar;
        }
        if (objN instanceof C4164t) {
            Throwable th2 = ((C4164t) objN).f35658a;
            if (!(th2 instanceof C0) || ((C0) th2).f35568a != d02) {
                throw th2;
            }
            if (c4164t instanceof C4164t) {
                throw ((C4164t) c4164t).f35658a;
            }
        } else {
            c4164t = AbstractC4133C.F(objN);
        }
        return c4164t;
    }

    public static final Object b(long j, W9.p pVar, P9.j frame) throws Throwable {
        if (j <= 0) {
            throw new C0("Timed out immediately", null);
        }
        Object objA = a(new D0(j, frame), pVar);
        if (objA == O9.a.f6161a) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, ob.D0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(long r7, W9.p r9, N9.d r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof ob.E0
            if (r0 == 0) goto L13
            r0 = r10
            ob.E0 r0 = (ob.E0) r0
            int r1 = r0.f35576d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35576d = r1
            goto L18
        L13:
            ob.E0 r0 = new ob.E0
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f35575c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f35576d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            kotlin.jvm.internal.Ref$ObjectRef r7 = r0.f35574b
            I4.d.u(r10)     // Catch: ob.C0 -> L2a
            goto L66
        L2a:
            r8 = move-exception
            goto L69
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            I4.d.u(r10)
            r5 = 0
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 > 0) goto L3e
            return r3
        L3e:
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            r0.f35573a = r9     // Catch: ob.C0 -> L67
            r0.f35574b = r10     // Catch: ob.C0 -> L67
            r0.f35576d = r4     // Catch: ob.C0 -> L67
            ob.D0 r2 = new ob.D0     // Catch: ob.C0 -> L67
            r2.<init>(r7, r0)     // Catch: ob.C0 -> L67
            r10.element = r2     // Catch: ob.C0 -> L67
            java.lang.Object r7 = a(r2, r9)     // Catch: ob.C0 -> L67
            if (r7 != r1) goto L62
            java.lang.String r8 = "frame"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r8)     // Catch: ob.C0 -> L5e
            goto L62
        L5c:
            r8 = r7
            goto L60
        L5e:
            r7 = move-exception
            goto L5c
        L60:
            r7 = r10
            goto L69
        L62:
            if (r7 != r1) goto L65
            return r1
        L65:
            r10 = r7
        L66:
            return r10
        L67:
            r8 = move-exception
            goto L60
        L69:
            ob.D0 r9 = r8.f35568a
            T r7 = r7.element
            if (r9 != r7) goto L70
            return r3
        L70:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ob.F0.c(long, W9.p, N9.d):java.lang.Object");
    }
}
