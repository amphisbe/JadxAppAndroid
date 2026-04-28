package com.bytedance.sdk.openadsdk.blP.ZAy.ZAy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.GEA;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.SEt;
import com.bytedance.sdk.openadsdk.core.model.TH;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.model.uH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.lw;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.ss.ttm.player.C;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys implements HFI {
    public static Boolean ZAy;
    protected int JXf;
    protected String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final WeakReference<Context> f18381pc;

    public ys(Context context, String str) {
        this.f18381pc = new WeakReference<>(context);
        this.ed = str;
        "====tag===".concat(String.valueOf(str));
        if (uLe.ZAy() == null) {
            uLe.ed(context);
        }
    }

    private static boolean ed() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI
    public void JXf(hjQ hjq) {
        if (ZAy() == null || hjq == null) {
            return;
        }
        if (ed(hjq)) {
            hjq.ys(true);
            com.bytedance.sdk.openadsdk.utils.ys.ZAy(hjq);
            return;
        }
        if (ZAy(hjq)) {
            hjq.ys(true);
            com.bytedance.sdk.openadsdk.utils.ys.ZAy(hjq);
            return;
        }
        if (ZAy(hjq, false)) {
            com.bytedance.sdk.openadsdk.utils.ys.ZAy(hjq);
            return;
        }
        if (pc(hjq)) {
            hjq.ys(true);
            com.bytedance.sdk.openadsdk.utils.ys.ZAy(hjq);
        } else {
            if (hjq.VR() != null || hjq.qOE() == null) {
                return;
            }
            SEt.ZAy(ZAy(), hjq.qOE(), hjq, pOH.ZAy(this.ed), this.ed, true);
            hjq.ys(true);
            com.bytedance.sdk.openadsdk.utils.ys.ZAy(hjq);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI
    public void ZAy(boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI
    public boolean pc(hjQ hjq) {
        com.bytedance.sdk.openadsdk.core.model.HFI hfiVR;
        if (hjq == null || (hfiVR = hjq.VR()) == null) {
            return false;
        }
        return ZAy(ZAy(), hjq, hfiVR.ZAy(), hfiVR.JXf());
    }

    public static boolean ZAy(Context context, String str, String str2, String str3, hjQ hjq) {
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

    public boolean ed(hjQ hjq) {
        com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, this.ed, 1, null);
        TH thUK = hjq.UK();
        if (thUK == null) {
            com.bytedance.sdk.openadsdk.core.pc.ZAy(hjq, this.ed, -1, null);
            return false;
        }
        HashMap map = new HashMap();
        ZAy(hjq, map);
        if (JXf.ZAy(ZAy(), thUK.ZAy(), hjq, pOH.ed(hjq), map, true)) {
            return true;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, this.ed, "open_fallback_url", map);
        return false;
    }

    public static boolean ed(hjQ hjq, Context context, boolean z3) {
        String strJXf;
        IPMiBroadcastReceiver iPMiBroadcastReceiverZAy;
        if (hjq != null && context != null) {
            try {
                uH uHVarBGt = hjq.bGt();
                if (uHVarBGt != null && !TextUtils.isEmpty(uHVarBGt.JEb())) {
                    if (uHVarBGt.CjQ() && ZAy(hjq, context, z3)) {
                        return true;
                    }
                    if (uHVarBGt.qQ()) {
                        if (hjq.TH() == 1) {
                            strJXf = uHVarBGt.ZAy();
                        } else {
                            strJXf = (hjq.VR() == null || TextUtils.isEmpty(hjq.VR().JXf())) ? null : hjq.VR().JXf();
                        }
                        if (!TextUtils.isEmpty(strJXf) && (iPMiBroadcastReceiverZAy = IPMiBroadcastReceiver.ZAy(context)) != null) {
                            iPMiBroadcastReceiverZAy.ZAy(strJXf, hjq);
                        }
                    }
                    final boolean zZAy = JXf.ZAy(context, uHVarBGt.JEb(), hjq, pOH.ed(hjq), ZAy(hjq, z3, uHVarBGt), true);
                    Dvk.ed(new CjQ("task_oem_store") { // from class: com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.ys.1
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

    public static boolean ZAy(hjQ hjq, String str, Context context, String str2, Map<String, Object> map) {
        Intent intentZAy;
        if (hjq != null && hjq.Qy() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (intentZAy = pOH.ZAy(context, str)) == null) {
                return false;
            }
            intentZAy.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                intentZAy.addFlags(C.ENCODING_PCM_MU_LAW);
            }
            context.startActivity(intentZAy);
            if (map == null) {
                map = new HashMap<>();
            }
            if (hjq != null && hjq.vi() == 0) {
                map.put("auto_click", Boolean.valueOf(!hjq.bzE()));
            }
            map.put("can_query_install", Integer.valueOf(ed() ? 1 : 0));
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI
    public void ZAy(int i7) {
        this.JXf = i7;
    }

    public boolean ZAy(Context context, hjQ hjq, String str, String str2) {
        return ZAy(context, str, str2, this.ed, hjq);
    }

    public Context ZAy() {
        WeakReference<Context> weakReference = this.f18381pc;
        return (weakReference == null || weakReference.get() == null) ? uLe.ZAy() : this.f18381pc.get();
    }

    private void ZAy(hjQ hjq, Map<String, Object> map) {
        if (hjq != null && hjq.vi() == 0) {
            map.put("auto_click", Boolean.valueOf(!hjq.bzE()));
        }
        if (hjq != null && hjq.vi() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.JXf >= 11));
        }
        map.put("can_query_install", Integer.valueOf(ed() ? 1 : 0));
    }

    @Override // com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI
    public boolean ZAy(hjQ hjq) {
        com.bytedance.sdk.openadsdk.core.model.HFI hfiVR;
        if (hjq == null || (hfiVR = hjq.VR()) == null || hjq.Qy() == 0) {
            return false;
        }
        String strJXf = hfiVR.JXf();
        if (TextUtils.isEmpty(strJXf)) {
            return false;
        }
        return ZAy(hjq, strJXf, ZAy(), this.ed, new HashMap());
    }

    public boolean ZAy(hjQ hjq, boolean z3) {
        return ed(hjq, ZAy(), z3);
    }

    private static void ZAy(JSONObject jSONObject, JSONObject jSONObject2, hjQ hjq, String str, int i7) {
        try {
            jSONObject.put(NotificationCompat.CATEGORY_STATUS, i7);
            jSONObject2.put("pag_json_data", jSONObject.toString());
            com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, str, "gp_mini_card_status", jSONObject2);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static boolean ZAy(hjQ hjq, Context context, boolean z3) {
        if (hjq != null && hjq.bGt() != null && hjq.bGt().CjQ() && !TextUtils.isEmpty(hjq.bGt().JEb()) && context != null) {
            try {
                uH uHVarBGt = hjq.bGt();
                String strZAy = pOH.ZAy(hjq);
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectCMH = uHVarBGt.cMH();
                jSONObjectCMH.put("from_web", z3 ? 1 : 0);
                jSONObjectCMH.put("is_w2a", hjq.TH());
                jSONObjectCMH.put(NotificationCompat.CATEGORY_STATUS, 0);
                jSONObject.put("pag_json_data", jSONObjectCMH.toString());
                com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, strZAy, "gp_mini_card_status", jSONObject);
                Intent intentZAy = ZAy(context, uHVarBGt);
                if (intentZAy == null) {
                    ZAy(jSONObjectCMH, jSONObject, hjq, strZAy, -2);
                    return false;
                }
                if (context instanceof Activity) {
                    if (!lw.ZAy((Activity) context)) {
                        context = null;
                    }
                } else {
                    Activity activityEd = GEA.ZAy().ys().ed();
                    if (activityEd != null && lw.ZAy(activityEd)) {
                        context = activityEd;
                    }
                }
                if (!(context instanceof Activity)) {
                    ZAy(jSONObjectCMH, jSONObject, hjq, strZAy, -5);
                    return false;
                }
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && intentZAy.resolveActivity(packageManager) != null) {
                    try {
                        ((Activity) context).startActivityForResult(intentZAy, 0);
                        ZAy(jSONObjectCMH, jSONObject, hjq, strZAy, 1);
                        return true;
                    } catch (Throwable unused) {
                        ZAy(jSONObjectCMH, jSONObject, hjq, strZAy, -3);
                        return false;
                    }
                }
                ZAy(jSONObjectCMH, jSONObject, hjq, strZAy, -4);
                return false;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return false;
    }

    private static Intent ZAy(Context context, uH uHVar) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            String strPc = uHVar.pc();
            if (!TextUtils.isEmpty(strPc)) {
                intent.setPackage(strPc);
            } else {
                intent.setPackage("com.android.vending");
            }
            intent.setData(Uri.parse(uHVar.JEb()));
            boolean z3 = true;
            if (uHVar.ed() != 1) {
                z3 = false;
            }
            intent.putExtra("overlay", z3);
            if (TextUtils.isEmpty(uHVar.JXf())) {
                intent.putExtra("callerId", context.getPackageName());
            } else {
                intent.putExtra("callerId", uHVar.JXf());
            }
            uHVar.ZAy(intent);
            return intent;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    private static Map<String, Object> ZAy(hjQ hjq, boolean z3, uH uHVar) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("oem_vendor_type", uHVar.HFI());
            jSONObject.put("from_web", z3 ? 1 : 0);
            jSONObject.put("is_w2a", hjq.TH());
            map.put("pag_json_data", jSONObject.toString());
        } catch (Throwable unused) {
        }
        return map;
    }

    public static boolean ZAy(String str, hjQ hjq) {
        String queryParameter;
        if (str != null && !str.isEmpty()) {
            try {
                Uri uri = Uri.parse(str);
                String scheme = uri.getScheme();
                String host = uri.getHost();
                if ("market".equals(scheme) && "details".equals(host)) {
                    return true;
                }
                if ((!"http".equals(scheme) && !"https".equals(scheme)) || (!"play.google.com".equals(host) && !"market.android.com".equals(host))) {
                    if ("market".equals(scheme) && "webstoreredirect".equals(host) && (queryParameter = uri.getQueryParameter(VideoThumbInfo.KEY_URI)) != null) {
                        return ZAy(queryParameter, hjq);
                    }
                }
                return true;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return false;
    }

    public static boolean ZAy(hjQ hjq, String str) {
        if (hjq == null || hjq.bGt() == null) {
            return false;
        }
        String strYs = hjq.bGt().ys();
        if (TextUtils.isEmpty(strYs)) {
            return false;
        }
        return Pattern.compile(strYs).matcher(str).matches();
    }
}
