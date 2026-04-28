package com.bytedance.bdtracker;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f17685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f17686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f17687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f17688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f17689g;

    public j5(String str, String str2, Boolean bool, Long l9, Long l10, Integer num, Long l11) {
        this.f17683a = str;
        this.f17684b = str2;
        this.f17685c = bool;
        this.f17686d = l9;
        this.f17687e = l10;
        this.f17688f = num;
        this.f17689g = l11;
    }

    public Map<String, String> a() {
        HashMap map = new HashMap();
        i5.a(map, "id", this.f17683a);
        i5.a(map, "req_id", this.f17684b);
        i5.a(map, "is_track_limited", String.valueOf(this.f17685c));
        i5.a(map, "take_ms", String.valueOf(this.f17686d));
        i5.a(map, "time", String.valueOf(this.f17687e));
        i5.a(map, "query_times", String.valueOf(this.f17688f));
        i5.a(map, "hw_id_version_code", String.valueOf(this.f17689g));
        return map;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        i5.a(jSONObject, "id", this.f17683a);
        i5.a(jSONObject, "req_id", this.f17684b);
        i5.a(jSONObject, "is_track_limited", this.f17685c);
        i5.a(jSONObject, "take_ms", this.f17686d);
        i5.a(jSONObject, "time", this.f17687e);
        i5.a(jSONObject, "query_times", this.f17688f);
        i5.a(jSONObject, "hw_id_version_code", this.f17689g);
        return jSONObject;
    }

    public String toString() {
        return b().toString();
    }
}
