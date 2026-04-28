package O0;

import A0.p;
import A0.s;
import C0.E;
import R0.G;
import android.content.Context;
import android.os.Handler;
import com.google.android.gms.ads.RequestConfiguration;
import com.ss.ttvideoengine.AppInfo;
import h6.C;
import h6.C3624v;
import h6.C3626x;
import h6.M;
import h6.N;
import h6.Q;
import h6.l0;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e implements E {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final N f6009n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final l0 f6010o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final l0 f6011p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final l0 f6012q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final l0 f6013r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final l0 f6014s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final l0 f6015t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static e f6016u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f6017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V6.c f6018b = new V6.c(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f6019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B8.c f6020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6024h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6025i;
    public long j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f6027m;

    static {
        N n10;
        G g10 = new G(18);
        int size = 0;
        g10.j("AD", 1, 2, 0, 0, 2, 2);
        g10.j("AE", 1, 4, 4, 4, 3, 2);
        g10.j("AF", 4, 4, 4, 4, 2, 2);
        g10.j("AG", 2, 3, 1, 2, 2, 2);
        g10.j("AI", 1, 2, 2, 2, 2, 2);
        g10.j("AL", 1, 2, 0, 1, 2, 2);
        g10.j("AM", 2, 3, 2, 4, 2, 2);
        g10.j("AO", 3, 4, 3, 2, 2, 2);
        g10.j("AQ", 4, 2, 2, 2, 2, 2);
        g10.j("AR", 2, 4, 1, 1, 2, 2);
        g10.j("AS", 2, 2, 2, 3, 2, 2);
        g10.j("AT", 0, 0, 0, 0, 0, 2);
        g10.j("AU", 0, 1, 0, 1, 2, 2);
        g10.j("AW", 1, 2, 4, 4, 2, 2);
        g10.j("AX", 0, 2, 2, 2, 2, 2);
        g10.j("AZ", 3, 2, 4, 4, 2, 2);
        g10.j("BA", 1, 2, 0, 1, 2, 2);
        g10.j("BB", 0, 2, 0, 0, 2, 2);
        g10.j("BD", 2, 1, 3, 3, 2, 2);
        g10.j("BE", 0, 0, 3, 3, 2, 2);
        g10.j("BF", 4, 3, 4, 3, 2, 2);
        g10.j("BG", 0, 0, 0, 0, 1, 2);
        g10.j("BH", 1, 2, 2, 4, 4, 2);
        g10.j("BI", 4, 3, 4, 4, 2, 2);
        g10.j("BJ", 4, 4, 3, 4, 2, 2);
        g10.j("BL", 1, 2, 2, 2, 2, 2);
        g10.j("BM", 1, 2, 0, 0, 2, 2);
        g10.j("BN", 3, 2, 1, 1, 2, 2);
        g10.j("BO", 1, 3, 3, 2, 2, 2);
        g10.j("BQ", 1, 2, 2, 0, 2, 2);
        g10.j("BR", 2, 3, 2, 2, 2, 2);
        g10.j("BS", 4, 2, 2, 3, 2, 2);
        g10.j("BT", 3, 1, 3, 2, 2, 2);
        g10.j("BW", 3, 4, 1, 0, 2, 2);
        g10.j("BY", 0, 1, 1, 3, 2, 2);
        g10.j("BZ", 2, 4, 2, 2, 2, 2);
        g10.j("CA", 0, 2, 1, 2, 4, 1);
        g10.j("CD", 4, 2, 3, 1, 2, 2);
        g10.j("CF", 4, 2, 3, 2, 2, 2);
        g10.j("CG", 2, 4, 3, 4, 2, 2);
        g10.j("CH", 0, 0, 0, 0, 0, 2);
        g10.j("CI", 3, 3, 3, 4, 2, 2);
        g10.j("CK", 2, 2, 2, 1, 2, 2);
        g10.j("CL", 1, 1, 2, 2, 3, 2);
        g10.j("CM", 3, 4, 3, 2, 2, 2);
        g10.j(AppInfo.SDK_REGION_CN, 2, 0, 2, 2, 3, 1);
        g10.j("CO", 2, 2, 4, 2, 2, 2);
        g10.j("CR", 2, 2, 4, 4, 2, 2);
        g10.j("CU", 4, 4, 3, 2, 2, 2);
        g10.j("CV", 2, 3, 1, 0, 2, 2);
        g10.j("CW", 2, 2, 0, 0, 2, 2);
        g10.j("CX", 1, 2, 2, 2, 2, 2);
        g10.j("CY", 1, 0, 0, 0, 1, 2);
        g10.j("CZ", 0, 0, 0, 0, 1, 2);
        g10.j("DE", 0, 0, 2, 2, 1, 2);
        g10.j("DJ", 4, 1, 4, 4, 2, 2);
        g10.j("DK", 0, 0, 1, 0, 0, 2);
        g10.j("DM", 1, 2, 2, 2, 2, 2);
        g10.j("DO", 3, 4, 4, 4, 2, 2);
        g10.j("DZ", 4, 3, 4, 4, 2, 2);
        g10.j("EC", 2, 4, 2, 1, 2, 2);
        g10.j("EE", 0, 0, 0, 0, 2, 2);
        g10.j("EG", 3, 4, 2, 3, 2, 2);
        g10.j("EH", 2, 2, 2, 2, 2, 2);
        g10.j("ER", 4, 2, 2, 2, 2, 2);
        g10.j("ES", 0, 1, 1, 1, 2, 2);
        g10.j("ET", 4, 4, 3, 1, 2, 2);
        g10.j("FI", 0, 0, 0, 1, 0, 2);
        g10.j("FJ", 3, 1, 3, 3, 2, 2);
        g10.j("FK", 3, 2, 2, 2, 2, 2);
        g10.j("FM", 3, 2, 4, 2, 2, 2);
        g10.j("FO", 0, 2, 0, 0, 2, 2);
        g10.j("FR", 1, 1, 2, 1, 1, 1);
        g10.j("GA", 2, 3, 1, 1, 2, 2);
        g10.j("GB", 0, 0, 1, 1, 2, 3);
        g10.j("GD", 1, 2, 2, 2, 2, 2);
        g10.j("GE", 1, 1, 1, 3, 2, 2);
        g10.j("GF", 2, 1, 2, 3, 2, 2);
        g10.j("GG", 0, 2, 0, 0, 2, 2);
        g10.j("GH", 3, 2, 3, 2, 2, 2);
        g10.j("GI", 0, 2, 2, 2, 2, 2);
        g10.j("GL", 1, 2, 0, 0, 2, 2);
        g10.j("GM", 4, 2, 2, 4, 2, 2);
        g10.j("GN", 4, 3, 4, 2, 2, 2);
        g10.j("GP", 2, 1, 2, 3, 2, 2);
        g10.j("GQ", 4, 2, 3, 4, 2, 2);
        g10.j("GR", 1, 0, 0, 0, 2, 2);
        g10.j("GT", 2, 3, 2, 1, 2, 2);
        g10.j("GU", 1, 2, 4, 4, 2, 2);
        g10.j("GW", 3, 4, 3, 3, 2, 2);
        g10.j("GY", 3, 4, 1, 0, 2, 2);
        g10.j("HK", 0, 1, 2, 3, 2, 0);
        g10.j("HN", 3, 2, 3, 3, 2, 2);
        g10.j("HR", 1, 0, 0, 0, 2, 2);
        g10.j("HT", 4, 4, 4, 4, 2, 2);
        g10.j("HU", 0, 0, 0, 1, 3, 2);
        g10.j("ID", 3, 2, 3, 3, 3, 2);
        g10.j("IE", 0, 1, 1, 1, 2, 2);
        g10.j("IL", 1, 1, 2, 3, 4, 2);
        g10.j("IM", 0, 2, 0, 1, 2, 2);
        g10.j("IN", 1, 1, 3, 2, 4, 3);
        g10.j("IO", 4, 2, 2, 2, 2, 2);
        g10.j("IQ", 3, 3, 3, 3, 2, 2);
        g10.j("IR", 3, 0, 1, 1, 3, 0);
        g10.j("IS", 0, 0, 0, 0, 0, 2);
        g10.j("IT", 0, 1, 0, 1, 1, 2);
        g10.j("JE", 3, 2, 1, 2, 2, 2);
        g10.j("JM", 3, 4, 4, 4, 2, 2);
        g10.j("JO", 1, 0, 0, 1, 2, 2);
        g10.j("JP", 0, 1, 0, 1, 1, 1);
        g10.j("KE", 3, 3, 2, 2, 2, 2);
        g10.j("KG", 2, 1, 1, 1, 2, 2);
        g10.j("KH", 1, 1, 4, 2, 2, 2);
        g10.j("KI", 4, 2, 4, 3, 2, 2);
        g10.j("KM", 4, 2, 4, 3, 2, 2);
        g10.j("KN", 2, 2, 2, 2, 2, 2);
        g10.j("KP", 3, 2, 2, 2, 2, 2);
        g10.j("KR", 0, 0, 1, 3, 4, 4);
        g10.j("KW", 1, 1, 0, 0, 0, 2);
        g10.j("KY", 1, 2, 0, 1, 2, 2);
        g10.j("KZ", 1, 1, 2, 2, 2, 2);
        g10.j("LA", 2, 2, 1, 2, 2, 2);
        g10.j("LB", 3, 2, 1, 4, 2, 2);
        g10.j("LC", 1, 2, 0, 0, 2, 2);
        g10.j("LI", 0, 2, 2, 2, 2, 2);
        g10.j("LK", 3, 1, 3, 4, 4, 2);
        g10.j("LR", 3, 4, 4, 3, 2, 2);
        g10.j("LS", 3, 3, 4, 3, 2, 2);
        g10.j("LT", 0, 0, 0, 0, 2, 2);
        g10.j("LU", 1, 0, 2, 2, 2, 2);
        g10.j("LV", 0, 0, 0, 0, 2, 2);
        g10.j("LY", 4, 2, 4, 3, 2, 2);
        g10.j(RequestConfiguration.MAX_AD_CONTENT_RATING_MA, 3, 2, 2, 2, 2, 2);
        g10.j("MC", 0, 2, 2, 0, 2, 2);
        g10.j("MD", 1, 0, 0, 0, 2, 2);
        g10.j("ME", 1, 0, 0, 1, 2, 2);
        g10.j("MF", 1, 2, 1, 0, 2, 2);
        g10.j("MG", 3, 4, 2, 2, 2, 2);
        g10.j("MH", 3, 2, 2, 4, 2, 2);
        g10.j("MK", 1, 0, 0, 0, 2, 2);
        g10.j("ML", 4, 3, 3, 1, 2, 2);
        g10.j("MM", 2, 4, 3, 3, 2, 2);
        g10.j("MN", 2, 0, 1, 2, 2, 2);
        g10.j("MO", 0, 2, 4, 4, 2, 2);
        g10.j("MP", 0, 2, 2, 2, 2, 2);
        g10.j("MQ", 2, 1, 2, 3, 2, 2);
        g10.j("MR", 4, 1, 3, 4, 2, 2);
        g10.j("MS", 1, 2, 2, 2, 2, 2);
        g10.j("MT", 0, 0, 0, 0, 2, 2);
        g10.j("MU", 3, 1, 1, 2, 2, 2);
        g10.j("MV", 3, 4, 1, 4, 2, 2);
        g10.j("MW", 4, 2, 1, 0, 2, 2);
        g10.j("MX", 2, 4, 3, 4, 2, 2);
        g10.j("MY", 2, 1, 3, 3, 2, 2);
        g10.j("MZ", 3, 2, 2, 2, 2, 2);
        g10.j("NA", 4, 3, 2, 2, 2, 2);
        g10.j("NC", 3, 2, 4, 4, 2, 2);
        g10.j("NE", 4, 4, 4, 4, 2, 2);
        g10.j("NF", 2, 2, 2, 2, 2, 2);
        g10.j("NG", 3, 4, 1, 1, 2, 2);
        g10.j("NI", 2, 3, 4, 3, 2, 2);
        g10.j("NL", 0, 0, 3, 2, 0, 4);
        g10.j("NO", 0, 0, 2, 0, 0, 2);
        g10.j("NP", 2, 1, 4, 3, 2, 2);
        g10.j("NR", 3, 2, 2, 0, 2, 2);
        g10.j("NU", 4, 2, 2, 2, 2, 2);
        g10.j("NZ", 1, 0, 1, 2, 4, 2);
        g10.j("OM", 2, 3, 1, 3, 4, 2);
        g10.j("PA", 1, 3, 3, 3, 2, 2);
        g10.j("PE", 2, 3, 4, 4, 4, 2);
        g10.j("PF", 2, 3, 3, 1, 2, 2);
        g10.j(RequestConfiguration.MAX_AD_CONTENT_RATING_PG, 4, 4, 3, 2, 2, 2);
        g10.j("PH", 2, 2, 3, 3, 3, 2);
        g10.j("PK", 3, 2, 3, 3, 2, 2);
        g10.j("PL", 1, 1, 2, 2, 3, 2);
        g10.j("PM", 0, 2, 2, 2, 2, 2);
        g10.j("PR", 2, 3, 2, 2, 3, 3);
        g10.j("PS", 3, 4, 1, 2, 2, 2);
        g10.j("PT", 0, 1, 0, 0, 2, 2);
        g10.j("PW", 2, 2, 4, 1, 2, 2);
        g10.j("PY", 2, 2, 3, 2, 2, 2);
        g10.j("QA", 2, 4, 2, 4, 4, 2);
        g10.j("RE", 1, 1, 1, 2, 2, 2);
        g10.j("RO", 0, 0, 1, 1, 1, 2);
        g10.j("RS", 1, 0, 0, 0, 2, 2);
        g10.j("RU", 0, 0, 0, 1, 2, 2);
        g10.j("RW", 3, 4, 3, 0, 2, 2);
        g10.j("SA", 2, 2, 1, 1, 2, 2);
        g10.j("SB", 4, 2, 4, 3, 2, 2);
        g10.j("SC", 4, 3, 0, 2, 2, 2);
        g10.j("SD", 4, 4, 4, 4, 2, 2);
        g10.j("SE", 0, 0, 0, 0, 0, 2);
        g10.j("SG", 1, 1, 2, 3, 1, 4);
        g10.j("SH", 4, 2, 2, 2, 2, 2);
        g10.j("SI", 0, 0, 0, 0, 1, 2);
        g10.j("SJ", 0, 2, 2, 2, 2, 2);
        g10.j("SK", 0, 0, 0, 0, 0, 2);
        g10.j("SL", 4, 3, 4, 1, 2, 2);
        g10.j("SM", 0, 2, 2, 2, 2, 2);
        g10.j("SN", 4, 4, 4, 4, 2, 2);
        g10.j("SO", 3, 2, 3, 3, 2, 2);
        g10.j("SR", 2, 3, 2, 2, 2, 2);
        g10.j("SS", 4, 2, 2, 2, 2, 2);
        g10.j("ST", 3, 2, 2, 2, 2, 2);
        g10.j("SV", 2, 2, 3, 3, 2, 2);
        g10.j("SX", 2, 2, 1, 0, 2, 2);
        g10.j("SY", 4, 3, 4, 4, 2, 2);
        g10.j("SZ", 4, 3, 2, 4, 2, 2);
        g10.j("TC", 2, 2, 1, 0, 2, 2);
        g10.j("TD", 4, 4, 4, 4, 2, 2);
        g10.j("TG", 3, 3, 2, 0, 2, 2);
        g10.j("TH", 0, 3, 2, 3, 3, 0);
        g10.j("TJ", 4, 2, 4, 4, 2, 2);
        g10.j("TL", 4, 3, 4, 4, 2, 2);
        g10.j("TM", 4, 2, 4, 2, 2, 2);
        g10.j("TN", 2, 2, 1, 1, 2, 2);
        g10.j("TO", 4, 2, 3, 3, 2, 2);
        g10.j("TR", 1, 1, 0, 1, 2, 2);
        g10.j("TT", 1, 4, 1, 1, 2, 2);
        g10.j("TV", 4, 2, 2, 2, 2, 2);
        g10.j("TW", 0, 0, 0, 0, 0, 0);
        g10.j("TZ", 3, 4, 3, 3, 2, 2);
        g10.j("UA", 0, 3, 1, 1, 2, 2);
        g10.j("UG", 3, 3, 3, 3, 2, 2);
        g10.j("US", 1, 1, 2, 2, 3, 2);
        g10.j("UY", 2, 2, 1, 2, 2, 2);
        g10.j("UZ", 2, 2, 3, 4, 2, 2);
        g10.j("VC", 1, 2, 2, 2, 2, 2);
        g10.j("VE", 4, 4, 4, 4, 2, 2);
        g10.j("VG", 2, 2, 1, 1, 2, 2);
        g10.j("VI", 1, 2, 1, 3, 2, 2);
        g10.j("VN", 0, 3, 3, 4, 2, 2);
        g10.j("VU", 4, 2, 2, 1, 2, 2);
        g10.j("WF", 4, 2, 2, 4, 2, 2);
        g10.j("WS", 3, 1, 2, 1, 2, 2);
        g10.j("XK", 1, 1, 1, 1, 2, 2);
        g10.j("YE", 4, 4, 4, 4, 2, 2);
        g10.j("YT", 4, 1, 1, 1, 2, 2);
        g10.j("ZA", 3, 3, 1, 1, 1, 2);
        g10.j("ZM", 3, 3, 4, 2, 2, 2);
        g10.j("ZW", 3, 2, 4, 3, 2, 2);
        Collection collectionEntrySet = ((C3626x) g10.f6803b).entrySet();
        if (((AbstractCollection) collectionEntrySet).isEmpty()) {
            n10 = C.f32657e;
        } else {
            C3624v<Map.Entry> c3624v = (C3624v) collectionEntrySet;
            B8.d dVar = new B8.d(c3624v.f32773b.size());
            for (Map.Entry entry : c3624v) {
                Object key = entry.getKey();
                M mN = M.n((Collection) entry.getValue());
                if (!mN.isEmpty()) {
                    dVar.k(key, mN);
                    size = mN.size() + size;
                }
            }
            n10 = new N(dVar.c(), size);
        }
        f6009n = n10;
        f6010o = M.q(5400000L, 3300000L, 2000000L, 1300000L, 760000L);
        f6011p = M.q(1700000L, 820000L, 450000L, 180000L, 130000L);
        f6012q = M.q(2300000L, 1300000L, 1000000L, 820000L, 570000L);
        f6013r = M.q(3400000L, 2000000L, 1400000L, 1000000L, 620000L);
        f6014s = M.q(7500000L, 5200000L, 3700000L, 1800000L, 1100000L);
        f6015t = M.q(3300000L, 1900000L, 1700000L, 1500000L, 1200000L);
    }

    public e(Context context, HashMap map, int i7, B8.c cVar, boolean z3) {
        s sVar;
        int i9;
        this.f6017a = Q.b(map);
        this.f6019c = new l(i7);
        this.f6020d = cVar;
        this.f6021e = z3;
        if (context == null) {
            this.f6025i = 0;
            this.f6026l = a(0);
            return;
        }
        synchronized (s.class) {
            try {
                if (s.f58e == null) {
                    s.f58e = new s(context);
                }
                sVar = s.f58e;
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (sVar.f62d) {
            i9 = sVar.f59a;
        }
        this.f6025i = i9;
        this.f6026l = a(i9);
        d dVar = new d(this);
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = (CopyOnWriteArrayList) sVar.f61c;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            if (weakReference.get() == null) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        copyOnWriteArrayList.add(new WeakReference(dVar));
        ((Handler) sVar.f60b).post(new p(0, sVar, dVar));
    }

    public final long a(int i7) {
        Integer numValueOf = Integer.valueOf(i7);
        Q q10 = this.f6017a;
        Long l9 = (Long) q10.get(numValueOf);
        if (l9 == null) {
            l9 = (Long) q10.get(0);
        }
        if (l9 == null) {
            l9 = 1000000L;
        }
        return l9.longValue();
    }

    public final void b(int i7, long j, long j9) {
        if (i7 == 0 && j == 0 && j9 == this.f6027m) {
            return;
        }
        this.f6027m = j9;
        for (b bVar : (CopyOnWriteArrayList) this.f6018b.f7952b) {
            if (!bVar.f6000c) {
                bVar.f5998a.post(new H0.j(bVar, i7, j, j9, 1));
            }
        }
    }
}
