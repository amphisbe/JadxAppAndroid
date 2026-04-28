package y6;

/* JADX INFO: renamed from: y6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4681a implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4681a f39566a = new C4681a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f39567b = I6.c.a("arch");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f39568c = I6.c.a("libraryName");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f39569d = I6.c.a("buildId");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        C4680E c4680e = (C4680E) ((p0) obj);
        eVar.a(f39567b, c4680e.f39455a);
        eVar.a(f39568c, c4680e.f39456b);
        eVar.a(f39569d, c4680e.f39457c);
    }
}
