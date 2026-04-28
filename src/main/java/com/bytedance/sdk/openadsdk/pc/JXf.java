package com.bytedance.sdk.openadsdk.pc;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.Vgq;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.par.ed.JXf;
import com.bytedance.sdk.openadsdk.pc.ZAy;
import com.bytedance.sdk.openadsdk.pc.ed;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.OB;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JXf {
    public static void CjQ(hjQ hjq, String str, final JSONObject jSONObject) {
        ZAy(System.currentTimeMillis(), hjq, str, "click_playable_button", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.48
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject != null) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("pag_json_data", jSONObject.toString());
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    } catch (Throwable unused) {
                    }
                }
                return jSONObject2;
            }
        });
    }

    public static void HFI(hjQ hjq, String str, final JSONObject jSONObject) {
        ZAy(System.currentTimeMillis(), hjq, str, "show_next_ad_hint", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.46
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject != null) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("pag_json_data", jSONObject.toString());
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    } catch (Throwable unused) {
                    }
                }
                return jSONObject2;
            }
        });
    }

    public static void JXf(hjQ hjq, String str, final long j) {
        ZAy(System.currentTimeMillis(), hjq, str, "load_feeling_duration", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.6
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable th) {
                    VN.JXf("TTAD.AdEvent", th.getMessage());
                }
                jSONObject.toString();
                return jSONObject;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(hjQ hjq, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (!Ztl.ed(hjq) || !hjq.PYM()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                ZAy(jSONObject2);
                jSONObject.put("pag_json_data", jSONObject2.toString());
                return;
            } catch (Throwable th) {
                VN.JXf(th.getMessage(), new Object[0]);
                return;
            }
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("is_new_playable", 1);
            ZAy(jSONObject3);
            jSONObject.put("pag_json_data", jSONObject3.toString());
        } catch (Throwable th2) {
            VN.JXf(th2.getMessage(), new Object[0]);
        }
    }

    @DungeonFlag
    private static void pc(final hjQ hjq, final String str, final String str2, final JSONObject jSONObject) {
        if (hjq == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (hjq.OB() && "show".equals(str)) {
            return;
        }
        if ("show".equals(str)) {
            hjq.qQ(true);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ZAy(new com.bytedance.sdk.component.CjQ.CjQ("onShow") { // from class: com.bytedance.sdk.openadsdk.pc.JXf.51
            @Override // java.lang.Runnable
            public void run() {
                final String strZAy;
                if (com.bytedance.sdk.openadsdk.core.uLe.pc().zEM()) {
                    strZAy = com.bytedance.sdk.openadsdk.core.JEb.ZAy.ZAy.ZAy((Application) com.bytedance.sdk.openadsdk.core.uLe.ZAy()).ZAy(str2, DeviceUtils.ZAy(), hjq.mwh());
                } else {
                    strZAy = DevicePublicKeyStringDef.NONE;
                }
                JXf.ZAy(jCurrentTimeMillis, hjq, str2, str, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.51.1
                    @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                    public JSONObject ZAy() {
                        Object obj;
                        try {
                            Vgq.ed(hjq);
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                                JSONObject jSONObject3 = jSONObject;
                                if (jSONObject3 != null) {
                                    jSONObject3.put("interaction_method", hjq.qld());
                                    AnonymousClass51 anonymousClass512 = AnonymousClass51.this;
                                    jSONObject.put("real_interaction_method", hjq.iXK());
                                    jSONObject.put("video_skip_result", com.bytedance.sdk.openadsdk.core.uLe.pc().QgL(String.valueOf(hjq.mwh())));
                                    jSONObject.put("au_show", strZAy);
                                    AnonymousClass51 anonymousClass513 = AnonymousClass51.this;
                                    JXf.ed(hjq, jSONObject);
                                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                                } else {
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("interaction_method", hjq.qld());
                                    jSONObject4.put("real_interaction_method", hjq.iXK());
                                    jSONObject4.put("video_skip_result", com.bytedance.sdk.openadsdk.core.uLe.pc().QgL(String.valueOf(hjq.mwh())));
                                    jSONObject4.put("au_show", strZAy);
                                    AnonymousClass51 anonymousClass514 = AnonymousClass51.this;
                                    JXf.ed(hjq, jSONObject);
                                    jSONObject2.put("ad_extra_data", jSONObject4.toString());
                                }
                                jSONObject2.putOpt("log_extra", hjq.ae());
                                float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - hjq.el()).floatValue();
                                if (fFloatValue <= 0.0f) {
                                    fFloatValue = 0.0f;
                                }
                                jSONObject2.putOpt("show_time", Float.valueOf(fFloatValue));
                                jSONObject2.putOpt("ua_policy", Integer.valueOf(hjq.ocr()));
                                String strAM = hjq.aM();
                                if (!TextUtils.isEmpty(strAM) && !TextUtils.isEmpty(strAM)) {
                                    try {
                                        jSONObject2.put("ttdsp_price", Math.round(Float.parseFloat(strAM) * 100000.0f));
                                    } catch (Throwable th) {
                                        jSONObject2.put("ttdsp_price", 0);
                                        VN.JXf("TTAD.AdEvent", th.getMessage());
                                    }
                                }
                                if (hjq.oS() == null) {
                                    return jSONObject2;
                                }
                                try {
                                    Object obj2 = hjq.oS().get(TTAdConstant.SDK_BIDDING_TYPE);
                                    if (obj2 == null || Integer.parseInt(obj2.toString()) != 2 || (obj = hjq.oS().get("price")) == null) {
                                        return jSONObject2;
                                    }
                                    jSONObject2.put("ttdsp_price", Math.round(Double.parseDouble(obj.toString()) * 100000.0d));
                                    return jSONObject2;
                                } catch (Throwable th2) {
                                    VN.ZAy("TTAD.AdEvent", "client bidding price error: ", th2);
                                    return jSONObject2;
                                }
                            } catch (Exception unused) {
                                return jSONObject2;
                            }
                        } catch (Exception unused2) {
                            return null;
                        }
                    }
                });
                if ("show".equals(str)) {
                    if (!hjq.IN()) {
                        if (hjq.RU()) {
                            com.bytedance.sdk.openadsdk.core.par.ed.JXf.ZAy(hjq.CyS(), new JXf.ed("show_urls", hjq));
                        } else {
                            JXf.ZAy(hjq);
                        }
                    }
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        int iOptInt = jSONObject2.optInt("dynamic_show_type");
                        if (hjq.Dvk() == 1 && (iOptInt == 7 || iOptInt == 10)) {
                            com.bytedance.sdk.component.utils.JEb.ZAy().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.51.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    JSONObject jSONObject3 = new JSONObject();
                                    try {
                                        jSONObject3.put("auto_click", true);
                                        AnonymousClass51 anonymousClass51 = AnonymousClass51.this;
                                        JXf.ed(hjq, str2, CampaignEx.JSON_NATIVE_VIDEO_CLICK, jSONObject3);
                                    } catch (Exception unused) {
                                        VN.JXf("TTAD.AdEvent", "ugen click exception");
                                    }
                                }
                            }, com.bytedance.sdk.openadsdk.core.settings.TH.JA().Gse());
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.JEb.JXf.ZAy(hjq, strZAy);
                }
            }
        });
    }

    public static void qQ(hjQ hjq, String str, final JSONObject jSONObject) {
        ZAy(System.currentTimeMillis(), hjq, str, "click_next_ad_button", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.47
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject != null) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("pag_json_data", jSONObject.toString());
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    } catch (Throwable unused) {
                    }
                }
                return jSONObject2;
            }
        });
    }

    public static void ys(hjQ hjq, final com.bytedance.sdk.openadsdk.GEA.ZAy.ZAy zAy, final String str) {
        ZAy(System.currentTimeMillis(), hjq, str, "web_behavior_click", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.30
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", zAy.JXf());
                    jSONObject2.put("current_url_index", zAy.pc());
                    jSONObject2.put("arbi_start_x", zAy.ys());
                    jSONObject2.put("arbi_start_y", zAy.HFI());
                    jSONObject2.put("click_duration", zAy.qQ());
                    jSONObject2.put("is_trigger_jump", zAy.CjQ());
                    jSONObject2.put("click_type", String.valueOf(zAy.blP()));
                    if (zAy.ZAy() != -1) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("hit_type", zAy.ZAy());
                        jSONObject3.put("hit_extra", zAy.ed());
                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    VN.JXf("TTAD.AdEvent", "onWebBehaviorClick", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void JXf(hjQ hjq, String str, final int i7) {
        ZAy(System.currentTimeMillis(), hjq, str, "check_meta_more", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.8
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.TH.JA().gMv());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    VN.JXf(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void ZAy() {
        try {
            Class.forName(JXf.class.getName());
        } catch (ClassNotFoundException unused) {
        }
    }

    public static void ys(hjQ hjq, String str, JSONObject jSONObject) {
        pc(hjq, "activity_recreate", str, jSONObject);
    }

    public static class ZAy {
        public static void ZAy(String str, final JSONObject jSONObject, hjQ hjq) {
            String strZAy = pOH.ZAy(hjq);
            if (strZAy == null) {
                return;
            }
            JXf.ZAy(System.currentTimeMillis(), hjq, strZAy.concat("_landingpage"), str, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.ZAy.1
                @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                public JSONObject ZAy() {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.loadEvent error", th);
                    }
                    return jSONObject2;
                }
            });
        }

        public static void ZAy(final int i7, final int i9, hjQ hjq) {
            String strZAy = pOH.ZAy(hjq);
            if (strZAy == null) {
                return;
            }
            JXf.ZAy(System.currentTimeMillis(), hjq, strZAy.concat("_landingpage"), "local_res_hit_rate", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.ZAy.2
                @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                public JSONObject ZAy() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("all_times", i9);
                        jSONObject2.put("hit_times", i7);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }
            });
        }

        public static void ZAy(final long j, final hjQ hjq, String str, final ILoader iLoader, final String str2) {
            if (str == null) {
                return;
            }
            JXf.ZAy(System.currentTimeMillis(), hjq, str, "landingpage_init", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.ZAy.3
                @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                public JSONObject ZAy() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int iZAy = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(iLoader, str2);
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        int i7 = 0;
                        jSONObject3.put(hjQ.ed, hjq.Mr() ? 1 : 0);
                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                        jSONObject2.put("url", hjq.qOE());
                        jSONObject2.put("channel_name", hjq.HhT());
                        if (!TextUtils.isEmpty(hjq.HhT()) && iZAy > 0) {
                            i7 = 1;
                        }
                        jSONObject2.put("interceptor_status", i7);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("resource_count", iZAy);
                        jSONObject2.put("resource_info", jSONObject4);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put("duration", j);
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }
            });
        }

        public static void ZAy(final int i7, final int i9, final int i10, final int i11, final hjQ hjq, String str, final int i12) {
            if (str == null || TextUtils.isEmpty(hjq.HhT())) {
                return;
            }
            JXf.ZAy(System.currentTimeMillis(), hjq, str, "landing_page_resource_detail", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.ZAy.4
                @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                public JSONObject ZAy() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("next_url", hjq.qOE());
                        jSONObject2.put("channel_name", hjq.HhT());
                        jSONObject2.put("preload_status", i7 <= 0 ? 0 : 2);
                        jSONObject2.put("first_page", i12);
                        jSONObject2.put("preload_h5_type", hjq.RMZ());
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("channel_response", i7);
                        jSONObject3.put("failResourceCount", i9);
                        jSONObject3.put("successCount", i10);
                        jSONObject3.put("failCount", i11);
                        jSONObject2.put("resource_info", jSONObject3);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void JXf(final hjQ hjq, String str) {
        if (hjq == null || !hjQ.JXf(hjq) || hjq.Ztl() == null) {
            return;
        }
        ZAy(System.currentTimeMillis(), hjq, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD_SHOW, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.25
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", hjq.Ztl().JXf());
                    jSONObject2.putOpt("id", hjq.Ztl().ZAy());
                    jSONObject2.putOpt("md5", hjq.Ztl().ed());
                    if (hjq.JA() != null) {
                        jSONObject2.putOpt("render_type", Integer.valueOf(hjq.JA().pc()));
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void ZAy(hjQ hjq, String str, final int i7) {
        ZAy(System.currentTimeMillis(), hjq, str, "open_url_h5", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.1
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.putOpt("preload_status", Integer.valueOf(i7));
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void ZAy(final hjQ hjq, String str) {
        ZAy(System.currentTimeMillis(), hjq, str, "endcard_load_start", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.12
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (hjQ.JXf(hjq)) {
                        if (hjq.Ztl() != null) {
                            jSONObject2.putOpt("url", hjq.Ztl().JXf());
                            jSONObject2.putOpt("id", hjq.Ztl().ZAy());
                            jSONObject2.putOpt("md5", hjq.Ztl().ed());
                        }
                        if (hjq.JA() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", hjq.JA().QgL());
                        jSONObject2.putOpt("style_id", hjq.Vgq());
                        if (hjq.JA() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception e2) {
                    VN.JXf(e2.getMessage(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void JXf(hjQ hjq, final com.bytedance.sdk.openadsdk.GEA.ZAy.ZAy zAy, final String str) {
        ZAy(System.currentTimeMillis(), hjq, str, "web_behavior_stay", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.28
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", zAy.JXf());
                    jSONObject2.put("current_url_index", zAy.pc());
                    jSONObject2.put("arbi_stay_duration", zAy.bzE());
                    jSONObject2.put("browsing_percentage", zAy.GEA());
                    jSONObject2.put("out_focus_scene", zAy.NJ());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    VN.JXf("TTAD.AdEvent", "onWebBehaviorStay", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void ZAy(final hjQ hjq, String str, final long j) {
        ZAy(System.currentTimeMillis(), hjq, str, "endcard_load_finish", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.22
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (hjQ.JXf(hjq)) {
                        if (hjq.Ztl() != null) {
                            jSONObject2.putOpt("url", hjq.Ztl().JXf());
                            jSONObject2.putOpt("id", hjq.Ztl().ZAy());
                            jSONObject2.putOpt("md5", hjq.Ztl().ed());
                        }
                        if (hjq.JA() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", hjq.JA().QgL());
                        jSONObject2.putOpt("style_id", hjq.Vgq());
                        if (hjq.JA() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put("duration", j);
                } catch (Exception e2) {
                    VN.JXf(e2.getMessage(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void JXf(hjQ hjq, final String str, final String str2, final JSONObject jSONObject) {
        if (hjq == null || jSONObject == null) {
            return;
        }
        ZAy(System.currentTimeMillis(), hjq, str, str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.36
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (JSONException unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void ZAy(final hjQ hjq, String str, final long j, final int i7, final String str2, final String str3) {
        ZAy(System.currentTimeMillis(), hjq, str, "endcard_load_fail", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.33
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (hjQ.JXf(hjq)) {
                        if (hjq.Ztl() != null) {
                            jSONObject2.putOpt("url", hjq.Ztl().JXf());
                            jSONObject2.putOpt("id", hjq.Ztl().ZAy());
                            jSONObject2.putOpt("md5", hjq.Ztl().ed());
                        }
                        if (hjq.JA() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", hjq.JA().QgL());
                        jSONObject2.putOpt("style_id", hjq.Vgq());
                        if (!TextUtils.isEmpty(str3)) {
                            jSONObject2.putOpt("error_url", str3);
                        }
                        if (hjq.JA() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject2.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
                    jSONObject2.put("error_msg", str2);
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put("duration", j);
                } catch (Exception e2) {
                    VN.JXf(e2.getMessage(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void pc(final hjQ hjq, final String str, final int i7) {
        ZAy(System.currentTimeMillis(), hjq, str, "material_status", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.13
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("trigger_type", i7);
                    jSONObject3.put("image_mode", hjq.GZ());
                    jSONObject.put("pag_json_data", jSONObject3.toString());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject.toString();
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void JXf(hjQ hjq, final String str, final JSONObject jSONObject) {
        ZAy(System.currentTimeMillis(), hjq, str, ed.HFI, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.38
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("pag_json_data", jSONObject);
                    jSONObject2.put("ad_extra_data", jSONObject3);
                } catch (JSONException unused) {
                }
                String str2 = ed.ZAy;
                return jSONObject2;
            }
        });
    }

    public static void ZAy(final hjQ hjq, String str, final long j, final int i7, final int i9) {
        ZAy(System.currentTimeMillis(), hjq, str, "load", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.44
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.putOpt("interaction_method", Integer.valueOf(hjq.qld()));
                    jSONObject2.put("first_page", i9);
                    jSONObject2.put("preload_h5_type", hjq.RMZ());
                    int i10 = i7;
                    if (i10 >= 0) {
                        jSONObject2.putOpt("preload_status", Integer.valueOf(i10));
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put("duration", Math.min(j, TTAdConstant.AD_MAX_EVENT_TIME));
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void pc(hjQ hjq, final com.bytedance.sdk.openadsdk.GEA.ZAy.ZAy zAy, final String str) {
        ZAy(System.currentTimeMillis(), hjq, str, "web_behavior_scroll", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.29
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", zAy.JXf());
                    jSONObject2.put("current_url_index", zAy.pc());
                    jSONObject2.put("trigger_scroll_x", zAy.JEb());
                    jSONObject2.put("trigger_scroll_y", zAy.cMH());
                    jSONObject2.put("arbi_offset_y", zAy.par());
                    jSONObject2.put("scroll_type", zAy.QgL());
                    jSONObject2.put("scroll_duration", zAy.TH());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    VN.JXf("TTAD.AdEvent", "onWebBehaviorScroll", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void ZAy(String str, hjQ hjq, String str2, final Map<String, Object> map) {
        ZAy(System.currentTimeMillis(), hjq, str2, str, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.49
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (map != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry : map.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void pc(hjQ hjq, String str, JSONObject jSONObject) {
        if (hjq == null) {
            return;
        }
        ZAy(hjq, str, -1L, jSONObject);
    }

    public static void ZAy(long j, hjQ hjq, String str, String str2, final JSONObject jSONObject, qQ qQVar, com.bytedance.sdk.openadsdk.pc.ed.ZAy zAy) {
        ZAy(j, hjq, str, str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.50
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void ZAy(hjQ hjq, String str, JSONObject jSONObject) {
        pc(hjq, "show", str, jSONObject);
    }

    private static void ZAy(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectZAy = CjQ.ZAy();
            if (jSONObjectZAy != null) {
                Iterator<String> itKeys = jSONObjectZAy.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectZAy.get(next));
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void ed(hjQ hjq, String str, final long j) {
        if (hjq != null && j > 0 && j < 200000) {
            ZAy(System.currentTimeMillis(), hjq, str, "video_click_duration", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.3
                @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                public JSONObject ZAy() {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject.put("video_click_duration_time", j);
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                    } catch (Throwable unused) {
                    }
                    return jSONObject2;
                }
            });
        }
    }

    public static void ed(hjQ hjq, String str, final int i7) {
        ZAy(System.currentTimeMillis(), hjq, str, "check_meta", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.7
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.TH.JA().gMv());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    VN.JXf(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void ed(final hjQ hjq, String str) {
        ZAy(System.currentTimeMillis(), hjq, str, "picture_click", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.14
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("ad_slot_type", hjq.GQ());
                    jSONObject.put("interaction_method", hjq.qld());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    VN.JXf(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void ed(hjQ hjq, String str, String str2, final JSONObject jSONObject) {
        ZAy(System.currentTimeMillis(), hjq, str, str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.18
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    }
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void ed(final long j, final hjQ hjq, String str, final String str2) {
        ZAy(System.currentTimeMillis(), hjq, str, "endcard_feeling_duraion", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.24
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put("duration", j);
                    if (hjQ.JXf(hjq)) {
                        if (hjq.Ztl() != null) {
                            jSONObject2.putOpt("url", hjq.Ztl().JXf());
                            jSONObject2.putOpt("id", hjq.Ztl().ZAy());
                            jSONObject2.putOpt("md5", hjq.Ztl().ed());
                        }
                        jSONObject2.putOpt(IPortraitService.FROM, str2);
                        if (hjq.JA() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.put("url", hjq.JA().QgL());
                        jSONObject2.put("style_id", hjq.Vgq());
                        if (hjq.JA() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception e2) {
                    VN.JXf(e2.getMessage(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void ZAy(hjQ hjq) {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.QgL.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy()))) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.ZAy.pc.ZAy(com.bytedance.sdk.openadsdk.ycf.ZAy.ZAy(hjq.CyS(), true), 1, hjq.dsM());
    }

    public static void ed(hjQ hjq, final com.bytedance.sdk.openadsdk.GEA.ZAy.ZAy zAy, final String str) {
        ZAy(System.currentTimeMillis(), hjq, str, "web_behavior_load", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.27
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", zAy.JXf());
                    jSONObject2.put("current_url_index", zAy.pc());
                    jSONObject2.put("arbi_load_duration", zAy.YF());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    VN.JXf("TTAD.AdEvent", "onWebBehaviorLoad", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void ed(hjQ hjq, String str, String str2, final JSONObject jSONObject, final long j) {
        if (hjq == null || jSONObject == null) {
            return;
        }
        ZAy(System.currentTimeMillis(), hjq, str, str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.35
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject2.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void ed(hjQ hjq, final String str, final JSONObject jSONObject) {
        ZAy(System.currentTimeMillis(), hjq, str, ed.ys, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.37
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("pag_json_data", jSONObject);
                    jSONObject2.put("ad_extra_data", jSONObject3);
                } catch (JSONException unused) {
                }
                String str2 = ed.ZAy;
                return jSONObject2;
            }
        });
    }

    public static void ed(hjQ hjq, String str, int i7, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i7);
        } catch (JSONException unused) {
        }
        ed(hjq, str, "download_app_ad_track", jSONObject);
    }

    @DungeonFlag
    public static void ZAy(final String str, final hjQ hjq, final String str2, final qQ qQVar) {
        if (hjq == null || qQVar == null || !qQVar.ZAy()) {
            return;
        }
        ZAy(System.currentTimeMillis(), hjq, str2, "ad_show_time", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.52
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", str);
                    qQ qQVar2 = qQVar;
                    if (qQVar2 != null && qQVar2.ed() != null) {
                        JSONObject jSONObjectEd = qQVar.ed();
                        if (str2.equals("open_ad")) {
                            jSONObjectEd.put("is_icon_only", hjq.zJF() ? 1 : 0);
                        }
                        jSONObject.put("ad_extra_data", jSONObjectEd.toString());
                    }
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void ZAy(final hjQ hjq, final String str, final OB ob2) {
        if (hjq == null) {
            return;
        }
        final long jPc = ob2.pc();
        ZAy(System.currentTimeMillis(), hjq, str, "stay_duration", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.2
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("click_stay_time", jPc);
                    jSONObject.put("click_time", ob2.ZAy);
                    if (str.equals("open_ad")) {
                        jSONObject.put("is_icon_only", hjq.zJF() ? 1 : 0);
                    }
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void ZAy(hjQ hjq, final String str, final int i7, final String str2, final long j, final boolean z3, final int i9, final long j9) {
        ZAy(System.currentTimeMillis(), hjq, str, ed.f18661pc, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.4
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("invisible_scene", i7);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("loading_visible_time", j);
                    jSONObject.put("arbi_trigger_start", z3);
                    jSONObject.put("arbi_convert_count", i9);
                    jSONObject.put("loading_start_timestamp", j9);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    VN.JXf(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void ZAy(hjQ hjq, String str, final long j, final boolean z3) {
        ZAy(System.currentTimeMillis(), hjq, str, "lp_loading", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.5
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("if_lp_loading_success", z3 ? 1 : 2);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject2.put("duration", j);
                } catch (Throwable th) {
                    VN.JXf(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void ZAy(hjQ hjq, final String str, final int i7, final String str2, final int i9) {
        ZAy(System.currentTimeMillis(), hjq, str, ed.ZAy, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.9
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(TextureRenderKeys.KEY_IS_INDEX, i7);
                    jSONObject.put("arbi_current_url", str2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("new_index", i9);
                    jSONObject.put("pag_json_data", jSONObject3.toString());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    VN.JXf(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void ZAy(hjQ hjq, final String str, final int i7, final String str2, final float f5) {
        ZAy(System.currentTimeMillis(), hjq, str, ed.ed, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.10
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(TextureRenderKeys.KEY_IS_INDEX, i7);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("arbi_load_duration", f5);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    VN.JXf(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void ZAy(hjQ hjq, final String str, final int i7, final String str2, final String str3, final int i9) {
        ZAy(System.currentTimeMillis(), hjq, str, ed.JXf, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.11
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put(TextureRenderKeys.KEY_IS_INDEX, i7);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_LOAD_URL, str3);
                    jSONObject.put("url_flag", i9);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    VN.JXf(th.toString(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    @DungeonFlag
    public static void ZAy(final String str, final hjQ hjq, final com.bytedance.sdk.openadsdk.core.model.QgL qgL, final String str2, final boolean z3, final Map<String, Object> map, final int i7) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ZAy(new com.bytedance.sdk.component.CjQ.CjQ("onClick") { // from class: com.bytedance.sdk.openadsdk.pc.JXf.15
            @Override // java.lang.Runnable
            public void run() {
                hjQ hjq2 = hjq;
                if (hjq2 == null) {
                    return;
                }
                JXf.ZAy(jCurrentTimeMillis, hjq2, str2, str, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.15.1
                    @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                    public JSONObject ZAy() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            com.bytedance.sdk.openadsdk.core.model.QgL qgL2 = qgL;
                            if (qgL2 != null) {
                                JSONObject jSONObjectZAy = qgL2.ZAy();
                                jSONObjectZAy.put("is_valid", z3);
                                int i9 = i7;
                                if (i9 > 0 && i9 <= 2) {
                                    jSONObjectZAy.put("user_behavior_type", i9);
                                }
                                Map map2 = map;
                                if (map2 != null) {
                                    if (map2.containsKey("duration")) {
                                        jSONObject.put("duration", map.get("duration"));
                                    }
                                    for (Map.Entry entry : map.entrySet()) {
                                        if (!"duration".equals(entry.getKey())) {
                                            jSONObjectZAy.put((String) entry.getKey(), entry.getValue());
                                        }
                                    }
                                }
                                jSONObjectZAy.put("interaction_method", hjq.qld());
                                if (str2.equals("open_ad")) {
                                    jSONObjectZAy.put("is_icon_only", hjq.zJF() ? 1 : 0);
                                }
                                jSONObject.put("ad_extra_data", jSONObjectZAy.toString());
                            }
                            jSONObject.putOpt("log_extra", hjq.ae());
                            float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - hjq.el()).floatValue();
                            if (fFloatValue <= 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
                            jSONObject.putOpt("ua_policy", Integer.valueOf(hjq.ocr()));
                        } catch (Exception unused) {
                        }
                        return jSONObject;
                    }
                });
                if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.QgL.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy())) && CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str)) {
                    com.bytedance.sdk.openadsdk.pc.ZAy.pc.ZAy(com.bytedance.sdk.openadsdk.ycf.ZAy.ZAy(hjq.aB(), true), 2, hjq.dsM());
                }
                if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str)) {
                    Vgq.JXf(hjq);
                }
            }
        });
    }

    public static void ZAy(hjQ hjq, String str, String str2, final JSONObject jSONObject) {
        ZAy(System.currentTimeMillis(), hjq, str, str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.16
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                if (jSONObject == null) {
                    return null;
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    if (jSONObject.has("duration")) {
                        jSONObject2.put("duration", jSONObject.get("duration"));
                    }
                } catch (Exception e2) {
                    VN.JXf("TTAD.AdEvent", e2.getMessage());
                }
                return jSONObject2;
            }
        });
        if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str2)) {
            Vgq.JXf(hjq);
        }
    }

    public static void ZAy(hjQ hjq, String str, final String str2, final long j, final int i7, JSONObject jSONObject, final qQ qQVar) {
        final JSONObject jSONObject2 = jSONObject == null ? new JSONObject() : jSONObject;
        ZAy(System.currentTimeMillis(), hjq, str, str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.17
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                qQ qQVar2;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("duration", j);
                    jSONObject3.put("percent", i7);
                    if (("feed_break".equals(str2) || "feed_over".equals(str2)) && (qQVar2 = qQVar) != null) {
                        qQVar2.ZAy(jSONObject2);
                    }
                    jSONObject3.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                return jSONObject3;
            }
        });
    }

    public static void ZAy(hjQ hjq, String str, String str2, final JSONObject jSONObject, final long j) {
        ZAy(System.currentTimeMillis(), hjq, str, str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.19
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    }
                    jSONObject2.put("duration", j);
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void ZAy(final hjQ hjq, String str, String str2, final Map<String, Object> map) {
        ZAy(System.currentTimeMillis(), hjq, str, str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.20
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                        Object obj = map.get("duration");
                        if (obj instanceof Long) {
                            jSONObject.put("duration", obj);
                        }
                    }
                    jSONObject2.put("dp_creative_type", hjq.vi());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void ZAy(long j, hjQ hjq, String str, String str2) {
        ZAy(j, hjq, str, str2, (com.bytedance.sdk.openadsdk.GEA.JXf.ZAy) null);
    }

    @DungeonFlag
    public static void ZAy(final long j, final hjQ hjq, final String str, final String str2, final com.bytedance.sdk.openadsdk.GEA.JXf.ZAy zAy) {
        if (hjq == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || ZAy(hjq.Bc(), str2)) {
            return;
        }
        ZAy(new com.bytedance.sdk.component.CjQ.CjQ(str2) { // from class: com.bytedance.sdk.openadsdk.pc.JXf.21
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject;
                try {
                    com.bytedance.sdk.openadsdk.GEA.JXf.ZAy zAy2 = zAy;
                    if (zAy2 != null) {
                        jSONObject = zAy2.ZAy();
                        if (jSONObject == null) {
                            try {
                                jSONObject = new JSONObject();
                            } catch (Exception unused) {
                            }
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.putOpt("log_extra", hjq.ae());
                    jSONObject.putOpt("ua_policy", Integer.valueOf(hjq.ocr()));
                } catch (Exception unused2) {
                    jSONObject = null;
                }
                new ZAy.C0147ZAy(j, hjq).ed(str).JXf(str2).ys(hjq.dsM()).CjQ(hjq.NK()).ZAy(hjq.Pq()).ZAy(jSONObject).qQ(hjq.Ud()).ZAy((com.bytedance.sdk.openadsdk.pc.ed.ZAy) null);
            }
        });
    }

    public static void ZAy(hjQ hjq, String str, final String str2, final com.bytedance.sdk.openadsdk.GEA.JXf.ZAy zAy) {
        ZAy(System.currentTimeMillis(), hjq, str, "playable_track", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.23
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    com.bytedance.sdk.openadsdk.GEA.JXf.ZAy zAy2 = zAy;
                    if (zAy2 == null || (jSONObject = zAy2.ZAy()) == null) {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put("is_new_playable", 1);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("pag_json_data", jSONObject.toString());
                    jSONObject3.put("playable_event", str2);
                    jSONObject2.put("ad_extra_data", jSONObject3.toString());
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void ZAy(hjQ hjq, final com.bytedance.sdk.openadsdk.GEA.ZAy.ZAy zAy, final String str) {
        ZAy(System.currentTimeMillis(), hjq, str, "web_behavior_keyword", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.26
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", zAy.JXf());
                    jSONObject2.put("keyword", zAy.uLe());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    VN.JXf("TTAD.AdEvent", "onWebBehaviorKeyword", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void ZAy(final long j, final hjQ hjq, String str) {
        if (hjq == null || !hjQ.JXf(hjq) || hjq.Ztl() == null) {
            return;
        }
        ZAy(System.currentTimeMillis(), hjq, str, "endcard_close", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.31
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", hjq.Ztl().JXf());
                    jSONObject2.putOpt("id", hjq.Ztl().ZAy());
                    jSONObject2.putOpt("md5", hjq.Ztl().ed());
                    if (hjq.JA() != null) {
                        jSONObject2.putOpt("render_type", Integer.valueOf(hjq.JA().pc()));
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    jSONObject.put("duration", j);
                } catch (Exception e2) {
                    VN.JXf(e2.getMessage(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void ZAy(hjQ hjq, String str, final String str2) {
        ZAy(System.currentTimeMillis(), hjq, str, "show_error", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.32
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("error_msg", str2);
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void ZAy(hjQ hjq, String str, String str2, final long j, final JSONObject jSONObject) {
        if (hjq == null || jSONObject == null) {
            return;
        }
        ZAy(System.currentTimeMillis(), hjq, str, str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.34
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("duration", j);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Exception e2) {
                    VN.JXf("TTAD.AdEvent", e2.getMessage());
                }
                return jSONObject2;
            }
        });
    }

    public static void ZAy(String str, long j) {
        com.bytedance.sdk.openadsdk.core.qQ.JXf.ZAy(str, j);
    }

    @DungeonFlag
    public static void ZAy(final hjQ hjq, final String str, final String str2, final String str3, final long j, final long j9, final JSONObject jSONObject, final boolean z3) {
        if (hjq == null || ZAy(hjq.Bc(), str3)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ZAy(new com.bytedance.sdk.component.CjQ.CjQ("sendJsAdEvent") { // from class: com.bytedance.sdk.openadsdk.pc.JXf.39
            @Override // java.lang.Runnable
            public void run() {
                JSONArray jSONArrayOptJSONArray;
                String strPq = hjq.Pq();
                if (jSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        String strOptString = jSONObject.optString("ad_extra_data");
                        if (!TextUtils.isEmpty(strOptString)) {
                            jSONObject2 = new JSONObject(strOptString);
                        }
                        if (!CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str3)) {
                            jSONObject2.put("device", DeviceUtils.qQ(com.bytedance.sdk.openadsdk.core.uLe.ZAy()).toString());
                        }
                        if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str3)) {
                            if (z3) {
                                jSONObject2.put("click_scence", 1);
                            } else if (Ztl.ed(hjq)) {
                                jSONObject2.put("click_scence", 3);
                            }
                        }
                        if (hjq.PYM()) {
                            try {
                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("pag_json_data");
                                if (jSONObjectOptJSONObject == null) {
                                    jSONObjectOptJSONObject = new JSONObject();
                                }
                                jSONObjectOptJSONObject.put("is_new_playable", 1);
                                if (hjq.tIT()) {
                                    jSONObjectOptJSONObject.put("is_pre_render", 1);
                                }
                                jSONObject2.put("pag_json_data", jSONObjectOptJSONObject.toString());
                            } catch (Throwable unused) {
                            }
                        }
                        int i7 = 0;
                        if (com.bytedance.sdk.openadsdk.TH.ZAy.JXf(hjq)) {
                            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("pag_json_data");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                            }
                            jSONObjectOptJSONObject2.put("is_lp_pre_render", hjq.NeL() ? 1 : 0);
                            jSONObject2.put("pag_json_data", jSONObjectOptJSONObject2.toString());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put(ITTVideoEngineEventSource.KEY_TAG, str2);
                        int iOptInt = jSONObject2.optInt("agg_request_type", -1);
                        if (z3 && iOptInt == 2) {
                            strPq = jSONObject2.optString("app_log_url");
                        }
                        if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str3)) {
                            Vgq.JXf(hjq);
                            float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - hjQ.ed(jSONObject.optString("log_extra"))).floatValue();
                            JSONObject jSONObject3 = jSONObject;
                            if (fFloatValue <= 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            jSONObject3.putOpt("show_time", Float.valueOf(fFloatValue));
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.QgL.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy()))) {
                                if (z3 && iOptInt == 2) {
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("click_tracking_url");
                                    if (jSONArrayOptJSONArray2 != null) {
                                        ArrayList arrayList = new ArrayList();
                                        while (i7 < jSONArrayOptJSONArray2.length()) {
                                            arrayList.add(jSONArrayOptJSONArray2.optString(i7));
                                            i7++;
                                        }
                                        com.bytedance.sdk.openadsdk.pc.ZAy.pc.ZAy(com.bytedance.sdk.openadsdk.ycf.ZAy.ZAy(arrayList, true), 2, String.valueOf(j));
                                    }
                                } else {
                                    hjQ hjq2 = hjq;
                                    if (hjq2 != null) {
                                        com.bytedance.sdk.openadsdk.pc.ZAy.pc.ZAy(com.bytedance.sdk.openadsdk.ycf.ZAy.ZAy(hjq2.aB(), true), 2, hjq.dsM());
                                    }
                                }
                            }
                        } else if ("show".equals(str3) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.QgL.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy())) && z3 && iOptInt == 2 && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("show_tracking_url")) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            while (i7 < jSONArrayOptJSONArray.length()) {
                                arrayList2.add(jSONArrayOptJSONArray.optString(i7));
                                i7++;
                            }
                            com.bytedance.sdk.openadsdk.pc.ZAy.pc.ZAy(com.bytedance.sdk.openadsdk.ycf.ZAy.ZAy(arrayList2, true), 1, String.valueOf(j));
                        }
                    } catch (Exception unused2) {
                    }
                }
                new ZAy.C0147ZAy(jCurrentTimeMillis, hjq).pc(str).ed(str2).JXf(str3).ys(String.valueOf(j)).HFI(String.valueOf(j9)).ZAy(strPq).ZAy(jSONObject).CjQ(hjq.NK()).qQ(hjq.Ud()).ZAy((com.bytedance.sdk.openadsdk.pc.ed.ZAy) null);
            }
        });
    }

    public static void ZAy(hjQ hjq, String str, final long j, final JSONObject jSONObject) {
        ZAy(System.currentTimeMillis(), hjq, "open_ad", str, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.40
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    long j9 = j;
                    if (j9 != -1) {
                        jSONObject2.put("duration", j9);
                    }
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    } else {
                        jSONObject2.put("ad_extra_data", new JSONObject().toString());
                    }
                } catch (Exception e2) {
                    VN.JXf("TTAD.AdEvent", e2.getMessage());
                }
                return jSONObject2;
            }
        });
    }

    public static void ZAy(final com.bytedance.sdk.component.CjQ.CjQ cjQ) {
        if (cjQ == null) {
            return;
        }
        if (Dvk.HFI()) {
            com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.41
                @Override // java.lang.Runnable
                public void run() {
                    Dvk.ed(cjQ, 10);
                }
            });
        } else if (!Dvk.qQ()) {
            Dvk.ed(cjQ, 10);
        } else {
            cjQ.run();
        }
    }

    public static void ZAy(final com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVar) {
        if (edVar == null || edVar.ed() == null) {
            return;
        }
        final hjQ hjqEd = edVar.ed();
        final int iDs = hjqEd.Ds();
        if (iDs == 2 || iDs == 8 || (pOH.pc(hjqEd) && ed.ZAy.f18662pc.equals(edVar.ZAy()))) {
            ZAy(System.currentTimeMillis(), hjqEd, edVar.JXf(), "open_browser", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.42
                @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
                public JSONObject ZAy() {
                    JSONArray jSONArrayOptJSONArray;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int iPc = edVar.pc();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(MetricsSQLiteCacheKt.METRICS_COUNT, pOH.cMH(com.bytedance.sdk.openadsdk.core.uLe.ZAy()));
                        jSONObject2.put("interceptor", iPc);
                        jSONObject2.put("success", edVar.ys());
                        jSONObject2.put("link", edVar.ZAy());
                        jSONObject2.put("interaction_type", iDs);
                        jSONObject2.put("real_interaction_type", edVar.qQ());
                        if (edVar.pc() == 9) {
                            jSONObject2.put("is_act_signals_api_available", edVar.CjQ());
                            jSONObject2.put("is_act_signals_callback", edVar.JEb());
                        }
                        if (!TextUtils.isEmpty(edVar.HFI())) {
                            jSONObject2.put("exception_msg", edVar.HFI());
                        }
                        if (iPc == 2 || iPc == 5) {
                            String strMN = hjqEd.mN();
                            if (!TextUtils.isEmpty(strMN) && (jSONArrayOptJSONArray = new JSONObject(strMN).optJSONArray("creatives")) != null && jSONArrayOptJSONArray.length() > 0) {
                                jSONObject2.put(Constants.REFERRER_API_META, jSONArrayOptJSONArray.optJSONObject(hjqEd.ed()));
                            }
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable th) {
                        VN.JXf("TTAD.AdEvent", th.getMessage());
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void ZAy(JSONObject jSONObject, int i7, int i9) {
        try {
            jSONObject.put("skip_show_time", i7);
            jSONObject.put("skip_time", i9);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("skip_after_time", i9 - (i7 * 1000));
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (JSONException unused) {
        }
    }

    public static void ZAy(hjQ hjq, String str, int i7, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i7);
        } catch (JSONException unused) {
        }
        ed(hjq, str, "open_ad_land_page_links", jSONObject);
    }

    public static void ZAy(hjQ hjq, String str, final boolean z3, final boolean z7, final boolean z10, final boolean z11, final int i7, final Map<String, Object> map) {
        ZAy(System.currentTimeMillis(), hjq, str, "start_show_plb", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.43
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("isSkip", z3);
                    jSONObject2.put("force", z7);
                    jSONObject2.put("isFromLandingPage", z10);
                    jSONObject2.put("finishing", z11);
                    jSONObject2.put(IPortraitService.FROM, i7);
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void ZAy(final hjQ hjq, final boolean z3, String str, final String str2, final long j, final String str3, final String str4, final int i7, final String str5) {
        ZAy(System.currentTimeMillis(), hjq, str, "load_ugen_template", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.JXf.45
            /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0091 A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:3:0x000e, B:27:0x0055, B:29:0x005d, B:41:0x00d0, B:43:0x00ef, B:44:0x00f9, B:30:0x0073, B:32:0x007b, B:33:0x0091, B:35:0x0095, B:37:0x009d, B:38:0x00b3, B:40:0x00bb, B:10:0x0025, B:15:0x0032, B:18:0x003c), top: B:56:0x000e }] */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00ef A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:3:0x000e, B:27:0x0055, B:29:0x005d, B:41:0x00d0, B:43:0x00ef, B:44:0x00f9, B:30:0x0073, B:32:0x007b, B:33:0x0091, B:35:0x0095, B:37:0x009d, B:38:0x00b3, B:40:0x00bb, B:10:0x0025, B:15:0x0032, B:18:0x003c), top: B:56:0x000e }] */
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public org.json.JSONObject ZAy() {
                /*
                    Method dump skipped, instruction units count: 293
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.pc.JXf.AnonymousClass45.ZAy():org.json.JSONObject");
            }
        });
    }

    private static boolean ZAy(int i7, String str) {
        int iUH;
        try {
            Set<String> setOcr = com.bytedance.sdk.openadsdk.core.settings.TH.JA().ocr();
            if ((i7 == 1 && setOcr != null && setOcr.contains(str)) || (iUH = com.bytedance.sdk.openadsdk.core.settings.TH.JA().uH(str)) == 0) {
                return true;
            }
            if (iUH != 100) {
                return ((int) ((Math.random() * 100.0d) + 1.0d)) > iUH;
            }
            return false;
        } catch (Throwable th) {
            VN.JXf("TTAD.AdEvent", th.getMessage());
            return false;
        }
    }

    public static void ZAy(int i7, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_show_order", i7);
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (Throwable unused) {
        }
    }
}
