package y6;

/* JADX INFO: renamed from: y6.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4697i implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4697i f39638a = new C4697i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f39639b = I6.c.a("arch");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f39640c = I6.c.a("model");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f39641d = I6.c.a("cores");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f39642e = I6.c.a("ram");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I6.c f39643f = I6.c.a("diskSpace");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I6.c f39644g = I6.c.a("simulator");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final I6.c f39645h = I6.c.a("state");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final I6.c f39646i = I6.c.a("manufacturer");
    public static final I6.c j = I6.c.a("modelClass");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        N n10 = (N) ((w0) obj);
        eVar.c(f39639b, n10.f39500a);
        eVar.a(f39640c, n10.f39501b);
        eVar.c(f39641d, n10.f39502c);
        eVar.d(f39642e, n10.f39503d);
        eVar.d(f39643f, n10.f39504e);
        eVar.e(f39644g, n10.f39505f);
        eVar.c(f39645h, n10.f39506g);
        eVar.a(f39646i, n10.f39507h);
        eVar.a(j, n10.f39508i);
    }
}
