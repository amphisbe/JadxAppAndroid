package com.bytedance.bdtracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.bdtracker.l0;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d4 extends t3 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f17495A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f17496B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f17497C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f17498D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Class<?> f17499E;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f17500s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f17501t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f17502u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f17503v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f17504w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f17505x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f17506y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f17507z;

    @Override // com.bytedance.bdtracker.t3
    public int a(Cursor cursor) {
        super.a(cursor);
        this.f17502u = cursor.getString(14);
        this.f17501t = cursor.getString(15);
        this.f17500s = cursor.getLong(16);
        this.f17495A = cursor.getInt(17);
        this.f17496B = cursor.getString(18);
        this.f17503v = cursor.getString(19);
        this.f17504w = cursor.getString(20);
        this.f17505x = cursor.getString(21);
        this.f17506y = cursor.getString(22);
        this.f17497C = cursor.getInt(23) == 1;
        this.f17498D = cursor.getInt(24) == 1;
        this.f17507z = cursor.getLong(25);
        return 26;
    }

    @Override // com.bytedance.bdtracker.t3
    public List<String> b() {
        List<String> listB = super.b();
        ArrayList arrayList = new ArrayList(listB.size());
        arrayList.addAll(listB);
        arrayList.addAll(Arrays.asList("page_key", "varchar", "refer_page_key", "varchar", "duration", "integer", "is_back", "integer", "last_session", "varchar", "page_title", "varchar", "refer_page_title", "varchar", "page_path", "varchar", "referrer_page_path", "varchar", "is_custom", "integer", "is_fragment", "integer", "resume_at", "integer"));
        return arrayList;
    }

    @Override // com.bytedance.bdtracker.t3
    public String c() {
        return l0.b.a((Object) this.f17502u) + ", " + this.f17500s;
    }

    @Override // com.bytedance.bdtracker.t3
    public String f() {
        return "page";
    }

    @Override // com.bytedance.bdtracker.t3
    public JSONObject i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        long j = this.f17507z;
        if (j <= 0) {
            j = this.f17964c;
        }
        jSONObject.put("local_time_ms", j);
        jSONObject.put("datetime", t3.b(j));
        jSONObject.put("tea_event_index", this.f17965d);
        jSONObject.put("session_id", this.f17966e);
        long j9 = this.f17967f;
        if (j9 > 0) {
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_USERID, j9);
        }
        jSONObject.put("user_unique_id", TextUtils.isEmpty(this.f17968g) ? JSONObject.NULL : this.f17968g);
        if (!TextUtils.isEmpty(this.f17969h)) {
            jSONObject.put("$user_unique_id_type", this.f17969h);
        }
        if (!TextUtils.isEmpty(this.f17970i)) {
            jSONObject.put("ssid", this.f17970i);
        }
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, "bav2b_page");
        jSONObject.put("is_bav", 1);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("page_key", l0.b.a((Object) this.f17502u));
        jSONObject2.put("refer_page_key", this.f17501t);
        jSONObject2.put("is_back", this.f17495A);
        jSONObject2.put("duration", this.f17500s);
        jSONObject2.put("page_title", this.f17503v);
        jSONObject2.put("refer_page_title", this.f17504w);
        jSONObject2.put("page_path", this.f17505x);
        jSONObject2.put("referrer_page_path", this.f17506y);
        a(jSONObject, jSONObject2);
        return jSONObject;
    }

    public boolean k() {
        return this.f17500s == -1;
    }

    @Override // com.bytedance.bdtracker.t3
    public t3 a(JSONObject jSONObject) {
        super.a(jSONObject);
        this.f17502u = jSONObject.optString("page_key", "");
        this.f17501t = jSONObject.optString("refer_page_key", null);
        this.f17500s = jSONObject.optLong("duration", 0L);
        this.f17495A = jSONObject.optInt("is_back", 0);
        this.f17503v = jSONObject.optString("page_title", "");
        this.f17504w = jSONObject.optString("refer_page_title", null);
        this.f17505x = jSONObject.optString("page_path", null);
        this.f17506y = jSONObject.optString("referrer_page_path", null);
        this.f17497C = jSONObject.optBoolean("is_custom", false);
        this.f17498D = jSONObject.optBoolean("is_fragment", false);
        this.f17507z = jSONObject.optLong("resume_at", 0L);
        return this;
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(ContentValues contentValues) {
        super.b(contentValues);
        contentValues.put("page_key", l0.b.a((Object) this.f17502u));
        contentValues.put("refer_page_key", this.f17501t);
        contentValues.put("duration", Long.valueOf(this.f17500s));
        contentValues.put("is_back", Integer.valueOf(this.f17495A));
        contentValues.put("last_session", this.f17496B);
        contentValues.put("page_title", this.f17503v);
        contentValues.put("refer_page_title", this.f17504w);
        contentValues.put("page_path", this.f17505x);
        contentValues.put("referrer_page_path", this.f17506y);
        contentValues.put("is_custom", Integer.valueOf(this.f17497C ? 1 : 0));
        contentValues.put("is_fragment", Integer.valueOf(this.f17498D ? 1 : 0));
        long j = this.f17507z;
        if (j <= 0) {
            j = this.f17964c;
        }
        contentValues.put("resume_at", Long.valueOf(j));
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(JSONObject jSONObject) throws JSONException {
        super.b(jSONObject);
        jSONObject.put("page_key", l0.b.a((Object) this.f17502u));
        jSONObject.put("refer_page_key", this.f17501t);
        jSONObject.put("duration", this.f17500s);
        jSONObject.put("is_back", this.f17495A);
        jSONObject.put("page_title", this.f17503v);
        jSONObject.put("refer_page_title", this.f17504w);
        jSONObject.put("page_path", this.f17505x);
        jSONObject.put("referrer_page_path", this.f17506y);
        jSONObject.put("is_custom", this.f17497C);
        jSONObject.put("is_fragment", this.f17498D);
        jSONObject.put("resume_at", this.f17507z);
    }
}
