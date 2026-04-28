package com.bytedance.bdtracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.bdtracker.l0;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class w3 extends t3 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f18045s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f18046t;

    public w3() {
        this.f18045s = null;
        this.f18046t = null;
    }

    @Override // com.bytedance.bdtracker.t3
    public int a(Cursor cursor) {
        super.a(cursor);
        this.f18046t = cursor.getString(14);
        this.f18045s = cursor.getString(15);
        return 16;
    }

    @Override // com.bytedance.bdtracker.t3
    public List<String> b() {
        List<String> listB = super.b();
        ArrayList arrayList = new ArrayList(listB.size());
        arrayList.addAll(listB);
        arrayList.addAll(Arrays.asList(MetricsSQLiteCacheKt.METRICS_PARAMS, "varchar", "category", "varchar"));
        return arrayList;
    }

    @Override // com.bytedance.bdtracker.t3
    public String c() {
        StringBuilder sbA = a.a("param:");
        sbA.append(this.f18046t);
        sbA.append(" category:");
        sbA.append(this.f18045s);
        return sbA.toString();
    }

    @Override // com.bytedance.bdtracker.t3
    public String f() {
        return "custom_event";
    }

    @Override // com.bytedance.bdtracker.t3
    public JSONObject i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.f17964c);
        jSONObject.put("tea_event_index", this.f17965d);
        jSONObject.put("session_id", this.f17966e);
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
        if (l0.b.d(this.f18046t)) {
            try {
                JSONObject jSONObject2 = new JSONObject(this.f18046t);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject2.get(next);
                    if (jSONObject.opt(next) != null) {
                        d().warn(4, this.f17962a, "自定义事件存在重复的key", new Object[0]);
                    }
                    jSONObject.put(next, obj);
                }
            } catch (Exception e2) {
                d().warn(4, this.f17962a, "解析事件参数失败", e2);
            }
        }
        return jSONObject;
    }

    public w3(String str, JSONObject jSONObject) {
        this.f18046t = null;
        this.f18045s = str;
        if (jSONObject != null) {
            this.f18046t = jSONObject.toString();
        }
        this.f17971l = 0;
    }

    @Override // com.bytedance.bdtracker.t3
    public t3 a(JSONObject jSONObject) {
        super.a(jSONObject);
        this.f18046t = jSONObject.optString(MetricsSQLiteCacheKt.METRICS_PARAMS, null);
        this.f18045s = jSONObject.optString("category", null);
        return this;
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(ContentValues contentValues) {
        super.b(contentValues);
        contentValues.put(MetricsSQLiteCacheKt.METRICS_PARAMS, this.f18046t);
        contentValues.put("category", this.f18045s);
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(JSONObject jSONObject) throws JSONException {
        super.b(jSONObject);
        jSONObject.put(MetricsSQLiteCacheKt.METRICS_PARAMS, this.f18046t);
        jSONObject.put("category", this.f18045s);
    }
}
