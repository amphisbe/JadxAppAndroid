package com.mbridge.msdk.setting;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f27431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f27432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27433g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27427a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27428b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27429c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27430d = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f27434h = 0;

    public static a a(String str) {
        Exception e2;
        a aVar;
        try {
            JSONObject jSONObject = new JSONObject(str);
            aVar = new a();
            try {
                aVar.b(jSONObject.optString("http_domain", com.mbridge.msdk.foundation.same.net.utils.d.h().f25640h));
                aVar.c(jSONObject.optString("tcp_domain", com.mbridge.msdk.foundation.same.net.utils.d.h().f25642l));
                aVar.e(jSONObject.optInt("tcp_port", com.mbridge.msdk.foundation.same.net.utils.d.h().f25646p));
                aVar.f(jSONObject.optInt("type", 0));
                aVar.a(jSONObject.optInt("batch_size", 1));
                aVar.c(jSONObject.optInt("duration", 0));
                aVar.b(jSONObject.optInt("disable", 0));
                aVar.d(jSONObject.optInt("e_t_l", 0));
            } catch (Exception e10) {
                e2 = e10;
                e2.printStackTrace();
            }
        } catch (Exception e11) {
            e2 = e11;
            aVar = null;
        }
        return aVar;
    }

    public int b() {
        return this.f27428b;
    }

    public int c() {
        return this.f27429c;
    }

    public int d() {
        return this.f27430d;
    }

    public String e() {
        return this.f27431e;
    }

    public String f() {
        return this.f27432f;
    }

    public int g() {
        return this.f27433g;
    }

    public int h() {
        return this.f27434h;
    }

    public void b(int i7) {
        this.f27428b = i7;
    }

    public void c(int i7) {
        this.f27429c = i7;
    }

    public void d(int i7) {
        this.f27430d = i7;
    }

    public void e(int i7) {
        this.f27433g = i7;
    }

    public void f(int i7) {
        this.f27434h = i7;
    }

    public void b(String str) {
        this.f27431e = str;
    }

    public void c(String str) {
        this.f27432f = str;
    }

    public int a() {
        return this.f27427a;
    }

    public void a(int i7) {
        if (i7 < 1) {
            i7 = 1;
        }
        this.f27427a = i7;
    }
}
