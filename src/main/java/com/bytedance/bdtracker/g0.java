package com.bytedance.bdtracker;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g0 extends c0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long[] f17565i = {1000};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f17566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17567h;

    public g0(e0 e0Var, String str) {
        super(e0Var);
        this.f17567h = 0;
        this.f17566g = str;
    }

    @Override // com.bytedance.bdtracker.c0
    public boolean c() {
        int i7 = this.f17428f.k.a((JSONObject) null, this.f17566g) ? 0 : this.f17567h + 1;
        this.f17567h = i7;
        if (i7 > 3) {
            this.f17428f.setRangersEventVerifyEnable(false, this.f17566g);
        }
        return true;
    }

    @Override // com.bytedance.bdtracker.c0
    public String d() {
        return "RangersEventVerify";
    }

    @Override // com.bytedance.bdtracker.c0
    public long[] e() {
        return f17565i;
    }

    @Override // com.bytedance.bdtracker.c0
    public boolean f() {
        return true;
    }

    @Override // com.bytedance.bdtracker.c0
    public long g() {
        return 1000L;
    }
}
