package n5;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f34965a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f34966b = I6.c.a("networkType");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f34967c = I6.c.a("mobileSubtype");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        v vVar = (v) ((I) obj);
        eVar.a(f34966b, vVar.f35001a);
        eVar.a(f34967c, vVar.f35002b);
    }
}
