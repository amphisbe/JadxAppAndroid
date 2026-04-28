package r1;

import R0.AbstractC0619b;

/* JADX INFO: renamed from: r1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4324j implements InterfaceC4322h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final double[] f36699q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f36700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public R0.E f36701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4310B f36702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A0.u f36703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4335u f36704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f36705f = new boolean[4];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4323i f36706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f36707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f36708i;
    public boolean j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f36709l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f36710m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f36711n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f36712o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f36713p;

    public C4324j(C4310B c4310b) {
        this.f36702c = c4310b;
        C4323i c4323i = new C4323i();
        c4323i.f36698d = new byte[128];
        this.f36706g = c4323i;
        if (c4310b != null) {
            this.f36704e = new C4335u(178);
            this.f36703d = new A0.u();
        } else {
            this.f36704e = null;
            this.f36703d = null;
        }
        this.f36709l = -9223372036854775807L;
        this.f36711n = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x018e  */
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
    public final void a(A0.u r27) {
        /*
            Method dump skipped, instruction units count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.C4324j.a(A0.u):void");
    }

    @Override // r1.InterfaceC4322h
    public final void b(R0.p pVar, C4313E c4313e) {
        c4313e.a();
        c4313e.b();
        this.f36700a = c4313e.f36630e;
        c4313e.b();
        this.f36701b = pVar.track(c4313e.f36629d, 2);
        C4310B c4310b = this.f36702c;
        if (c4310b != null) {
            c4310b.b(pVar, c4313e);
        }
    }

    @Override // r1.InterfaceC4322h
    public final void c(int i7, long j) {
        this.f36709l = j;
    }

    @Override // r1.InterfaceC4322h
    public final void packetFinished() {
    }

    @Override // r1.InterfaceC4322h
    public final void seek() {
        AbstractC0619b.d(this.f36705f);
        C4323i c4323i = this.f36706g;
        c4323i.f36695a = false;
        c4323i.f36696b = 0;
        c4323i.f36697c = 0;
        C4335u c4335u = this.f36704e;
        if (c4335u != null) {
            c4335u.c();
        }
        this.f36707h = 0L;
        this.f36708i = false;
        this.f36709l = -9223372036854775807L;
        this.f36711n = -9223372036854775807L;
    }
}
