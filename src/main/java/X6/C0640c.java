package X6;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: renamed from: X6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0640c implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0640c f8402a = new C0640c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f8403b = I6.c.a(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f8404c = I6.c.a("versionName");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f8405d = I6.c.a("appBuildVersion");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f8406e = I6.c.a("deviceManufacturer");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I6.c f8407f = I6.c.a("currentProcessDetails");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I6.c f8408g = I6.c.a("appProcessDetails");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        C0638a c0638a = (C0638a) obj;
        I6.e eVar = (I6.e) obj2;
        eVar.a(f8403b, c0638a.f8392a);
        eVar.a(f8404c, c0638a.f8393b);
        eVar.a(f8405d, c0638a.f8394c);
        eVar.a(f8406e, c0638a.f8395d);
        eVar.a(f8407f, c0638a.f8396e);
        eVar.a(f8408g, c0638a.f8397f);
    }
}
