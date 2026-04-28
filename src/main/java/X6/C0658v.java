package X6;

import rb.InterfaceC4369f;

/* JADX INFO: renamed from: X6.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0658v implements InterfaceC4369f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8472b;

    public /* synthetic */ C0658v(Object obj, int i7) {
        this.f8471a = i7;
        this.f8472b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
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
    @Override // rb.InterfaceC4369f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r5, N9.d r6) {
        /*
            r4 = this;
            int r0 = r4.f8471a
            switch(r0) {
                case 0: goto L5b;
                case 1: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r6 = r4.f8472b
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
            r6.element = r5
            sb.a r5 = new sb.a
            r5.<init>(r4)
            throw r5
        L11:
            boolean r0 = r6 instanceof rb.C4374k
            if (r0 == 0) goto L24
            r0 = r6
            rb.k r0 = (rb.C4374k) r0
            int r1 = r0.f37106c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L24
            int r1 = r1 - r2
            r0.f37106c = r1
            goto L29
        L24:
            rb.k r0 = new rb.k
            r0.<init>(r4, r6)
        L29:
            java.lang.Object r6 = r0.f37104a
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f37106c
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            I4.d.u(r6)
            goto L58
        L38:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L40:
            I4.d.u(r6)
            if (r5 != 0) goto L47
            G1.a r5 = sb.AbstractC4422c.f37301b
        L47:
            r0.f37106c = r3
            java.lang.Object r6 = r4.f8472b
            qb.x r6 = (qb.x) r6
            qb.w r6 = (qb.w) r6
            qb.j r6 = r6.f36522d
            java.lang.Object r5 = r6.e(r0, r5)
            if (r5 != r1) goto L58
            goto L5a
        L58:
            J9.A r1 = J9.A.f4453a
        L5a:
            return r1
        L5b:
            X6.n r5 = (X6.C0651n) r5
            java.lang.Object r6 = r4.f8472b
            X6.E r6 = (X6.E) r6
            java.util.concurrent.atomic.AtomicReference r6 = r6.f8335c
            r6.set(r5)
            J9.A r5 = J9.A.f4453a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X6.C0658v.emit(java.lang.Object, N9.d):java.lang.Object");
    }
}
