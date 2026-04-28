package com.mbridge.msdk.shake;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.p0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SensorManager f27639a;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static a f27640a = new a();
    }

    public static a a() {
        return b.f27640a;
    }

    public void b(SensorEventListener sensorEventListener) {
        SensorManager sensorManager = this.f27639a;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(sensorEventListener);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private a() {
    }

    public void a(SensorEventListener sensorEventListener) {
        a(sensorEventListener, null, 2);
    }

    public void a(SensorEventListener sensorEventListener, Sensor sensor, int i7) {
        Context contextD = c.m().d();
        if (contextD != null) {
            try {
                if (this.f27639a == null) {
                    this.f27639a = (SensorManager) contextD.getSystemService("sensor");
                }
                if (sensor == null) {
                    sensor = this.f27639a.getDefaultSensor(1);
                }
                this.f27639a.registerListener(sensorEventListener, sensor, i7);
            } catch (Exception e2) {
                e2.printStackTrace();
                a(contextD, e2.getMessage());
            }
        }
    }

    private static void a(Context context, String str) {
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", "2000106");
                if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25472V)) {
                    jSONObject.put("b", com.mbridge.msdk.foundation.same.a.f25472V);
                }
                if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25481g)) {
                    jSONObject.put(t.j, com.mbridge.msdk.foundation.same.a.f25481g);
                }
                jSONObject.put("reason", str);
                d.b().a(jSONObject);
            } catch (Throwable th) {
                p0.b("NativeShakeManager", th.getMessage());
            }
        }
    }
}
