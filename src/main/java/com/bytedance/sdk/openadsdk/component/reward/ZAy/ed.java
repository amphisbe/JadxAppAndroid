package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uH;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static final SparseArray<WeakReference<hjQ>> ZAy = new SparseArray<>();

    public static void ZAy(ZAy zAy, Intent intent, Bundle bundle) {
        ZAy(intent, zAy);
        ZAy(bundle, zAy);
    }

    public static hjQ ZAy(Intent intent, Bundle bundle, com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar) {
        if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            com.bytedance.sdk.openadsdk.core.model.ZAy zAyEd = uH.ZAy().ed(uH.ZAy(intent));
            hjqPar = zAyEd != null ? zAyEd.par() : null;
            if (edVar != null) {
                edVar.ZAy(bundle);
            }
            uH.ZAy().ys();
        } else if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_AD_INFO);
                if (stringExtra != null) {
                    hjqPar = com.bytedance.sdk.openadsdk.core.model.ZAy.ed(new JSONObject(stringExtra)).par();
                }
            } catch (Exception e2) {
                VN.ZAy("TTAD.RFDM", "", e2);
            }
        }
        if (bundle != null) {
            try {
                WeakReference<hjQ> weakReference = ZAy.get(bundle.getInt("meta_tmp"));
                if (weakReference != null) {
                    hjqPar = weakReference.get();
                }
            } catch (Throwable th) {
                VN.ZAy("TTAD.RFDM", "", th);
            }
        }
        if (hjqPar != null) {
            hjqPar.ZAy(hjqPar.qld(), 7);
        }
        return hjqPar;
    }

    public static void ZAy(Intent intent, ZAy zAy) {
        if (intent == null) {
            return;
        }
        zAy.hjQ.JXf(intent.getBooleanExtra("video_is_cached", false));
        zAy.Zv = intent.getStringExtra("multi_process_listener_key");
        zAy.Zei = intent.getIntExtra("orientation_angle", 0) == 3;
    }

    public static void ZAy(Bundle bundle, ZAy zAy) {
        if (bundle == null) {
            return;
        }
        zAy.Zv = bundle.getString("multi_process_listener_key");
        zAy.hjQ.JXf(bundle.getBoolean("video_is_cached", false));
        zAy.yZ = bundle.getBoolean("is_mute");
        if (bundle.getLong("video_current") > 0) {
            zAy.hjQ.ed(bundle.getLong("video_current", 0L));
        }
        zAy.ZAy(bundle.getBoolean("has_show_skip_btn"));
    }

    public static void ZAy(ZAy zAy, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            hjQ hjq = zAy.ed;
            ZAy.append(hjq.hashCode(), new WeakReference<>(hjq));
            bundle.putInt("meta_tmp", hjq.hashCode());
            bundle.putString("multi_process_listener_key", zAy.Zv);
            bundle.putBoolean("video_is_cached", zAy.hjQ.gp());
            bundle.putLong("video_current", zAy.hjQ.QgL());
            bundle.putBoolean("is_mute", zAy.yZ);
            bundle.putBoolean("has_show_skip_btn", zAy.gon);
        } catch (Throwable th) {
            VN.ZAy("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    public static void ZAy(hjQ hjq, Intent intent, Bundle bundle) {
        if (bundle == null || hjq == null) {
            return;
        }
        try {
            ZAy.append(hjq.hashCode(), new WeakReference<>(hjq));
            bundle.putInt("meta_tmp", hjq.hashCode());
            if (intent != null) {
                bundle.putString("multi_process_listener_key", intent.getStringExtra("multi_process_listener_key"));
                bundle.putBoolean("video_is_cached", intent.getBooleanExtra("video_is_cached", false));
            }
        } catch (Throwable th) {
            VN.ZAy("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void ZAy(android.content.Intent r2, android.app.Activity r3, boolean r4, com.bytedance.sdk.openadsdk.core.model.ZAy r5, java.lang.String r6) {
        /*
            if (r3 != 0) goto L8
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r2.addFlags(r3)
            goto L1d
        L8:
            android.view.WindowManager r3 = r3.getWindowManager()     // Catch: java.lang.Exception -> L15
            android.view.Display r3 = r3.getDefaultDisplay()     // Catch: java.lang.Exception -> L15
            int r3 = r3.getRotation()     // Catch: java.lang.Exception -> L15
            goto L1e
        L15:
            r3 = move-exception
            java.lang.String r0 = "TTAD.RFDM"
            java.lang.String r1 = ""
            com.bytedance.sdk.component.utils.VN.ZAy(r0, r1, r3)
        L1d:
            r3 = 0
        L1e:
            java.lang.String r0 = "orientation_angle"
            r2.putExtra(r0, r3)
            java.lang.String r3 = "video_is_cached"
            r2.putExtra(r3, r4)
            boolean r3 = com.bytedance.sdk.openadsdk.multipro.ed.JXf()
            if (r3 == 0) goto L44
            org.json.JSONObject r3 = r5.TH()
            if (r3 != 0) goto L35
            return
        L35:
            java.lang.String r4 = "multi_process_ad_info"
            java.lang.String r3 = r3.toString()
            r2.putExtra(r4, r3)
            java.lang.String r3 = "multi_process_listener_key"
            r2.putExtra(r3, r6)
            return
        L44:
            com.bytedance.sdk.openadsdk.core.uH r3 = com.bytedance.sdk.openadsdk.core.uH.ZAy()
            r3.ys()
            com.bytedance.sdk.openadsdk.core.uH r3 = com.bytedance.sdk.openadsdk.core.uH.ZAy()
            int r3 = r3.ZAy(r5)
            java.lang.String r4 = "meta_index"
            r2.putExtra(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.ZAy.ed.ZAy(android.content.Intent, android.app.Activity, boolean, com.bytedance.sdk.openadsdk.core.model.ZAy, java.lang.String):void");
    }
}
