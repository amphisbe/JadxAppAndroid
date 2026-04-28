package y6;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: renamed from: y6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4685c implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4685c f39590a = new C4685c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f39591b = I6.c.a("key");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f39592c = I6.c.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        F f5 = (F) ((r0) obj);
        eVar.a(f39591b, f5.f39458a);
        eVar.a(f39592c, f5.f39459b);
    }
}
