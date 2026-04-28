package X6;

import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;

/* JADX INFO: renamed from: X6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0643f implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0643f f8420a = new C0643f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f8421b = I6.c.a(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PROCESSNAME);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f8422c = I6.c.a(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PID);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f8423d = I6.c.a("importance");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f8424e = I6.c.a("defaultProcess");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        C0655s c0655s = (C0655s) obj;
        I6.e eVar = (I6.e) obj2;
        eVar.a(f8421b, c0655s.f8465a);
        eVar.c(f8422c, c0655s.f8466b);
        eVar.c(f8423d, c0655s.f8467c);
        eVar.e(f8424e, c0655s.f8468d);
    }
}
