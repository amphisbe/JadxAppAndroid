package r1;

import R0.AbstractC0619b;

/* JADX INFO: renamed from: r1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4330p implements InterfaceC4322h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4310B f36768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36770c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f36774g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f36776i;
    public R0.E j;
    public C4329o k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f36777l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f36779n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f36775h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4335u f36771d = new C4335u(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4335u f36772e = new C4335u(8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C4335u f36773f = new C4335u(6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f36778m = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final A0.u f36780o = new A0.u();

    public C4330p(C4310B c4310b, boolean z3, boolean z7) {
        this.f36768a = c4310b;
        this.f36769b = z3;
        this.f36770c = z7;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x021c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // r1.InterfaceC4322h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(A0.u r29) {
        /*
            Method dump skipped, instruction units count: 727
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.C4330p.a(A0.u):void");
    }

    @Override // r1.InterfaceC4322h
    public final void b(R0.p pVar, C4313E c4313e) {
        c4313e.a();
        c4313e.b();
        this.f36776i = c4313e.f36630e;
        c4313e.b();
        R0.E eTrack = pVar.track(c4313e.f36629d, 2);
        this.j = eTrack;
        this.k = new C4329o(eTrack, this.f36769b, this.f36770c);
        this.f36768a.b(pVar, c4313e);
    }

    @Override // r1.InterfaceC4322h
    public final void c(int i7, long j) {
        if (j != -9223372036854775807L) {
            this.f36778m = j;
        }
        this.f36779n = ((i7 & 2) != 0) | this.f36779n;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(byte[] r18, int r19, int r20) {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.C4330p.d(byte[], int, int):void");
    }

    @Override // r1.InterfaceC4322h
    public final void packetFinished() {
    }

    @Override // r1.InterfaceC4322h
    public final void seek() {
        this.f36774g = 0L;
        this.f36779n = false;
        this.f36778m = -9223372036854775807L;
        AbstractC0619b.d(this.f36775h);
        this.f36771d.c();
        this.f36772e.c();
        this.f36773f.c();
        C4329o c4329o = this.k;
        if (c4329o != null) {
            c4329o.k = false;
            c4329o.f36764o = false;
            C4328n c4328n = c4329o.f36763n;
            c4328n.f36739b = false;
            c4328n.f36738a = false;
        }
    }
}
