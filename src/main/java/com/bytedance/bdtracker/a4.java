package com.bytedance.bdtracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.bdtracker.s4;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a4 extends t3 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f17398s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f17399t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f17400u;

    public a4() {
    }

    @Override // com.bytedance.bdtracker.t3
    public int a(Cursor cursor) {
        super.a(cursor);
        this.f17400u = cursor.getString(14);
        this.f17398s = cursor.getString(15);
        this.f17399t = cursor.getInt(16) == 1;
        return 17;
    }

    @Override // com.bytedance.bdtracker.t3
    public List<String> b() {
        List<String> listB = super.b();
        ArrayList arrayList = new ArrayList(listB.size());
        arrayList.addAll(listB);
        arrayList.addAll(Arrays.asList(NotificationCompat.CATEGORY_EVENT, "varchar", MetricsSQLiteCacheKt.METRICS_PARAMS, "varchar", "is_bav", "integer"));
        return arrayList;
    }

    @Override // com.bytedance.bdtracker.t3
    public String c() {
        return this.f17400u;
    }

    @Override // com.bytedance.bdtracker.t3
    public String e() {
        return this.f17398s;
    }

    @Override // com.bytedance.bdtracker.t3
    public String f() {
        return "eventv3";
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
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, this.f17400u);
        if (this.f17399t) {
            jSONObject.put("is_bav", 1);
        }
        if (this.f17399t && this.f17398s == null) {
            k();
        }
        a(jSONObject, this.f17398s);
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

    public void k() {
    }

    public a4(String str) {
        this.f17400u = str;
    }

    @Override // com.bytedance.bdtracker.t3
    public t3 a(JSONObject jSONObject) {
        super.a(jSONObject);
        this.f17400u = jSONObject.optString(NotificationCompat.CATEGORY_EVENT, null);
        this.f17398s = jSONObject.optString(MetricsSQLiteCacheKt.METRICS_PARAMS, null);
        this.f17399t = jSONObject.optBoolean("is_bav", false);
        return this;
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(ContentValues contentValues) {
        super.b(contentValues);
        contentValues.put(NotificationCompat.CATEGORY_EVENT, this.f17400u);
        if (this.f17399t && this.f17398s == null) {
            try {
                k();
            } catch (Throwable th) {
                d().error(4, this.f17962a, "Fill params failed", th, new Object[0]);
            }
        }
        contentValues.put(MetricsSQLiteCacheKt.METRICS_PARAMS, this.f17398s);
        contentValues.put("is_bav", Integer.valueOf(this.f17399t ? 1 : 0));
    }

    public a4(String str, String str2, boolean z3, String str3) {
        this.f17972m = str;
        this.f17400u = str2;
        this.f17399t = z3;
        this.f17398s = str3;
        this.f17971l = 0;
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(JSONObject jSONObject) throws JSONException {
        super.b(jSONObject);
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, this.f17400u);
        if (this.f17399t && this.f17398s == null) {
            k();
        }
        jSONObject.put(MetricsSQLiteCacheKt.METRICS_PARAMS, this.f17398s);
        jSONObject.put("is_bav", this.f17399t);
    }

    public a4(String str, String str2, boolean z3, String str3, int i7) {
        this.f17972m = str;
        this.f17400u = str2;
        this.f17399t = z3;
        this.f17398s = str3;
        this.f17971l = i7;
    }

    public a4(String str, boolean z3) {
        this.f17400u = str;
        this.f17399t = z3;
    }

    public a4(String str, JSONObject jSONObject) {
        this.f17400u = str;
        this.f17974o = jSONObject;
    }
}
