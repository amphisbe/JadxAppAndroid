package com.ss.mediakit.utils;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.ss.texturerender.TextureRenderKeys;
import java.util.HashMap;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLDeviceUtil {
    public static String sBoard;
    public static String sHardware;

    public static int getBatteryPercentage(Context context) {
        return ((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4);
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

    public static String getDeviceBoard() {
        try {
            if (sBoard == null) {
                sBoard = Build.BOARD;
            }
        } catch (Throwable unused) {
            sBoard = null;
        }
        return sBoard;
    }

    public static String getDeviceHardware() {
        try {
            if (sHardware == null) {
                sHardware = Build.HARDWARE;
            }
        } catch (Throwable unused) {
            sHardware = null;
        }
        return sHardware;
    }

    public static String getDeviceModel() {
        return Build.MODEL;
    }

    private static StatFs getSdcardState() {
        if ("mounted".equals(Environment.getExternalStorageState())) {
            return new StatFs(Environment.getExternalStorageDirectory().getPath());
        }
        return null;
    }

    public static long getTotalFreeStorageKB() {
        StatFs sdcardState = getSdcardState();
        if (sdcardState != null) {
            return (((long) sdcardState.getAvailableBlocks()) * ((long) sdcardState.getBlockSize())) / 1024;
        }
        return 0L;
    }

    public static long getTotalStorageSpaceKB() {
        StatFs sdcardState = getSdcardState();
        if (sdcardState == null) {
            return 0L;
        }
        return (sdcardState.getBlockCountLong() * sdcardState.getBlockSizeLong()) / 1024;
    }

    public static boolean isOverHeat(Context context) {
        if (context != null && Build.VERSION.SDK_INT >= 29) {
            try {
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager != null) {
                    return powerManager.getCurrentThermalStatus() >= 3;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    public static boolean isPowerSaveMode(Context context) {
        if (context == null) {
            return false;
        }
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager != null) {
                return powerManager.isPowerSaveMode();
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }
}
