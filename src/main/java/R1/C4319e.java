package r1;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import y0.C4654p;
import y0.C4655q;

/* JADX INFO: renamed from: r1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4319e implements InterfaceC4322h {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f36658v = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36659a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f36663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public R0.E f36664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public R0.E f36665g;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f36668l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f36671o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f36672p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f36674r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public R0.E f36676t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f36677u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.t f36660b = new A0.t(new byte[7], 7);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A0.u f36661c = new A0.u(Arrays.copyOf(f36658v, 10));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36666h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36667i = 0;
    public int j = 256;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f36669m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f36670n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f36673q = -9223372036854775807L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f36675s = -9223372036854775807L;

    public C4319e(boolean z3, String str) {
        this.f36659a = z3;
        this.f36662d = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02fd  */
    /* JADX WARN: Type inference failed for: r24v0, types: [A0.u] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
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
    @Override // r1.InterfaceC4322h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(A0.u r24) throws y0.H {
        /*
            Method dump skipped, instruction units count: 799
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.C4319e.a(A0.u):void");
    }

    @Override // r1.InterfaceC4322h
    public final void b(R0.p pVar, C4313E c4313e) {
        c4313e.a();
        c4313e.b();
        this.f36663e = c4313e.f36630e;
        c4313e.b();
        R0.E eTrack = pVar.track(c4313e.f36629d, 1);
        this.f36664f = eTrack;
        this.f36676t = eTrack;
        if (!this.f36659a) {
            this.f36665g = new R0.m();
            return;
        }
        c4313e.a();
        c4313e.b();
        R0.E eTrack2 = pVar.track(c4313e.f36629d, 5);
        this.f36665g = eTrack2;
        C4654p c4654p = new C4654p();
        c4313e.b();
        c4654p.f39138a = c4313e.f36630e;
        c4654p.k = MimeTypes.APPLICATION_ID3;
        eTrack2.a(new C4655q(c4654p));
    }

    @Override // r1.InterfaceC4322h
    public final void c(int i7, long j) {
        if (j != -9223372036854775807L) {
            this.f36675s = j;
        }
    }

    @Override // r1.InterfaceC4322h
    public final void packetFinished() {
    }

    @Override // r1.InterfaceC4322h
    public final void seek() {
        this.f36675s = -9223372036854775807L;
        this.f36668l = false;
        this.f36666h = 0;
        this.f36667i = 0;
        this.j = 256;
    }
}
