package rb;

import m.AbstractC3879d;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;
import ob.x0;
import qb.EnumC4291a;
import sb.AbstractC4422c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G1.a f37045a = new G1.a("NO_VALUE", 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G1.a f37046b = new G1.a("NONE", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G1.a f37047c = new G1.a("PENDING", 1);

    public static final V a(int i7, int i9, EnumC4291a enumC4291a) {
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "replay cannot be negative, but was ").toString());
        }
        if (i9 < 0) {
            throw new IllegalArgumentException(AbstractC3879d.k(i9, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        if (i7 <= 0 && i9 <= 0 && enumC4291a != EnumC4291a.f36456a) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + enumC4291a).toString());
        }
        int i10 = i9 + i7;
        if (i10 < 0) {
            i10 = Integer.MAX_VALUE;
        }
        return new V(i7, i10, enumC4291a);
    }

    public static /* synthetic */ V b(int i7, int i9, int i10) {
        if ((i10 & 1) != 0) {
            i7 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        return a(i7, i9, EnumC4291a.f36456a);
    }

    public static final c0 c(Object obj) {
        if (obj == null) {
            obj = AbstractC4422c.f37301b;
        }
        return new c0(obj);
    }

    public static final Object d(Object[] objArr, long j) {
        return objArr[((int) j) & (objArr.length - 1)];
    }

    public static final void e(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static InterfaceC4368e f(C4367d c4367d, int i7) {
        EnumC4291a enumC4291a = EnumC4291a.f36456a;
        if (i7 < 0 && i7 != -2 && i7 != -1) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i7 == -1) {
            enumC4291a = EnumC4291a.f36457b;
            i7 = 0;
        }
        return AbstractC4422c.a(c4367d, null, i7, enumC4291a, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.io.Serializable g(rb.InterfaceC4368e r4, rb.InterfaceC4369f r5, P9.c r6) {
        /*
            boolean r0 = r6 instanceof rb.C4382t
            if (r0 == 0) goto L13
            r0 = r6
            rb.t r0 = (rb.C4382t) r0
            int r1 = r0.f37140c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37140c = r1
            goto L18
        L13:
            rb.t r0 = new rb.t
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f37139b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37140c
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            kotlin.jvm.internal.Ref$ObjectRef r4 = r0.f37138a
            I4.d.u(r6)     // Catch: java.lang.Throwable -> L29
            goto L4c
        L29:
            r5 = move-exception
            r1 = r5
            goto L51
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            I4.d.u(r6)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            rb.v r2 = new rb.v     // Catch: java.lang.Throwable -> L4e
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L4e
            r0.f37138a = r6     // Catch: java.lang.Throwable -> L4e
            r0.f37140c = r3     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: java.lang.Throwable -> L4e
            if (r4 != r1) goto L4c
            goto L82
        L4c:
            r1 = 0
            goto L82
        L4e:
            r4 = move-exception
            r1 = r4
            r4 = r6
        L51:
            T r4 = r4.element
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            if (r4 == 0) goto L5d
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r5 != 0) goto L7f
        L5d:
            N9.i r5 = r0.getContext()
            ob.g0 r6 = ob.C4148g0.f35625a
            N9.g r5 = r5.get(r6)
            ob.h0 r5 = (ob.InterfaceC4150h0) r5
            if (r5 == 0) goto L80
            boolean r6 = r5.o()
            if (r6 != 0) goto L72
            goto L80
        L72:
            java.util.concurrent.CancellationException r5 = r5.h()
            if (r5 == 0) goto L80
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r5 != 0) goto L7f
            goto L80
        L7f:
            throw r1
        L80:
            if (r4 != 0) goto L83
        L82:
            return r1
        L83:
            boolean r5 = r1 instanceof java.util.concurrent.CancellationException
            if (r5 == 0) goto L8b
            y6.u0.b(r4, r1)
            throw r4
        L8b:
            y6.u0.b(r1, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.W.g(rb.e, rb.f, P9.c):java.io.Serializable");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0056, B:29:0x006b, B:31:0x0073, B:20:0x0047, B:24:0x0052), top: B:52:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0085 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object h(rb.InterfaceC4369f r7, qb.w r8, boolean r9, P9.c r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof rb.C4370g
            if (r0 == 0) goto L13
            r0 = r10
            rb.g r0 = (rb.C4370g) r0
            int r1 = r0.f37089f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37089f = r1
            goto L18
        L13:
            rb.g r0 = new rb.g
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f37088e
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37089f
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            boolean r9 = r0.f37087d
            qb.d r7 = r0.f37086c
            qb.z r8 = r0.f37085b
            rb.f r2 = r0.f37084a
            I4.d.u(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L56
        L35:
            r7 = move-exception
            goto L90
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            boolean r9 = r0.f37087d
            qb.d r7 = r0.f37086c
            qb.z r8 = r0.f37085b
            rb.f r2 = r0.f37084a
            I4.d.u(r10)     // Catch: java.lang.Throwable -> L35
            goto L6b
        L4b:
            I4.d.u(r10)
            boolean r10 = r7 instanceof rb.h0
            if (r10 != 0) goto Lab
            qb.d r10 = r8.e0()     // Catch: java.lang.Throwable -> L35
        L56:
            r0.f37084a = r7     // Catch: java.lang.Throwable -> L35
            r0.f37085b = r8     // Catch: java.lang.Throwable -> L35
            r0.f37086c = r10     // Catch: java.lang.Throwable -> L35
            r0.f37087d = r9     // Catch: java.lang.Throwable -> L35
            r0.f37089f = r5     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.a(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L67
            return r1
        L67:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L6b:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L88
            java.lang.Object r10 = r7.b()     // Catch: java.lang.Throwable -> L35
            r0.f37084a = r2     // Catch: java.lang.Throwable -> L35
            r0.f37085b = r8     // Catch: java.lang.Throwable -> L35
            r0.f37086c = r7     // Catch: java.lang.Throwable -> L35
            r0.f37087d = r9     // Catch: java.lang.Throwable -> L35
            r0.f37089f = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
            return r1
        L88:
            if (r9 == 0) goto L8d
            r8.a(r3)
        L8d:
            J9.A r7 = J9.A.f4453a
            return r7
        L90:
            throw r7     // Catch: java.lang.Throwable -> L91
        L91:
            r10 = move-exception
            if (r9 == 0) goto Laa
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9b
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L9b:
            if (r3 != 0) goto La7
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La7:
            r8.a(r3)
        Laa:
            throw r10
        Lab:
            rb.h0 r7 = (rb.h0) r7
            java.lang.Throwable r7 = r7.f37095a
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.W.h(rb.f, qb.w, boolean, P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [G1.a, T] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object i(rb.InterfaceC4368e r6, N9.d r7) {
        /*
            boolean r0 = r7 instanceof rb.C4362H
            if (r0 == 0) goto L13
            r0 = r7
            rb.H r0 = (rb.C4362H) r0
            int r1 = r0.f37006d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37006d = r1
            goto L18
        L13:
            rb.H r0 = new rb.H
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f37005c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37006d
            G1.a r3 = sb.AbstractC4422c.f37301b
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            X6.v r6 = r0.f37004b
            kotlin.jvm.internal.Ref$ObjectRef r0 = r0.f37003a
            I4.d.u(r7)     // Catch: sb.C4420a -> L2d
            goto L5e
        L2d:
            r7 = move-exception
            goto L5a
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            I4.d.u(r7)
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            r7.element = r3
            X6.v r2 = new X6.v
            r5 = 2
            r2.<init>(r7, r5)
            r0.f37003a = r7     // Catch: sb.C4420a -> L56
            r0.f37004b = r2     // Catch: sb.C4420a -> L56
            r0.f37006d = r4     // Catch: sb.C4420a -> L56
            java.lang.Object r6 = r6.collect(r2, r0)     // Catch: sb.C4420a -> L56
            if (r6 != r1) goto L54
            goto L62
        L54:
            r0 = r7
            goto L5e
        L56:
            r6 = move-exception
            r0 = r7
            r7 = r6
            r6 = r2
        L5a:
            java.lang.Object r1 = r7.f37296a
            if (r1 != r6) goto L6b
        L5e:
            T r1 = r0.element
            if (r1 == r3) goto L63
        L62:
            return r1
        L63:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Expected at least one element"
            r6.<init>(r7)
            throw r6
        L6b:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.W.i(rb.e, N9.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [G1.a, T] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object j(rb.InterfaceC4368e r5, W9.p r6, P9.c r7) {
        /*
            boolean r0 = r7 instanceof rb.C4363I
            if (r0 == 0) goto L13
            r0 = r7
            rb.I r0 = (rb.C4363I) r0
            int r1 = r0.f37011e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37011e = r1
            goto L18
        L13:
            rb.I r0 = new rb.I
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f37010d
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37011e
            G1.a r3 = sb.AbstractC4422c.f37301b
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            X6.B r5 = r0.f37009c
            kotlin.jvm.internal.Ref$ObjectRef r6 = r0.f37008b
            W9.p r0 = r0.f37007a
            I4.d.u(r7)     // Catch: sb.C4420a -> L2f
            goto L63
        L2f:
            r7 = move-exception
            goto L5f
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            I4.d.u(r7)
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            r7.element = r3
            X6.B r2 = new X6.B
            r2.<init>(r6, r7)
            r0.f37007a = r6     // Catch: sb.C4420a -> L5a
            r0.f37008b = r7     // Catch: sb.C4420a -> L5a
            r0.f37009c = r2     // Catch: sb.C4420a -> L5a
            r0.f37011e = r4     // Catch: sb.C4420a -> L5a
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: sb.C4420a -> L5a
            if (r5 != r1) goto L57
            goto L67
        L57:
            r0 = r6
            r6 = r7
            goto L63
        L5a:
            r5 = move-exception
            r0 = r6
            r6 = r7
            r7 = r5
            r5 = r2
        L5f:
            java.lang.Object r1 = r7.f37296a
            if (r1 != r5) goto L7c
        L63:
            T r1 = r6.element
            if (r1 == r3) goto L68
        L67:
            return r1
        L68:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Expected at least one element matching the predicate "
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L7c:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.W.j(rb.e, W9.p, P9.c):java.lang.Object");
    }

    public static final InterfaceC4368e k(S s3, N9.i iVar, int i7, EnumC4291a enumC4291a) {
        return ((i7 == 0 || i7 == -3) && enumC4291a == EnumC4291a.f36456a) ? s3 : new C4367d(i7, iVar, enumC4291a, s3);
    }

    public static final x0 l(InterfaceC4368e interfaceC4368e, InterfaceC4131A interfaceC4131A) {
        return AbstractC4133C.w(interfaceC4131A, null, null, new C4371h(interfaceC4368e, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final pa.C4227c m(rb.InterfaceC4368e r9, ob.InterfaceC4131A r10, int r11) {
        /*
            rb.Z r0 = rb.Y.f37050a
            qb.m r1 = qb.n.f36508l8
            r1.getClass()
            int r1 = qb.m.f36507b
            if (r11 >= r1) goto Lc
            goto Ld
        Lc:
            r1 = r11
        Ld:
            int r1 = r1 - r11
            boolean r2 = r9 instanceof rb.C4367d
            r3 = 1
            if (r2 == 0) goto L45
            r2 = r9
            rb.d r2 = (rb.C4367d) r2
            int r4 = r2.f37074d
            switch(r4) {
                case 1: goto L1d;
                default: goto L1b;
            }
        L1b:
            r4 = 0
            goto L21
        L1d:
            java.lang.Object r4 = r2.f37075e
            rb.e r4 = (rb.InterfaceC4368e) r4
        L21:
            if (r4 == 0) goto L45
            A0.s r9 = new A0.s
            r5 = -3
            qb.a r6 = r2.f37073c
            int r7 = r2.f37072b
            if (r7 == r5) goto L33
            r5 = -2
            if (r7 == r5) goto L33
            if (r7 == 0) goto L33
            r1 = r7
            goto L3f
        L33:
            qb.a r5 = qb.EnumC4291a.f36456a
            r8 = 0
            if (r6 != r5) goto L3c
            if (r7 != 0) goto L3f
        L3a:
            r1 = r8
            goto L3f
        L3c:
            if (r11 != 0) goto L3a
            r1 = r3
        L3f:
            N9.i r2 = r2.f37071a
            r9.<init>(r1, r2, r6, r4)
            goto L4f
        L45:
            A0.s r2 = new A0.s
            qb.a r4 = qb.EnumC4291a.f36456a
            N9.j r5 = N9.j.f5971a
            r2.<init>(r1, r5, r4, r9)
            r9 = r2
        L4f:
            int r1 = r9.f59a
            java.lang.Object r2 = r9.f61c
            qb.a r2 = (qb.EnumC4291a) r2
            rb.V r11 = a(r11, r1, r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r0)
            if (r0 == 0) goto L62
            ob.B r0 = ob.EnumC4132B.f35551a
            goto L64
        L62:
            ob.B r0 = ob.EnumC4132B.f35554d
        L64:
            rb.L r1 = new rb.L
            r2 = 0
            java.lang.Object r4 = r9.f60b
            rb.e r4 = (rb.InterfaceC4368e) r4
            r1.<init>(r4, r11, r2)
            java.lang.Object r9 = r9.f62d
            N9.i r9 = (N9.i) r9
            N9.i r9 = ob.AbstractC4165u.b(r10, r9)
            ob.B r10 = ob.EnumC4132B.f35552b
            if (r0 != r10) goto L80
            ob.q0 r10 = new ob.q0
            r10.<init>(r9, r1)
            goto L85
        L80:
            ob.x0 r10 = new ob.x0
            r10.<init>(r9, r3)
        L85:
            r10.b0(r0, r10, r1)
            pa.c r9 = new pa.c
            r10 = 3
            r9.<init>(r11, r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.W.m(rb.e, ob.A, int):pa.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [G1.a, T] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object n(rb.InterfaceC4368e r5, P9.c r6) {
        /*
            boolean r0 = r6 instanceof rb.J
            if (r0 == 0) goto L13
            r0 = r6
            rb.J r0 = (rb.J) r0
            int r1 = r0.f37014c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37014c = r1
            goto L18
        L13:
            rb.J r0 = new rb.J
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f37013b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37014c
            G1.a r3 = sb.AbstractC4422c.f37301b
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            kotlin.jvm.internal.Ref$ObjectRef r5 = r0.f37012a
            I4.d.u(r6)
            goto L4e
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            I4.d.u(r6)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            r6.element = r3
            rb.K r2 = new rb.K
            r2.<init>(r6)
            r0.f37012a = r6
            r0.f37014c = r4
            java.lang.Object r5 = r5.collect(r2, r0)
            if (r5 != r1) goto L4d
            goto L52
        L4d:
            r5 = r6
        L4e:
            T r1 = r5.element
            if (r1 == r3) goto L53
        L52:
            return r1
        L53:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r6 = "Flow is empty"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: rb.W.n(rb.e, P9.c):java.lang.Object");
    }
}
