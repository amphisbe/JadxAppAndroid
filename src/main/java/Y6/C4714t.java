package y6;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: y6.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4714t implements I6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4714t f39740a = new C4714t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I6.c f39741b = I6.c.a(CampaignEx.JSON_KEY_TIMESTAMP);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I6.c f39742c = I6.c.a("type");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I6.c f39743d = I6.c.a(MBridgeConstans.DYNAMIC_VIEW_WX_APP);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I6.c f39744e = I6.c.a("device");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I6.c f39745f = I6.c.a("log");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final I6.c f39746g = I6.c.a("rollouts");

    @Override // I6.a
    public final void a(Object obj, Object obj2) {
        I6.e eVar = (I6.e) obj2;
        P p7 = (P) ((K0) obj);
        eVar.d(f39741b, p7.f39517a);
        eVar.a(f39742c, p7.f39518b);
        eVar.a(f39743d, p7.f39519c);
        eVar.a(f39744e, p7.f39520d);
        eVar.a(f39745f, p7.f39521e);
        eVar.a(f39746g, p7.f39522f);
    }
}
