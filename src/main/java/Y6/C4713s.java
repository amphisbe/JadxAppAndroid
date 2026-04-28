package y6;

import com.unity3d.services.ads.adunit.AdUnitActivity;

/* JADX INFO: renamed from: y6.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4713s implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4713s f39733a = new C4713s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f39734b = I6.c.a("batteryLevel");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f39735c = I6.c.a("batteryVelocity");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f39736d = I6.c.a("proximityOn");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f39737e = I6.c.a(AdUnitActivity.EXTRA_ORIENTATION);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I6.c f39738f = I6.c.a("ramUsed");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I6.c f39739g = I6.c.a("diskUsed");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        C4686c0 c4686c0 = (C4686c0) ((F0) obj);
        eVar.a(f39734b, c4686c0.f39593a);
        eVar.c(f39735c, c4686c0.f39594b);
        eVar.e(f39736d, c4686c0.f39595c);
        eVar.c(f39737e, c4686c0.f39596d);
        eVar.d(f39738f, c4686c0.f39597e);
        eVar.d(f39739g, c4686c0.f39598f);
    }
}
