package X6;

import com.unity3d.services.core.device.reader.JsonStorageKeyNames;

/* JADX INFO: renamed from: X6.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0645h implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0645h f8429a = new C0645h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f8430b = I6.c.a(JsonStorageKeyNames.SESSION_ID_KEY);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f8431c = I6.c.a("firstSessionId");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f8432d = I6.c.a("sessionIndex");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f8433e = I6.c.a("eventTimestampUs");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I6.c f8434f = I6.c.a("dataCollectionStatus");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I6.c f8435g = I6.c.a("firebaseInstallationId");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final I6.c f8436h = I6.c.a("firebaseAuthenticationToken");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        O o9 = (O) obj;
        I6.e eVar = (I6.e) obj2;
        eVar.a(f8430b, o9.f8371a);
        eVar.a(f8431c, o9.f8372b);
        eVar.c(f8432d, o9.f8373c);
        eVar.d(f8433e, o9.f8374d);
        eVar.a(f8434f, o9.f8375e);
        eVar.a(f8435g, o9.f8376f);
        eVar.a(f8436h, o9.f8377g);
    }
}
