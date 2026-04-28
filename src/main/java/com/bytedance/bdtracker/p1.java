package com.bytedance.bdtracker;

import android.content.Context;
import android.text.TextUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class p1 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f17865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q1 f17866f;

    public p1(d dVar, Context context, q1 q1Var) {
        super(false, false);
        this.f17865e = dVar;
        this.f17866f = q1Var;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "Config";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) throws JSONException {
        jSONObject.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, 6150590);
        jSONObject.put("sdk_version_code", 16150189);
        jSONObject.put("sdk_version_name", "6.15.5");
        jSONObject.put("channel", this.f17866f.b());
        jSONObject.put("not_request_sender", this.f17866f.f17881c.getNotReuqestSender() ? 1 : 0);
        s1.a(jSONObject, TTVideoEngineInterface.PLAY_API_KEY_APPID, this.f17866f.f17881c.getAid());
        s1.a(jSONObject, "release_build", this.f17866f.f17881c.getReleaseBuild());
        s1.a(jSONObject, "user_agent", this.f17866f.f17884f.getString("user_agent", null));
        s1.a(jSONObject, "ab_sdk_version", this.f17866f.f17882d.getString("ab_sdk_version", ""));
        String language = this.f17866f.f17881c.getLanguage();
        if (TextUtils.isEmpty(language)) {
            language = this.f17866f.f17884f.getString("app_language", null);
        }
        s1.a(jSONObject, "app_language", language);
        String region = this.f17866f.f17881c.getRegion();
        if (TextUtils.isEmpty(region)) {
            region = this.f17866f.f17884f.getString("app_region", null);
        }
        s1.a(jSONObject, "app_region", region);
        String string = this.f17866f.f17882d.getString("app_track", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                jSONObject.put("app_track", new JSONObject(string));
            } catch (Throwable th) {
                this.f17865e.f17455D.error("JSON handle appTrack failed", th, new Object[0]);
            }
        }
        String string2 = this.f17866f.f17882d.getString("header_custom_info", null);
        if (string2 != null && string2.length() > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject(string2);
                jSONObject2.remove("_debug_flag");
                jSONObject.put("custom", jSONObject2);
            } catch (Throwable th2) {
                this.f17865e.f17455D.error("JSON handle failed", th2, new Object[0]);
            }
        }
        String strF = this.f17866f.f();
        if (TextUtils.isEmpty(strF)) {
            return true;
        }
        s1.a(jSONObject, "user_unique_id", strF);
        return true;
    }
}
