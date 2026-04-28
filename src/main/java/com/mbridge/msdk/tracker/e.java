package com.mbridge.msdk.tracker;

import java.io.Serializable;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f28798a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONObject f28801d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h f28806i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28799b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28800c = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f28804g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f28805h = 604800000;
    private boolean j = false;
    private boolean k = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f28803f = System.currentTimeMillis();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f28802e = UUID.randomUUID().toString();

    public e(String str) {
        this.f28798a = str;
    }

    public void a(int i7) {
        this.f28800c = i7;
    }

    public String b() {
        return this.f28798a;
    }

    public int c() {
        return this.f28800c;
    }

    public JSONObject d() {
        JSONObject jSONObject = this.f28801d;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        this.f28801d = jSONObject2;
        return jSONObject2;
    }

    public h e() {
        return this.f28806i;
    }

    public long f() {
        return this.f28805h;
    }

    public long g() {
        return this.f28803f;
    }

    public int h() {
        return this.f28799b;
    }

    public String i() {
        return this.f28802e;
    }

    public boolean j() {
        return this.k;
    }

    public boolean k() {
        return this.j;
    }

    public void a(JSONObject jSONObject) {
        this.f28801d = jSONObject;
    }

    public void b(int i7) {
        this.f28799b = i7;
    }

    public void c(long j) {
        this.f28803f = j;
    }

    public void a(String str) {
        this.f28802e = str;
    }

    public void b(long j) {
        this.f28805h = j;
    }

    public long a() {
        return this.f28804g;
    }

    public void a(long j) {
        this.f28804g = j;
    }

    public void a(h hVar) {
        this.f28806i = hVar;
    }

    public void a(boolean z3) {
        this.k = z3;
    }
}
