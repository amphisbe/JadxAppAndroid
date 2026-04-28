package com.bytedance.bdtracker;

import android.content.ContentValues;
import android.text.TextUtils;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g4 extends t3 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f17577s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f17578t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f17579u;

    @Override // com.bytedance.bdtracker.t3
    public t3 a(JSONObject jSONObject) {
        d().error(4, this.f17962a, "Not allowed", new Object[0]);
        return this;
    }

    @Override // com.bytedance.bdtracker.t3
    public List<String> b() {
        return null;
    }

    @Override // com.bytedance.bdtracker.t3
    public String c() {
        return String.valueOf(this.f17577s);
    }

    @Override // com.bytedance.bdtracker.t3
    public String f() {
        return "terminate";
    }

    @Override // com.bytedance.bdtracker.t3
    public JSONObject i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.f17964c);
        jSONObject.put("tea_event_index", this.f17965d);
        jSONObject.put("session_id", this.f17966e);
        jSONObject.put("stop_timestamp", this.f17578t / 1000);
        jSONObject.put("duration", this.f17577s / 1000);
        jSONObject.put("datetime", this.f17973n);
        long j = this.f17967f;
        if (j > 0) {
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_USERID, j);
        }
        jSONObject.put("user_unique_id", TextUtils.isEmpty(this.f17968g) ? JSONObject.NULL : this.f17968g);
        if (!TextUtils.isEmpty(this.f17969h)) {
            jSONObject.put("$user_unique_id_type", this.f17969h);
        }
        if (!TextUtils.isEmpty(this.f17970i)) {
            jSONObject.put("ssid", this.f17970i);
        }
        if (!TextUtils.isEmpty(this.j)) {
            jSONObject.put("ab_sdk_version", this.j);
        }
        if (!TextUtils.isEmpty(this.f17579u)) {
            jSONObject.put("uuid_changed", true);
            if (!TextUtils.equals(this.f17579u, this.f17966e)) {
                jSONObject.put("original_session_id", this.f17579u);
            }
        }
        a(jSONObject, "");
        return jSONObject;
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(ContentValues contentValues) {
        d().error(4, this.f17962a, "Not allowed", new Object[0]);
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(JSONObject jSONObject) {
        d().error(4, this.f17962a, "Not allowed", new Object[0]);
    }
}
