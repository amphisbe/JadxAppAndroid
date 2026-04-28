package com.mbridge.msdk.setting;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.c0;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.j0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.z0;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static int f27435c1 = 1500;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private boolean f27443D0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f27446F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private JSONArray f27447F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private JSONObject f27449G0;
    private ArrayList<Integer> H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private d f27451I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private long f27452I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private C0265b f27453J;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private long f27462N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private HashMap<String, String> f27463O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private boolean f27464O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private String f27465P;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f27475U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private String f27476U0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private String f27481X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private Map<String, String> f27483Y;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f27489a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private String f27492b1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f27504h0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private String f27508k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f27509l;
    private String l0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<com.mbridge.msdk.foundation.entity.a> f27512n;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f27515o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f27516p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f27517p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.mbridge.msdk.setting.a f27518q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f27519q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f27520r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f27521r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map<String, a> f27522s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f27524t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f27526u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private long f27527u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private long f27529v0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f27487a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONArray f27490b = new JSONArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONArray f27493c = new JSONArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f27495d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27497e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27499f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27501g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f27503h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f27505i = "";
    private String j = "";
    private String k = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f27510m = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f27514o = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f27528v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f27530w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f27532x = "";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f27534y = "";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f27536z = "";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private String f27436A = "";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f27438B = "";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f27440C = 120;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String f27442D = com.mbridge.msdk.foundation.same.net.utils.d.h().f25641i;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private String f27444E = com.mbridge.msdk.foundation.same.net.utils.d.h().f25643m;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f27448G = f27435c1;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f27455K = 0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f27457L = 86400;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f27459M = 0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f27461N = 3;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f27467Q = true;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f27469R = 0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f27471S = false;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f27473T = false;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f27477V = 0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f27479W = 0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private String f27485Z = "1.0";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f27488a0 = 30;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f27491b0 = 9377;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f27494c0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f27496d0 = 5;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f27498e0 = 1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f27500f0 = 8000;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f27502g0 = "";

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f27506i0 = 10;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f27507j0 = 120;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private String f27511m0 = "";

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private String f27513n0 = "";

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private String f27523s0 = "";

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private String f27525t0 = "";

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private List<Integer> f27531w0 = new ArrayList();

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f27533x0 = 3;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f27535y0 = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f27537z0 = 3;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f27437A0 = 0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private int f27439B0 = 10;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private int f27441C0 = 600;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private int f27445E0 = 0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private String f27450H0 = "";

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private int f27454J0 = 8000;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private int f27456K0 = 1;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private long f27458L0 = 10;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private int f27460M0 = 3;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f27466P0 = 1;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private int f27468Q0 = 1;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private int f27470R0 = 1;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private int f27472S0 = 1;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private String f27474T0 = "";

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private int f27478V0 = 1300;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private int f27480W0 = 0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private int f27482X0 = 0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private long f27484Y0 = 3600;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private String f27486Z0 = "";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<String> f27538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<String> f27539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<String> f27540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<String> f27541d;

        public List<String> a() {
            return this.f27538a;
        }

        public List<String> b() {
            return this.f27539b;
        }

        public List<String> c() {
            return this.f27540c;
        }

        public List<String> d() {
            return this.f27541d;
        }

        public void a(JSONObject jSONObject) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(TextureRenderKeys.KEY_IS_X);
                if (jSONArrayOptJSONArray != null) {
                    this.f27540c = c0.a(jSONArrayOptJSONArray);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(TextureRenderKeys.KEY_IS_Y);
                if (jSONArrayOptJSONArray2 != null) {
                    this.f27541d = c0.a(jSONArrayOptJSONArray2);
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("width");
                if (jSONArrayOptJSONArray3 != null) {
                    this.f27539b = c0.a(jSONArrayOptJSONArray3);
                }
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("height");
                if (jSONArrayOptJSONArray4 != null) {
                    this.f27538a = c0.a(jSONArrayOptJSONArray4);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public static String a(Context context, String str) {
        try {
            g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (gVarD != null && gVarD.G() != null) {
                String host = Uri.parse(str).getHost();
                Iterator<Map.Entry<String, String>> it = gVarD.G().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (!TextUtils.isEmpty(host) && host.contains(key)) {
                        String str2 = gVarD.G().get(key);
                        return TextUtils.isEmpty(str2) ? "" : str2.replace("{gaid}", com.mbridge.msdk.foundation.tools.f.d());
                    }
                }
                return "";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public long A() {
        return this.f27457L;
    }

    public boolean A0() {
        return this.f27467Q;
    }

    public int B() {
        return this.f27461N;
    }

    public boolean B0() {
        return this.f27524t;
    }

    public HashMap<String, String> C() {
        return this.f27463O;
    }

    public boolean C0() {
        return this.f27530w;
    }

    public void D(int i7) {
        this.f27489a1 = i7;
    }

    public boolean D0() {
        return this.f27471S;
    }

    public int E() {
        return this.f27475U;
    }

    public boolean E0() {
        return this.f27487a;
    }

    public int F() {
        return this.f27477V;
    }

    public boolean F0() {
        return (TextUtils.isEmpty(this.f27438B) || TextUtils.isEmpty(this.f27536z) || TextUtils.isEmpty(this.f27436A) || TextUtils.isEmpty(this.f27532x)) ? false : true;
    }

    public Map<String, String> G() {
        return this.f27483Y;
    }

    public boolean G0() {
        return (TextUtils.isEmpty(this.f27438B) || TextUtils.isEmpty(this.f27536z) || TextUtils.isEmpty(this.f27436A) || TextUtils.isEmpty(this.f27534y)) ? false : true;
    }

    public JSONArray H() {
        return this.f27490b;
    }

    public boolean H0() {
        return this.f27473T;
    }

    public JSONArray I() {
        return this.f27493c;
    }

    public boolean I0() {
        return this.f27443D0;
    }

    public String J() {
        return this.f27485Z;
    }

    public boolean J0() {
        return this.f27464O0;
    }

    public int K() {
        return this.f27498e0;
    }

    public void K0() {
        String language = Locale.getDefault().getLanguage();
        if (!G0()) {
            if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                this.f27438B = "Confirm to close? ";
                this.f27536z = "You will not be rewarded after closing the window";
                this.f27436A = "Close it";
                this.f27534y = "Continue";
            } else {
                this.f27438B = "确认关闭？";
                this.f27536z = "关闭后您将不会获得任何奖励噢~ ";
                this.f27436A = "确认关闭";
                this.f27534y = "继续观看";
            }
        }
        if (F0()) {
            return;
        }
        if (TextUtils.isEmpty(language) || !language.equals("zh")) {
            this.f27438B = "Confirm to close? ";
            this.f27536z = "You will not be rewarded after closing the window";
            this.f27436A = "Close it";
            this.f27532x = "Continue";
            return;
        }
        this.f27438B = "确认关闭？";
        this.f27536z = "关闭后您将不会获得任何奖励噢~ ";
        this.f27436A = "确认关闭";
        this.f27532x = "继续试玩";
    }

    public int L() {
        return this.f27500f0;
    }

    public int M() {
        return this.f27504h0;
    }

    public int N() {
        return this.f27507j0;
    }

    public String O() {
        return this.f27508k0;
    }

    public String P() {
        return this.l0;
    }

    public String Q() {
        return this.f27486Z0;
    }

    public long R() {
        return this.f27484Y0;
    }

    public int S() {
        return this.f27489a1;
    }

    public String T() {
        return this.f27511m0;
    }

    public String U() {
        return this.f27513n0;
    }

    public int V() {
        return this.f27515o0;
    }

    public int W() {
        return this.f27517p0;
    }

    public int X() {
        return this.f27519q0;
    }

    public int Y() {
        return this.f27521r0;
    }

    public long Z() {
        return this.f27527u0;
    }

    public long a0() {
        if (this.f27529v0 <= 0) {
            this.f27529v0 = 7200L;
        }
        return this.f27529v0;
    }

    public void b(Map<String, String> map) {
        this.f27483Y = map;
    }

    public int b0() {
        return this.f27533x0;
    }

    public void c(int i7) {
        this.f27497e = i7;
    }

    public int c0() {
        return this.f27535y0;
    }

    public void d(long j) {
        this.f27484Y0 = j;
    }

    public int d0() {
        return this.f27537z0;
    }

    public void e(int i7) {
        this.f27501g = i7;
    }

    public int e0() {
        return this.f27437A0;
    }

    public void f(int i7) {
        this.f27503h = i7;
    }

    public int f0() {
        return this.f27439B0;
    }

    public void g(int i7) {
        this.f27509l = i7;
    }

    public int g0() {
        return this.f27441C0;
    }

    public void h(int i7) {
        this.f27510m = i7;
    }

    public int h0() {
        return this.f27445E0;
    }

    public void i(int i7) {
        this.f27514o = i7;
    }

    public JSONArray i0() {
        return this.f27447F0;
    }

    public com.mbridge.msdk.setting.a j() {
        return this.f27518q;
    }

    public JSONObject j0() {
        return this.f27449G0;
    }

    public String k() {
        return this.f27520r;
    }

    public String k0() {
        return this.f27450H0;
    }

    public Map<String, a> l() {
        return this.f27522s;
    }

    public long l0() {
        return this.f27452I0;
    }

    public int m() {
        return this.f27526u;
    }

    public int m0() {
        return this.f27454J0;
    }

    public int n() {
        return this.f27528v;
    }

    public int n0() {
        return this.f27456K0;
    }

    public String o() {
        return this.f27532x;
    }

    public long o0() {
        return this.f27458L0 * 1000;
    }

    public String p() {
        return this.f27534y;
    }

    public int p0() {
        return this.f27460M0;
    }

    public String q() {
        return this.f27536z;
    }

    public long q0() {
        return this.f27462N0;
    }

    public String r() {
        return this.f27436A;
    }

    public int r0() {
        return this.f27466P0;
    }

    public String s() {
        return this.f27438B;
    }

    public int s0() {
        return this.f27468Q0;
    }

    public void t(String str) {
        this.f27486Z0 = str;
    }

    public int t0() {
        return this.f27470R0;
    }

    public String toString() {
        return " cfc=" + this.f27526u + " getpf=" + this.f27457L + " rurl=" + this.f27443D0;
    }

    public String u() {
        return this.f27442D;
    }

    public int u0() {
        return this.f27472S0;
    }

    public String v() {
        return this.f27444E;
    }

    public String v0() {
        return this.f27474T0;
    }

    public long w() {
        return this.f27446F;
    }

    public String w0() {
        return this.f27476U0;
    }

    public ArrayList<Integer> x() {
        return this.H;
    }

    public int x0() {
        return this.f27478V0;
    }

    public d y() {
        return this.f27451I;
    }

    public int y0() {
        return this.f27480W0;
    }

    public C0265b z() {
        return this.f27453J;
    }

    public int z0() {
        return this.f27482X0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static g b(JSONObject jSONObject) {
        g gVar;
        g gVar2 = null;
        arrayList = null;
        ArrayList arrayList = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            gVar = new g();
        } catch (Exception e2) {
            e = e2;
        }
        try {
            gVar.c(jSONObject);
            gVar.f(jSONObject.optString("cc"));
            gVar.s(jSONObject.optString("mv_wildcard", "<mvpackage>mbridge</mvpackage>"));
            gVar.j(jSONObject.optInt("cfc"));
            gVar.c(jSONObject.optLong("getpf"));
            gVar.b(jSONObject.optLong("current_time"));
            gVar.b(jSONObject.optBoolean("cfb"));
            gVar.a(jSONObject.optLong("awct"));
            gVar.e(jSONObject.optLong(CampaignEx.JSON_KEY_PLCT) == 0 ? 3600L : jSONObject.optLong(CampaignEx.JSON_KEY_PLCT));
            gVar.g(jSONObject.optBoolean("rurl"));
            gVar.i(jSONObject.optLong("uct"));
            gVar.h(jSONObject.optBoolean("ujds"));
            gVar.G(jSONObject.optInt("n2"));
            gVar.H(jSONObject.optInt("n3"));
            gVar.r(jSONObject.optInt("is_startup_crashsystem", 1));
            gVar.F(jSONObject.optInt("pcrn"));
            gVar.f(jSONObject.optLong(CampaignEx.JSON_KEY_PLCTB) == 0 ? 7200L : jSONObject.optLong(CampaignEx.JSON_KEY_PLCTB));
            gVar.F(jSONObject.optInt("pcrn", 100));
            gVar.E(jSONObject.optInt("opent", 1));
            gVar.g(jSONObject.optLong("sfct", 1800L));
            gVar.U(jSONObject.optInt("upgd", 1));
            gVar.V(jSONObject.optInt("upsrl", 1));
            gVar.T(jSONObject.optInt("updevid", 1));
            gVar.O(jSONObject.optInt(SRStrategy.KEY_SR_STRATEGY_CONFIG, 0));
            gVar.S(jSONObject.optInt("up_tips", 1));
            gVar.s(jSONObject.optInt("iseu", -1));
            gVar.p(jSONObject.optString("jm_unit"));
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("atf");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    arrayList = new ArrayList();
                    for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i7);
                        if (z0.b(strOptString)) {
                            JSONObject jSONObject2 = new JSONObject(strOptString);
                            arrayList.add(new com.mbridge.msdk.foundation.entity.a(jSONObject2.optInt("adtype"), jSONObject2.optString("unitid")));
                        }
                    }
                }
                if (arrayList != null) {
                    gVar.a((List<com.mbridge.msdk.foundation.entity.a>) arrayList);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            gVar.g(jSONObject.optInt("adct", 259200));
            gVar.k(jSONObject.optString("confirm_title", ""));
            gVar.i(jSONObject.optString("confirm_description", ""));
            gVar.j(jSONObject.optString("confirm_t", ""));
            gVar.h(jSONObject.optString("confirm_c_rv", ""));
            gVar.g(jSONObject.optString("confirm_c_play", ""));
            gVar.c(jSONObject.optString("adchoice_icon", ""));
            gVar.d(jSONObject.optString("adchoice_link", ""));
            gVar.e(jSONObject.optString("adchoice_size", ""));
            gVar.w(jSONObject.optString("platform_logo", ""));
            gVar.x(jSONObject.optString("platform_name", ""));
            gVar.a(a(jSONObject.optString("cdnate_cfg", "")));
            gVar.i(jSONObject.optInt("atrqt", 0));
            gVar.t(jSONObject.optInt("iupdid", 0));
            gVar.C(jSONObject.optInt("mcs", 120));
            gVar.b(jSONObject.optString("ab_id", ""));
            gVar.y(jSONObject.optString("rid", ""));
            gVar.q(jSONObject.optString("log_rate", PerfUtils.NATIVE_SECURITY_SESSION_ID));
            gVar.v(jSONObject.optString("omsdkjs_url", ""));
            gVar.u(jSONObject.optString("omsdkjs_h5_url", ""));
            gVar.J(jSONObject.optInt("rty_tk_clk", 0));
            gVar.L(jSONObject.optInt("rty_tk_imp", 0));
            gVar.K(jSONObject.optInt("rty_cnt", 3));
            gVar.N(jSONObject.optInt("rty_to", 600));
            gVar.M(jSONObject.optInt("rty_inr", 10));
            gVar.n(jSONObject.optString("dns"));
            gVar.v(jSONObject.optString("omsdkjs_url", ""));
            gVar.u(jSONObject.optString("omsdkjs_h5_url", ""));
            long jOptLong = jSONObject.optLong("tcto");
            if (jOptLong == 0) {
                gVar.h(10L);
            } else {
                gVar.h(jOptLong);
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("jt");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    HashMap map = new HashMap();
                    for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i9);
                        map.put(jSONObjectOptJSONObject.optString("domain"), jSONObjectOptJSONObject.optString("format"));
                    }
                    gVar.b(map);
                }
            }
            gVar.r(jSONObject.optString("mraid_js"));
            gVar.B(jSONObject.optString("web_env_url"));
            int iOptInt = jSONObject.optInt("alrbs", 0);
            if (iOptInt > 2 || iOptInt < 0) {
                iOptInt = 0;
            }
            gVar.h(iOptInt);
            gVar.e(jSONObject.optBoolean("GDPR_area", false));
            gVar.l(jSONObject.optInt("ct", 120));
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("ercd");
            if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                ArrayList<Integer> arrayList2 = new ArrayList<>();
                for (int i10 = 0; i10 < jSONArrayOptJSONArray3.length(); i10++) {
                    int iOptInt2 = jSONArrayOptJSONArray3.optInt(i10);
                    if (iOptInt2 != 0) {
                        arrayList2.add(Integer.valueOf(iOptInt2));
                    }
                }
                if (arrayList2.size() > 0) {
                    arrayList2.add(-1);
                    gVar.a(arrayList2);
                }
            }
            String strOptString2 = jSONObject.optString("hst");
            if (!TextUtils.isEmpty(strOptString2)) {
                try {
                    JSONObject jSONObject3 = new JSONObject(j0.a(strOptString2));
                    Iterator<String> itKeys = jSONObject3.keys();
                    HashMap<String, String> map2 = new HashMap<>();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(jSONObject3.optString(next)) && !TextUtils.isEmpty(j0.a(jSONObject3.optString(next)))) {
                            map2.put(next, jSONObject3.optString(next));
                        }
                    }
                    if (map2.size() > 0) {
                        gVar.a(map2);
                    }
                } catch (Exception e11) {
                    p0.b("SETTING", e11.getMessage());
                }
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("refactor_switch");
            if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray4.length(); i11++) {
                    JSONObject jSONObject4 = jSONArrayOptJSONArray4.getJSONObject(i11);
                    Iterator<String> itKeys2 = jSONObject4.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        if (!TextUtils.isEmpty(next2) && jSONObject4.getBoolean(next2)) {
                            gVar.a(Integer.parseInt(next2));
                        }
                    }
                }
            }
            try {
                int iOptInt3 = jSONObject.optInt("lqcnt", 30);
                int iOptInt4 = jSONObject.optInt("lqto", 5);
                int iOptInt5 = jSONObject.optInt("lqswt", 0);
                int iOptInt6 = jSONObject.optInt("lqtype", 1);
                gVar.x(iOptInt4);
                gVar.u(iOptInt3);
                gVar.w(iOptInt5);
                gVar.y(iOptInt6);
                gVar.a(jSONObject.optJSONArray("lg_bl"));
                gVar.b(jSONObject.optJSONArray("lg_wl"));
                gVar.X(jSONObject.optInt("lg_wl_rt"));
                gVar.P(jSONObject.optInt("srml", 8000));
                gVar.z(jSONObject.optInt("lrml", 8000));
                gVar.W(jSONObject.optInt("wgl_d_ms", 1300));
                gVar.m(jSONObject.optInt("dp_ct", f27435c1));
                int i12 = Integer.parseInt(j0.a(jSONObject.optString("lqpt")));
                if (i12 > 0 && i12 < 65535) {
                    gVar.v(i12);
                }
            } catch (Exception unused) {
            }
            gVar.Y(jSONObject.optInt("wvddt", 0));
            gVar.l(jSONObject.optString("hst_st", ""));
            gVar.m(jSONObject.optString("hst_st_t", ""));
            try {
                int iOptInt7 = jSONObject.optInt(t.f21487d, 3);
                boolean z3 = jSONObject.optInt("k", 0) == 1;
                boolean z7 = jSONObject.optInt(t.f21494m, 1) == 1;
                gVar.I(iOptInt7);
                gVar.f(z3);
                gVar.a(z7);
            } catch (Exception e12) {
                p0.b("Setting", e12.getMessage());
            }
            gVar.n(jSONObject.optInt("fbk_swt", 0));
            gVar.a(C0265b.a(jSONObject.optJSONObject("fbk")));
            try {
                int iOptInt8 = jSONObject.optInt("ad_connection_timeout", com.mbridge.msdk.foundation.same.a.f25487o);
                int iOptInt9 = jSONObject.optInt("ad_read_timeout", com.mbridge.msdk.foundation.same.a.f25489q);
                int iOptInt10 = jSONObject.optInt("ad_write_timeout", com.mbridge.msdk.foundation.same.a.f25491s);
                int iOptInt11 = jSONObject.optInt("ad_retry_count", com.mbridge.msdk.foundation.same.a.f25490r);
                if (iOptInt8 <= 0) {
                    iOptInt8 = com.mbridge.msdk.foundation.same.a.f25487o;
                }
                gVar.c(iOptInt8);
                if (iOptInt9 <= 0) {
                    iOptInt9 = com.mbridge.msdk.foundation.same.a.f25489q;
                }
                gVar.d(iOptInt9);
                if (iOptInt10 <= 0) {
                    iOptInt10 = com.mbridge.msdk.foundation.same.a.f25491s;
                }
                gVar.f(iOptInt10);
                if (iOptInt11 < 0) {
                    iOptInt11 = com.mbridge.msdk.foundation.same.a.f25490r;
                }
                gVar.e(iOptInt11);
                int iOptInt12 = jSONObject.optInt("max_download_task_size", 10);
                if (iOptInt12 <= 0) {
                    iOptInt12 = 10;
                }
                gVar.B(iOptInt12);
                gVar.A(jSONObject.optInt("max_bitmap_cache_size", 10));
                gVar.R(jSONObject.optInt("t_t", 3));
                gVar.p(jSONObject.optInt("h_t", 3));
                gVar.o(jSONObject.optInt("gtp"));
                gVar.d(jSONObject.optLong("i_i_t", 3600L));
                gVar.t(jSONObject.optString(com.mbridge.msdk.foundation.entity.b.JSON_KEY_C_I, ""));
                gVar.D(jSONObject.optInt("n_c_u_p", 0));
            } catch (Exception unused2) {
            }
            try {
                gVar.o(jSONObject.optString("http_track_url", ""));
            } catch (Exception unused3) {
            }
            gVar.Q(jSONObject.optInt("st_net", 1));
            gVar.A(jSONObject.optString("vtag", ""));
            try {
                gVar.c(jSONObject.optInt("check_webview", 0) != 0);
            } catch (Exception unused4) {
                gVar.c(false);
            }
            gVar.z(jSONObject.optString("swxid"));
            gVar.c(jSONObject.optJSONArray("sdk_filters"));
            try {
                gVar.k(jSONObject.optInt("ch_nv_im_cb", 1));
            } catch (Exception unused5) {
                gVar.k(1);
            }
            try {
                gVar.d(jSONObject.optInt("do_us_fi_re", 1) != 0);
            } catch (Exception unused6) {
                gVar.d(true);
            }
            try {
                a(jSONObject);
            } catch (Exception e13) {
                e13.printStackTrace();
            }
            String strOptString3 = jSONObject.optString("bcp");
            if (!TextUtils.isEmpty(strOptString3)) {
                gVar.a(com.mbridge.msdk.setting.a.a(j0.a(strOptString3)));
            }
            String strOptString4 = jSONObject.optString("monitor");
            if (!TextUtils.isEmpty(strOptString4)) {
                gVar.a(d.a(j0.a(strOptString4)));
            }
            return gVar;
        } catch (Exception e14) {
            e = e14;
            gVar2 = gVar;
            e.printStackTrace();
            return gVar2;
        }
    }

    public void A(int i7) {
        if (i7 > 0) {
            this.f27506i0 = i7;
        }
    }

    public void B(int i7) {
        this.f27504h0 = i7;
    }

    public void C(int i7) {
        this.f27507j0 = i7;
    }

    public int D() {
        return this.f27469R;
    }

    public void E(int i7) {
        this.f27515o0 = i7;
    }

    public void F(int i7) {
        this.f27517p0 = i7;
    }

    public void G(int i7) {
        this.f27519q0 = i7;
    }

    public void H(int i7) {
        this.f27521r0 = i7;
    }

    public void I(int i7) {
        this.f27533x0 = i7;
    }

    public void J(int i7) {
        this.f27535y0 = i7;
    }

    public void K(int i7) {
        this.f27537z0 = i7;
    }

    public void L(int i7) {
        this.f27437A0 = i7;
    }

    public void M(int i7) {
        this.f27439B0 = i7;
    }

    public void N(int i7) {
        this.f27441C0 = i7;
    }

    public void O(int i7) {
        this.f27445E0 = i7;
    }

    public void P(int i7) {
        this.f27454J0 = i7;
    }

    public void Q(int i7) {
        this.f27456K0 = i7;
    }

    public void R(int i7) {
        this.f27460M0 = i7;
    }

    public void S(int i7) {
        this.f27466P0 = i7;
    }

    public void T(int i7) {
        this.f27468Q0 = i7;
    }

    public void U(int i7) {
        this.f27470R0 = i7;
    }

    public void V(int i7) {
        this.f27472S0 = i7;
    }

    public void W(int i7) {
        this.f27478V0 = i7;
    }

    public void X(int i7) {
        this.f27480W0 = i7;
    }

    public void Y(int i7) {
        this.f27482X0 = i7;
    }

    public void c(String str) {
        this.f27505i = str;
    }

    public void d(int i7) {
        this.f27499f = i7;
    }

    public void e(String str) {
        this.k = str;
    }

    public int f() {
        return this.f27510m;
    }

    public List<com.mbridge.msdk.foundation.entity.a> g() {
        return this.f27512n;
    }

    public int h() {
        return this.f27514o;
    }

    public long i() {
        return this.f27516p;
    }

    public void j(int i7) {
        this.f27526u = i7;
    }

    public void k(int i7) {
        this.f27528v = i7;
    }

    public void l(int i7) {
        this.f27440C = i7;
    }

    public void m(String str) {
        this.f27444E = str;
    }

    public void n(int i7) {
        this.f27455K = i7;
    }

    public void o(int i7) {
        this.f27459M = i7;
        com.mbridge.msdk.foundation.same.net.utils.d.h().d(i7);
    }

    public void p(int i7) {
        this.f27461N = i7;
    }

    public void q(int i7) {
        this.f27469R = i7;
    }

    public void r(int i7) {
        this.f27475U = i7;
    }

    public void s(int i7) {
        this.f27477V = i7;
    }

    public int t() {
        return this.f27440C;
    }

    public void u(int i7) {
        this.f27488a0 = i7;
    }

    public void v(int i7) {
        this.f27491b0 = i7;
        com.mbridge.msdk.foundation.same.net.utils.d.h().b(i7);
        com.mbridge.msdk.foundation.same.net.utils.d.h().c(i7);
    }

    public void w(int i7) {
        this.f27494c0 = i7;
    }

    public void x(int i7) {
        this.f27496d0 = i7;
    }

    public void y(int i7) {
        this.f27498e0 = i7;
    }

    public void z(int i7) {
        this.f27500f0 = i7;
    }

    public void A(String str) {
        this.f27474T0 = str;
    }

    public void B(String str) {
        this.f27476U0 = str;
    }

    public String c() {
        return this.j;
    }

    public void d(String str) {
        this.j = str;
    }

    public int e() {
        return this.f27509l;
    }

    public void f(String str) {
        this.f27520r = str;
    }

    public void g(String str) {
        this.f27532x = str;
    }

    public void h(String str) {
        this.f27534y = str;
    }

    public void i(String str) {
        this.f27536z = str;
    }

    public void j(String str) {
        this.f27436A = str;
    }

    public void k(String str) {
        this.f27438B = str;
    }

    public void l(String str) {
        this.f27442D = str;
    }

    public void m(int i7) {
        this.f27448G = i7;
        com.mbridge.msdk.click.utils.a.f24588d = i7;
    }

    public void n(String str) {
        this.f27492b1 = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        e.a().b(j0.a(str));
    }

    public void p(String str) {
        this.f27481X = str;
    }

    public void q(String str) {
        this.f27485Z = str;
    }

    public void r(String str) {
        this.f27508k0 = str;
    }

    public void s(String str) {
        this.l0 = str;
    }

    public void t(int i7) {
        this.f27479W = i7;
    }

    public void u(String str) {
        this.f27511m0 = str;
    }

    public void w(String str) {
        this.f27523s0 = str;
    }

    public void x(String str) {
        this.f27525t0 = str;
    }

    public void y(String str) {
        this.f27450H0 = str;
    }

    public void z(String str) {
        if (TextUtils.isEmpty(this.f27502g0)) {
            return;
        }
        this.f27502g0 = str;
        if (TextUtils.isEmpty(com.mbridge.msdk.foundation.controller.c.m().i())) {
            com.mbridge.msdk.foundation.controller.c.m().d(this.f27502g0);
        }
    }

    public void c(long j) {
        this.f27457L = j;
    }

    public String d() {
        return this.k;
    }

    public void e(long j) {
        this.f27527u0 = j;
    }

    public void f(long j) {
        this.f27529v0 = j;
    }

    public void g(long j) {
        this.f27452I0 = j;
    }

    public void h(long j) {
        this.f27458L0 = j;
    }

    public void i(long j) {
        this.f27462N0 = j;
    }

    public void o(String str) {
        this.f27465P = str;
    }

    public void c(JSONArray jSONArray) {
        this.f27447F0 = jSONArray;
    }

    public void d(boolean z3) {
        this.f27471S = z3;
    }

    public void e(boolean z3) {
        this.f27487a = z3;
    }

    public void f(boolean z3) {
        this.f27473T = z3;
    }

    public void g(boolean z3) {
        this.f27443D0 = z3;
    }

    public void h(boolean z3) {
        this.f27464O0 = z3;
    }

    public void v(String str) {
        this.f27513n0 = str;
    }

    public void c(JSONObject jSONObject) {
        this.f27449G0 = jSONObject;
    }

    public void c(boolean z3) {
        this.f27530w = z3;
    }

    public static Map<String, a> a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                a aVar = new a();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    aVar.a(jSONObjectOptJSONObject);
                }
                map.put(next, aVar);
            }
            return map;
        } catch (JSONException e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            return null;
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.setting.b$b, reason: collision with other inner class name */
    public static class C0265b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f27542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private JSONArray f27543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f27544c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f27545d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f27546e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f27547f;

        public static C0265b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            C0265b c0265b = new C0265b();
            Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
            c0265b.f27547f = jSONObject.optString(CampaignEx.JSON_KEY_TITLE, contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_title", "string")));
            c0265b.f27542a = jSONObject.optString("cancel", contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_close_close", "string")));
            c0265b.f27545d = jSONObject.optString("submit", contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_close_submit", "string")));
            c0265b.f27546e = jSONObject.optString("submit_notice", contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_submit_notice", "string")));
            c0265b.f27544c = jSONObject.optString("privacy", contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_privacy_des", "string")));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content");
            c0265b.f27543b = jSONArrayOptJSONArray;
            if (jSONArrayOptJSONArray == null) {
                JSONArray jSONArray = new JSONArray();
                c0265b.f27543b = jSONArray;
                jSONArray.put(contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_content_not_play", "string")));
                c0265b.f27543b.put(contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_content_sound_problems", "string")));
                c0265b.f27543b.put(contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_content_misleading", "string")));
                c0265b.f27543b.put(contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_content_fraud", "string")));
                c0265b.f27543b.put(contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_content_por_violence", "string")));
                c0265b.f27543b.put(contextD.getString(h0.a(contextD, "mbridge_cm_feedback_dialog_content_other", "string")));
            }
            return c0265b;
        }

        public JSONArray b() {
            return this.f27543b;
        }

        public String c() {
            return this.f27544c;
        }

        public String d() {
            return this.f27545d;
        }

        public String e() {
            return this.f27546e;
        }

        public String f() {
            return this.f27547f;
        }

        public String a() {
            return this.f27542a;
        }
    }

    public void a(int i7) {
        this.f27531w0.add(Integer.valueOf(i7));
    }

    private static void a(JSONObject jSONObject) {
        FastKV fastKVBuild = null;
        if (com.mbridge.msdk.foundation.controller.d.a().e()) {
            try {
                fastKVBuild = new FastKV.Builder(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG), j0.a("H+tU+FeXHM==")).build();
            } catch (Exception unused) {
            }
        }
        if (fastKVBuild != null) {
            try {
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                if (jSONObject == null || contextD == null) {
                    return;
                }
                String strOptString = jSONObject.optString("b");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.equals(com.mbridge.msdk.foundation.same.a.f25472V, strOptString)) {
                    com.mbridge.msdk.foundation.same.a.f25472V = strOptString;
                    com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b", com.mbridge.msdk.foundation.same.a.f25472V);
                    try {
                        fastKVBuild.putString(j0.a("H+tU+bfPhM=="), com.mbridge.msdk.foundation.same.a.f25472V);
                    } catch (Exception unused2) {
                    }
                }
                String strOptString2 = jSONObject.optString(t.j);
                if (TextUtils.isEmpty(strOptString2) || TextUtils.equals(com.mbridge.msdk.foundation.same.a.f25481g, strOptString2)) {
                    return;
                }
                com.mbridge.msdk.foundation.same.a.f25481g = strOptString2;
                com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(t.j, com.mbridge.msdk.foundation.same.a.f25481g);
                try {
                    fastKVBuild.putString(j0.a("H+tU+Fz8"), com.mbridge.msdk.foundation.same.a.f25481g);
                    return;
                } catch (Exception unused3) {
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        try {
            Context contextD2 = com.mbridge.msdk.foundation.controller.c.m().d();
            if (jSONObject == null || contextD2 == null) {
                return;
            }
            String strOptString3 = jSONObject.optString("b");
            if (!TextUtils.isEmpty(strOptString3) && !TextUtils.equals(com.mbridge.msdk.foundation.same.a.f25472V, strOptString3)) {
                com.mbridge.msdk.foundation.same.a.f25472V = strOptString3;
                com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b", com.mbridge.msdk.foundation.same.a.f25472V);
                SharedPreferences sharedPreferences = contextD2.getSharedPreferences(j0.a("H+tU+FeXHM=="), 0);
                if (sharedPreferences != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(j0.a("H+tU+bfPhM=="), com.mbridge.msdk.foundation.same.a.f25472V);
                    editorEdit.apply();
                }
            }
            String strOptString4 = jSONObject.optString(t.j);
            if (TextUtils.isEmpty(strOptString4) || TextUtils.equals(com.mbridge.msdk.foundation.same.a.f25481g, strOptString4)) {
                return;
            }
            com.mbridge.msdk.foundation.same.a.f25481g = strOptString4;
            com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(t.j, com.mbridge.msdk.foundation.same.a.f25481g);
            SharedPreferences sharedPreferences2 = contextD2.getSharedPreferences(j0.a("H+tU+FeXHM=="), 0);
            if (sharedPreferences2 != null) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                editorEdit2.putString(j0.a("H+tU+Fz8"), com.mbridge.msdk.foundation.same.a.f25481g);
                editorEdit2.apply();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public String a() {
        return this.f27495d;
    }

    public void a(List<com.mbridge.msdk.foundation.entity.a> list) {
        this.f27512n = list;
    }

    public void a(long j) {
        this.f27516p = j;
    }

    public void a(com.mbridge.msdk.setting.a aVar) {
        this.f27518q = aVar;
    }

    public void a(Map<String, a> map) {
        this.f27522s = map;
    }

    public void a(ArrayList<Integer> arrayList) {
        this.H = arrayList;
    }

    public void a(d dVar) {
        this.f27451I = dVar;
    }

    public void a(C0265b c0265b) {
        this.f27453J = c0265b;
    }

    public void a(HashMap<String, String> map) {
        this.f27463O = map;
    }

    public void a(JSONArray jSONArray) {
        if (jSONArray == null) {
            jSONArray = new JSONArray();
            jSONArray.put("2000088");
        }
        this.f27490b = jSONArray;
    }

    public void a(boolean z3) {
        this.f27467Q = z3;
    }

    public void b(String str) {
        this.f27495d = str;
    }

    public String b() {
        return this.f27505i;
    }

    public void b(long j) {
        this.f27446F = j;
    }

    public void b(JSONArray jSONArray) {
        if (jSONArray == null) {
            jSONArray = new JSONArray();
            jSONArray.put("2000041");
            jSONArray.put("2000042");
            jSONArray.put("2000032");
            jSONArray.put("2000079");
        }
        this.f27493c = jSONArray;
    }

    public void b(boolean z3) {
        this.f27524t = z3;
    }

    public boolean b(int i7) {
        return this.f27531w0.contains(Integer.valueOf(i7));
    }
}
