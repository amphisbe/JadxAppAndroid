package y6;

/* JADX INFO: renamed from: y6.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4703l implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4703l f39676a = new C4703l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f39677b = I6.c.a("baseAddress");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f39678c = I6.c.a("size");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f39679d = I6.c.a("name");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f39680e = I6.c.a("uuid");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        T t10 = (T) ((x0) obj);
        eVar.d(f39677b, t10.f39535a);
        eVar.d(f39678c, t10.f39536b);
        eVar.a(f39679d, t10.f39537c);
        String str = t10.f39538d;
        eVar.a(f39680e, str != null ? str.getBytes(O0.f39516a) : null);
    }
}
