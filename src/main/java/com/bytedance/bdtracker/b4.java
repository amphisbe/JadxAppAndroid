package com.bytedance.bdtracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b4 extends t3 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f17411s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f17412t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f17413u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f17414v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f17415w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f17416x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f17417y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f17418z;

    @Override // com.bytedance.bdtracker.t3
    public int a(Cursor cursor) {
        super.a(cursor);
        this.f17412t = cursor.getString(14);
        this.f17411s = cursor.getInt(15);
        this.f17414v = cursor.getString(16);
        this.f17415w = cursor.getInt(17);
        this.f17416x = cursor.getString(18);
        this.f17417y = cursor.getString(19);
        this.f17418z = cursor.getInt(20) == 1;
        return 21;
    }

    @Override // com.bytedance.bdtracker.t3
    public List<String> b() {
        List<String> listB = super.b();
        ArrayList arrayList = new ArrayList(listB.size());
        arrayList.addAll(listB);
        arrayList.addAll(Arrays.asList("ver_name", "varchar", "ver_code", "integer", "last_session", "varchar", "is_first_time", "integer", "page_title", "varchar", "page_key", "varchar", "resume_from_background", "integer"));
        return arrayList;
    }

    @Override // com.bytedance.bdtracker.t3
    public String c() {
        return this.f17413u ? "bg" : "fg";
    }

    @Override // com.bytedance.bdtracker.t3
    public String f() {
        return "launch";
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
        boolean z3 = this.f17413u;
        if (z3) {
            jSONObject.put("is_background", z3);
        }
        jSONObject.put("datetime", this.f17973n);
        if (!TextUtils.isEmpty(this.j)) {
            jSONObject.put("ab_sdk_version", this.j);
        }
        d dVarA = b.a(this.f17972m);
        if (dVarA != null) {
            String deepLinkUrl = dVarA.getDeepLinkUrl();
            if (!TextUtils.isEmpty(deepLinkUrl)) {
                jSONObject.put("$deeplink_url", deepLinkUrl);
            }
        }
        if (!TextUtils.isEmpty(this.f17414v)) {
            jSONObject.put("uuid_changed", true);
            jSONObject.put("original_session_id", this.f17414v);
        }
        if (this.f17415w == 1) {
            jSONObject.put("$is_first_time", "true");
        }
        jSONObject.put("$page_title", TextUtils.isEmpty(this.f17416x) ? "" : this.f17416x);
        jSONObject.put("$page_key", TextUtils.isEmpty(this.f17417y) ? "" : this.f17417y);
        jSONObject.put("$resume_from_background", this.f17418z ? "true" : "false");
        a(jSONObject, "");
        return jSONObject;
    }

    @Override // com.bytedance.bdtracker.t3
    public t3 a(JSONObject jSONObject) {
        d().error(4, this.f17962a, "Not allowed", new Object[0]);
        return null;
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(ContentValues contentValues) {
        super.b(contentValues);
        contentValues.put("ver_name", this.f17412t);
        contentValues.put("ver_code", Integer.valueOf(this.f17411s));
        contentValues.put("last_session", this.f17414v);
        contentValues.put("is_first_time", Integer.valueOf(this.f17415w));
        contentValues.put("page_title", this.f17416x);
        contentValues.put("page_key", this.f17417y);
        contentValues.put("resume_from_background", Integer.valueOf(this.f17418z ? 1 : 0));
    }

    @Override // com.bytedance.bdtracker.t3
    public void b(JSONObject jSONObject) {
        d().error(4, this.f17962a, "Not allowed", new Object[0]);
    }
}
