package com.mbridge.msdk.setting;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private String f27548A;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f27551D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f27552E;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f27555I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private String f27557K;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f27560N;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Integer> f27562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Integer> f27563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f27568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f27569i;
    private long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f27570l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f27571m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f27572n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f27573o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f27574p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f27575q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f27576r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f27577s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f27578t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f27579u;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f27584z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f27561a = "";
    private int j = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f27580v = 30;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f27581w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f27582x = 10;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f27583y = 60;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f27549B = 1;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private String f27550C = "";

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f27553F = 100;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f27554G = 60;
    private int H = 5000;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f27556J = 1;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private String f27558L = "";

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private String f27559M = "";

    public static l a(JSONObject jSONObject) {
        l lVar;
        l lVar2 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            lVar = new l();
        } catch (Exception e2) {
            e = e2;
        }
        try {
            lVar.e(jSONObject.optString("unitId"));
            lVar.a(jSONObject.optString("ab_id"));
            lVar.f(jSONObject.optString("rid"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adSourceList");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                    arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i7)));
                }
                lVar.a(arrayList);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("ad_source_timeout");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                ArrayList arrayList2 = new ArrayList();
                for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                    arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray2.optInt(i9)));
                }
                lVar.b(arrayList2);
            }
            lVar.x(jSONObject.optInt("tpqn"));
            lVar.c(jSONObject.optInt("aqn"));
            lVar.b(jSONObject.optInt("acn"));
            lVar.z(jSONObject.optInt("wt"));
            int i10 = 1;
            lVar.o(jSONObject.optInt("iscasf", 1));
            lVar.w(jSONObject.optInt("spmxrt", 5000));
            lVar.c(jSONObject.optLong("current_time"));
            lVar.r(jSONObject.optInt("offset"));
            lVar.d(jSONObject.optLong("dlct", 3600L));
            lVar.d(jSONObject.optInt("autoplay", 0));
            lVar.k(jSONObject.optInt("dlnet", 2));
            lVar.c(jSONObject.optString("no_offer"));
            lVar.f(jSONObject.optInt("cb_type"));
            lVar.b(jSONObject.optLong("clct", 86400L));
            lVar.a(jSONObject.optLong("clcq", 300L));
            lVar.u(jSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100));
            lVar.g(jSONObject.optInt("cd_rate", 0));
            lVar.i(jSONObject.optInt("content", 1));
            lVar.m(jSONObject.optInt("impt", 0));
            lVar.l(jSONObject.optInt("icon_type", 1));
            lVar.b(jSONObject.optString("no_ads_url", ""));
            lVar.t(jSONObject.optInt("playclosebtn_tm", -1));
            lVar.s(jSONObject.optInt("play_ctdown", 0));
            lVar.h(jSONObject.optInt("close_alert", 0));
            lVar.n(jSONObject.optInt("intershowlimit", 30));
            lVar.v(jSONObject.optInt("refreshFq", 60));
            lVar.e(jSONObject.optInt("closeBtn", 0));
            int iOptInt = jSONObject.optInt("tmorl", 1);
            if (iOptInt <= 2 && iOptInt > 0) {
                i10 = iOptInt;
            }
            lVar.y(i10);
            lVar.d(jSONObject.optString("placementid", ""));
            lVar.p(jSONObject.optInt("ltafemty", 10));
            lVar.q(jSONObject.optInt("ltorwc", 60));
            lVar.g(jSONObject.optString("vtag", ""));
            return lVar;
        } catch (Exception e10) {
            e = e10;
            lVar2 = lVar;
            e.printStackTrace();
            return lVar2;
        }
    }

    public int A() {
        return this.f27551D;
    }

    public int B() {
        return this.f27552E;
    }

    public int C() {
        return this.f27553F;
    }

    public int D() {
        return this.f27554G;
    }

    public int E() {
        return this.H;
    }

    public int F() {
        return this.f27555I;
    }

    public int G() {
        return this.f27556J;
    }

    public String H() {
        return this.f27557K;
    }

    public String I() {
        return this.f27558L;
    }

    public String J() {
        return this.f27559M;
    }

    public int K() {
        return this.f27560N;
    }

    public int L() {
        return this.f27567g;
    }

    public JSONObject M() {
        JSONObject jSONObject = new JSONObject();
        try {
            List<Integer> listB = b();
            if (listB != null && listB.size() > 0) {
                int size = listB.size();
                JSONArray jSONArray = new JSONArray();
                for (int i7 = 0; i7 < size; i7++) {
                    jSONArray.put(listB.get(i7));
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            List<Integer> listC = c();
            if (listC != null && listC.size() > 0) {
                int size2 = listC.size();
                JSONArray jSONArray2 = new JSONArray();
                for (int i9 = 0; i9 < size2; i9++) {
                    jSONArray2.put(listC.get(i9));
                }
                jSONObject.put("ad_source_timeout", jSONArray2);
            }
            jSONObject.put("tpqn", F());
            jSONObject.put("aqn", f());
            jSONObject.put("acn", e());
            jSONObject.put("wt", K());
            jSONObject.put("current_time", o());
            jSONObject.put("offset", y());
            jSONObject.put("dlct", p());
            jSONObject.put("autoplay", L());
            jSONObject.put("dlnet", q());
            jSONObject.put("no_offer", x());
            jSONObject.put("cb_type", h());
            jSONObject.put("clct", k());
            jSONObject.put("clcq", j());
            jSONObject.put(CampaignEx.JSON_KEY_READY_RATE, C());
            jSONObject.put("content", m());
            jSONObject.put("impt", s());
            jSONObject.put("icon_type", r());
            jSONObject.put("no_ads_url", w());
            jSONObject.put("playclosebtn_tm", B());
            jSONObject.put("play_ctdown", A());
            jSONObject.put("close_alert", l());
            jSONObject.put("closeBtn", g());
            jSONObject.put("refreshFq", D());
            jSONObject.put("countdown", n());
            jSONObject.put("allowSkip", d());
            jSONObject.put("tmorl", G());
            jSONObject.put("unitId", H());
            jSONObject.put("placementid", z());
            jSONObject.put("ltafemty", u());
            jSONObject.put("ltorwc", v());
            jSONObject.put("vtag", J());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public List<Integer> b() {
        return this.f27562b;
    }

    public void c(String str) {
        this.f27548A = str;
    }

    public void d(int i7) {
        this.f27567g = i7;
    }

    public int e() {
        return this.f27565e;
    }

    public int f() {
        return this.f27566f;
    }

    public int g() {
        return this.f27568h;
    }

    public int h() {
        return this.f27569i;
    }

    public int i() {
        return this.j;
    }

    public long j() {
        return this.k;
    }

    public long k() {
        return this.f27570l;
    }

    public int l() {
        return this.f27571m;
    }

    public int m() {
        return this.f27572n;
    }

    public int n() {
        return this.f27573o;
    }

    public long o() {
        return this.f27574p;
    }

    public long p() {
        return this.f27575q;
    }

    public int q() {
        return this.f27576r;
    }

    public int r() {
        return this.f27578t;
    }

    public int s() {
        return this.f27579u;
    }

    public int t() {
        return this.f27581w;
    }

    public String toString() {
        List<Integer> list = this.f27562b;
        String str = "";
        if (list != null && list.size() > 0) {
            Iterator<Integer> it = this.f27562b.iterator();
            while (it.hasNext()) {
                str = str + it.next() + ",";
            }
        }
        StringBuilder sb2 = new StringBuilder("offset = ");
        sb2.append(y());
        sb2.append(" unitId = ");
        sb2.append(this.f27557K);
        sb2.append(" fbPlacementId = ");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f27577s, str);
    }

    public int u() {
        return this.f27582x;
    }

    public int v() {
        return this.f27583y;
    }

    public String w() {
        return this.f27584z;
    }

    public String x() {
        return this.f27548A;
    }

    public void y(int i7) {
        this.f27556J = i7;
    }

    public String z() {
        return this.f27550C;
    }

    public void b(List<Integer> list) {
        this.f27563c = list;
    }

    public List<Integer> c() {
        return this.f27563c;
    }

    public int d() {
        return this.f27564d;
    }

    public void e(int i7) {
        this.f27568h = i7;
    }

    public void f(int i7) {
        this.f27569i = i7;
    }

    public void g(int i7) {
        this.j = i7;
    }

    public void h(int i7) {
        this.f27571m = i7;
    }

    public void i(int i7) {
        this.f27572n = i7;
    }

    public void j(int i7) {
        this.f27573o = i7;
    }

    public void k(int i7) {
        this.f27576r = i7;
    }

    public void l(int i7) {
        this.f27578t = i7;
    }

    public void m(int i7) {
        this.f27579u = i7;
    }

    public void n(int i7) {
        this.f27580v = i7;
    }

    public void o(int i7) {
        this.f27581w = i7;
    }

    public void p(int i7) {
        this.f27582x = i7;
    }

    public void q(int i7) {
        this.f27583y = i7;
    }

    public void r(int i7) {
        this.f27549B = i7;
    }

    public void s(int i7) {
        this.f27551D = i7;
    }

    public void t(int i7) {
        this.f27552E = i7;
    }

    public void u(int i7) {
        this.f27553F = i7;
    }

    public void v(int i7) {
        this.f27554G = i7;
    }

    public void w(int i7) {
        this.H = i7;
    }

    public void x(int i7) {
        this.f27555I = i7;
    }

    public int y() {
        return this.f27549B;
    }

    public void z(int i7) {
        this.f27560N = i7;
    }

    public void b(int i7) {
        this.f27565e = i7;
    }

    public void c(int i7) {
        this.f27566f = i7;
    }

    public void d(long j) {
        this.f27575q = j;
    }

    public void e(String str) {
        this.f27557K = str;
    }

    public void f(String str) {
        this.f27558L = str;
    }

    public void g(String str) {
        this.f27559M = str;
    }

    public void b(long j) {
        this.f27570l = j;
    }

    public void c(long j) {
        this.f27574p = j;
    }

    public void d(String str) {
        this.f27550C = str;
    }

    public void b(String str) {
        this.f27584z = str;
    }

    public String a() {
        return this.f27561a;
    }

    public void a(String str) {
        this.f27561a = str;
        com.mbridge.msdk.foundation.controller.a.f25129r.put(this.f27557K, str);
    }

    public void a(List<Integer> list) {
        this.f27562b = list;
    }

    public void a(int i7) {
        this.f27564d = i7;
    }

    public void a(long j) {
        this.k = j;
    }
}
