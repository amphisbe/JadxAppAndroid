package X6;

import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;

/* JADX INFO: renamed from: X6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0641d implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0641d f8409a = new C0641d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f8410b = I6.c.a("appId");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f8411c = I6.c.a("deviceModel");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f8412d = I6.c.a("sessionSdkVersion");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f8413e = I6.c.a(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_OSAPIVERSION);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I6.c f8414f = I6.c.a("logEnvironment");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I6.c f8415g = I6.c.a("androidAppInfo");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        C0639b c0639b = (C0639b) obj;
        I6.e eVar = (I6.e) obj2;
        eVar.a(f8410b, c0639b.f8398a);
        eVar.a(f8411c, c0639b.f8399b);
        eVar.a(f8412d, "2.0.7");
        eVar.a(f8413e, c0639b.f8400c);
        eVar.a(f8414f, r.LOG_ENVIRONMENT_PROD);
        eVar.a(f8415g, c0639b.f8401d);
    }
}
