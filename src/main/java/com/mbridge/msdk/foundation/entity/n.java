package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.foundation.tools.l0;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class n {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static int f25357N = 1;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static int f25358O;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private String f25359A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f25360B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f25361C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String f25362D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private String f25363E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private String f25365G;
    private String H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private String f25366I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f25367J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f25368K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private String f25369L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f25370M;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25373c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f25377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f25378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f25379i;
    private String j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f25380l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f25381m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f25382n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f25383o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f25384p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f25385q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f25386r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f25387s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f25389u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f25390v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f25391w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f25392x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f25393y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f25394z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f25371a = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25374d = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f25388t = 0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f25364F = 0;

    public n(String str, int i7, int i9, int i10, int i11, String str2, String str3, int i12, String str4, int i13, String str5) {
        this.f25385q = str;
        this.f25389u = i7;
        this.f25390v = str5;
        this.f25384p = i9;
        this.f25370M = i10;
        this.f25367J = i11;
        try {
            if (!TextUtils.isEmpty(str2)) {
                this.f25391w = URLEncoder.encode(str2, "utf-8");
            }
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        this.f25392x = str3;
        this.f25361C = i12;
        this.f25379i = str4;
        this.f25368K = i13;
    }

    public String A() {
        return this.H;
    }

    public String B() {
        return this.f25366I;
    }

    public int C() {
        return this.f25367J;
    }

    public long D() {
        return this.f25368K;
    }

    public String E() {
        return this.f25369L;
    }

    public int F() {
        return this.f25370M;
    }

    public String a() {
        return this.f25372b;
    }

    public void b(String str) {
        this.f25376f = str;
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f25377g = URLEncoder.encode(str);
    }

    public String d() {
        return this.f25376f;
    }

    public String e() {
        return this.f25377g;
    }

    public String f() {
        return this.f25378h;
    }

    public String g() {
        return this.f25379i;
    }

    public String h() {
        return this.j;
    }

    public String i() {
        return this.k;
    }

    public void j(String str) {
        this.f25385q = str;
    }

    public String k() {
        return this.f25381m;
    }

    public void l(String str) {
        this.f25390v = str;
    }

    public void m(String str) {
        this.f25392x = str;
    }

    public String n() {
        return this.f25385q;
    }

    public void o(String str) {
        this.f25394z = str;
    }

    public void p(String str) {
        this.f25359A = str;
    }

    public int q() {
        return this.f25389u;
    }

    public String r() {
        return this.f25390v;
    }

    public String s() {
        return this.f25391w;
    }

    public String t() {
        return TextUtils.isEmpty(this.f25392x) ? "" : this.f25392x;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("RewardReportData [key=");
        sb2.append(this.f25385q);
        sb2.append(", networkType=");
        sb2.append(this.f25389u);
        sb2.append(", isCompleteView=");
        sb2.append(this.f25384p);
        sb2.append(", watchedMillis=");
        sb2.append(this.f25370M);
        sb2.append(", videoLength=");
        sb2.append(this.f25367J);
        sb2.append(", offerUrl=");
        sb2.append(this.f25391w);
        sb2.append(", reason=");
        sb2.append(this.f25392x);
        sb2.append(", result=");
        sb2.append(this.f25361C);
        sb2.append(", duration=");
        sb2.append(this.f25379i);
        sb2.append(", videoSize=");
        return Z1.a.g(this.f25368K, "]", sb2);
    }

    public void u(String str) {
        this.f25366I = str;
    }

    public String v() {
        return this.f25394z;
    }

    public String w() {
        return this.f25359A;
    }

    public int x() {
        return this.f25361C;
    }

    public int y() {
        return this.f25364F;
    }

    public String z() {
        return this.f25365G;
    }

    public void a(String str) {
        this.f25372b = str;
    }

    public int b() {
        return this.f25373c;
    }

    public void d(String str) {
        this.f25378h = str;
    }

    public void e(String str) {
        this.f25379i = str;
    }

    public void f(String str) {
        this.j = str;
    }

    public void g(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.k = URLEncoder.encode(str, "utf-8");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void h(String str) {
        this.f25380l = str;
    }

    public void i(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f25383o = URLEncoder.encode(str, "utf-8");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String j() {
        return this.f25380l;
    }

    public void k(String str) {
        this.f25387s = str;
    }

    public String l() {
        return this.f25383o;
    }

    public int m() {
        return this.f25384p;
    }

    public void n(String str) {
        this.f25393y = str;
    }

    public String o() {
        return this.f25386r;
    }

    public int p() {
        return this.f25388t;
    }

    public void q(String str) {
        this.f25360B = str;
    }

    public void r(String str) {
        this.f25362D = str;
    }

    public void s(String str) {
        this.f25363E = str;
    }

    public void t(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f25365G = URLEncoder.encode(str, "utf-8");
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
    }

    public String u() {
        return this.f25393y;
    }

    public void v(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f25369L = URLEncoder.encode(str, "utf-8");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(int i7) {
        this.f25373c = i7;
    }

    public void b(int i7) {
        this.f25388t = i7;
    }

    public void c(int i7) {
        this.f25389u = i7;
    }

    public void d(int i7) {
        this.f25361C = i7;
    }

    public void e(int i7) {
        this.f25364F = i7;
    }

    public String a(String str, String str2) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || (map = this.f25371a) == null) {
            return str2;
        }
        try {
            String str3 = map.get(str);
            return TextUtils.isEmpty(str3) ? str2 : str3;
        } catch (Exception unused) {
            return str2;
        }
    }

    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (this.f25371a == null) {
            this.f25371a = new HashMap();
        }
        try {
            this.f25371a.put(str, str2);
        } catch (Exception unused) {
        }
    }

    public int c() {
        return this.f25375e;
    }

    public n() {
    }

    public n(String str, int i7, String str2, String str3, String str4) {
        this.f25385q = str;
        this.f25390v = str4;
        this.f25389u = i7;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f25391w = URLEncoder.encode(str2, "utf-8");
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        }
        this.f25392x = str3;
    }

    public n(String str, int i7, int i9, String str2, int i10, String str3, int i11, String str4) {
        this.f25385q = str;
        this.f25389u = i7;
        this.f25390v = str4;
        this.f25367J = i9;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f25391w = URLEncoder.encode(str2, "utf-8");
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        }
        this.f25361C = i10;
        this.f25379i = str3;
        this.f25368K = i11;
    }

    public n(Context context, CampaignEx campaignEx, int i7, String str, long j, int i9) {
        if (i9 == 1 || i9 == 287 || i9 == 94) {
            this.f25385q = "m_download_end";
        } else if (i9 == 95) {
            this.f25385q = "2000025";
        }
        int iS = l0.s(context);
        this.f25389u = iS;
        this.f25390v = l0.a(context, iS);
        this.f25367J = campaignEx.getVideoLength();
        this.f25393y = campaignEx.getRequestId();
        this.f25394z = campaignEx.getRequestIdNotice();
        if (!TextUtils.isEmpty(this.f25391w)) {
            try {
                this.f25391w = URLEncoder.encode(campaignEx.getNoticeUrl() == null ? campaignEx.getClickURL() : campaignEx.getNoticeUrl(), "utf-8");
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        }
        this.f25361C = i7;
        this.f25379i = str;
        this.f25368K = j == 0 ? campaignEx.getVideoSize() : j;
    }

    public n(String str, String str2, String str3, String str4, String str5, String str6, int i7, String str7) {
        this.f25385q = str;
        this.f25381m = str2;
        this.H = str3;
        this.f25386r = str4;
        this.f25366I = str5;
        this.f25376f = str6;
        this.f25389u = i7;
        this.f25390v = str7;
    }

    public n(String str) {
        this.f25382n = str;
    }

    public n(String str, int i7, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f25385q = str;
        this.f25361C = i7;
        this.f25379i = str2;
        try {
            if (!TextUtils.isEmpty(str3)) {
                this.k = URLEncoder.encode(str3, "utf-8");
            }
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        this.f25376f = str4;
        this.f25366I = str5;
        this.f25392x = str6;
        this.j = str7;
        if (Integer.valueOf(str2).intValue() > com.mbridge.msdk.foundation.same.a.f25462L) {
            this.f25361C = 2;
        }
    }

    public n(String str, String str2, String str3, String str4, String str5, int i7) {
        this.f25385q = str;
        this.f25376f = str2;
        this.f25393y = str3;
        this.f25394z = str4;
        this.f25366I = str5;
        this.f25389u = i7;
    }

    public n(String str, String str2, String str3, String str4, String str5, int i7, int i9, String str6) {
        this.f25385q = str;
        this.f25376f = str2;
        this.f25393y = str3;
        this.f25394z = str4;
        this.f25366I = str5;
        this.f25389u = i7;
        this.f25392x = str6;
        this.f25375e = i9;
    }
}
