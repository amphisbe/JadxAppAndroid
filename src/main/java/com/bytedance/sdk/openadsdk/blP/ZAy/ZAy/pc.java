package com.bytedance.sdk.openadsdk.blP.ZAy.ZAy;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.SEt;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.model.uH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.pc.TH;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.ss.ttm.player.C;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc implements HFI {
    protected String ZAy;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected int f18380pc;
    private final WeakReference<Context> ys;
    protected boolean ed = false;
    protected final AtomicBoolean JXf = new AtomicBoolean(false);
    private boolean HFI = false;

    public pc(Context context, String str) {
        this.ys = new WeakReference<>(context);
        this.ZAy = str;
        "====tag===".concat(String.valueOf(str));
        if (uLe.ZAy() == null) {
            uLe.ed(context);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI
    public void JXf(hjQ hjq) {
        if (ZAy() == null) {
            return;
        }
        if (ed(hjq)) {
            this.JXf.set(true);
            hjq.ys(true);
            return;
        }
        if (ZAy(hjq)) {
            hjq.ys(true);
            return;
        }
        if (ZAy(hjq, false)) {
            return;
        }
        if (pc(hjq)) {
            hjq.ys(true);
        } else {
            if (hjq.VR() != null || hjq.qOE() == null) {
                return;
            }
            SEt.ZAy(ZAy(), hjq.qOE(), hjq, pOH.ZAy(this.ZAy), this.ZAy, true);
            hjq.ys(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI
    public boolean ZAy(hjQ hjq) {
        return false;
    }

    public boolean ed(hjQ hjq) {
        com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, this.ZAy, 1, null);
        if (hjq.UK() == null) {
            com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, this.ZAy, -1, null);
            return false;
        }
        String strZAy = hjq.UK().ZAy();
        if (TextUtils.isEmpty(strZAy)) {
            com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, this.ZAy, -2, hjq.UK().pc());
        } else {
            Uri uri = Uri.parse(strZAy);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            pOH.ed edVarZAy = pOH.ZAy(ZAy(), intent);
            if (edVarZAy.ed > 0) {
                if (!(ZAy() instanceof Activity)) {
                    intent.addFlags(C.ENCODING_PCM_MU_LAW);
                }
                try {
                    HashMap map = new HashMap();
                    ZAy(hjq, map);
                    map.put("matched_count", Integer.valueOf(edVarZAy.ed));
                    map.put("url", strZAy);
                    ComponentName componentName = edVarZAy.ZAy;
                    if (componentName != null) {
                        intent.setComponent(componentName);
                    }
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, this.ZAy, "open_url_app", map);
                    ZAy().startActivity(intent);
                    TH.ZAy().ZAy(map).ZAy(hjq, this.ZAy);
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy("dp_start_act_success", hjq, this.ZAy, map);
                    return true;
                } catch (Throwable th) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("exception", th.getMessage());
                        jSONObject.put("intent", intent.toString());
                        jSONObject.put("can_query_install", 1);
                    } catch (Exception unused) {
                    }
                    com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, this.ZAy, -4, jSONObject);
                }
            } else {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("intent", intent.toString());
                    jSONObject2.put("can_query_install", 1);
                } catch (Exception unused2) {
                }
                com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, this.ZAy, -3, jSONObject2);
            }
        }
        if (this.ed && !this.JXf.get()) {
            return false;
        }
        this.ed = true;
        Map<String, Object> map2 = new HashMap<>();
        ZAy(hjq, map2);
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, this.ZAy, "open_fallback_url", map2);
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI
    public boolean pc(hjQ hjq) {
        if (hjq == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.HFI hfiVR = hjq.VR();
        this.JXf.set(true);
        return hfiVR != null && ZAy(ZAy(), hjq, hfiVR.ZAy(), hfiVR.JXf());
    }

    @Override // com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI
    public void ZAy(boolean z3) {
        this.HFI = z3;
    }

    @Override // com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI
    public void ZAy(int i7) {
        this.f18380pc = i7;
    }

    public boolean ZAy(Context context, hjQ hjq, String str, String str2) {
        return ZAy(context, str, str2, this.ZAy, hjq);
    }

    public static boolean ZAy(Context context, String str, String str2, String str3, hjQ hjq) {
        if (JXf.ZAy()) {
            return ys.ZAy(context, str, str2, str3, hjq);
        }
        if (!TextUtils.isEmpty(str3) && str3.contains("_landingpage")) {
            str3 = str3.replace("_landingpage", "");
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(C.ENCODING_PCM_MU_LAW);
                context.startActivity(intent);
                com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, str3, "store_open", (JSONObject) null);
                com.bytedance.sdk.openadsdk.utils.ys.ZAy(hjq);
                return true;
            } catch (Throwable unused) {
            }
        }
        if (context != null && str2 != null && !TextUtils.isEmpty(str2)) {
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                Uri uri = Uri.parse("market://details?id=".concat(str2));
                intent2.setData(uri);
                Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent2, 65536).iterator();
                while (it.hasNext()) {
                    if (it.next().activityInfo.packageName.equals("com.android.vending") && context.getPackageManager().getLaunchIntentForPackage("com.android.vending") != null) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        intent3.setData(uri);
                        intent3.setPackage("com.android.vending");
                        if (!(context instanceof Activity)) {
                            intent3.setFlags(C.ENCODING_PCM_MU_LAW);
                        }
                        context.startActivity(intent3);
                        com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, str3, "store_open", (JSONObject) null);
                        com.bytedance.sdk.openadsdk.utils.ys.ZAy(hjq);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                ApmHelper.reportCustomError("gotoGooglePlayByPackageNameAndUrl error", "gotoGooglePlay", th);
            }
        }
        return false;
    }

    public Context ZAy() {
        WeakReference<Context> weakReference = this.ys;
        return (weakReference == null || weakReference.get() == null) ? uLe.ZAy() : this.ys.get();
    }

    private void ZAy(hjQ hjq, Map<String, Object> map) {
        if (hjq != null && hjq.vi() == 0) {
            map.put("auto_click", Boolean.valueOf(!hjq.bzE()));
        }
        if (hjq != null && hjq.vi() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.f18380pc >= 11));
        }
        map.put("can_query_install", 1);
    }

    public boolean ZAy(hjQ hjq, boolean z3) {
        IPMiBroadcastReceiver iPMiBroadcastReceiverZAy;
        if (hjq != null) {
            try {
                uH uHVarBGt = hjq.bGt();
                if (uHVarBGt != null && !TextUtils.isEmpty(uHVarBGt.JEb())) {
                    if (uHVarBGt.qQ() && hjq.VR() != null && !TextUtils.isEmpty(hjq.VR().JXf()) && (iPMiBroadcastReceiverZAy = IPMiBroadcastReceiver.ZAy(ZAy())) != null) {
                        iPMiBroadcastReceiverZAy.ZAy(hjq.VR().JXf(), hjq);
                    }
                    final boolean zZAy = ed.ZAy(ZAy(), uHVarBGt.JEb(), hjq);
                    Dvk.ed(new CjQ("task_oem_store") { // from class: com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.pc.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (zZAy) {
                                JEb.ZAy("oem_store", "1");
                            } else {
                                JEb.ZAy("oem_store", PerfUtils.RANDOM_ID);
                            }
                        }
                    });
                    return zZAy;
                }
            } catch (Throwable th) {
                VN.JXf("GPDownLoader", th.getMessage());
            }
        }
        return false;
    }
}
