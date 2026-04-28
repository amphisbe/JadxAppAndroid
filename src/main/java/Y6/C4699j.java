package y6;

import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: renamed from: y6.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4699j implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4699j f39652a = new C4699j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f39653b = I6.c.a("generator");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f39654c = I6.c.a("identifier");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f39655d = I6.c.a("appQualitySessionId");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f39656e = I6.c.a("startedAt");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I6.c f39657f = I6.c.a("endedAt");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I6.c f39658g = I6.c.a("crashed");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final I6.c f39659h = I6.c.a(MBridgeConstans.DYNAMIC_VIEW_WX_APP);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final I6.c f39660i = I6.c.a("user");
    public static final I6.c j = I6.c.a("os");
    public static final I6.c k = I6.c.a("device");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final I6.c f39661l = I6.c.a("events");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final I6.c f39662m = I6.c.a("generatorType");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        J j9 = (J) ((N0) obj);
        eVar.a(f39653b, j9.f39475a);
        eVar.a(f39654c, j9.f39476b.getBytes(O0.f39516a));
        eVar.a(f39655d, j9.f39477c);
        eVar.d(f39656e, j9.f39478d);
        eVar.a(f39657f, j9.f39479e);
        eVar.e(f39658g, j9.f39480f);
        eVar.a(f39659h, j9.f39481g);
        eVar.a(f39660i, j9.f39482h);
        eVar.a(j, j9.f39483i);
        eVar.a(k, j9.j);
        eVar.a(f39661l, j9.k);
        eVar.c(f39662m, j9.f39484l);
    }
}
