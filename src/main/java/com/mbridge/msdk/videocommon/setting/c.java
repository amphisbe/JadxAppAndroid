package com.mbridge.msdk.videocommon.setting;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.foundation.tools.j0;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static g f30464W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static String f30465X;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f30470E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f30472G;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private JSONArray f30485U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private JSONObject f30486V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f30487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f30488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.mbridge.msdk.videocommon.entity.b> f30489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f30490d;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<Integer> f30504t;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30491e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30492f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30493g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30494h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f30495i = 1;
    private int j = 1;
    private int k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f30496l = 5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f30497m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f30498n = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f30499o = 80;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f30500p = 100;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f30501q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private double f30502r = 1.0d;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f30503s = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f30505u = 3;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f30506v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f30507w = 100;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f30508x = 60;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f30509y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f30510z = 70;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f30466A = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f30467B = -1;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f30468C = -1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f30469D = -1;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f30471F = 20;
    private int H = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f30473I = 1;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private String f30474J = "";

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f30475K = 1;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private String f30476L = "";

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f30477M = 1;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private String f30478N = "Virtual Item";

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private String f30479O = "";

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private String f30480P = "";

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f30481Q = 0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f30482R = 1;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f30483S = 60;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private String f30484T = "";

    public void A(int i7) {
        this.f30509y = i7;
    }

    public void B(int i7) {
        this.f30506v = i7;
    }

    public void C(int i7) {
        this.f30499o = i7;
    }

    public int D() {
        return this.f30469D;
    }

    public int E() {
        return this.f30468C;
    }

    public int F() {
        return this.f30467B;
    }

    public void G(int i7) {
        this.f30469D = i7;
    }

    public void H(int i7) {
        this.f30468C = i7;
    }

    public void I(int i7) {
        this.f30467B = i7;
    }

    public void a(ArrayList<Integer> arrayList) {
        this.f30504t = arrayList;
    }

    public void b(String str) {
        this.f30479O = str;
        com.mbridge.msdk.foundation.controller.a.f25129r.put(this.f30487a, str);
    }

    public void c(int i7) {
        if (i7 <= 0) {
            this.f30475K = 1;
        } else {
            this.f30475K = i7;
        }
    }

    public void d(int i7) {
        this.H = i7;
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f30478N = this.f30474J;
        } else {
            this.f30478N = str;
        }
    }

    public void f(String str) {
        this.f30488b = str;
    }

    public void g(String str) {
        this.f30480P = str;
    }

    public int h() {
        return this.f30493g;
    }

    public void i(String str) {
        this.f30474J = str;
    }

    public void j(int i7) {
        this.f30493g = i7;
    }

    public int k() {
        return this.f30466A;
    }

    public void l(int i7) {
        this.f30477M = i7;
    }

    public void m(int i7) {
        this.f30466A = i7;
    }

    public void n(int i7) {
        this.f30497m = i7;
    }

    public void o(int i7) {
        this.f30472G = i7;
    }

    public int p() {
        return this.f30507w;
    }

    public int q() {
        return this.f30508x;
    }

    public int r() {
        return this.f30496l;
    }

    public void s(int i7) {
        this.f30507w = i7;
    }

    public void t(int i7) {
        this.f30508x = i7;
    }

    public int u() {
        return this.f30491e;
    }

    public void v(int i7) {
        this.f30492f = i7;
    }

    public void w(int i7) {
        this.f30491e = i7;
    }

    public String x() {
        return this.f30480P;
    }

    public int y() {
        return this.f30509y;
    }

    public void z(int i7) {
        this.f30503s = i7;
    }

    public int A() {
        return this.f30506v;
    }

    public JSONArray B() {
        return this.f30485U;
    }

    public int C() {
        return this.f30482R;
    }

    public void D(int i7) {
        this.f30498n = i7;
    }

    public void E(int i7) {
        this.k = i7;
    }

    public void F(int i7) {
        this.f30482R = i7;
    }

    public String G() {
        return this.f30484T;
    }

    public JSONObject H() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unitId", this.f30487a);
            jSONObject.put("callbackType", this.f30494h);
            List<com.mbridge.msdk.videocommon.entity.b> list = this.f30489c;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.mbridge.msdk.videocommon.entity.b bVar : this.f30489c) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", bVar.a());
                    jSONObject2.put("timeout", bVar.b());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            jSONObject.put("aqn", this.f30495i);
            jSONObject.put("acn", this.j);
            jSONObject.put("vcn", this.k);
            jSONObject.put("offset", this.f30496l);
            jSONObject.put("dlnet", this.f30497m);
            jSONObject.put("tv_start", this.f30498n);
            jSONObject.put("tv_end", this.f30499o);
            jSONObject.put(CampaignEx.JSON_KEY_READY_RATE, this.f30500p);
            jSONObject.put("endscreen_type", this.f30472G);
            jSONObject.put("daily_play_cap", this.f30466A);
            jSONObject.put("video_skip_time", this.f30467B);
            jSONObject.put("video_skip_result", this.f30468C);
            jSONObject.put("video_interactive_type", this.f30469D);
            jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, this.f30509y);
            jSONObject.put("close_button_delay", this.f30470E);
            jSONObject.put("playclosebtn_tm", this.f30491e);
            jSONObject.put("play_ctdown", this.f30492f);
            jSONObject.put("close_alert", this.f30493g);
            jSONObject.put("rfpv", this.f30503s);
            jSONObject.put("vdcmp", this.f30502r);
            JSONArray jSONArray2 = new JSONArray();
            ArrayList<Integer> arrayList = this.f30504t;
            if (arrayList != null) {
                if (arrayList.size() > 0) {
                    Iterator<Integer> it = this.f30504t.iterator();
                    while (it.hasNext()) {
                        jSONArray2.put(it.next());
                    }
                }
                jSONObject.put("atl_type", jSONArray2);
            }
            jSONObject.put("atl_dyt", this.f30505u);
            jSONObject.put("tmorl", this.f30506v);
            jSONObject.put("placementid", this.f30488b);
            jSONObject.put("ltafemty", this.f30507w);
            jSONObject.put("ltorwc", this.f30508x);
            jSONObject.put(RewardPlus.AMOUNT_MAX, this.H);
            jSONObject.put(RewardPlus.CALLBACK_RULE, this.f30473I);
            jSONObject.put(RewardPlus.VIRTUAL_CURRENCY, this.f30474J);
            jSONObject.put("amount", this.f30475K);
            jSONObject.put(RewardPlus.ICON, this.f30476L);
            jSONObject.put(RewardPlus.CURRENCY_ID, this.f30477M);
            jSONObject.put("name", this.f30478N);
            jSONObject.put("isDefault", this.f30481Q);
            jSONObject.put("video_error_rule", this.f30482R);
            jSONObject.put("loadtmo", this.f30483S);
            jSONObject.put("vtag", this.f30484T);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public String a() {
        return this.f30479O;
    }

    public int d() {
        return this.f30475K;
    }

    public int f() {
        return this.f30505u;
    }

    public void g(int i7) {
        this.f30473I = i7;
    }

    public void h(int i7) {
        this.f30494h = i7;
    }

    public int i() {
        return this.f30470E;
    }

    public void j(String str) {
        this.f30484T = str;
    }

    public void k(int i7) {
        this.f30470E = i7;
    }

    public int l() {
        return this.f30497m;
    }

    public int m() {
        return this.f30472G;
    }

    public int n() {
        return this.f30510z;
    }

    public int o() {
        return this.f30483S;
    }

    public void p(int i7) {
        this.f30510z = i7;
    }

    public void q(int i7) {
        this.f30481Q = i7;
    }

    public void r(int i7) {
        this.f30483S = i7;
    }

    public String s() {
        return this.f30478N;
    }

    public String t() {
        return this.f30488b;
    }

    public void u(int i7) {
        this.f30496l = i7;
    }

    public int v() {
        return this.f30471F;
    }

    public int w() {
        return this.f30500p;
    }

    public void x(int i7) {
        this.f30471F = i7;
    }

    public void y(int i7) {
        this.f30500p = i7;
    }

    public Queue<Integer> z() {
        LinkedList linkedList;
        Exception e2;
        List<com.mbridge.msdk.videocommon.entity.b> list;
        try {
            list = this.f30489c;
        } catch (Exception e10) {
            linkedList = null;
            e2 = e10;
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        linkedList = new LinkedList();
        for (int i7 = 0; i7 < this.f30489c.size(); i7++) {
            try {
                linkedList.add(Integer.valueOf(this.f30489c.get(i7).b()));
            } catch (Exception e11) {
                e2 = e11;
                e2.printStackTrace();
            }
        }
        return linkedList;
        e2.printStackTrace();
        return linkedList;
    }

    public void a(long j) {
        this.f30490d = j;
    }

    public int b() {
        return this.j;
    }

    public String c() {
        return f30465X;
    }

    public void d(String str) {
        this.f30476L = str;
    }

    public void f(int i7) {
        this.f30505u = i7;
    }

    public int g() {
        return this.f30501q;
    }

    public void h(String str) {
        this.f30487a = str;
    }

    public void i(int i7) {
        this.f30501q = i7;
    }

    public long j() {
        return this.f30490d;
    }

    public void a(List<com.mbridge.msdk.videocommon.entity.b> list) {
        this.f30489c = list;
    }

    public void b(int i7) {
        this.j = i7;
    }

    public void c(String str) {
        f30465X = str;
    }

    public int e() {
        return this.f30495i;
    }

    public void a(double d9) {
        this.f30502r = d9;
    }

    public void b(JSONObject jSONObject) {
        this.f30486V = jSONObject;
    }

    public void e(int i7) {
        this.f30495i = i7;
    }

    public boolean a(int i7) {
        ArrayList<Integer> arrayList = this.f30504t;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        return this.f30504t.contains(Integer.valueOf(i7));
    }

    public static c a(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (f30464W == null) {
            f30464W = g.a(com.mbridge.msdk.foundation.controller.c.m().d());
        }
        c cVar = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("vtag", "");
                String strOptString2 = jSONObject.optString("rid", "");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("unitSetting");
                if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                    return null;
                }
                String strOptString3 = jSONObjectOptJSONObject.optString("unitId");
                if (TextUtils.isEmpty(strOptString3)) {
                    return null;
                }
                c cVar2 = new c();
                try {
                    cVar2.j(strOptString);
                    cVar2.g(strOptString2);
                    List<com.mbridge.msdk.videocommon.entity.b> listA = com.mbridge.msdk.videocommon.entity.b.a(jSONObjectOptJSONObject.optJSONArray("adSourceList"));
                    cVar2.h(strOptString3);
                    cVar2.a(listA);
                    cVar2.h(jSONObjectOptJSONObject.optInt("callbackType"));
                    int iOptInt = jSONObjectOptJSONObject.optInt("aqn", 1);
                    if (iOptInt <= 0) {
                        iOptInt = 1;
                    }
                    cVar2.e(iOptInt);
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("acn", 1);
                    if (iOptInt2 < 0) {
                        iOptInt2 = 1;
                    }
                    cVar2.b(iOptInt2);
                    cVar2.E(jSONObjectOptJSONObject.optInt("vcn", 5));
                    cVar2.u(jSONObjectOptJSONObject.optInt("offset", 5));
                    cVar2.n(jSONObjectOptJSONObject.optInt("dlnet", 1));
                    cVar2.o(jSONObjectOptJSONObject.optInt("endscreen_type", 2));
                    cVar2.D(jSONObjectOptJSONObject.optInt("tv_start", 3));
                    cVar2.C(jSONObjectOptJSONObject.optInt("tv_end", 80));
                    cVar2.y(jSONObjectOptJSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100));
                    cVar2.i(jSONObjectOptJSONObject.optInt("cd_rate", 0));
                    cVar2.a(jSONObject.optLong("current_time"));
                    cVar2.A(jSONObjectOptJSONObject.optInt(AdUnitActivity.EXTRA_ORIENTATION, 0));
                    cVar2.m(jSONObjectOptJSONObject.optInt("daily_play_cap", 0));
                    cVar2.I(jSONObjectOptJSONObject.optInt("video_skip_time", -1));
                    cVar2.H(jSONObjectOptJSONObject.optInt("video_skip_result", 2));
                    cVar2.G(jSONObjectOptJSONObject.optInt("video_interactive_type", -1));
                    cVar2.k(jSONObjectOptJSONObject.optInt("close_button_delay", 1));
                    cVar2.w(jSONObjectOptJSONObject.optInt("playclosebtn_tm", -1));
                    cVar2.v(jSONObjectOptJSONObject.optInt("play_ctdown", 0));
                    cVar2.j(jSONObjectOptJSONObject.optInt("close_alert", 0));
                    cVar2.x(jSONObjectOptJSONObject.optInt("rdrct", 20));
                    cVar2.p(jSONObjectOptJSONObject.optInt("load_global_timeout", 70));
                    cVar2.z(jSONObjectOptJSONObject.optInt("rfpv", -1));
                    cVar2.a(jSONObjectOptJSONObject.optDouble("vdcmp", 1.0d));
                    cVar2.c(jSONObjectOptJSONObject.optString("atzu"));
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("atl_type");
                    ArrayList<Integer> arrayList = new ArrayList<>();
                    try {
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i7 = 0; i7 < jSONArrayOptJSONArray2.length(); i7++) {
                                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray2.getInt(i7)));
                            }
                        } else {
                            arrayList.add(4);
                            arrayList.add(6);
                        }
                        cVar2.a(arrayList);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("atl_dyt", 0);
                    cVar2.f(iOptInt3 > 0 ? iOptInt3 : 3);
                    int iOptInt4 = jSONObjectOptJSONObject.optInt("tmorl", 1);
                    if (iOptInt4 > 2 || iOptInt4 <= 0) {
                        iOptInt4 = 1;
                    }
                    cVar2.B(iOptInt4);
                    cVar2.f(jSONObjectOptJSONObject.optString("placementid"));
                    cVar2.s(jSONObjectOptJSONObject.optInt("ltafemty", 10));
                    cVar2.t(jSONObjectOptJSONObject.optInt("ltorwc", 60));
                    cVar2.b(jSONObjectOptJSONObject.optString("ab_id"));
                    cVar2.d(jSONObjectOptJSONObject.optInt(RewardPlus.AMOUNT_MAX, 0));
                    cVar2.g(jSONObjectOptJSONObject.optInt(RewardPlus.CALLBACK_RULE, 1));
                    cVar2.i(jSONObjectOptJSONObject.optString(RewardPlus.VIRTUAL_CURRENCY, ""));
                    cVar2.c(jSONObjectOptJSONObject.optInt("amount", 1));
                    cVar2.d(jSONObjectOptJSONObject.optString(RewardPlus.ICON, ""));
                    cVar2.l(jSONObjectOptJSONObject.optInt(RewardPlus.CURRENCY_ID, 1));
                    cVar2.e(jSONObjectOptJSONObject.optString("name", "Virtual Item"));
                    cVar2.F(jSONObjectOptJSONObject.optInt("video_error_rule", 1));
                    cVar2.r(jSONObjectOptJSONObject.optInt("loadtmo", 60));
                    cVar2.a(jSONObjectOptJSONObject.optJSONArray("local_cache_info"));
                    try {
                        String strOptString4 = jSONObjectOptJSONObject.optString("retry_strategy");
                        if (!TextUtils.isEmpty(strOptString4)) {
                            String strA = j0.a(strOptString4);
                            if (!TextUtils.isEmpty(strA)) {
                                cVar2.b(new JSONObject(strA));
                            }
                        }
                    } catch (Exception unused) {
                    }
                    return cVar2;
                } catch (Exception e10) {
                    e = e10;
                    cVar = cVar2;
                }
            } catch (Exception e11) {
                e = e11;
            }
            e.printStackTrace();
        }
        return cVar;
    }

    public static c a(JSONObject jSONObject) {
        c cVar = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            c cVar2 = new c();
            try {
                cVar2.a(com.mbridge.msdk.videocommon.entity.b.a(jSONObject.optJSONArray("adSourceList")));
                cVar2.h(jSONObject.optInt("callbackType"));
                int iOptInt = jSONObject.optInt("aqn", 1);
                if (iOptInt <= 0) {
                    iOptInt = 1;
                }
                cVar2.e(iOptInt);
                int iOptInt2 = jSONObject.optInt("acn", 1);
                if (iOptInt2 < 0) {
                    iOptInt2 = 1;
                }
                cVar2.b(iOptInt2);
                cVar2.E(jSONObject.optInt("vcn", 5));
                cVar2.u(jSONObject.optInt("offset", 5));
                cVar2.n(jSONObject.optInt("dlnet", 1));
                cVar2.o(jSONObject.optInt("endscreen_type", 2));
                cVar2.D(jSONObject.optInt("tv_start", 3));
                cVar2.C(jSONObject.optInt("tv_end", 80));
                cVar2.y(jSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100));
                cVar2.a(jSONObject.optLong("current_time"));
                cVar2.A(jSONObject.optInt(AdUnitActivity.EXTRA_ORIENTATION, 0));
                cVar2.m(jSONObject.optInt("daily_play_cap", 0));
                cVar2.I(jSONObject.optInt("video_skip_time", -1));
                cVar2.H(jSONObject.optInt("video_skip_result", 2));
                cVar2.G(jSONObject.optInt("video_interactive_type", -1));
                cVar2.k(jSONObject.optInt("close_button_delay", 1));
                cVar2.w(jSONObject.optInt("playclosebtn_tm", -1));
                cVar2.v(jSONObject.optInt("play_ctdown", 0));
                cVar2.j(jSONObject.optInt("close_alert", 0));
                cVar2.x(jSONObject.optInt("rdrct", 20));
                cVar2.z(jSONObject.optInt("rfpv", -1));
                cVar2.a(jSONObject.optDouble("vdcmp", 1.0d));
                cVar2.p(jSONObject.optInt("load_global_timeout", 70));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("atl_type");
                ArrayList<Integer> arrayList = new ArrayList<>();
                try {
                    if (jSONArrayOptJSONArray != null) {
                        for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                            arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i7)));
                        }
                    } else {
                        arrayList.add(4);
                        arrayList.add(6);
                    }
                    cVar2.a(arrayList);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                cVar2.f(jSONObject.optInt("atl_dyt", 3));
                int iOptInt3 = jSONObject.optInt("tmorl", 1);
                if (iOptInt3 > 2 || iOptInt3 <= 0) {
                    iOptInt3 = 1;
                }
                cVar2.B(iOptInt3);
                cVar2.f(jSONObject.optString("placementid"));
                cVar2.s(jSONObject.optInt("ltafemty", 10));
                cVar2.t(jSONObject.optInt("ltorwc", 60));
                cVar2.b(jSONObject.optString("ab_id"));
                cVar2.g(jSONObject.optString("rid", ""));
                cVar2.d(jSONObject.optInt(RewardPlus.AMOUNT_MAX, 0));
                cVar2.g(jSONObject.optInt(RewardPlus.CALLBACK_RULE, 1));
                cVar2.i(jSONObject.optString(RewardPlus.VIRTUAL_CURRENCY, ""));
                cVar2.c(jSONObject.optInt("amount", 1));
                cVar2.d(jSONObject.optString(RewardPlus.ICON, ""));
                cVar2.l(jSONObject.optInt(RewardPlus.CURRENCY_ID, 1));
                cVar2.e(jSONObject.optString("name", "Virtual Item"));
                cVar2.F(jSONObject.optInt("video_error_rule", 1));
                cVar2.r(jSONObject.optInt("loadtmo", 60));
                cVar2.j(jSONObject.optString("vtag", ""));
                cVar2.a(jSONObject.optJSONArray("local_cache_info"));
                try {
                    String strOptString = jSONObject.optString("retry_strategy");
                    if (!TextUtils.isEmpty(strOptString)) {
                        String strA = j0.a(strOptString);
                        if (!TextUtils.isEmpty(strA)) {
                            cVar2.b(new JSONObject(strA));
                        }
                    }
                } catch (Exception unused) {
                }
                return cVar2;
            } catch (Exception e10) {
                e = e10;
                cVar = cVar2;
                e.printStackTrace();
                return cVar;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public void a(JSONArray jSONArray) {
        this.f30485U = jSONArray;
    }
}
