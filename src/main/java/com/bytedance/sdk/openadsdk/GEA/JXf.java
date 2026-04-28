package com.bytedance.sdk.openadsdk.GEA;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.GEA.ZAy.pc;
import com.bytedance.sdk.openadsdk.core.QgL;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private static volatile JXf ZAy;

    private JXf() {
    }

    private boolean JXf(pc pcVar) {
        return pcVar == null;
    }

    public static JXf ZAy() {
        if (ZAy == null) {
            synchronized (JXf.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new JXf();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public static void ed(final hjQ hjq) {
        if (pOH.ZAy(hjq) == null || TextUtils.isEmpty(hjq.HhT())) {
            return;
        }
        ZAy("download_gecko_start", false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.18
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", hjq.qOE());
                jSONObject.put("channel_name", hjq.HhT());
                return pc.ed().ZAy("download_gecko_start").ZAy(hjq.uyq()).ed(jSONObject.toString());
            }
        });
    }

    public static void pc() {
        ZAy("disk_log", false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.11
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                File file = new File(CacheDirFactory.getRootDir());
                long j = 0;
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        long jZAy = JXf.ZAy(file2);
                        j += jZAy;
                        jSONObject.put(file2.getName(), jZAy);
                    }
                }
                if (j < 524288000) {
                    return null;
                }
                return pc.ed().ZAy("disk_log").ed(jSONObject.toString());
            }
        });
    }

    public void JXf() {
        ZAy("blind_mode_status", true, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.9
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                return pc.ed().ZAy("blind_mode_status");
            }
        });
    }

    public void ed(final pc pcVar) {
        if (JXf(pcVar)) {
            return;
        }
        pcVar.ZAy("show_backup_endcard");
        uLe.ys().ZAy(new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.21
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                return pcVar;
            }
        });
    }

    public static void ZAy(final hjQ hjq) {
        if (hjq == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ZAy("bidding_receive", false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.1
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("reveice_ts", jCurrentTimeMillis);
                if (hjq.uyq() == 3) {
                    jSONObject.put("is_icon_only", hjq.zJF() ? 1 : 0);
                }
                return pc.ed().ZAy("bidding_receive").ed(jSONObject.toString());
            }
        });
    }

    public void ed(final String str) {
        ZAy("close_playable_test_tool", false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.3
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return pc.ed().ZAy("close_playable_test_tool").ed(jSONObject.toString());
            }
        });
    }

    public static void ed() {
        Dvk.JXf(new CjQ("showFailLog") { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JXf.ZAy().ZAy("show_fail_log", new JSONObject());
                } catch (Throwable th) {
                    VN.JXf("StatsLogManager", th.getMessage());
                }
            }
        });
    }

    public static void ZAy(hjQ hjq, final long j) {
        if (hjq == null) {
            return;
        }
        ZAy("bidding_load", false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.12
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j);
                return pc.ed().ZAy("bidding_load").ed(jSONObject.toString());
            }
        });
    }

    public static void ed(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                final pc pcVarEd = pc.ed().ZAy(str).ed(str2);
                uLe.ys().ZAy(new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.13
                    @Override // com.bytedance.sdk.openadsdk.GEA.ed
                    public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                        return pcVarEd;
                    }
                }, false);
            }
        } catch (Throwable th) {
            VN.JXf("StatsLogManager", th.getMessage());
        }
    }

    public static void ZAy(final String str, final com.bytedance.sdk.openadsdk.pc.ys.ed.ZAy zAy) {
        if (zAy == null) {
            return;
        }
        ZAy(str, false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.17
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObjectJXf = zAy.JXf();
                if (jSONObjectJXf == null) {
                    jSONObjectJXf = new JSONObject();
                }
                com.bytedance.sdk.openadsdk.pc.ys.ed.JXf jXfPc = zAy.pc();
                if (jXfPc != null) {
                    jXfPc.ZAy(jSONObjectJXf);
                }
                return pc.ed().ZAy(str).ZAy(zAy.ZAy().uyq()).ed(jSONObjectJXf.toString());
            }
        });
    }

    public static void ZAy(final hjQ hjq, final JSONObject jSONObject) {
        if (pOH.ZAy(hjq) == null || TextUtils.isEmpty(hjq.HhT())) {
            return;
        }
        ZAy("download_gecko_end", false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.19
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", hjq.qOE());
                jSONObject2.put("channel_name", hjq.HhT());
                jSONObject2.put("data", jSONObject);
                return pc.ed().ZAy("download_gecko_end").ZAy(hjq.uyq()).ed(jSONObject2.toString());
            }
        });
    }

    public void ZAy(final pc pcVar) {
        if (JXf(pcVar)) {
            return;
        }
        pcVar.ZAy("express_ad_render");
        uLe.ys().ZAy(new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.20
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                return pcVar;
            }
        });
    }

    public void ZAy(final String str) {
        ZAy("click_playable_test_tool", false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.2
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return pc.ed().ZAy("click_playable_test_tool").ed(jSONObject.toString());
            }
        });
    }

    public void ZAy(final String str, final int i7, final String str2) {
        ZAy("use_playable_test_tool_error", false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.4
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
                    jSONObject.put("error_message", str2);
                } catch (Throwable unused) {
                }
                return pc.ed().ZAy("use_playable_test_tool_error").ed(jSONObject.toString());
            }
        });
    }

    public void ZAy(final long j, final long j9) {
        final long j10 = j9 - j;
        ZAy("general_label", false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.5
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                int i7 = !bzE.ed.get() ? 1 : 0;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j);
                    jSONObject.put("endtime", j9);
                    jSONObject.put("start_type", i7);
                } catch (Throwable unused) {
                }
                return pc.ed().ZAy("general_label").CjQ(String.valueOf(j10)).ed(jSONObject.toString());
            }
        });
    }

    public void ZAy(final String str, final JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            return;
        }
        ZAy(str, false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.7
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                return pc.ed().ZAy(str).ed(jSONObject.toString());
            }
        });
    }

    public void ZAy(final String str, final String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        ZAy(str, false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.8
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                return pc.ed().ZAy(str).ed(str2);
            }
        });
    }

    public void ZAy(final JSONObject jSONObject) {
        if (jSONObject == null) {
            VN.ZAy("adRevenuePangle", "You must pass adRevenue json to pangle");
            return;
        }
        Object objOpt = jSONObject.opt("device_ad_mediation_platform");
        if (!(objOpt instanceof String) || TextUtils.isEmpty((String) objOpt)) {
            VN.ZAy("adRevenuePangle", "You must pass device_ad_mediation_platform to pangle");
        } else {
            VN.ZAy("adRevenuePangle", "pangle", "You successfully passed the parameters to pangle. The parameters are:", jSONObject);
            ZAy("ad_revenue", true, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.10
                @Override // com.bytedance.sdk.openadsdk.GEA.ed
                public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                    try {
                        jSONObject.put(NotificationCompat.CATEGORY_EVENT, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME);
                        jSONObject.put("uuid", QgL.JXf(uLe.ZAy()));
                        String strZAy = "";
                        try {
                            if (QgL.ZAy(uLe.ZAy()) != null) {
                                strZAy = QgL.ZAy(uLe.ZAy());
                            }
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        jSONObject.put("device_id", strZAy);
                        jSONObject.put("platform", "android");
                        jSONObject.put("partner", "PangleSDK");
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                    return pc.ed().ZAy("ad_revenue").ed(jSONObject.toString());
                }
            });
        }
    }

    public static long ZAy(File file) {
        if (file.isFile()) {
            return file.length();
        }
        long jZAy = 0;
        for (File file2 : file.listFiles()) {
            jZAy += ZAy(file2);
        }
        return jZAy;
    }

    public static void ZAy(String str, boolean z3, ed edVar) {
        ZAy(str, z3, 100, edVar);
    }

    public static void ZAy(String str, boolean z3, int i7, ed edVar) {
        int iZAy = TH.JA().ZAy(str, i7);
        if (TextUtils.isEmpty(str) || iZAy == 0 || edVar == null) {
            return;
        }
        boolean z7 = iZAy == 100;
        if (!z7) {
            z7 = ((int) ((Math.random() * 100.0d) + 1.0d)) <= iZAy;
        }
        if (z7) {
            uLe.ys().ZAy(edVar, z3);
        }
    }

    public static void ZAy(long j, long j9, final String str, final int i7) {
        if (j == 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        final long j10 = jElapsedRealtime - j;
        final long j11 = jElapsedRealtime - j9;
        final long j12 = j9 - j;
        ZAy("ad_show_cost_time", false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.14
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j10);
                jSONObject.put("renderDuration", j11);
                jSONObject.put("showToRenderDuration", j12);
                jSONObject.put(ITTVideoEngineEventSource.KEY_TAG, str);
                jSONObject.put("renderType", i7);
                return pc.ed().ZAy("ad_show_cost_time").ed(jSONObject.toString());
            }
        });
    }

    public static void ZAy(int i7, String str) {
        ZAy(i7, str, 0, (String) null);
    }

    public static void ZAy(final int i7, final String str, final int i9, final String str2) {
        ZAy("ipv6_req", false, (ed) new ed<com.bytedance.sdk.openadsdk.GEA.ZAy.JXf>() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.15
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                String str3;
                JSONObject jSONObject = new JSONObject();
                int i10 = i7;
                if (i10 == 1) {
                    str3 = "success";
                } else if (i10 == -1) {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i9);
                    jSONObject.put("error_msg", str2);
                    str3 = "fail";
                } else {
                    str3 = "start";
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("url", str);
                }
                jSONObject.put(NotificationCompat.CATEGORY_STATUS, str3);
                return pc.ed().ZAy("ipv6_req").ed(jSONObject.toString());
            }
        });
    }

    public static void ZAy(final String str, final boolean z3) {
        ZAy("img_error_param", false, new ed() { // from class: com.bytedance.sdk.openadsdk.GEA.JXf.16
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_new", z3 ? 1 : 0);
                    jSONObject.put("msg", str);
                } catch (Throwable unused) {
                }
                return pc.ed().ZAy("img_error_param").ed(jSONObject.toString());
            }
        });
    }
}
