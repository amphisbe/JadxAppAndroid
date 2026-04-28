package com.mbridge.msdk.foundation.entity;

import android.text.TextUtils;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.ArrayList;
import java.util.List;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f25296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f25297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f25298i;
    private String j;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f25299l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f25300m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f25301n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f25302o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f25303p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f25304q;

    public String a() {
        return this.f25290a;
    }

    public String b() {
        return this.f25292c;
    }

    public int c() {
        return this.f25293d;
    }

    public String d() {
        return this.f25291b;
    }

    public void e(int i7) {
        this.f25300m = i7;
    }

    public void f(int i7) {
        this.f25303p = i7;
    }

    public String g() {
        return this.f25296g;
    }

    public void h(String str) {
        this.f25299l = str;
    }

    public void i(String str) {
        this.f25301n = str;
    }

    public String j() {
        return this.j;
    }

    public void k(String str) {
        this.f25304q = str;
    }

    public String l() {
        return this.f25299l;
    }

    public int m() {
        return this.f25300m;
    }

    public String n() {
        return this.f25301n;
    }

    public String o() {
        return this.f25302o;
    }

    public int p() {
        return this.f25303p;
    }

    public String q() {
        return this.f25304q;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ClickTime [campaignId=");
        sb2.append(this.f25290a);
        sb2.append(", click_duration=");
        sb2.append(this.f25291b);
        sb2.append(", lastUrl=");
        sb2.append(this.j);
        sb2.append(", code=");
        sb2.append(this.f25294e);
        sb2.append(", excepiton=");
        sb2.append(this.f25296g);
        sb2.append(", header=");
        sb2.append(this.f25297h);
        sb2.append(", content=");
        sb2.append(this.f25295f);
        sb2.append(", type=");
        sb2.append(this.f25303p);
        sb2.append(", click_type=");
        return AbstractC3879d.p(sb2, this.f25293d, "]");
    }

    public void a(int i7) {
        this.f25293d = i7;
    }

    public void b(String str) {
        this.f25292c = str;
    }

    public void c(int i7) {
        this.f25298i = i7;
    }

    public void d(int i7) {
        this.k = i7;
    }

    public int e() {
        return this.f25294e;
    }

    public String f() {
        return this.f25295f;
    }

    public void g(String str) {
        this.j = str;
    }

    public String h() {
        return this.f25297h;
    }

    public int i() {
        return this.f25298i;
    }

    public void j(String str) {
        this.f25302o = str;
    }

    public int k() {
        return this.k;
    }

    public void a(String str) {
        this.f25290a = str;
    }

    public void b(int i7) {
        this.f25294e = i7;
    }

    public void c(String str) {
        this.f25291b = str;
    }

    public void d(String str) {
        this.f25295f = str;
    }

    public void e(String str) {
        this.f25296g = str;
    }

    public void f(String str) {
        this.f25297h = str;
    }

    public static JSONObject a(e eVar) {
        if (eVar == null) {
            return null;
        }
        String strJ = eVar.j();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rid", eVar.n());
            jSONObject.put("rid_n", eVar.o());
            jSONObject.put("click_type", eVar.c());
            jSONObject.put("type", eVar.p());
            jSONObject.put(BidResponsedEx.KEY_CID, eVar.a());
            jSONObject.put("click_duration", eVar.d());
            jSONObject.put("key", "2000012");
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, eVar.q());
            jSONObject.put("last_url", strJ);
            jSONObject.put(Module.ResponseKey.Code, eVar.e());
            jSONObject.put("exception", eVar.g());
            jSONObject.put(CampaignEx.JSON_KEY_LANDING_TYPE, eVar.i());
            jSONObject.put(CampaignEx.JSON_KEY_LINK_TYPE, eVar.k());
            jSONObject.put("click_time", eVar.b());
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("network_type", eVar.m());
                jSONObject.put("network_str", eVar.l());
            }
            return jSONObject;
        } catch (Throwable th) {
            p0.b("ClickTime", th.getMessage());
            return null;
        }
    }

    public static ArrayList<JSONObject> a(List<e> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<JSONObject> arrayList = new ArrayList<>();
        for (e eVar : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rid", eVar.n());
                jSONObject.put("rid_n", eVar.o());
                jSONObject.put(BidResponsedEx.KEY_CID, eVar.a());
                jSONObject.put("click_type", eVar.c());
                jSONObject.put("type", eVar.p());
                jSONObject.put("click_duration", eVar.d());
                jSONObject.put("key", "2000013");
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, eVar.q());
                jSONObject.put("last_url", eVar.j());
                jSONObject.put("content", eVar.f());
                jSONObject.put(Module.ResponseKey.Code, eVar.e());
                jSONObject.put("exception", eVar.g());
                jSONObject.put("header", eVar.h());
                jSONObject.put(CampaignEx.JSON_KEY_LANDING_TYPE, eVar.i());
                jSONObject.put(CampaignEx.JSON_KEY_LINK_TYPE, eVar.k());
                jSONObject.put("click_time", eVar.b());
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_type", eVar.m());
                    jSONObject.put("network_str", eVar.l());
                }
                String strQ = eVar.q();
                if (!TextUtils.isEmpty(strQ)) {
                    String str = com.mbridge.msdk.foundation.controller.a.f25129r.get(strQ);
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put("u_stid", str);
                }
                arrayList.add(jSONObject);
            } catch (Throwable th) {
                p0.b("ClickTime", th.getMessage());
            }
        }
        return arrayList;
    }
}
