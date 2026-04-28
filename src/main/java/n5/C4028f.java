package n5;

/* JADX INFO: renamed from: n5.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4028f implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4028f f34941a = new C4028f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f34942b = I6.c.a("clearBlob");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f34943c = I6.c.a("encryptedBlob");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        p pVar = (p) ((B) obj);
        eVar.a(f34942b, pVar.f34981a);
        eVar.a(f34943c, pVar.f34982b);
    }
}
