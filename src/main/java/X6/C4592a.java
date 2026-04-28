package x6;

/* JADX INFO: renamed from: x6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4592a implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4592a f38740a = new C4592a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f38741b = I6.c.a("rolloutId");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f38742c = I6.c.a("parameterKey");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f38743d = I6.c.a("parameterValue");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f38744e = I6.c.a("variantId");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I6.c f38745f = I6.c.a("templateVersion");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        C4593b c4593b = (C4593b) ((AbstractC4604m) obj);
        eVar.a(f38741b, c4593b.f38746b);
        eVar.a(f38742c, c4593b.f38747c);
        eVar.a(f38743d, c4593b.f38748d);
        eVar.a(f38744e, c4593b.f38749e);
        eVar.d(f38745f, c4593b.f38750f);
    }
}
