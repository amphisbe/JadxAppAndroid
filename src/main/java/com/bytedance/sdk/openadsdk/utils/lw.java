package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.core.act.AdActAction;
import com.ss.ttm.player.C;
import java.util.HashMap;
import o.g;
import o.l;
import o.m;
import o.r;

/* JADX INFO: loaded from: classes2.dex */
public class lw {
    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.GEA.ZAy.ed ed(String str, int i7, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVar = new com.bytedance.sdk.openadsdk.GEA.ZAy.ed();
        edVar.ZAy(str);
        edVar.ZAy(hjq);
        edVar.ed(pOH.ZAy(hjq));
        edVar.ZAy(i7);
        edVar.ZAy(false);
        edVar.ed(hjq.Ds());
        return edVar;
    }

    public static boolean ZAy(Context context, final String str, final com.bytedance.sdk.openadsdk.core.model.hjQ hjq, final String str2) {
        if (context instanceof Activity) {
            if (!ZAy((Activity) context)) {
                context = null;
            }
        } else {
            Activity activityEd = com.bytedance.sdk.openadsdk.core.GEA.ZAy().ys().ed();
            if (activityEd != null && ZAy(activityEd)) {
                context = activityEd;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.uLe.ZAy();
        }
        if (context == null) {
            return false;
        }
        final String strZAy = pOH.ZAy(hjq);
        if (!com.bytedance.sdk.component.utils.YF.ZAy(str)) {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(ed(str2, 5, hjq));
            return false;
        }
        final String strEd = com.bytedance.sdk.openadsdk.core.model.hjQ.ed(context, hjq);
        if (!TextUtils.isEmpty(strEd)) {
            try {
                final l lVar = new l();
                lVar.f35246a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", false);
                lVar.b(2);
                final Context context2 = context;
                new AdActAction(context, hjq, str2, str).ZAy(new AdActAction.BindCustomTabsServiceCallback() { // from class: com.bytedance.sdk.openadsdk.utils.lw.1
                    @Override // com.bytedance.sdk.openadsdk.core.act.AdActAction.BindCustomTabsServiceCallback
                    public void onBindFail(int i7, String str3) {
                        com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVarEd = lw.ed(str2, i7, hjq);
                        edVarEd.JXf(str3);
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(edVarEd);
                        lw.ed(context2, str, hjq, str2, strZAy);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.act.AdActAction.BindCustomTabsServiceCallback
                    public void onBindSuccess(r rVar) {
                        if (rVar != null) {
                            try {
                                l lVar2 = lVar;
                                lVar2.getClass();
                                String packageName = rVar.f35264d.getPackageName();
                                Intent intent = lVar2.f35246a;
                                intent.setPackage(packageName);
                                g gVar = rVar.f35263c;
                                Bundle bundle = new Bundle();
                                bundle.putBinder("android.support.customtabs.extra.SESSION", gVar);
                                intent.putExtras(bundle);
                            } catch (Throwable th) {
                                String message = th.getMessage();
                                com.bytedance.sdk.component.utils.VN.JXf("OpenUtils", message);
                                com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVarEd = lw.ed(str2, 13, hjq);
                                edVarEd.JXf(message);
                                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(edVarEd);
                                lw.ed(context2, str, hjq, str2, strZAy);
                                return;
                            }
                        }
                        m mVarA = lVar.a();
                        if (!(context2 instanceof Activity)) {
                            mVarA.f35253a.addFlags(C.ENCODING_PCM_MU_LAW);
                        }
                        com.bytedance.sdk.openadsdk.core.act.JXf.ZAy(context2, strEd, mVarA, Uri.parse(str));
                        Context context3 = context2;
                        if (context3 instanceof TTBaseActivity) {
                            ((TTBaseActivity) context3).JXf(true);
                        }
                        com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVarEd2 = lw.ed(str2, 100, hjq);
                        edVarEd2.ZAy(true);
                        edVarEd2.ed(8);
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(edVarEd2);
                    }
                });
                return true;
            } catch (Throwable th) {
                String message = th.getMessage();
                com.bytedance.sdk.component.utils.VN.JXf("OpenUtils", message);
                com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVarEd = ed(str2, 12, hjq);
                edVarEd.JXf(message);
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(edVarEd);
                return ed(context, str, hjq, str2, strZAy);
            }
        }
        return ed(context, str, hjq, str2, strZAy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ed(Context context, String str, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(str));
            if (!(context instanceof Activity)) {
                intent.addFlags(C.ENCODING_PCM_MU_LAW);
            }
            try {
                context.startActivity(intent);
                com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVarEd = ed(str2, 100, hjq);
                edVarEd.ZAy(true);
                edVarEd.ed(2);
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(edVarEd);
                return true;
            } catch (Throwable th) {
                String message = th.getMessage();
                com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVarEd2 = ed(str2, 7, hjq);
                edVarEd2.JXf(message);
                edVarEd2.ed(2);
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(edVarEd2);
                return false;
            }
        } catch (Throwable th2) {
            String message2 = th2.getMessage();
            com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVarEd3 = ed(str2, 6, hjq);
            edVarEd3.JXf(message2);
            edVarEd3.ed(2);
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(edVarEd3);
            return false;
        }
    }

    public static boolean ZAy(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static boolean ZAy(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    public static boolean ed(Context context, String str, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str2) {
        if (context instanceof Activity) {
            if (!ZAy((Activity) context)) {
                context = null;
            }
        } else {
            Activity activityEd = com.bytedance.sdk.openadsdk.core.GEA.ZAy().ys().ed();
            if (activityEd != null && ZAy(activityEd)) {
                context = activityEd;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.uLe.ZAy();
        }
        Context context2 = context;
        if (context2 == null || !ZAy(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        HashMap mapQ = N.q("deeplink_url", str);
        mapQ.put("jsb_deeplink", 1);
        if (com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.JXf.ZAy()) {
            return com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.JXf.ZAy(context2, str, hjq, pOH.ed(hjq), mapQ, true);
        }
        try {
            if (!(context2 instanceof Activity)) {
                intent.addFlags(C.ENCODING_PCM_MU_LAW);
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, str2, "open_url_app", mapQ);
            context2.startActivity(intent);
            com.bytedance.sdk.openadsdk.pc.TH.ZAy().ZAy(mapQ).ZAy(hjq, str2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
