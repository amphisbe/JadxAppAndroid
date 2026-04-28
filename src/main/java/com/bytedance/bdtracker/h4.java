package com.bytedance.bdtracker;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.bdtracker.s4;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h4 extends t3 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final JSONObject f17600s;

    static {
        JSONObject jSONObject = new JSONObject();
        f17600s = jSONObject;
        try {
            jSONObject.put("_staging_flag", 1);
            jSONObject.put("params_for_special", "applog_trace");
        } catch (Throwable th) {
            LoggerImpl.global().error(4, Collections.singletonList("trace"), "JSON handle failed", th, new Object[0]);
        }
    }

    @Override // com.bytedance.bdtracker.t3
    public String f() {
        return "trace";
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
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, "rangersapplog_trace");
        a(jSONObject, f17600s);
        int i7 = this.k;
        if (i7 != s4.a.UNKNOWN.f17954a) {
            jSONObject.put("nt", i7);
        }
        jSONObject.put("datetime", this.f17973n);
        return jSONObject;
    }
}
