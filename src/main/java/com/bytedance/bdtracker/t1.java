package com.bytedance.bdtracker;

import com.bytedance.applog.log.EventBus;
import com.bytedance.bdtracker.l0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class t1 implements EventBus.DataFetcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f17957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s1 f17958b;

    public t1(s1 s1Var, JSONObject jSONObject) {
        this.f17958b = s1Var;
        this.f17957a = jSONObject;
    }

    @Override // com.bytedance.applog.log.EventBus.DataFetcher
    public Object fetch() {
        JSONObject jSONObject = new JSONObject();
        l0.b.b(this.f17957a, jSONObject);
        try {
            jSONObject.put("appId", this.f17958b.f17931i.f17470m);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
