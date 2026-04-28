package com.bytedance.applog.event;

import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.bdtracker.a;
import com.bytedance.bdtracker.a4;
import com.bytedance.bdtracker.d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class EventBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f17353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f17356d;

    public EventBuilder(d dVar) {
        this.f17353a = dVar;
    }

    public EventBuilder addParam(String str, Object obj) {
        if (this.f17356d == null) {
            this.f17356d = new JSONObject();
        }
        try {
            this.f17356d.put(str, obj);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this;
    }

    public a4 build() {
        String str = this.f17353a.f17470m;
        String str2 = this.f17354b;
        JSONObject jSONObject = this.f17356d;
        a4 a4Var = new a4(str, str2, false, jSONObject != null ? jSONObject.toString() : null, 0);
        a4Var.j = this.f17355c;
        this.f17353a.f17455D.debug(4, "EventBuilder build: {}", a4Var);
        return a4Var;
    }

    public EventBuilder setAbSdkVersion(String str) {
        this.f17355c = str;
        return this;
    }

    public EventBuilder setEvent(String str) {
        this.f17354b = str;
        return this;
    }

    public void track() {
        a4 a4VarBuild = build();
        IAppLogLogger iAppLogLogger = this.f17353a.f17455D;
        StringBuilder sbA = a.a("EventBuilder track: ");
        sbA.append(this.f17354b);
        iAppLogLogger.debug(4, sbA.toString(), new Object[0]);
        this.f17353a.receive(a4VarBuild);
    }
}
