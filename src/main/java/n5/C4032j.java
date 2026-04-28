package n5;

/* JADX INFO: renamed from: n5.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4032j implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4032j f34957a = new C4032j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f34958b = I6.c.a("requestTimeMs");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f34959c = I6.c.a("requestUptimeMs");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f34960d = I6.c.a("clientInfo");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f34961e = I6.c.a("logSource");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I6.c f34962f = I6.c.a("logSourceName");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I6.c f34963g = I6.c.a("logEvent");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final I6.c f34964h = I6.c.a("qosTier");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        t tVar = (t) ((F) obj);
        eVar.d(f34958b, tVar.f34994a);
        eVar.d(f34959c, tVar.f34995b);
        eVar.a(f34960d, tVar.f34996c);
        eVar.a(f34961e, tVar.f34997d);
        eVar.a(f34962f, tVar.f34998e);
        eVar.a(f34963g, tVar.f34999f);
        eVar.a(f34964h, J.f34920a);
    }
}
