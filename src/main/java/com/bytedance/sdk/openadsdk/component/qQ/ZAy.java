package com.bytedance.sdk.openadsdk.component.qQ;

import android.content.Context;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.qQ;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.HFI;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.multipro.ed;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static File ZAy(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(CacheDirFactory.getICacheDir(0).ed());
        return new File(e.i(sb2, File.separator, str));
    }

    public static File ed(String str) {
        return ZAy(uLe.ZAy(), HFI.ZAy(uLe.ZAy()).ed(), str);
    }

    public static File ZAy(Context context, String str, String str2) {
        return qQ.ZAy(context, ed.JXf(), str, str2);
    }

    public static void ZAy(File file) {
        if (file == null) {
            return;
        }
        try {
            qQ.ed(file);
        } catch (Throwable unused) {
        }
    }

    public static void ZAy(Context context) {
        try {
            HFI.ZAy(context).ZAy();
        } catch (Throwable unused) {
        }
    }

    public static String ZAy() {
        return qQ.ZAy(uLe.ZAy(), ed.JXf(), HFI.ZAy(uLe.ZAy()).ed()).getAbsolutePath();
    }

    public static void ZAy(JSONObject jSONObject, int i7, boolean z3) {
        try {
            String strCjQ = JEb.ed().CjQ();
            int iJEb = JEb.ed().JEb();
            JSONObject jSONObject2 = jSONObject.getJSONObject("creative");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(TTVideoEngineInterface.PLAY_API_KEY_APPNAME, strCjQ);
            if (!z3) {
                jSONObject3.put("app_icon_id", "@".concat(String.valueOf(iJEb)));
            } else if (JEb.ed().JEb() != 0) {
                jSONObject3.put("app_icon_id", "local://pag_open_icon_id");
            }
            jSONObject2.put("open_app_info", jSONObject3);
            if (jSONObject2.optJSONObject("video") == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", uLe.pc().lw(String.valueOf(i7)));
                jSONObject2.put("video", jSONObject4);
            }
        } catch (Exception e2) {
            VN.JXf("TTAppOpenUtils", e2.getMessage());
        }
    }

    public static int ZAy(hjQ hjq, int i7) {
        return i7 - hjq.sV();
    }
}
