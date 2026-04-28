package D2;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class D implements B2.e {
    public static final X2.j j = new X2.j(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E2.f f1244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B2.e f1245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B2.e f1246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class f1249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final B2.h f1250h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B2.l f1251i;

    public D(E2.f fVar, B2.e eVar, B2.e eVar2, int i7, int i9, B2.l lVar, Class cls, B2.h hVar) {
        this.f1244b = fVar;
        this.f1245c = eVar;
        this.f1246d = eVar2;
        this.f1247e = i7;
        this.f1248f = i9;
        this.f1251i = lVar;
        this.f1249g = cls;
        this.f1250h = hVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // B2.e
    public final void b(MessageDigest messageDigest) {
        Object objE;
        E2.f fVar = this.f1244b;
        synchronized (fVar) {
            E2.e eVar = fVar.f2100b;
            E2.h hVarD0 = (E2.h) ((ArrayDeque) eVar.f369a).poll();
            if (hVarD0 == null) {
                hVarD0 = eVar.D0();
            }
            E2.d dVar = (E2.d) hVarD0;
            dVar.f2096b = 8;
            dVar.f2097c = byte[].class;
            objE = fVar.e(dVar, byte[].class);
        }
        byte[] bArr = (byte[]) objE;
        ByteBuffer.wrap(bArr).putInt(this.f1247e).putInt(this.f1248f).array();
        this.f1246d.b(messageDigest);
        this.f1245c.b(messageDigest);
        messageDigest.update(bArr);
        B2.l lVar = this.f1251i;
        if (lVar != null) {
            lVar.b(messageDigest);
        }
        this.f1250h.b(messageDigest);
        X2.j jVar = j;
        Class cls = this.f1249g;
        byte[] bytes = (byte[]) jVar.a(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(B2.e.f471a);
            jVar.d(cls, bytes);
        }
        messageDigest.update(bytes);
        this.f1244b.g(bArr);
    }

    @Override // B2.e
    public final boolean equals(Object obj) {
        if (!(obj instanceof D)) {
            return false;
        }
        D d9 = (D) obj;
        return this.f1248f == d9.f1248f && this.f1247e == d9.f1247e && X2.m.a(this.f1251i, d9.f1251i) && this.f1249g.equals(d9.f1249g) && this.f1245c.equals(d9.f1245c) && this.f1246d.equals(d9.f1246d) && this.f1250h.equals(d9.f1250h);
    }

    @Override // B2.e
    public final int hashCode() {
        int iHashCode = ((((this.f1246d.hashCode() + (this.f1245c.hashCode() * 31)) * 31) + this.f1247e) * 31) + this.f1248f;
        B2.l lVar = this.f1251i;
        if (lVar != null) {
            iHashCode = (iHashCode * 31) + lVar.hashCode();
        }
        return this.f1250h.f477b.hashCode() + ((this.f1249g.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f1245c + ", signature=" + this.f1246d + ", width=" + this.f1247e + ", height=" + this.f1248f + ", decodedResourceClass=" + this.f1249g + ", transformation='" + this.f1251i + "', options=" + this.f1250h + '}';
    }
}
