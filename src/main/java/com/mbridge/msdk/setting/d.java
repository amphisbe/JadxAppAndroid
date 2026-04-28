package com.mbridge.msdk.setting;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f27590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f27591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f27592h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27585a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27586b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27587c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27588d = 30;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27589e = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f27593i = 0;

    public static d a(String str) {
        Exception e2;
        d dVar;
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new d();
            try {
                dVar.b(jSONObject.optString("h_d", com.mbridge.msdk.foundation.same.net.utils.d.h().f25637f));
                dVar.c(jSONObject.optString("t_d", com.mbridge.msdk.foundation.same.net.utils.d.h().k));
                dVar.c(jSONObject.optInt("t_p", com.mbridge.msdk.foundation.same.net.utils.d.h().f25645o));
                dVar.d(jSONObject.optInt("type", 1));
                dVar.b(jSONObject.optInt("d_t", 30));
                dVar.a(jSONObject.optInt("d_a", 0));
            } catch (Exception e10) {
                e2 = e10;
                e2.printStackTrace();
            }
        } catch (Exception e11) {
            e2 = e11;
            dVar = null;
        }
        return dVar;
    }

    public int b() {
        return this.f27588d;
    }

    public String c() {
        return this.f27590f;
    }

    public String d() {
        return this.f27591g;
    }

    public int e() {
        return this.f27592h;
    }

    public void b(int i7) {
        this.f27588d = i7;
    }

    public void c(String str) {
        this.f27591g = str;
    }

    public void d(int i7) {
        this.f27593i = i7;
    }

    public void b(String str) {
        this.f27590f = str;
    }

    public void c(int i7) {
        this.f27592h = i7;
    }

    public int a() {
        return this.f27587c;
    }

    public void a(int i7) {
        this.f27587c = i7;
    }
}
