package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class HomeWatcherReceiver extends BroadcastReceiver {
    private ZAy ZAy;

    public interface ZAy {
        void ZAy();

        void ed();
    }

    public void ZAy(ZAy zAy) {
        this.ZAy = zAy;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            String action = intent.getAction();
            Log.i("HomeReceiver", "onReceive: action: ".concat(String.valueOf(action)));
            if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action)) {
                String stringExtra = intent.getStringExtra("reason");
                Log.i("HomeReceiver", "reason: ".concat(String.valueOf(stringExtra)));
                if ("homekey".equals(stringExtra)) {
                    Log.i("HomeReceiver", "homekey");
                    ZAy zAy = this.ZAy;
                    if (zAy != null) {
                        zAy.ZAy();
                        return;
                    }
                    return;
                }
                if (!"recentapps".equals(stringExtra)) {
                    if ("assist".equals(stringExtra)) {
                        Log.i("HomeReceiver", "assist");
                    }
                } else {
                    Log.i("HomeReceiver", "long press home key or activity switch");
                    ZAy zAy2 = this.ZAy;
                    if (zAy2 != null) {
                        zAy2.ed();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
