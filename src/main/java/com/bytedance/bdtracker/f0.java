package com.bytedance.bdtracker;

import com.bytedance.applog.util.HardwareUtils;
import java.util.Collections;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f17556a;

    public f0(e0 e0Var) {
        this.f17556a = e0Var;
    }

    public void a(t3 t3Var) {
        try {
            JSONObject jSONObject = t3Var.f17974o;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            if (this.f17556a.f17525e.f17881c.isScreenOrientationEnabled()) {
                jSONObject.put("$screen_orientation", HardwareUtils.getScreenOrientation(this.f17556a.f17524d.f17471n) == 2 ? "landscape" : "portrait");
            }
            s sVar = this.f17556a.f17524d.f17453B;
            if (sVar != null) {
                jSONObject.put("$longitude", sVar.f17917a);
                jSONObject.put("$latitude", sVar.f17918b);
                jSONObject.put("$geo_coordinate_system", sVar.f17919c);
            }
            if (jSONObject.length() > 0) {
                t3Var.f17974o = jSONObject;
            }
        } catch (Throwable th) {
            this.f17556a.f17524d.f17455D.error(4, Collections.singletonList("LifeHook"), "Do beforeEventSave failed", th, new Object[0]);
        }
    }
}
