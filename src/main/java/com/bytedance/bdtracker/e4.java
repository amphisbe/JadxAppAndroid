package com.bytedance.bdtracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.bdtracker.s4;
import com.google.android.gms.common.Scopes;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e4 extends t3 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f17553s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f17554t;

    public e4() {
    }

    @Override // com.bytedance.bdtracker.t3
    public int a(Cursor cursor) {
        super.a(cursor);
        this.f17554t = cursor.getString(14);
        this.f17553s = cursor.getString(15);
        return 16;
    }

    @Override // com.bytedance.bdtracker.t3
    public List<String> b() {
        List<String> listB = super.b();
        ArrayList arrayList = new ArrayList(listB.size());
        arrayList.addAll(listB);
        arrayList.addAll(Arrays.asList(NotificationCompat.CATEGORY_EVENT, "varchar", MetricsSQLiteCacheKt.METRICS_PARAMS, "varchar"));
        return arrayList;
    }

    @Override // com.bytedance.bdtracker.t3
    public String c() {
        return this.f17554t;
    }

    @Override // com.bytedance.bdtracker.t3
    public String e() {
        return this.f17553s;
    }

    @Override // com.bytedance.bdtracker.t3
    public String f() {
        return Scopes.PROFILE;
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
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, this.f17554t);
        a(jSONObject, this.f17553s);
        int i7 = this.k;
        if (i7 != s4.a.UNKNOWN.f17954a) {
            jSONObject.put("nt", i7);
        }
        jSONObject.put("datetime", this.f17973n);
        if (!TextUtils.isEmpty(this.j)) {
            jSONObject.put("ab_sdk_version", this.j);
        }
        return jSONObject;
    }

    public e4(String str, String str2) {
        this.f17554t = str;
        this.f17553s = str2;
    }

    @Override // com.bytedance.bdtracker.t3
    public t3 a(JSONObject jSONObject) {
        super.a(jSONObject);
        this.f17554t = jSONObject.optString(NotificationCompat.CATEGORY_EVENT, null);
        this.f17553s = jSONObject.optString(MetricsSQLiteCacheKt.METRICS_PARAMS, null);
        return this;
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(ContentValues contentValues) {
        super.b(contentValues);
        contentValues.put(NotificationCompat.CATEGORY_EVENT, this.f17554t);
        contentValues.put(MetricsSQLiteCacheKt.METRICS_PARAMS, this.f17553s);
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(JSONObject jSONObject) throws JSONException {
        super.b(jSONObject);
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, this.f17554t);
        jSONObject.put(MetricsSQLiteCacheKt.METRICS_PARAMS, this.f17553s);
    }
}
