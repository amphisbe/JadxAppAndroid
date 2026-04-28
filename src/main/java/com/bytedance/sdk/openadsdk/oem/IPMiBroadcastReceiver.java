package com.bytedance.sdk.openadsdk.oem;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.model.uH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.pc.JXf;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class IPMiBroadcastReceiver extends BroadcastReceiver {
    private static volatile IPMiBroadcastReceiver ZAy;
    private ZAy JXf;
    private final LruCache<String, hjQ> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18620pc = 0;

    private IPMiBroadcastReceiver() {
        int i7 = 10;
        int iZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("ip_data_config", "ip_ad_cache_count", 10);
        if (iZAy > 0 && iZAy <= 200) {
            i7 = iZAy;
        }
        this.ed = new LruCache<>(i7);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        if ("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT".equals(intent.getAction())) {
            Dvk.JXf(new CjQ("ip-mi") { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    final int i7;
                    final int i9;
                    final int i10;
                    try {
                        int intExtra = 0;
                        final int intExtra2 = intent.getIntExtra("errorCode", 0);
                        if (intExtra2 < 0) {
                            int intExtra3 = intent.getIntExtra("reason", 0);
                            if (intExtra2 == -4 && intExtra3 == -1) {
                                return;
                            } else {
                                i7 = intExtra3;
                            }
                        } else {
                            i7 = 0;
                        }
                        if (intExtra2 == 5) {
                            int intExtra4 = intent.getIntExtra(NotificationCompat.CATEGORY_STATUS, 0);
                            if (intExtra4 == -2) {
                                try {
                                    intExtra = intent.getIntExtra(NotificationCompat.CATEGORY_PROGRESS, 0);
                                } catch (Throwable unused) {
                                    IPMiBroadcastReceiver.this.f18620pc = 1;
                                }
                                if (intExtra < 100) {
                                    return;
                                }
                            }
                            i9 = intExtra4;
                            i10 = intExtra;
                        } else {
                            i9 = 0;
                            i10 = 0;
                        }
                        String stringExtra = intent.getStringExtra(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
                        ZAy zAy = IPMiBroadcastReceiver.this.JXf;
                        if (intExtra2 > 0 && zAy != null) {
                            zAy.ZAy(stringExtra, intExtra2);
                        }
                        final hjQ hjqZAy = IPMiBroadcastReceiver.this.ZAy(stringExtra);
                        if (hjqZAy != null) {
                            JXf.ZAy(System.currentTimeMillis(), hjqZAy, pOH.ZAy(hjqZAy), "ip_listener_log", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1.1
                                @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                                public JSONObject ZAy() {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        JSONObject jSONObject2 = new JSONObject();
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("ip_error_code", intExtra2);
                                        hjQ hjq = hjqZAy;
                                        if (hjq != null) {
                                            jSONObject3.put("ip_is_w2a", hjq.TH());
                                        }
                                        int i11 = intExtra2;
                                        if (i11 > 0) {
                                            if (i11 == 5) {
                                                jSONObject3.put("ip_status", i9);
                                                jSONObject3.put("ip_exec_type", IPMiBroadcastReceiver.this.f18620pc);
                                            }
                                            if (i9 == -2) {
                                                jSONObject3.put("ip_progress", i10);
                                            }
                                        }
                                        if (intExtra2 < 0) {
                                            jSONObject3.put("ip_reason", i7);
                                        }
                                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                                        jSONObject.put("ad_extra_data", jSONObject2);
                                    } catch (Throwable th) {
                                        VN.JXf("IPMiBroadcastReceiver", th.getMessage());
                                    }
                                    return jSONObject;
                                }
                            });
                        }
                    } catch (Throwable th) {
                        VN.JXf("IPMiBroadcastReceiver", th.getMessage());
                    }
                }
            });
        }
    }

    public void ZAy(String str, hjQ hjq) {
        if (TextUtils.isEmpty(str) || hjq == null || this.ed.get(str) != null) {
            return;
        }
        this.ed.put(str, hjq);
    }

    public hjQ ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.ed.get(str);
    }

    public void ZAy(ZAy zAy) {
        this.JXf = zAy;
    }

    public void ZAy() {
        this.JXf = null;
    }

    public static IPMiBroadcastReceiver ZAy(Context context) {
        if (com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("ip_data_config", "ip_link_listener", 0) == 0) {
            return null;
        }
        if (ZAy == null) {
            synchronized (IPMiBroadcastReceiver.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new IPMiBroadcastReceiver();
                        IntentFilter intentFilter = new IntentFilter("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT");
                        if (Build.VERSION.SDK_INT >= 34 && pOH.HFI(context) >= 34) {
                            context.registerReceiver(ZAy, intentFilter, 2);
                        } else {
                            context.registerReceiver(ZAy, intentFilter);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public static void ZAy(final Context context, hjQ hjq) {
        uH uHVarBGt;
        if (ZAy == null && hjq != null && (uHVarBGt = hjq.bGt()) != null && uHVarBGt.qQ()) {
            bzE.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IPMiBroadcastReceiver.ZAy(uLe.ZAy(context));
                    } catch (Throwable th) {
                        VN.JXf("IPMiBroadcastReceiver", th.getMessage());
                    }
                }
            });
        }
    }
}
