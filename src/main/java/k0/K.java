package k0;

import com.kuaishou.weapon.p0.bg;
import d4.C3303a;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ob.AbstractC4133C;
import ob.C4162q;
import ob.InterfaceC4131A;
import rb.InterfaceC4368e;
import rb.W;
import rb.c0;

/* JADX INFO: loaded from: classes.dex */
public final class K implements InterfaceC3743i {
    public static final LinkedHashSet j = new LinkedHashSet();
    public static final Object k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lambda f33601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3747m f33602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC3736b f33603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3303a f33604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J9.n f33606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c0 f33607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f33608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Y1.h f33609i;

    /* JADX WARN: Multi-variable type inference failed */
    public K(W9.a produceFile, InterfaceC3747m serializer, List initTasksList, InterfaceC3736b corruptionHandler, InterfaceC4131A scope) {
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
        Intrinsics.checkNotNullParameter(corruptionHandler, "corruptionHandler");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f33601a = (Lambda) produceFile;
        this.f33602b = serializer;
        this.f33603c = corruptionHandler;
        this.f33604d = new C3303a(new y(this, null));
        this.f33605e = bg.k;
        this.f33606f = C8.a.l(new Ab.f(this, 24));
        this.f33607g = W.c(M.f33610a);
        this.f33608h = K9.t.c1(initTasksList);
        this.f33609i = new Y1.h(scope, new Ab.a(this, 16), t.f33644e, new u(this, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r2v10, types: [P9.j, W9.p] */
    /* JADX WARN: Type inference failed for: r2v3, types: [P9.j, W9.p] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, k0.K] */
    /* JADX WARN: Type inference failed for: r8v10, types: [k0.K] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(k0.K r8, k0.q r9, P9.c r10) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.K.b(k0.K, k0.q, P9.c):java.lang.Object");
    }

    @Override // k0.InterfaceC3743i
    public final Object a(W9.p pVar, N9.d dVar) throws Throwable {
        C4162q c4162qA = AbstractC4133C.a();
        this.f33609i.C(new q(pVar, c4162qA, (L) this.f33607g.getValue(), dVar.getContext()));
        Object objS = c4162qA.s(dVar);
        O9.a aVar = O9.a.f6161a;
        return objS;
    }

    public final File c() {
        return (File) this.f33606f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(P9.c r13) throws k0.C3735a, java.io.FileNotFoundException {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.K.d(P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(P9.c r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof k0.D
            if (r0 == 0) goto L13
            r0 = r5
            k0.D r0 = (k0.D) r0
            int r1 = r0.f33570d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33570d = r1
            goto L18
        L13:
            k0.D r0 = new k0.D
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f33568b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f33570d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            k0.K r0 = r0.f33567a
            I4.d.u(r5)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r5 = move-exception
            goto L48
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            I4.d.u(r5)
            r0.f33567a = r4     // Catch: java.lang.Throwable -> L46
            r0.f33570d = r3     // Catch: java.lang.Throwable -> L46
            java.lang.Object r5 = r4.d(r0)     // Catch: java.lang.Throwable -> L46
            if (r5 != r1) goto L41
            return r1
        L41:
            J9.A r5 = J9.A.f4453a
            return r5
        L44:
            r0 = r4
            goto L48
        L46:
            r5 = move-exception
            goto L44
        L48:
            rb.c0 r0 = r0.f33607g
            k0.l r1 = new k0.l
            r1.<init>(r5)
            r0.getClass()
            r2 = 0
            r0.h(r2, r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.K.e(P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(P9.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof k0.E
            if (r0 == 0) goto L13
            r0 = r5
            k0.E r0 = (k0.E) r0
            int r1 = r0.f33574d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33574d = r1
            goto L18
        L13:
            k0.E r0 = new k0.E
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f33572b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f33574d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            k0.K r0 = r0.f33571a
            I4.d.u(r5)     // Catch: java.lang.Throwable -> L29
            goto L53
        L29:
            r5 = move-exception
            goto L45
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            I4.d.u(r5)
            r0.f33571a = r4     // Catch: java.lang.Throwable -> L43
            r0.f33574d = r3     // Catch: java.lang.Throwable -> L43
            java.lang.Object r5 = r4.d(r0)     // Catch: java.lang.Throwable -> L43
            if (r5 != r1) goto L53
            return r1
        L41:
            r0 = r4
            goto L45
        L43:
            r5 = move-exception
            goto L41
        L45:
            rb.c0 r0 = r0.f33607g
            k0.l r1 = new k0.l
            r1.<init>(r5)
            r0.getClass()
            r5 = 0
            r0.h(r5, r1)
        L53:
            J9.A r5 = J9.A.f4453a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.K.f(P9.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12, types: [k0.K] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [N9.d, k0.F] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [k0.K] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v2, types: [k0.m] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(P9.c r5) throws java.io.FileNotFoundException {
        /*
            r4 = this;
            boolean r0 = r5 instanceof k0.F
            if (r0 == 0) goto L13
            r0 = r5
            k0.F r0 = (k0.F) r0
            int r1 = r0.f33579e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33579e = r1
            goto L18
        L13:
            k0.F r0 = new k0.F
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f33577c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f33579e
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.io.FileInputStream r1 = r0.f33576b
            k0.K r0 = r0.f33575a
            I4.d.u(r5)     // Catch: java.lang.Throwable -> L2b
            goto L53
        L2b:
            r5 = move-exception
            goto L5e
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            I4.d.u(r5)
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L64
            java.io.File r2 = r4.c()     // Catch: java.io.FileNotFoundException -> L64
            r5.<init>(r2)     // Catch: java.io.FileNotFoundException -> L64
            k0.m r2 = r4.f33602b     // Catch: java.lang.Throwable -> L5a
            r0.f33575a = r4     // Catch: java.lang.Throwable -> L5a
            r0.f33576b = r5     // Catch: java.lang.Throwable -> L5a
            r0.f33579e = r3     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r0 = r2.readFrom(r5, r0)     // Catch: java.lang.Throwable -> L5a
            if (r0 != r1) goto L50
            return r1
        L50:
            r1 = r5
            r5 = r0
            r0 = r4
        L53:
            r2 = 0
            y6.u0.e(r1, r2)     // Catch: java.io.FileNotFoundException -> L58
            return r5
        L58:
            r5 = move-exception
            goto L66
        L5a:
            r0 = move-exception
            r1 = r5
            r5 = r0
            r0 = r4
        L5e:
            throw r5     // Catch: java.lang.Throwable -> L5f
        L5f:
            r2 = move-exception
            y6.u0.e(r1, r5)     // Catch: java.io.FileNotFoundException -> L58
            throw r2     // Catch: java.io.FileNotFoundException -> L58
        L64:
            r5 = move-exception
            r0 = r4
        L66:
            java.io.File r1 = r0.c()
            boolean r1 = r1.exists()
            if (r1 != 0) goto L77
            k0.m r5 = r0.f33602b
            java.lang.Object r5 = r5.getDefaultValue()
            return r5
        L77:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.K.g(P9.c):java.lang.Object");
    }

    @Override // k0.InterfaceC3743i
    public final InterfaceC4368e getData() {
        return this.f33604d;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(P9.c r8) throws k0.C3735a, java.io.FileNotFoundException {
        /*
            r7 = this;
            boolean r0 = r8 instanceof k0.G
            if (r0 == 0) goto L13
            r0 = r8
            k0.G r0 = (k0.G) r0
            int r1 = r0.f33584e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33584e = r1
            goto L18
        L13:
            k0.G r0 = new k0.G
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f33582c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f33584e
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L53
            if (r2 == r5) goto L49
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r1 = r0.f33581b
            java.lang.Object r0 = r0.f33580a
            k0.a r0 = (k0.C3735a) r0
            I4.d.u(r8)     // Catch: java.io.IOException -> L33
            goto L87
        L33:
            r8 = move-exception
            goto L8c
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3d:
            java.lang.Object r2 = r0.f33581b
            k0.a r2 = (k0.C3735a) r2
            java.lang.Object r4 = r0.f33580a
            k0.K r4 = (k0.K) r4
            I4.d.u(r8)
            goto L79
        L49:
            java.lang.Object r2 = r0.f33580a
            k0.K r2 = (k0.K) r2
            I4.d.u(r8)     // Catch: k0.C3735a -> L51
            goto L61
        L51:
            r8 = move-exception
            goto L66
        L53:
            I4.d.u(r8)
            r0.f33580a = r7     // Catch: k0.C3735a -> L64
            r0.f33584e = r5     // Catch: k0.C3735a -> L64
            java.lang.Object r8 = r7.g(r0)     // Catch: k0.C3735a -> L64
            if (r8 != r1) goto L61
            return r1
        L61:
            return r8
        L62:
            r2 = r7
            goto L66
        L64:
            r8 = move-exception
            goto L62
        L66:
            k0.b r5 = r2.f33603c
            r0.f33580a = r2
            r0.f33581b = r8
            r0.f33584e = r4
            java.lang.Object r4 = r5.b(r8)
            if (r4 != r1) goto L75
            return r1
        L75:
            r6 = r2
            r2 = r8
            r8 = r4
            r4 = r6
        L79:
            r0.f33580a = r2     // Catch: java.io.IOException -> L8a
            r0.f33581b = r8     // Catch: java.io.IOException -> L8a
            r0.f33584e = r3     // Catch: java.io.IOException -> L8a
            java.lang.Object r0 = r4.j(r8, r0)     // Catch: java.io.IOException -> L8a
            if (r0 != r1) goto L86
            return r1
        L86:
            r1 = r8
        L87:
            return r1
        L88:
            r0 = r2
            goto L8c
        L8a:
            r8 = move-exception
            goto L88
        L8c:
            y6.u0.b(r0, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.K.h(P9.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(W9.p r10, N9.i r11, P9.c r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof k0.H
            if (r0 == 0) goto L13
            r0 = r12
            k0.H r0 = (k0.H) r0
            int r1 = r0.f33590f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33590f = r1
            goto L18
        L13:
            k0.H r0 = new k0.H
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.f33588d
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f33590f
            java.lang.String r3 = "Data in DataStore was mutated but DataStore is only compatible with Immutable types."
            r4 = 0
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L47
            if (r2 == r6) goto L3b
            if (r2 != r5) goto L33
            java.lang.Object r10 = r0.f33586b
            k0.K r11 = r0.f33585a
            I4.d.u(r12)
            goto La0
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            java.lang.Object r10 = r0.f33587c
            java.lang.Object r11 = r0.f33586b
            k0.c r11 = (k0.C3737c) r11
            k0.K r2 = r0.f33585a
            I4.d.u(r12)
            goto L7a
        L47:
            I4.d.u(r12)
            rb.c0 r12 = r9.f33607g
            java.lang.Object r12 = r12.getValue()
            k0.c r12 = (k0.C3737c) r12
            java.lang.Object r2 = r12.f33611a
            if (r2 == 0) goto L5b
            int r2 = r2.hashCode()
            goto L5c
        L5b:
            r2 = r4
        L5c:
            int r8 = r12.f33612b
            if (r2 != r8) goto Lba
            k0.I r2 = new k0.I
            java.lang.Object r8 = r12.f33611a
            r2.<init>(r10, r8, r7)
            r0.f33585a = r9
            r0.f33586b = r12
            r0.f33587c = r8
            r0.f33590f = r6
            java.lang.Object r10 = ob.AbstractC4133C.G(r11, r2, r0)
            if (r10 != r1) goto L76
            return r1
        L76:
            r2 = r9
            r11 = r12
            r12 = r10
            r10 = r8
        L7a:
            java.lang.Object r6 = r11.f33611a
            if (r6 == 0) goto L83
            int r6 = r6.hashCode()
            goto L84
        L83:
            r6 = r4
        L84:
            int r11 = r11.f33612b
            if (r6 != r11) goto Lb4
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r11 == 0) goto L8f
            goto Lb3
        L8f:
            r0.f33585a = r2
            r0.f33586b = r12
            r0.f33587c = r7
            r0.f33590f = r5
            java.lang.Object r10 = r2.j(r12, r0)
            if (r10 != r1) goto L9e
            return r1
        L9e:
            r10 = r12
            r11 = r2
        La0:
            rb.c0 r11 = r11.f33607g
            k0.c r12 = new k0.c
            if (r10 == 0) goto Laa
            int r4 = r10.hashCode()
        Laa:
            r12.<init>(r10, r4)
            r11.getClass()
            r11.h(r7, r12)
        Lb3:
            return r10
        Lb4:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>(r3)
            throw r10
        Lba:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>(r3)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.K.i(W9.p, N9.i, P9.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(java.lang.Object r8, P9.c r9) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.K.j(java.lang.Object, P9.c):java.lang.Object");
    }
}
