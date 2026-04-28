package r1;

import R0.AbstractC0619b;

/* JADX INFO: renamed from: r1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4327m implements InterfaceC4322h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f36728l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4310B f36729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.u f36730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f36731c = new boolean[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4325k f36732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4335u f36733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C4326l f36734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f36735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f36736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public R0.E f36737i;
    public boolean j;
    public long k;

    public C4327m(C4310B c4310b) {
        this.f36729a = c4310b;
        C4325k c4325k = new C4325k();
        c4325k.f36719e = new byte[128];
        this.f36732d = c4325k;
        this.k = -9223372036854775807L;
        this.f36733e = new C4335u(178);
        this.f36730b = new A0.u();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x027b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023f A[ADDED_TO_REGION] */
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
    public final void a(A0.u r26) {
        /*
            Method dump skipped, instruction units count: 663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.C4327m.a(A0.u):void");
    }

    @Override // r1.InterfaceC4322h
    public final void b(R0.p pVar, C4313E c4313e) {
        c4313e.a();
        c4313e.b();
        this.f36736h = c4313e.f36630e;
        c4313e.b();
        R0.E eTrack = pVar.track(c4313e.f36629d, 2);
        this.f36737i = eTrack;
        this.f36734f = new C4326l(eTrack);
        this.f36729a.b(pVar, c4313e);
    }

    @Override // r1.InterfaceC4322h
    public final void c(int i7, long j) {
        if (j != -9223372036854775807L) {
            this.k = j;
        }
    }

    @Override // r1.InterfaceC4322h
    public final void packetFinished() {
    }

    @Override // r1.InterfaceC4322h
    public final void seek() {
        AbstractC0619b.d(this.f36731c);
        C4325k c4325k = this.f36732d;
        c4325k.f36715a = false;
        c4325k.f36717c = 0;
        c4325k.f36716b = 0;
        C4326l c4326l = this.f36734f;
        if (c4326l != null) {
            c4326l.f36721b = false;
            c4326l.f36722c = false;
            c4326l.f36723d = false;
            c4326l.f36724e = -1;
        }
        C4335u c4335u = this.f36733e;
        if (c4335u != null) {
            c4335u.c();
        }
        this.f36735g = 0L;
        this.k = -9223372036854775807L;
    }
}
