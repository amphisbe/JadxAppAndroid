package y6;

import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f39728a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f39729b = I6.c.a(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PROCESSNAME);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f39730c = I6.c.a(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PID);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f39731d = I6.c.a("importance");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f39732e = I6.c.a("defaultProcess");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        C4682a0 c4682a0 = (C4682a0) ((D0) obj);
        eVar.a(f39729b, c4682a0.f39570a);
        eVar.c(f39730c, c4682a0.f39571b);
        eVar.c(f39731d, c4682a0.f39572c);
        eVar.e(f39732e, c4682a0.f39573d);
    }
}
