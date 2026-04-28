package n5;

import com.applovin.sdk.AppLovinEventTypes;

/* JADX INFO: renamed from: n5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4024b implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4024b f34922a = new C4024b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f34923b = I6.c.a("sdkVersion");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f34924c = I6.c.a("model");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f34925d = I6.c.a("hardware");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f34926e = I6.c.a("device");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I6.c f34927f = I6.c.a(AppLovinEventTypes.USER_VIEWED_PRODUCT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I6.c f34928g = I6.c.a("osBuild");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final I6.c f34929h = I6.c.a("manufacturer");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final I6.c f34930i = I6.c.a("fingerprint");
    public static final I6.c j = I6.c.a("locale");
    public static final I6.c k = I6.c.a("country");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final I6.c f34931l = I6.c.a("mccMnc");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final I6.c f34932m = I6.c.a("applicationBuild");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        l lVar = (l) ((AbstractC4023a) obj);
        eVar.a(f34923b, lVar.f34968a);
        eVar.a(f34924c, lVar.f34969b);
        eVar.a(f34925d, lVar.f34970c);
        eVar.a(f34926e, lVar.f34971d);
        eVar.a(f34927f, lVar.f34972e);
        eVar.a(f34928g, lVar.f34973f);
        eVar.a(f34929h, lVar.f34974g);
        eVar.a(f34930i, lVar.f34975h);
        eVar.a(j, lVar.f34976i);
        eVar.a(k, lVar.j);
        eVar.a(f34931l, lVar.k);
        eVar.a(f34932m, lVar.f34977l);
    }
}
