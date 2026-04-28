package com.bytedance.sdk.openadsdk.uLe;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JXf {
    private static volatile HandlerThread JXf = CjQ.ZAy("pag__bus_monitor", 0);
    private static volatile ZAy ZAy;
    private static Boolean ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static volatile Handler f18674pc;

    public static void ed(pc pcVar) {
        ZAy().ZAy(new ys(pcVar, 0, 1, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Handler ys() {
        if (JXf == null || !JXf.isAlive()) {
            synchronized (bzE.class) {
                try {
                    if (JXf == null || !JXf.isAlive()) {
                        JXf = CjQ.ZAy("csj_init_handle", -1);
                        f18674pc = new Handler(JXf.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (f18674pc == null) {
            synchronized (bzE.class) {
                try {
                    if (f18674pc == null) {
                        f18674pc = new Handler(JXf.getLooper());
                    }
                } finally {
                }
            }
        }
        return f18674pc;
    }

    public static void JXf(pc pcVar) {
        ZAy().ZAy(new ys(pcVar, 0, 0, 1));
    }

    public static ZAy ZAy() {
        if (ZAy == null) {
            synchronized (JXf.class) {
                try {
                    if (ZAy == null) {
                        ZAy = ZAy.ZAy(new ed() { // from class: com.bytedance.sdk.openadsdk.uLe.JXf.1
                            @Override // com.bytedance.sdk.openadsdk.uLe.ed
                            public Context getContext() {
                                return uLe.ZAy();
                            }

                            @Override // com.bytedance.sdk.openadsdk.uLe.ed
                            public Handler getHandler() {
                                return JXf.ys();
                            }

                            @Override // com.bytedance.sdk.openadsdk.uLe.ed
                            public int getOnceLogCount() {
                                int iZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("bus_monitor_config", "once_count", 10);
                                if (iZAy > 100 || iZAy < 5) {
                                    return 10;
                                }
                                return iZAy;
                            }

                            @Override // com.bytedance.sdk.openadsdk.uLe.ed
                            public int getOnceLogInterval() {
                                int iZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("bus_monitor_config", "once_interval", 10000);
                                if (iZAy < 10000) {
                                    return 10000;
                                }
                                return iZAy;
                            }

                            @Override // com.bytedance.sdk.openadsdk.uLe.ed
                            public HandlerThread getSafeHandlerThread(String str, int i7) {
                                return CjQ.ZAy(str, i7);
                            }

                            @Override // com.bytedance.sdk.openadsdk.uLe.ed
                            public int getUploadIntervalTime() {
                                int iZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("bus_monitor_config", "interval", 43200000);
                                if (iZAy < 3600000) {
                                    return 86400000;
                                }
                                return iZAy;
                            }

                            @Override // com.bytedance.sdk.openadsdk.uLe.ed
                            public boolean isMonitorOpen() {
                                if (JXf.ed != null) {
                                    return JXf.ed.booleanValue();
                                }
                                Boolean unused = JXf.ed = Boolean.valueOf(com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("bus_monitor_config", "enable", 0) == 1);
                                return JXf.ed.booleanValue();
                            }

                            @Override // com.bytedance.sdk.openadsdk.uLe.ed
                            public void onMonitorUpload(List<com.bytedance.sdk.openadsdk.uLe.ed.ZAy> list) {
                                if (list == null || list.isEmpty()) {
                                    return;
                                }
                                for (final com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy : list) {
                                    com.bytedance.sdk.openadsdk.GEA.JXf.ZAy();
                                    com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("bus_monitor", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.uLe.JXf.1.1
                                        @Override // com.bytedance.sdk.openadsdk.GEA.ed
                                        public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, zAy.ed());
                                                jSONObject.put("scene", zAy.JXf());
                                                jSONObject.put("start_count", zAy.pc());
                                                jSONObject.put("success_count", zAy.ys());
                                                jSONObject.put("fail_count", zAy.HFI());
                                                jSONObject.put("rit", zAy.qQ());
                                                jSONObject.put(ITTVideoEngineEventSource.KEY_TAG, zAy.CjQ());
                                                jSONObject.put("label", zAy.JEb());
                                                jSONObject.put("mediation", zAy.par());
                                                jSONObject.put("is_init", zAy.QgL());
                                                jSONObject.put(GearStrategyConsts.EV_EXTRA_INFO, zAy.TH());
                                                return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("bus_monitor").ed(jSONObject.toString());
                                            } catch (Exception e2) {
                                                VN.ZAy("BusMonitorUtils", "onMonitorUpload: ", e2);
                                                return null;
                                            }
                                        }
                                    });
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public static void ed() {
        ZAy().ZAy(true);
    }

    public static void ZAy(pc pcVar) {
        ZAy().ZAy(new ys(pcVar, 1, 0, 0));
    }
}
