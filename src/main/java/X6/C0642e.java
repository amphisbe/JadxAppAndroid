package X6;

/* JADX INFO: renamed from: X6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0642e implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0642e f8416a = new C0642e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f8417b = I6.c.a("performance");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f8418c = I6.c.a("crashlytics");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f8419d = I6.c.a("sessionSamplingRate");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        C0647j c0647j = (C0647j) obj;
        I6.e eVar = (I6.e) obj2;
        eVar.a(f8417b, c0647j.f8442a);
        eVar.a(f8418c, c0647j.f8443b);
        eVar.b(f8419d, c0647j.f8444c);
    }
}
