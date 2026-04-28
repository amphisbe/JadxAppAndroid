package com.bytedance.sdk.openadsdk.api.init;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.ZAy.ed.ed;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.common.ys;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.JXf;
import com.bytedance.sdk.openadsdk.core.QgL;
import com.bytedance.sdk.openadsdk.core.act.ZAy;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.multipro.pc.pc;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.ms;
import com.bytedance.sdk.openadsdk.utils.zJF;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PAGInitHelper {
    public static final List<PAGSdk.PAGInitCallback> CALLBACK_LIST = new ArrayList();
    public static float animationScale = 1.0f;

    private static void ZAy() {
        JXf.ZAy().ZAy("uuid", zJF.ZAy());
    }

    public static void initAPM() {
        if (ys.ZAy()) {
            return;
        }
        try {
            String strPc = JEb.ed().pc();
            if (TextUtils.isEmpty(strPc)) {
                return;
            }
            ApmHelper.initApm(uLe.ZAy(), new PAGConfig.Builder().appId(strPc).build());
        } catch (Exception unused) {
        }
    }

    public static void initAnimationScale(Context context) {
        try {
            float f5 = Settings.System.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            animationScale = f5;
            if (f5 <= 0.0f) {
                animationScale = 1.0f;
            }
        } catch (Throwable unused) {
            animationScale = 1.0f;
        }
    }

    public static void initMemoryData() {
        uLe.pc();
        pc.ZAy("ttopenadsdk", "a", 0);
        pc.ZAy("sp_global_file", "a", 0);
        pc.ZAy("sp_global_privacy", "a", 0);
        pc.ZAy("sp_global_app_id", "a", 0);
        pc.ZAy("sp_global_icon_id", "a", 0);
        pc.ZAy("tpl_fetch_model", "a", 0);
        pc.ZAy("tt_sp", "a", 0);
        pc.ZAy("tt_sdk_event_net_ad", "a", 0);
        pc.ZAy("tt_sdk_event_net_state", "a", 0);
        pc.ZAy("tt_sdk_event_net_trail", "a", 0);
        pc.ZAy("tt_sdk_event_db_ad", "a", 0);
        pc.ZAy("tt_sdk_event_db_state", "a", 0);
        pc.ZAy("tt_sdk_event_db_trail", "a", 0);
        pc.ZAy("pag_sp_bad_par", KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID);
        pc.ZAy("pag_sp_bad_par", "gaid");
    }

    public static void maybeAsyncInitTask(Context context) {
        ZAy.ZAy(context);
        ms.ZAy();
        DZJ.ZAy(context);
        ZAy();
        uLe.ys();
        String strZAy = QgL.ZAy(context);
        com.bytedance.sdk.openadsdk.core.JEb.JXf.ed(strZAy);
        com.bytedance.sdk.openadsdk.pc.ZAy.pc.ZAy(strZAy, true);
        ed.ZAy();
        com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ed();
        initAnimationScale(context);
    }
}
