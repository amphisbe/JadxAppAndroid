package r1;

import R0.AbstractC0619b;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: r1.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4332r implements InterfaceC4322h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4310B f36792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f36793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public R0.E f36794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C4331q f36795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36796e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f36801l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f36797f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4335u f36798g = new C4335u(32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4335u f36799h = new C4335u(33);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C4335u f36800i = new C4335u(34);
    public final C4335u j = new C4335u(39);
    public final C4335u k = new C4335u(40);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f36802m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final A0.u f36803n = new A0.u();

    public C4332r(C4310B c4310b) {
        this.f36792a = c4310b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cd  */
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
    public final void a(A0.u r43) {
        /*
            Method dump skipped, instruction units count: 1216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.C4332r.a(A0.u):void");
    }

    @Override // r1.InterfaceC4322h
    public final void b(R0.p pVar, C4313E c4313e) {
        c4313e.a();
        c4313e.b();
        this.f36793b = c4313e.f36630e;
        c4313e.b();
        R0.E eTrack = pVar.track(c4313e.f36629d, 2);
        this.f36794c = eTrack;
        this.f36795d = new C4331q(eTrack);
        this.f36792a.b(pVar, c4313e);
    }

    @Override // r1.InterfaceC4322h
    public final void c(int i7, long j) {
        if (j != -9223372036854775807L) {
            this.f36802m = j;
        }
    }

    public final void d(int i7, int i9, byte[] bArr) {
        C4331q c4331q = this.f36795d;
        if (c4331q.f36786f) {
            int i10 = c4331q.f36784d;
            int i11 = (i7 + 2) - i10;
            if (i11 < i9) {
                c4331q.f36787g = (bArr[i11] & ByteCompanionObject.MIN_VALUE) != 0;
                c4331q.f36786f = false;
            } else {
                c4331q.f36784d = (i9 - i7) + i10;
            }
        }
        if (!this.f36796e) {
            this.f36798g.a(bArr, i7, i9);
            this.f36799h.a(bArr, i7, i9);
            this.f36800i.a(bArr, i7, i9);
        }
        this.j.a(bArr, i7, i9);
        this.k.a(bArr, i7, i9);
    }

    @Override // r1.InterfaceC4322h
    public final void packetFinished() {
    }

    @Override // r1.InterfaceC4322h
    public final void seek() {
        this.f36801l = 0L;
        this.f36802m = -9223372036854775807L;
        AbstractC0619b.d(this.f36797f);
        this.f36798g.c();
        this.f36799h.c();
        this.f36800i.c();
        this.j.c();
        this.k.c();
        C4331q c4331q = this.f36795d;
        if (c4331q != null) {
            c4331q.f36786f = false;
            c4331q.f36787g = false;
            c4331q.f36788h = false;
            c4331q.f36789i = false;
            c4331q.j = false;
        }
    }
}
