package com.ss.ttvideoengine.log;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Debug;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.unity3d.services.core.fid.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceMonitorUtils {
    private static final String APM_CPU_INFO_CLASS_PATH = "com.bytedance.apm.perf.entity.CpuInfo";
    private static final String APM_CPU_MANAGER_CLASS_PATH = "com.bytedance.apm6.cpu.ApmCpuManager";
    private static final String TAG = "DeviceMonitorUtils";
    private static final String THOR_CLASS_PATH = "com.ss.thor.ThorUtils";
    private static Class<?> sCpuInfoClz;
    private static Class<?> sCpuManagerClz;
    private static Method sGetCpuRateMethod;
    private static Method sGetCpuSpeedMethod;
    private static Method sGetCurrentCpuInfoMethod;
    private static Method sGetGalvanicNowMethod;
    private static Method sGetInstanceMethod;
    private static Class<?> sThorClz;

    public static class CPUInfo {
        public double cpuAppRate = -1.0d;
        public double cpuAppSpeed = -1.0d;

        public String toString() {
            return "CpuInfo{cpuAppRate=" + this.cpuAppRate + ", cpuAppSpeed=" + this.cpuAppSpeed + '}';
        }
    }

    public static double getCPURate() {
        Object objInvoke;
        try {
            if (sCpuManagerClz == null) {
                sCpuManagerClz = Class.forName(APM_CPU_MANAGER_CLASS_PATH);
            }
            if (sGetInstanceMethod == null) {
                sGetInstanceMethod = sCpuManagerClz.getMethod(Constants.GET_INSTANCE, null);
            }
            if (sGetCpuRateMethod == null) {
                sGetCpuRateMethod = sCpuManagerClz.getMethod("getCpuRate", null);
            }
            Object objInvoke2 = sGetInstanceMethod.invoke(null, null);
            if (objInvoke2 == null || (objInvoke = sGetCpuRateMethod.invoke(objInvoke2, null)) == null) {
                return -1.0d;
            }
            return Double.parseDouble(objInvoke.toString());
        } catch (Exception e2) {
            TTVideoEngineLog.d(TAG, "getCPURate:" + e2);
            return -1.0d;
        }
    }

    public static double getCPUSpeed() {
        Object objInvoke;
        try {
            if (sCpuManagerClz == null) {
                sCpuManagerClz = Class.forName(APM_CPU_MANAGER_CLASS_PATH);
            }
            if (sGetInstanceMethod == null) {
                sGetInstanceMethod = sCpuManagerClz.getMethod(Constants.GET_INSTANCE, null);
            }
            if (sGetCpuSpeedMethod == null) {
                sGetCpuSpeedMethod = sCpuManagerClz.getMethod("getCpuSpeed", null);
            }
            Object objInvoke2 = sGetInstanceMethod.invoke(null, null);
            if (objInvoke2 == null || (objInvoke = sGetCpuSpeedMethod.invoke(objInvoke2, null)) == null) {
                return -1.0d;
            }
            return Double.parseDouble(objInvoke.toString());
        } catch (Exception e2) {
            TTVideoEngineLog.d(TAG, "getCPUSpeed:" + e2);
            return -1.0d;
        }
    }

    public static HashMap<String, Object> getChargingState(Context context) {
        Intent intentRegisterReceiver;
        if (context == null || (intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) == null) {
            return null;
        }
        int intExtra = intentRegisterReceiver.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1);
        int i7 = (intExtra == 2 || intExtra == 5) ? 1 : 0;
        int intExtra2 = intentRegisterReceiver.getIntExtra("plugged", -1);
        int intExtra3 = (intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) * 100) / intentRegisterReceiver.getIntExtra(TextureRenderKeys.KEY_IS_SCALE, -1);
        HashMap<String, Object> map = new HashMap<>(3);
        AbstractC4549a.n(i7, intExtra2, "isCharging", "chargePlug", map);
        map.put("power", Integer.valueOf(intExtra3));
        return map;
    }

    public static CPUInfo getCurrentCPUInfo() {
        CPUInfo cPUInfo = new CPUInfo();
        try {
            if (sCpuManagerClz == null) {
                sCpuManagerClz = Class.forName(APM_CPU_MANAGER_CLASS_PATH);
            }
            if (sGetInstanceMethod == null) {
                sGetInstanceMethod = sCpuManagerClz.getMethod(Constants.GET_INSTANCE, null);
            }
            if (sGetCurrentCpuInfoMethod == null) {
                sGetCurrentCpuInfoMethod = sCpuManagerClz.getMethod("getCurrentCpuRate", null);
            }
            if (sCpuInfoClz == null) {
                sCpuInfoClz = Class.forName(APM_CPU_INFO_CLASS_PATH);
            }
            Object objInvoke = sGetInstanceMethod.invoke(null, null);
            if (objInvoke != null) {
                Object objInvoke2 = sGetCurrentCpuInfoMethod.invoke(objInvoke, null);
                if (objInvoke2 == null || !sCpuInfoClz.isInstance(objInvoke2)) {
                    TTVideoEngineLog.i(TAG, "is not instance");
                } else {
                    Field declaredField = sCpuInfoClz.getDeclaredField("cpuAppRate");
                    if (declaredField != null) {
                        cPUInfo.cpuAppRate = declaredField.getDouble(objInvoke2);
                    }
                    Field declaredField2 = sCpuInfoClz.getDeclaredField("cpuAppSpeed");
                    if (declaredField2 != null) {
                        cPUInfo.cpuAppSpeed = declaredField2.getDouble(objInvoke2);
                    }
                }
            }
        } catch (Exception e2) {
            TTVideoEngineLog.d(TAG, "getCurrentCPUInfo:" + e2);
        }
        return cPUInfo;
    }

    public static float getGalvanicNow(Context context) {
        if (context == null) {
            return -1.0f;
        }
        try {
            if (sThorClz == null) {
                sThorClz = Class.forName(THOR_CLASS_PATH);
            }
            if (sGetGalvanicNowMethod == null) {
                sGetGalvanicNowMethod = sThorClz.getMethod("getGalvanicNow", Context.class);
            }
            return ((Float) sGetGalvanicNowMethod.invoke(null, context)).floatValue();
        } catch (Exception e2) {
            TTVideoEngineLog.d(TAG, "startThorMonitor failed:" + e2);
            return -1.0f;
        }
    }

    public static int getPowerCapacity(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            BatteryManager batteryManager = (BatteryManager) context.getSystemService("batterymanager");
            if (batteryManager != null) {
                return batteryManager.getIntProperty(4);
            }
            return 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public static int getUsingMemory() {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        return memoryInfo.getTotalPss() / 1024;
    }

    public static int isPowerSaveMode(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager != null) {
                return powerManager.isPowerSaveMode() ? 1 : 0;
            }
            return -1;
        } catch (Exception e2) {
            TTVideoEngineLog.d(TAG, "isPowerSaveMode:" + e2);
            return -1;
        }
    }
}
