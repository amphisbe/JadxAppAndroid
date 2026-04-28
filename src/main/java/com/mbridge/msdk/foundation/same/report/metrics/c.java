package com.mbridge.msdk.foundation.same.report.metrics;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class c implements Serializable, Cloneable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f25753A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f25754B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private CampaignEx f25755C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f25756D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f25757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Map<String, String>> f25758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Map<String, String>> f25759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, Map<String, String>> f25760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, Long> f25761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.foundation.error.b f25762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f25763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f25764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f25765i;
    private int j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f25766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f25767m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f25768n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f25769o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f25770p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f25771q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f25772r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f25773s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f25774t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f25775u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f25776v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f25777w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f25778x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f25779y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f25780z;

    public c() {
        this.f25757a = false;
        this.f25758b = new HashMap();
        this.f25759c = new HashMap();
        this.f25760d = new HashMap();
        this.f25761e = new HashMap();
        this.f25763g = "";
        this.f25764h = new CopyOnWriteArrayList<>();
        this.f25773s = -1;
        this.f25775u = false;
        this.f25777w = false;
        this.f25756D = new CopyOnWriteArrayList<>();
    }

    public boolean A() {
        return this.f25776v;
    }

    public boolean B() {
        return this.f25757a;
    }

    public void a(boolean z3) {
        this.f25775u = z3;
    }

    public void b(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    if (!this.f25756D.isEmpty()) {
                        this.f25756D.clear();
                    }
                    this.f25756D.addAll(list);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public String c() {
        return this.f25771q;
    }

    @NonNull
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void d(String str) {
        if (this.f25761e == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f25761e.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public void e(int i7) {
        this.f25773s = i7;
    }

    public void f(String str) {
        this.f25771q = str;
    }

    public List<CampaignEx> g() {
        return this.f25764h;
    }

    public void h(String str) {
        this.f25770p = str;
    }

    public void i(String str) {
        this.f25763g = str;
    }

    public void j(String str) {
        this.f25772r = str;
    }

    public void k(String str) {
        this.f25766l = str;
    }

    public int l() {
        return this.f25773s;
    }

    public void m(String str) {
        this.f25767m = str;
    }

    public void n(String str) {
        this.f25765i = str;
    }

    public String o() {
        return this.f25763g;
    }

    public com.mbridge.msdk.foundation.error.b p() {
        return this.f25762f;
    }

    public Map<String, Map<String, String>> q() {
        return this.f25760d;
    }

    public Map<String, Map<String, String>> r() {
        return this.f25758b;
    }

    public String s() {
        return this.f25766l;
    }

    public String t() {
        return this.f25769o;
    }

    public String u() {
        return this.f25767m;
    }

    public int v() {
        return this.f25754B;
    }

    public String w() {
        Map<String, String> map;
        if (!TextUtils.isEmpty(this.f25765i)) {
            return this.f25765i;
        }
        try {
            if (TextUtils.isEmpty(this.f25765i)) {
                String str = this.f25763g + this.f25772r;
                Map<String, Map<String, String>> map2 = this.f25758b;
                if (map2 != null && map2.containsKey(str) && (map = this.f25758b.get(str)) != null && map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
                    this.f25765i = map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return this.f25765i;
    }

    public String x() {
        return this.f25768n;
    }

    public boolean y() {
        return this.f25775u;
    }

    public boolean z() {
        return this.f25777w;
    }

    public void a(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    return;
                }
                if (!this.f25764h.isEmpty()) {
                    this.f25764h.clear();
                }
                this.f25764h.addAll(list);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public Map<String, String> c(String str) {
        com.mbridge.msdk.foundation.error.b bVarP;
        com.mbridge.msdk.foundation.error.b bVarP2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        e eVar = new e();
        try {
            this.f25772r = str;
            eVar.a(CampaignEx.JSON_KEY_ST_TS, Long.valueOf(System.currentTimeMillis()));
            if (!TextUtils.isEmpty(w())) {
                eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, w());
            }
            if (this.j != 0) {
                eVar.a("adtp", Integer.valueOf(a()));
            }
            if (!TextUtils.isEmpty(n())) {
                eVar.a(CampaignEx.JSON_KEY_HB, n());
            }
            if (!TextUtils.isEmpty(f())) {
                eVar.a("bid_tk", f());
            }
            if (!TextUtils.isEmpty(str)) {
                eVar.a("key", str);
            }
            if (Arrays.asList(b.f25740a).contains(str)) {
                eVar.a("from_cache", y() ? "1" : "2");
            }
            if ("2000047".contains(str) && (bVarP2 = p()) != null) {
                eVar.a("type", Integer.valueOf(bVarP2.c()));
                eVar.a("reason", bVarP2.g());
                if (!TextUtils.isEmpty(bVarP2.h())) {
                    eVar.a("reason_d", bVarP2.h());
                    eVar.a("type_d", Integer.valueOf(bVarP2.i()));
                }
            }
            if ("2000048".contains(str) && (bVarP = p()) != null && !TextUtils.isEmpty(bVarP.h())) {
                eVar.a("type", Integer.valueOf(bVarP.i()));
                eVar.a("reason", bVarP.h());
            }
            if (this.j == 296) {
                eVar.a("auto_load", c());
                eVar.a("auto_refresh", Integer.valueOf(b()));
                eVar.a("auto_refresh_interval", Integer.valueOf(e()));
                eVar.a("content_type", Integer.valueOf(k()));
                eVar.a("temp_display_type", Integer.valueOf(v()));
            }
            a(eVar);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return eVar.a();
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String str2 = this.f25763g + str;
            Map<String, Map<String, String>> map = this.f25758b;
            if (map == null || !map.containsKey(str2)) {
                return;
            }
            this.f25758b.remove(str2);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public String f() {
        return this.k;
    }

    public void g(String str) {
        this.k = str;
    }

    public CampaignEx i() {
        return this.f25755C;
    }

    public List<CampaignEx> j() {
        return this.f25756D;
    }

    public int k() {
        return this.f25753A;
    }

    public void l(String str) {
        this.f25769o = str;
    }

    public int m() {
        return this.f25774t;
    }

    public String n() {
        return this.f25770p;
    }

    public void o(String str) {
        this.f25768n = str;
    }

    public void d(boolean z3) {
        this.f25778x = z3;
    }

    public void f(int i7) {
        this.f25774t = i7;
    }

    public void g(int i7) {
        this.f25754B = i7;
    }

    public void d(int i7) {
        this.f25753A = i7;
    }

    public void b(String str, e eVar) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || eVar == null) {
            return;
        }
        try {
            String str2 = this.f25763g + str;
            Map<String, Map<String, String>> map2 = this.f25759c;
            if (map2 != null) {
                if (map2.containsKey(str2) && (map = this.f25759c.get(str2)) != null) {
                    map.putAll(eVar.a());
                } else {
                    this.f25759c.put(str2, eVar.a());
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void a(CampaignEx campaignEx) {
        this.f25755C = campaignEx;
        if (campaignEx == null) {
            return;
        }
        try {
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f25756D;
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                int i7 = 0;
                while (true) {
                    if (i7 >= this.f25756D.size()) {
                        break;
                    }
                    if (this.f25756D.get(i7) != null && this.f25756D.get(i7).getId().equals(campaignEx.getId())) {
                        this.f25756D.set(i7, campaignEx);
                        break;
                    }
                    i7++;
                }
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.f25764h;
            if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty()) {
                return;
            }
            for (int i9 = 0; i9 < this.f25764h.size(); i9++) {
                if (this.f25764h.get(i9) != null && this.f25764h.get(i9).getId().equals(campaignEx.getId())) {
                    this.f25764h.set(i9, campaignEx);
                    return;
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public int e() {
        return this.f25780z;
    }

    public c(boolean z3) {
        this.f25757a = false;
        this.f25758b = new HashMap();
        this.f25759c = new HashMap();
        this.f25760d = new HashMap();
        this.f25761e = new HashMap();
        this.f25763g = "";
        this.f25764h = new CopyOnWriteArrayList<>();
        this.f25773s = -1;
        this.f25775u = false;
        this.f25777w = false;
        this.f25756D = new CopyOnWriteArrayList<>();
        this.f25757a = z3;
    }

    public long b(String str) {
        Map<String, Long> map;
        try {
            if (TextUtils.isEmpty(str) || (map = this.f25761e) == null || !map.containsKey(str)) {
                return 0L;
            }
            Long l9 = this.f25761e.get(str);
            return System.currentTimeMillis() - (l9 != null ? l9.longValue() : 0L);
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return 0L;
            }
            e2.printStackTrace();
            return 0L;
        }
    }

    public int a() {
        return this.j;
    }

    public void a(int i7) {
        this.j = i7;
    }

    public Map<String, String> a(String str) {
        return this.f25759c.containsKey(str) ? this.f25759c.remove(str) : new HashMap();
    }

    public void b(boolean z3) {
        this.f25777w = z3;
    }

    public int b() {
        return this.f25779y;
    }

    public void a(String str, e eVar) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || eVar == null) {
            return;
        }
        try {
            String str2 = this.f25763g + str;
            Map<String, Map<String, String>> map2 = this.f25758b;
            if (map2 != null) {
                if (map2.containsKey(str2) && (map = this.f25758b.get(str2)) != null) {
                    map.putAll(eVar.a());
                } else {
                    this.f25758b.put(str2, eVar.a());
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void b(int i7) {
        this.f25779y = i7;
    }

    private void a(e eVar) {
        if ("2000126".equals(this.f25772r)) {
            String strA = com.mbridge.msdk.foundation.same.net.d.a(f());
            if (eVar != null) {
                eVar.a("dns_ty", Integer.valueOf(com.mbridge.msdk.setting.e.a().a(strA)));
                eVar.a("dns_hs", strA);
            }
        }
    }

    public void a(com.mbridge.msdk.foundation.error.b bVar) {
        this.f25762f = bVar;
    }

    public void c(boolean z3) {
        this.f25776v = z3;
    }

    public void c(int i7) {
        this.f25780z = i7;
    }
}
