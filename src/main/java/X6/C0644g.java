package X6;

/* JADX INFO: renamed from: X6.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0644g implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0644g f8425a = new C0644g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f8426b = I6.c.a("eventType");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f8427c = I6.c.a("sessionData");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f8428d = I6.c.a("applicationInfo");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        G g10 = (G) obj;
        I6.e eVar = (I6.e) obj2;
        g10.getClass();
        eVar.a(f8426b, EnumC0648k.SESSION_START);
        eVar.a(f8427c, g10.f8341a);
        eVar.a(f8428d, g10.f8342b);
    }
}
