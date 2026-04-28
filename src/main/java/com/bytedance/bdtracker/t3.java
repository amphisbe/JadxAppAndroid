package com.bytedance.bdtracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.applog.log.AbstractAppLogLogger;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.bdtracker.l0;
import com.google.android.gms.common.Scopes;
import com.ss.texturerender.effect.ICEffect.ICEffectKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public abstract class t3 implements Cloneable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final SimpleDateFormat f17960q = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final i4<HashMap<String, t3>> f17961r = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<String> f17962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f17969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f17970i;
    public String j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f17972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f17973n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public JSONObject f17974o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f17975p;

    public static class a extends i4<HashMap<String, t3>> {
        @Override // com.bytedance.bdtracker.i4
        public HashMap<String, t3> a(Object[] objArr) {
            return t3.j();
        }
    }

    public t3() {
        a(0L);
        this.f17962a = Collections.singletonList(f());
        this.f17975p = l0.b.c();
    }

    public static String b(long j) {
        return f17960q.format(new Date(j));
    }

    public static HashMap<String, t3> j() {
        HashMap<String, t3> map = new HashMap<>();
        map.put("page", new d4());
        map.put("launch", new b4());
        map.put("terminate", new g4());
        map.put("packV2", new c4());
        map.put("eventv3", new a4());
        map.put("custom_event", new w3());
        map.put(Scopes.PROFILE, new e4(null, null));
        map.put("trace", new h4());
        return map;
    }

    public int a(Cursor cursor) {
        this.f17963b = cursor.getLong(0);
        this.f17964c = cursor.getLong(1);
        this.f17965d = cursor.getLong(2);
        this.k = cursor.getInt(3);
        this.f17967f = cursor.getLong(4);
        this.f17966e = cursor.getString(5);
        this.f17968g = cursor.getString(6);
        this.f17969h = cursor.getString(7);
        this.f17970i = cursor.getString(8);
        this.j = cursor.getString(9);
        this.f17971l = cursor.getInt(10);
        this.f17972m = cursor.getString(11);
        String string = cursor.getString(12);
        this.f17975p = cursor.getString(13);
        this.f17974o = new JSONObject();
        if (TextUtils.isEmpty(string)) {
            return 14;
        }
        try {
            this.f17974o = new JSONObject(string);
            return 14;
        } catch (Exception unused) {
            return 14;
        }
    }

    public String c() {
        StringBuilder sbA = com.bytedance.bdtracker.a.a("sid:");
        sbA.append(this.f17966e);
        return sbA.toString();
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public t3 m21clone() {
        try {
            t3 t3Var = (t3) super.clone();
            t3Var.f17975p = l0.b.c();
            return t3Var;
        } catch (CloneNotSupportedException e2) {
            d().error(4, this.f17962a, "Clone data failed", e2, new Object[0]);
            return null;
        }
    }

    public IAppLogLogger d() {
        IAppLogLogger logger = AbstractAppLogLogger.getLogger(this.f17972m);
        return logger != null ? logger : LoggerImpl.global();
    }

    public String e() {
        return null;
    }

    public abstract String f();

    public final JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("k_cls", f());
            b(jSONObject);
        } catch (JSONException e2) {
            d().error(4, this.f17962a, "JSON handle failed", e2, new Object[0]);
        }
        return jSONObject;
    }

    public final JSONObject h() {
        JSONObject jSONObject = new JSONObject();
        try {
            this.f17973n = b(this.f17964c);
            return i();
        } catch (JSONException e2) {
            d().error(4, this.f17962a, "JSON handle failed", e2, new Object[0]);
            return jSONObject;
        }
    }

    public abstract JSONObject i();

    public String toString() {
        String strF = f();
        if (!getClass().getSimpleName().equalsIgnoreCase(strF)) {
            StringBuilder sbC = AbstractC4428f.c(strF, ", ");
            sbC.append(getClass().getSimpleName());
            strF = sbC.toString();
        }
        String strSubstring = this.f17966e;
        if (strSubstring != null) {
            int iIndexOf = strSubstring.indexOf("-");
            if (iIndexOf >= 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
        } else {
            strSubstring = "-";
        }
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("{", strF, ", ");
        sbK.append(c());
        sbK.append(", ");
        sbK.append(strSubstring);
        sbK.append(", ");
        return Z1.a.g(this.f17964c, "}", sbK);
    }

    public final ContentValues a(ContentValues contentValues) {
        if (contentValues == null) {
            contentValues = new ContentValues();
        } else {
            contentValues.clear();
        }
        b(contentValues);
        return contentValues;
    }

    public List<String> b() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", "integer", "tea_event_index", "integer", "nt", "integer", TTVideoEngineInterface.PLAY_API_KEY_USERID, "integer", "session_id", "varchar", "user_unique_id", "varchar", "user_unique_id_type", "varchar", "ssid", "varchar", "ab_sdk_version", "varchar", ICEffectKeys.KEY_IS_IC_EFFECT_EVENT_TYPE, "integer", "_app_id", "varchar", "properties", "varchar", "local_event_id", "varchar");
    }

    public static t3 a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return f17961r.b(new Object[0]).get(jSONObject.optString("k_cls", "")).m21clone().a(jSONObject);
        } catch (Throwable th) {
            LoggerImpl.global().error(4, "JSON handle failed", th, new Object[0]);
            return null;
        }
    }

    public void b(ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.f17964c));
        contentValues.put("tea_event_index", Long.valueOf(this.f17965d));
        contentValues.put("nt", Integer.valueOf(this.k));
        contentValues.put(TTVideoEngineInterface.PLAY_API_KEY_USERID, Long.valueOf(this.f17967f));
        contentValues.put("session_id", this.f17966e);
        contentValues.put("user_unique_id", l0.b.a((Object) this.f17968g));
        contentValues.put("user_unique_id_type", this.f17969h);
        contentValues.put("ssid", this.f17970i);
        contentValues.put("ab_sdk_version", this.j);
        contentValues.put(ICEffectKeys.KEY_IS_IC_EFFECT_EVENT_TYPE, Integer.valueOf(this.f17971l));
        contentValues.put("_app_id", this.f17972m);
        JSONObject jSONObject = this.f17974o;
        contentValues.put("properties", jSONObject != null ? jSONObject.toString() : "");
        contentValues.put("local_event_id", this.f17975p);
    }

    public t3 a(JSONObject jSONObject) {
        this.f17964c = jSONObject.optLong("local_time_ms", 0L);
        this.f17963b = 0L;
        this.f17965d = 0L;
        this.k = 0;
        this.f17967f = 0L;
        this.f17966e = null;
        this.f17968g = null;
        this.f17969h = null;
        this.f17970i = null;
        this.j = null;
        this.f17972m = jSONObject.optString("_app_id");
        this.f17974o = jSONObject.optJSONObject("properties");
        this.f17975p = jSONObject.optString("local_event_id", l0.b.c());
        return this;
    }

    public void b(JSONObject jSONObject) throws JSONException {
        jSONObject.put("local_time_ms", this.f17964c);
        jSONObject.put("_app_id", this.f17972m);
        jSONObject.put("properties", this.f17974o);
        jSONObject.put("local_event_id", this.f17975p);
    }

    public final String a() {
        List<String> listB = b();
        if (listB == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("create table if not exists ");
        sb2.append(f());
        sb2.append("(");
        for (int i7 = 0; i7 < listB.size(); i7 += 2) {
            sb2.append(listB.get(i7));
            sb2.append(" ");
            sb2.append(listB.get(i7 + 1));
            sb2.append(",");
        }
        sb2.delete(sb2.length() - 1, sb2.length());
        sb2.append(")");
        return sb2.toString();
    }

    public void a(long j) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        this.f17964c = j;
    }

    public void a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            a(jSONObject, new JSONObject());
            return;
        }
        try {
            a(jSONObject, new JSONObject(str));
        } catch (Throwable th) {
            d().error(4, this.f17962a, "Merge params failed", th, new Object[0]);
        }
    }

    public void a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject2 != null && jSONObject2.length() > 0) {
            l0.b.b(jSONObject2, jSONObject3);
        }
        JSONObject jSONObject4 = this.f17974o;
        if (jSONObject4 != null && jSONObject4.length() > 0) {
            l0.b.b(this.f17974o, jSONObject3);
        }
        try {
            jSONObject.put(MetricsSQLiteCacheKt.METRICS_PARAMS, jSONObject3);
        } catch (Throwable th) {
            d().error(4, this.f17962a, "Merge params failed", th, new Object[0]);
        }
    }

    public static void a(t3 t3Var, String str) {
        try {
            JSONObject jSONObject = t3Var.f17974o;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("$app_version", str);
            t3Var.f17974o = jSONObject;
        } catch (Throwable unused) {
        }
    }
}
