package com.bytedance.sdk.openadsdk.VN;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.core.app.NotificationCompat;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.vodsetting.Module;
import com.ss.texturerender.TextureRenderKeys;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private Context ZAy;
    private WeakReference<CjQ> ed;
    private Map<String, ZAy> JXf = new HashMap();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private SensorEventListener f18330pc = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i7) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            CjQ cjQPc;
            if (sensorEvent.sensor.getType() != 1 || (cjQPc = HFI.this.pc()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f5 = fArr[0];
            float f10 = fArr[1];
            float f11 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TextureRenderKeys.KEY_IS_X, f5);
                jSONObject.put(TextureRenderKeys.KEY_IS_Y, f10);
                jSONObject.put("z", f11);
                cjQPc.ZAy("accelerometer_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    private SensorEventListener ys = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.12
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i7) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            CjQ cjQPc;
            if (sensorEvent.sensor.getType() != 4 || (cjQPc = HFI.this.pc()) == null) {
                return;
            }
            float degrees = (float) Math.toDegrees(sensorEvent.values[0]);
            float degrees2 = (float) Math.toDegrees(sensorEvent.values[1]);
            float degrees3 = (float) Math.toDegrees(sensorEvent.values[2]);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TextureRenderKeys.KEY_IS_X, degrees);
                jSONObject.put(TextureRenderKeys.KEY_IS_Y, degrees2);
                jSONObject.put("z", degrees3);
                cjQPc.ZAy("gyro_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    private SensorEventListener HFI = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.23
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i7) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            CjQ cjQPc;
            if (sensorEvent.sensor.getType() != 10 || (cjQPc = HFI.this.pc()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f5 = fArr[0];
            float f10 = fArr[1];
            float f11 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TextureRenderKeys.KEY_IS_X, f5);
                jSONObject.put(TextureRenderKeys.KEY_IS_Y, f10);
                jSONObject.put("z", f11);
                cjQPc.ZAy("accelerometer_grativityless_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    private SensorEventListener qQ = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.34
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i7) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr = sensorEvent.values;
                float[] fArr2 = cMH.ed;
                System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            } else if (sensorEvent.sensor.getType() == 2) {
                float[] fArr3 = sensorEvent.values;
                float[] fArr4 = cMH.JXf;
                System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
            }
            float[] fArr5 = cMH.f18336pc;
            SensorManager.getRotationMatrix(fArr5, null, cMH.ed, cMH.JXf);
            float[] fArr6 = cMH.ys;
            SensorManager.getOrientation(fArr5, fArr6);
            CjQ cjQPc = HFI.this.pc();
            if (cjQPc == null) {
                return;
            }
            float f5 = fArr6[0];
            float f10 = fArr6[1];
            float f11 = fArr6[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TextureRenderKeys.KEY_IS_ALPHA, f5);
                jSONObject.put("beta", f10);
                jSONObject.put("gamma", f11);
                cjQPc.ZAy("rotation_vector_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    public interface ZAy {
        JSONObject ZAy(JSONObject jSONObject) throws Throwable;
    }

    public HFI(CjQ cjQ) {
        this.ZAy = cjQ.ZAy();
        this.ed = new WeakReference<>(cjQ);
        JXf();
    }

    private void JXf() {
        this.JXf.put("adInfo", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.45
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                if (cjQPc == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectBlP = cjQPc.blP();
                if (jSONObjectBlP != null) {
                    jSONObjectBlP.put(Module.ResponseKey.Code, 1);
                    return jSONObjectBlP;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(Module.ResponseKey.Code, -1);
                return jSONObject3;
            }
        });
        this.JXf.put("appInfo", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.56
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Module.ResponseKey.Code, 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = HFI.this.ZAy().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("supportList", jSONArray);
                CjQ cjQPc = HFI.this.pc();
                if (cjQPc != null) {
                    jSONObject2.put("deviceId", cjQPc.qQ());
                    jSONObject2.put("netType", cjQPc.NJ());
                    jSONObject2.put("innerAppName", cjQPc.pc());
                    jSONObject2.put("appName", cjQPc.ys());
                    jSONObject2.put("appVersion", cjQPc.HFI());
                    Map<String, String> mapEd = cjQPc.ed();
                    for (String str : mapEd.keySet()) {
                        jSONObject2.put(str, mapEd.get(str));
                    }
                }
                return jSONObject2;
            }
        });
        this.JXf.put("playableSDKInfo", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.62
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Module.ResponseKey.Code, 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                jSONObject2.put("os", "android");
                return jSONObject2;
            }
        });
        this.JXf.put("subscribe_app_ad", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.63
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.VN.ZAy zAyYs = HFI.this.ys();
                JSONObject jSONObject2 = new JSONObject();
                if (zAyYs == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("download_app_ad", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.64
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.VN.ZAy zAyYs = HFI.this.ys();
                JSONObject jSONObject2 = new JSONObject();
                if (zAyYs == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("isViewable", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.2
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                if (cjQPc == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(Module.ResponseKey.Code, 1);
                jSONObject3.put("viewStatus", cjQPc.JEb());
                return jSONObject3;
            }
        });
        this.JXf.put("getVolume", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.3
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                if (cjQPc == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(Module.ResponseKey.Code, 1);
                jSONObject3.put("endcard_mute", cjQPc.CjQ());
                return jSONObject3;
            }
        });
        this.JXf.put("getScreenSize", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.4
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                if (cjQPc == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectYF = cjQPc.YF();
                jSONObjectYF.put(Module.ResponseKey.Code, 1);
                return jSONObjectYF;
            }
        });
        this.JXf.put("start_accelerometer_observer", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.5
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        qQ.ZAy("PlayableJsBridge", "invoke start_accelerometer_observer error", th);
                        jSONObject2.put(Module.ResponseKey.Code, -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                cMH.ZAy(HFI.this.ZAy, HFI.this.f18330pc, iOptInt);
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("close_accelerometer_observer", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.6
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    cMH.ZAy(HFI.this.ZAy, HFI.this.f18330pc);
                    jSONObject2.put(Module.ResponseKey.Code, 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    qQ.ZAy("PlayableJsBridge", "invoke close_accelerometer_observer error", th);
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.JXf.put("start_gyro_observer", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.7
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        qQ.ZAy("PlayableJsBridge", "invoke start_gyro_observer error", th);
                        jSONObject2.put(Module.ResponseKey.Code, -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                cMH.ed(HFI.this.ZAy, HFI.this.ys, iOptInt);
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("close_gyro_observer", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.8
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    cMH.ZAy(HFI.this.ZAy, HFI.this.ys);
                    jSONObject2.put(Module.ResponseKey.Code, 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    qQ.ZAy("PlayableJsBridge", "invoke close_gyro_observer error", th);
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.JXf.put("start_accelerometer_grativityless_observer", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.9
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        qQ.ZAy("PlayableJsBridge", "invoke start_accelerometer_grativityless_observer error", th);
                        jSONObject2.put(Module.ResponseKey.Code, -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                cMH.JXf(HFI.this.ZAy, HFI.this.HFI, iOptInt);
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("close_accelerometer_grativityless_observer", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.10
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    cMH.ZAy(HFI.this.ZAy, HFI.this.HFI);
                    jSONObject2.put(Module.ResponseKey.Code, 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    qQ.ZAy("PlayableJsBridge", "invoke close_accelerometer_grativityless_observer error", th);
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.JXf.put("start_rotation_vector_observer", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.11
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        qQ.ZAy("PlayableJsBridge", "invoke start_rotation_vector_observer error", th);
                        jSONObject2.put(Module.ResponseKey.Code, -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                cMH.pc(HFI.this.ZAy, HFI.this.qQ, iOptInt);
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("close_rotation_vector_observer", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.13
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    cMH.ZAy(HFI.this.ZAy, HFI.this.qQ);
                    jSONObject2.put(Module.ResponseKey.Code, 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    qQ.ZAy("PlayableJsBridge", "invoke close_rotation_vector_observer error", th);
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.JXf.put("device_shake", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.14
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    cMH.ZAy(HFI.this.ZAy, 300L);
                    jSONObject2.put(Module.ResponseKey.Code, 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    qQ.ZAy("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.JXf.put("device_shake_short", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.15
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    cMH.ZAy(HFI.this.ZAy, 150L);
                    jSONObject2.put(Module.ResponseKey.Code, 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    qQ.ZAy("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.JXf.put("playable_style", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.16
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectJXf = cjQPc.JXf();
                jSONObjectJXf.put(Module.ResponseKey.Code, 1);
                return jSONObjectJXf;
            }
        });
        this.JXf.put("sendReward", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.17
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.nZD();
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playableInteractionTriggered", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.18
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.lw();
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("webview_time_track", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.19
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                return new JSONObject();
            }
        });
        this.JXf.put("playable_event", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.20
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null || jSONObject == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.ed(jSONObject.optString(NotificationCompat.CATEGORY_EVENT, null), jSONObject.optJSONObject(MetricsSQLiteCacheKt.METRICS_PARAMS));
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("reportAd", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.21
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("close", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.22
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("openAdLandPageLinks", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.24
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("get_viewport", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.25
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectVN = cjQPc.VN();
                jSONObjectVN.put(Module.ResponseKey.Code, 1);
                return jSONObjectVN;
            }
        });
        this.JXf.put("jssdk_load_finish", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.26
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.gp();
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_material_render_result", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.27
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.JEb(jSONObject);
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("detect_change_playable_click", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.28
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectCMH = cjQPc.cMH();
                jSONObjectCMH.put(Module.ResponseKey.Code, 1);
                return jSONObjectCMH;
            }
        });
        this.JXf.put("check_camera_permission", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.29
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectTH = cjQPc.TH();
                jSONObjectTH.put(Module.ResponseKey.Code, 1);
                return jSONObjectTH;
            }
        });
        this.JXf.put("check_external_storage", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.30
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectBzE = cjQPc.bzE();
                if (jSONObjectBzE.isNull("result")) {
                    jSONObjectBzE.put(Module.ResponseKey.Code, -1);
                } else {
                    jSONObjectBzE.put(Module.ResponseKey.Code, 1);
                }
                return jSONObjectBzE;
            }
        });
        this.JXf.put("playable_open_camera", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.31
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_pick_photo", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.32
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_download_media_in_photos", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.33
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.ZAy(jSONObject);
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_preventTouchEvent", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.35
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.ed(jSONObject);
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_settings_info", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.36
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectGEA = cjQPc.GEA();
                jSONObjectGEA.put(Module.ResponseKey.Code, 1);
                return jSONObjectGEA;
            }
        });
        this.JXf.put("playable_load_main_scene", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.37
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.hjQ();
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_enter_section", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.38
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.pc(jSONObject);
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_end", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.39
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.ycf();
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_finish_play_playable", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.40
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.zJF();
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_transfrom_module_show", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.41
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.Vgq();
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_transfrom_module_change_color", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.42
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.uH();
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_set_scroll_rect", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.43
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_click_area", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.44
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.ys(jSONObject);
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_real_play_start", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.46
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_material_first_frame_show", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.47
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.Ztl();
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_stuck_check_pong", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.48
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.lU();
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_material_adnormal_mask", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.49
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                cjQPc.HFI(jSONObject);
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_long_press_panel", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.50
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_alpha_player_play", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.51
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_transfrom_module_highlight", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.52
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_send_click_event", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.53
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_query_media_permission_declare", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.54
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectQQ = cjQPc.qQ(jSONObject);
                jSONObjectQQ.put(Module.ResponseKey.Code, 1);
                return jSONObjectQQ;
            }
        });
        this.JXf.put("playable_query_media_permission_enable", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.55
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                CjQ cjQPc = HFI.this.pc();
                JSONObject jSONObject2 = new JSONObject();
                if (cjQPc == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectCjQ = cjQPc.CjQ(jSONObject);
                jSONObjectCjQ.put(Module.ResponseKey.Code, 1);
                return jSONObjectCjQ;
            }
        });
        this.JXf.put("playable_apply_media_permission", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.57
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.VN.ZAy zAyYs = HFI.this.ys();
                JSONObject jSONObject2 = new JSONObject();
                if (zAyYs == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_start_kws", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.58
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.VN.ZAy zAyYs = HFI.this.ys();
                JSONObject jSONObject2 = new JSONObject();
                if (zAyYs == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_close_kws", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.59
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.VN.ZAy zAyYs = HFI.this.ys();
                JSONObject jSONObject2 = new JSONObject();
                if (zAyYs == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_video_preload_task_add", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.60
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.VN.ZAy zAyYs = HFI.this.ys();
                JSONObject jSONObject2 = new JSONObject();
                if (zAyYs == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
        this.JXf.put("playable_video_preload_task_cancel", new ZAy() { // from class: com.bytedance.sdk.openadsdk.VN.HFI.61
            @Override // com.bytedance.sdk.openadsdk.VN.HFI.ZAy
            public JSONObject ZAy(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.VN.ZAy zAyYs = HFI.this.ys();
                JSONObject jSONObject2 = new JSONObject();
                if (zAyYs == null) {
                    jSONObject2.put(Module.ResponseKey.Code, -1);
                    return jSONObject2;
                }
                jSONObject2.put(Module.ResponseKey.Code, 1);
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CjQ pc() {
        WeakReference<CjQ> weakReference = this.ed;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.VN.ZAy ys() {
        CjQ cjQPc = pc();
        if (cjQPc == null) {
            return null;
        }
        return cjQPc.uLe();
    }

    public Set<String> ZAy() {
        return this.JXf.keySet();
    }

    public void ed() {
        cMH.ZAy(this.ZAy, this.f18330pc);
        cMH.ZAy(this.ZAy, this.ys);
        cMH.ZAy(this.ZAy, this.HFI);
        cMH.ZAy(this.ZAy, this.qQ);
    }

    public JSONObject ZAy(String str, JSONObject jSONObject) {
        try {
            ZAy zAy = this.JXf.get(str);
            if (zAy == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Module.ResponseKey.Code, -1);
                return jSONObject2;
            }
            return zAy.ZAy(jSONObject);
        } catch (Throwable th) {
            qQ.ZAy("PlayableJsBridge", "invoke error", th);
            return null;
        }
    }
}
