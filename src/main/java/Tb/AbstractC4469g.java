package tb;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import o4.C4113f;
import ob.AbstractC4133C;
import ob.InterfaceC4169y;
import ob.z0;
import w1.AbstractC4549a;
import y6.u0;

/* JADX INFO: renamed from: tb.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4469g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G1.a f37657a = new G1.a("UNDEFINED", 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G1.a f37658b = new G1.a("REUSABLE_CLAIMED", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G1.a f37659c = new G1.a("NO_THREAD_ELEMENTS", 1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4113f f37660d = new C4113f(12);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4113f f37661e = new C4113f(13);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4113f f37662f = new C4113f(14);

    public static final void a(W9.l lVar, Object obj, N9.i iVar) {
        A0.f fVarB = b(lVar, obj, null);
        if (fVarB != null) {
            AbstractC4133C.s(iVar, fVarB);
        }
    }

    public static final A0.f b(W9.l lVar, Object obj, A0.f fVar) {
        try {
            lVar.invoke(obj);
        } catch (Throwable th) {
            if (fVar == null || fVar.getCause() == th) {
                return new A0.f(com.mbridge.msdk.video.bt.component.e.g(obj, "Exception in undelivered element handler for "), th);
            }
            u0.b(fVar, th);
        }
        return fVar;
    }

    public static final void c(int i7) {
        if (i7 < 1) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final y d(Object obj) {
        if (obj == AbstractC4463a.f37646a) {
            throw new IllegalStateException("Does not contain segment");
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (y) obj;
    }

    public static final void e(N9.i iVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = AbstractC4466d.f37650a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC4169y) it.next()).handleException(iVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    u0.b(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            u0.b(th, new C4467e(iVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean f(Object obj) {
        return obj == AbstractC4463a.f37646a;
    }

    public static final Object g(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void h(N9.i iVar, Object obj) {
        if (obj == f37659c) {
            return;
        }
        if (!(obj instanceof C4462C)) {
            Object objFold = iVar.fold(null, f37661e);
            Intrinsics.checkNotNull(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            AbstractC4549a.o(objFold);
            throw null;
        }
        C4462C c4462c = (C4462C) obj;
        z0[] z0VarArr = c4462c.f37645b;
        int length = z0VarArr.length - 1;
        if (length < 0) {
            return;
        }
        z0 z0Var = z0VarArr[length];
        Intrinsics.checkNotNull(null);
        Object obj2 = c4462c.f37644a[length];
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0088 A[Catch: all -> 0x0067, DONT_GENERATE, TryCatch #2 {all -> 0x0067, blocks: (B:15:0x0047, B:17:0x0055, B:19:0x005b, B:32:0x008b, B:22:0x0069, B:24:0x0077, B:29:0x0082, B:31:0x0088, B:37:0x0098, B:40:0x00a1, B:39:0x009e, B:27:0x007d), top: B:52:0x0047, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void i(N9.d r6, java.lang.Object r7) {
        /*
            boolean r0 = r6 instanceof tb.C4468f
            if (r0 == 0) goto Lab
            tb.f r6 = (tb.C4468f) r6
            java.lang.Throwable r0 = J9.l.a(r7)
            if (r0 != 0) goto Le
            r1 = r7
            goto L14
        Le:
            ob.t r1 = new ob.t
            r2 = 0
            r1.<init>(r2, r0)
        L14:
            ob.w r0 = r6.f37653d
            N9.d r2 = r6.f37654e
            N9.i r3 = r2.getContext()
            boolean r0 = r0.isDispatchNeeded(r3)
            r3 = 1
            if (r0 == 0) goto L32
            r6.f37655f = r1
            r6.f35583c = r3
            N9.i r7 = r2.getContext()
            ob.w r0 = r6.f37653d
            r0.dispatch(r7, r6)
            goto Lae
        L32:
            ob.W r0 = ob.A0.a()
            boolean r4 = r0.q()
            if (r4 == 0) goto L44
            r6.f37655f = r1
            r6.f35583c = r3
            r0.m(r6)
            goto Lae
        L44:
            r0.p(r3)
            N9.i r1 = r2.getContext()     // Catch: java.lang.Throwable -> L67
            ob.g0 r4 = ob.C4148g0.f35625a     // Catch: java.lang.Throwable -> L67
            N9.g r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L67
            ob.h0 r1 = (ob.InterfaceC4150h0) r1     // Catch: java.lang.Throwable -> L67
            if (r1 == 0) goto L69
            boolean r4 = r1.isActive()     // Catch: java.lang.Throwable -> L67
            if (r4 != 0) goto L69
            java.util.concurrent.CancellationException r7 = r1.h()     // Catch: java.lang.Throwable -> L67
            J9.k r7 = I4.d.e(r7)     // Catch: java.lang.Throwable -> L67
            r6.resumeWith(r7)     // Catch: java.lang.Throwable -> L67
            goto L8b
        L67:
            r7 = move-exception
            goto La2
        L69:
            java.lang.Object r1 = r6.f37656g     // Catch: java.lang.Throwable -> L67
            N9.i r4 = r2.getContext()     // Catch: java.lang.Throwable -> L67
            java.lang.Object r1 = m(r4, r1)     // Catch: java.lang.Throwable -> L67
            G1.a r5 = tb.AbstractC4469g.f37659c     // Catch: java.lang.Throwable -> L67
            if (r1 == r5) goto L7c
            ob.H0 r5 = ob.AbstractC4165u.c(r2, r4, r1)     // Catch: java.lang.Throwable -> L67
            goto L7d
        L7c:
            r5 = 0
        L7d:
            r2.resumeWith(r7)     // Catch: java.lang.Throwable -> L95
            if (r5 == 0) goto L88
            boolean r7 = r5.c0()     // Catch: java.lang.Throwable -> L67
            if (r7 == 0) goto L8b
        L88:
            h(r4, r1)     // Catch: java.lang.Throwable -> L67
        L8b:
            boolean r7 = r0.u()     // Catch: java.lang.Throwable -> L67
            if (r7 != 0) goto L8b
        L91:
            r0.l(r3)
            goto Lae
        L95:
            r7 = move-exception
            if (r5 == 0) goto L9e
            boolean r2 = r5.c0()     // Catch: java.lang.Throwable -> L67
            if (r2 == 0) goto La1
        L9e:
            h(r4, r1)     // Catch: java.lang.Throwable -> L67
        La1:
            throw r7     // Catch: java.lang.Throwable -> L67
        La2:
            r6.g(r7)     // Catch: java.lang.Throwable -> La6
            goto L91
        La6:
            r6 = move-exception
            r0.l(r3)
            throw r6
        Lab:
            r6.resumeWith(r7)
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tb.AbstractC4469g.i(N9.d, java.lang.Object):void");
    }

    public static final long j(long j, long j9, long j10, String str) {
        String property;
        int i7 = AbstractC4460A.f37641a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lR0 = mb.u.r0(property);
        if (lR0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lR0.longValue();
        if (j9 <= jLongValue && jLongValue <= j10) {
            return jLongValue;
        }
        StringBuilder sb2 = new StringBuilder("System property '");
        sb2.append(str);
        sb2.append("' should be in range ");
        sb2.append(j9);
        AbstractC4549a.p(sb2, "..", j10, ", but is '");
        sb2.append(jLongValue);
        sb2.append('\'');
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static int k(int i7, int i9, int i10, int i11, String str) {
        if ((i11 & 4) != 0) {
            i9 = 1;
        }
        if ((i11 & 8) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        return (int) j(i7, i9, i10, str);
    }

    public static final Object l(N9.i iVar) {
        Object objFold = iVar.fold(0, f37660d);
        Intrinsics.checkNotNull(objFold);
        return objFold;
    }

    public static final Object m(N9.i iVar, Object obj) {
        if (obj == null) {
            obj = l(iVar);
        }
        if (obj == 0) {
            return f37659c;
        }
        if (obj instanceof Integer) {
            return iVar.fold(new C4462C(((Number) obj).intValue(), iVar), f37662f);
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        AbstractC4549a.o(obj);
        throw null;
    }
}
