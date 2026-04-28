package y6;

import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: y6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4683b implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4683b f39574a = new C4683b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f39575b = I6.c.a(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PID);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f39576c = I6.c.a(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PROCESSNAME);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f39577d = I6.c.a("reasonCode");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f39578e = I6.c.a("importance");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I6.c f39579f = I6.c.a("pss");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I6.c f39580g = I6.c.a("rss");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final I6.c f39581h = I6.c.a(CampaignEx.JSON_KEY_TIMESTAMP);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final I6.c f39582i = I6.c.a("traceFile");
    public static final I6.c j = I6.c.a("buildIdMappingForArch");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        C4679D c4679d = (C4679D) ((q0) obj);
        eVar.c(f39575b, c4679d.f39446a);
        eVar.a(f39576c, c4679d.f39447b);
        eVar.c(f39577d, c4679d.f39448c);
        eVar.c(f39578e, c4679d.f39449d);
        eVar.d(f39579f, c4679d.f39450e);
        eVar.d(f39580g, c4679d.f39451f);
        eVar.d(f39581h, c4679d.f39452g);
        eVar.a(f39582i, c4679d.f39453h);
        eVar.a(j, c4679d.f39454i);
    }
}
