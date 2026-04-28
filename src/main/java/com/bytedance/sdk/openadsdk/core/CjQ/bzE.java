package com.bytedance.sdk.openadsdk.core.CjQ;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.gp;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.kuaishou.weapon.p0.bg;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import m.AbstractC3879d;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class bzE {
    /* JADX INFO: Access modifiers changed from: private */
    public static void JXf(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            String strOptString = jSONArray.optString(i7);
            if (!TextUtils.isEmpty(strOptString)) {
                String strZAy = com.bytedance.sdk.openadsdk.core.cMH.JXf.ZAy(strOptString, str);
                File fileZAy = ZAy(strZAy);
                if (fileZAy != null && fileZAy.exists() && fileZAy.length() > 0) {
                    return;
                } else {
                    JXf(strZAy);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pc(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            String strOptString = jSONArray.optString(i7);
            if (!TextUtils.isEmpty(strOptString)) {
                String strZAy = com.bytedance.sdk.openadsdk.core.cMH.JXf.ZAy(strOptString, str);
                File fileZAy = ZAy(strZAy);
                if (fileZAy != null && fileZAy.exists() && fileZAy.length() > 0) {
                    return;
                } else {
                    JXf(strZAy);
                }
            }
        }
    }

    public static void ZAy(final com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        Dvk.ed(new com.bytedance.sdk.component.CjQ.CjQ("preloadStaticRes") { // from class: com.bytedance.sdk.openadsdk.core.CjQ.bzE.1
            @Override // java.lang.Runnable
            public void run() {
                gp gpVarDE;
                gp.ZAy zAyHFI;
                com.bytedance.sdk.openadsdk.core.model.hjQ hjq2 = hjq;
                if (hjq2 == null || (gpVarDE = hjq2.DE()) == null || (zAyHFI = gpVarDE.HFI()) == null) {
                    return;
                }
                String strTh = com.bytedance.sdk.openadsdk.core.settings.TH.JA().th();
                bzE.ZAy(hjq, zAyHFI.ZAy(), strTh);
                bzE.JXf(zAyHFI.ed(), strTh);
                bzE.pc(zAyHFI.JXf(), strTh);
            }
        });
    }

    public static boolean ed(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        gp gpVarDE;
        return (hjq == null || (gpVarDE = hjq.DE()) == null || gpVarDE.HFI() == null) ? false : true;
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            String strOptString = jSONArray.optString(i7);
            if (!TextUtils.isEmpty(strOptString)) {
                String strZAy = com.bytedance.sdk.openadsdk.core.cMH.JXf.ZAy(strOptString, str);
                String strZAy2 = com.bytedance.sdk.component.utils.ys.ZAy(strZAy);
                InputStream inputStreamZAy = com.bytedance.sdk.openadsdk.JEb.pc.ZAy(strZAy, strZAy2);
                if (inputStreamZAy != null) {
                    try {
                        inputStreamZAy.close();
                    } catch (IOException unused) {
                    }
                } else {
                    com.bytedance.sdk.openadsdk.JEb.pc.ZAy(strZAy).JXf(1).ZAy(strZAy2).ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(hjq, strZAy, new com.bytedance.sdk.component.ys.NJ() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.bzE.2
                        @Override // com.bytedance.sdk.component.ys.NJ
                        public void ZAy(int i9, String str2, Throwable th) {
                        }

                        @Override // com.bytedance.sdk.component.ys.NJ
                        public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
                            parVar.ZAy();
                        }
                    }), 4);
                }
            }
        }
    }

    public static InputStream ed(String str) {
        File fileZAy = ZAy(str);
        if (fileZAy != null && fileZAy.exists() && fileZAy.length() > 0) {
            try {
                return new FileInputStream(fileZAy);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.JXf("ExpressStaticResPreload", th.getMessage());
            }
        }
        return null;
    }

    private static void JXf(String str) {
        File fileZAy = ZAy(str);
        if (fileZAy == null) {
            return;
        }
        File file = new File(fileZAy + bg.k);
        com.bytedance.sdk.component.qQ.ed.ZAy zAyPc = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().pc();
        zAyPc.ZAy(8);
        zAyPc.ZAy("preloadStaticRes");
        zAyPc.ed(str);
        zAyPc.ZAy(fileZAy.getParent(), fileZAy.getName());
        com.bytedance.sdk.component.qQ.ed edVarZAy = zAyPc.ZAy();
        if (edVarZAy != null && edVarZAy.HFI() && edVarZAy.ys() != null && edVarZAy.ys().exists()) {
            com.bytedance.sdk.component.utils.VN.ZAy("ExpressStaticResPreload", "downloadFile: success url=".concat(String.valueOf(str)));
            return;
        }
        if (fileZAy.exists()) {
            try {
                fileZAy.delete();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.JXf("ExpressStaticResPreload", th.getMessage());
            }
        }
        if (file.exists()) {
            try {
                file.delete();
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.VN.JXf("ExpressStaticResPreload", th2.getMessage());
            }
        }
    }

    public static File ZAy(String str) {
        String strM;
        String strZAy = com.bytedance.sdk.component.utils.ys.ZAy(str);
        if (strZAy == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            strM = AbstractC3879d.m(name, "/express_static_res/");
        } else {
            strM = AbstractC3879d.m(name, "/express_static_res/");
        }
        return com.bytedance.sdk.component.utils.qQ.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), com.bytedance.sdk.openadsdk.multipro.ed.JXf(), strM, strZAy);
    }
}
