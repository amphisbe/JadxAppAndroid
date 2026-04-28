package com.bytedance.sdk.openadsdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes2.dex */
public class qQ {
    private static long JXf = 0;
    static int ZAy = -1;
    static float ed;

    public static class ZAy {
        public final int ZAy;
        public final float ed;

        public ZAy(int i7, float f5) {
            this.ZAy = i7;
            this.ed = f5;
        }
    }

    private static void ZAy(Intent intent) {
        if (intent.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1) == 2) {
            ZAy = 1;
        } else {
            ZAy = 0;
        }
        ed = (intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) * 100) / intent.getIntExtra(TextureRenderKeys.KEY_IS_SCALE, -1);
    }

    @NonNull
    public static ZAy ZAy() {
        if (JXf == 0 || SystemClock.elapsedRealtime() - JXf > 60000) {
            Intent intentRegisterReceiver = com.bytedance.sdk.openadsdk.core.uLe.ZAy().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            Log.d("BatteryDataWatcher", "obtainCurrentState: registerReceiver result is ".concat(String.valueOf(intentRegisterReceiver)));
            if (intentRegisterReceiver != null) {
                ZAy(intentRegisterReceiver);
                JXf = SystemClock.elapsedRealtime();
            }
        }
        return new ZAy(ZAy, ed);
    }
}
