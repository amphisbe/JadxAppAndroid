package y6;

/* JADX INFO: renamed from: y6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4691f implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4691f f39619a = new C4691f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f39620b = I6.c.a("filename");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f39621c = I6.c.a("contents");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        H h9 = (H) ((s0) obj);
        eVar.a(f39620b, h9.f39462a);
        eVar.a(f39621c, h9.f39463b);
    }
}
