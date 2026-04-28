package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.sdk.AppLovinEventTypes;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes3.dex */
public class bt {
    public static String a(Context context) {
        int intExtra;
        try {
            if (d(context) != null) {
                intExtra = (int) ((r3.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) / r3.getIntExtra(TextureRenderKeys.KEY_IS_SCALE, -1)) * 100.0f);
            } else {
                intExtra = 0;
            }
            return intExtra + "%";
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String b(Context context) {
        try {
            int intExtra = d(context).getIntExtra("plugged", -1);
            return intExtra != 1 ? intExtra != 2 ? intExtra != 4 ? "" : "Wireless charger" : "USB charger" : "AC charger";
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int c(Context context) {
        int i7 = -1;
        try {
            int intExtra = d(context).getIntExtra("health", -1);
            i7 = 3;
            if (intExtra != 2) {
                if (intExtra == 3) {
                    return 4;
                }
                if (intExtra == 4) {
                    return 2;
                }
                if (intExtra != 5) {
                    return intExtra != 7 ? 6 : 1;
                }
                return 5;
            }
        } catch (Throwable unused) {
        }
        return i7;
    }

    public static Intent d(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }
}
