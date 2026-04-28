package com.bytedance.bdtracker;

import android.os.Build;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class m1 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q1 f17755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f17756f;

    public m1(d dVar, q1 q1Var) {
        super(true, false);
        this.f17756f = dVar;
        this.f17755e = q1Var;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "Build";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) throws JSONException {
        jSONObject.put("platform", "Android");
        jSONObject.put("sdk_lib", "Android");
        jSONObject.put("device_model", Build.MODEL);
        jSONObject.put("device_brand", Build.BRAND);
        jSONObject.put("device_manufacturer", Build.MANUFACTURER);
        jSONObject.put("cpu_abi", Build.CPU_ABI);
        jSONObject.put("sdk_target_version", 29);
        jSONObject.put("git_hash", "6b876f5");
        if (!x4.f18067c.b(new Object[0]).booleanValue() || !this.f17755e.f17881c.isHarmonyEnabled()) {
            jSONObject.put("os", "Android");
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, Build.VERSION.RELEASE);
            return true;
        }
        jSONObject.put("os", "Harmony");
        try {
            jSONObject.put("os_api", z4.a("hw_sc.build.os.apiversion"));
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, z4.a("hw_sc.build.platform.version"));
            return true;
        } catch (Throwable th) {
            this.f17756f.f17455D.error("loadHarmonyInfo failed", th, new Object[0]);
            return true;
        }
    }
}
