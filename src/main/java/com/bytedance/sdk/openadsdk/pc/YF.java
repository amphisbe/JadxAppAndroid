package com.bytedance.sdk.openadsdk.pc;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class YF implements com.bytedance.sdk.openadsdk.pc.pc.ys {
    private JSONArray CjQ;
    private JSONObject HFI;
    private Boolean JXf;
    private String ZAy;
    private hjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Boolean f18649pc;
    private JSONArray qQ;
    private Boolean ys;

    public YF(int i7, String str, hjQ hjq) {
        Boolean bool = Boolean.FALSE;
        this.JXf = bool;
        this.f18649pc = bool;
        this.ys = bool;
        this.ZAy = str;
        this.ed = hjq;
        this.HFI = new JSONObject();
        this.qQ = new JSONArray();
        this.CjQ = new JSONArray();
        ZAy(this.HFI, "webview_source", Integer.valueOf(i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean uLe() {
        if (this.ys.booleanValue()) {
            return true;
        }
        return this.f18649pc.booleanValue() && this.JXf.booleanValue();
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.JXf
    public void CjQ() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.2
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "native_endcard_close", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.pc
    public void GEA() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.16
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "render_failed", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.JXf
    public void JEb() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.3
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF.this.ZAy(jSONObject, "type", "native_enterBackground");
                YF yf = YF.this;
                yf.ZAy(yf.qQ, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.pc
    public void NJ() {
        try {
            com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.17
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                    YF yf = YF.this;
                    yf.ZAy(yf.HFI, "render_did_finish", jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ys
    public void QgL() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.10
            @Override // java.lang.Runnable
            public void run() {
                if (YF.this.uLe()) {
                    if (YF.this.qQ != null && YF.this.qQ.length() != 0) {
                        try {
                            YF.this.HFI.put("native_switchBackgroundAndForeground", YF.this.qQ);
                        } catch (Exception unused) {
                        }
                    }
                    if (YF.this.CjQ != null && YF.this.CjQ.length() != 0) {
                        try {
                            YF.this.HFI.put("intercept_source", YF.this.CjQ);
                        } catch (Exception unused2) {
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("webview_time_track", YF.this.HFI);
                    } catch (JSONException e2) {
                        VN.ZAy("WebviewTimeTrack", "trySendTrackInfo json error", e2);
                    }
                    if (com.bytedance.sdk.openadsdk.core.JEb.ed().uLe() && YF.this.HFI != null) {
                        JSONObject unused3 = YF.this.HFI;
                    }
                    JXf.ed(YF.this.ed, YF.this.ZAy, "webview_time_track", jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ed
    public void TH() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.14
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "native_render_end", jSONObject);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                YF.this.ZAy(jSONObject2, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis2));
                YF yf2 = YF.this;
                yf2.ZAy(yf2.HFI, "render_success", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ed
    public void bzE() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.15
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "no_native_render", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.JXf
    public void cMH() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.4
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF.this.ZAy(jSONObject, "type", "native_enterForeground");
                YF yf = YF.this;
                yf.ZAy(yf.qQ, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ys
    public void par() {
        this.JXf = Boolean.TRUE;
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.JXf
    public void qQ() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.30
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "native_endcard_show", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.HFI
    public void HFI() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.28
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "webview_load_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ed
    public void JXf() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.25
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "native_render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.pc
    public void ed() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.12
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "render_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.JXf
    public void pc() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.26
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "native_render_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ZAy
    public void qQ(final String str) {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.22
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.HFI
    public void ys() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.27
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "webview_load_start", (Object) jSONObject, false);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ZAy
    public void HFI(final String str) {
        try {
            com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.20
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                    YF yf = YF.this;
                    yf.ZAy(yf.HFI, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ZAy
    public void JXf(final String str) {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.11
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.HFI
    public void ed(final String str, final long j, final long j9, final int i7) {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.6
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j9 < j) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, "start_ts", Long.valueOf(j));
                YF.this.ZAy(jSONObject, "end_ts", Long.valueOf(j9));
                YF.this.ZAy(jSONObject, "intercept_type", Integer.valueOf(i7));
                YF.this.ZAy(jSONObject, "type", "intercept_js");
                YF.this.ZAy(jSONObject, "url", str);
                YF.this.ZAy(jSONObject, "duration", Long.valueOf(j9 - j));
                YF yf = YF.this;
                yf.ZAy(yf.CjQ, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ZAy
    public void pc(final String str) {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.18
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ZAy
    public void ys(final String str) {
        try {
            com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.19
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                    YF yf = YF.this;
                    yf.ZAy(yf.HFI, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ZAy
    public void JXf(final int i7, final String str) {
        try {
            com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.21
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                    YF.this.ZAy(jSONObject, Module.ResponseKey.Code, Integer.valueOf(i7));
                    YF yf = YF.this;
                    yf.ZAy(yf.HFI, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.HFI
    public void ed(final String str) {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.8
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF.this.ZAy(jSONObject, "jsb", str);
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "webview_jsb_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.HFI
    public void ed(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.9
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2;
                if (YF.this.HFI == null || (jSONObject2 = jSONObject) == null) {
                    return;
                }
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    YF yf = YF.this;
                    yf.ZAy(yf.HFI, next, jSONObject.opt(next));
                }
                YF.this.f18649pc = Boolean.TRUE;
                YF.this.QgL();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.pc
    public void ZAy() {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF yf = YF.this;
                yf.ZAy(jSONObject, "render_sequence", Integer.valueOf(yf.ed.ju()));
                if (YF.this.ed != null) {
                    if (YF.this.ed.Tw() != null) {
                        if (YF.this.ed.Tw().QgL()) {
                            YF.this.ZAy(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.ys.ys.ZAy().pc()));
                            YF.this.ZAy(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.ys.ys.ZAy().pc()));
                        } else {
                            YF.this.ZAy(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.ys.ys.ZAy().JXf()));
                            YF.this.ZAy(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.ys.ys.ZAy().JXf()));
                        }
                    } else if (YF.this.ed.DE() != null) {
                        YF.this.ZAy(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.ys.ys.ZAy().pc()));
                        YF.this.ZAy(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.ys.ys.ZAy().pc()));
                    }
                }
                YF yf2 = YF.this;
                yf2.ZAy(yf2.HFI, "render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ZAy
    public void ed(final int i7, final String str) {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.13
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF.this.ZAy(jSONObject, Module.ResponseKey.Code, Integer.valueOf(i7));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.pc
    public void ZAy(final int i7, final String str) {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.23
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF.this.ZAy(jSONObject, Module.ResponseKey.Code, Integer.valueOf(i7));
                String str2 = str;
                if (str2 != null) {
                    YF.this.ZAy(jSONObject, "reason", str2);
                }
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "render_error", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.HFI
    public void ZAy(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.29
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                YF.this.ZAy(jSONObject2, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(System.currentTimeMillis()));
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "webview_load_error", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.HFI
    public void ZAy(final String str, final long j, final long j9, final int i7) {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.5
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str) || j9 < j) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, "start_ts", Long.valueOf(j));
                YF.this.ZAy(jSONObject, "end_ts", Long.valueOf(j9));
                YF.this.ZAy(jSONObject, "intercept_type", Integer.valueOf(i7));
                YF.this.ZAy(jSONObject, "type", "intercept_html");
                YF.this.ZAy(jSONObject, "url", str);
                YF.this.ZAy(jSONObject, "duration", Long.valueOf(j9 - j));
                YF yf = YF.this;
                yf.ZAy(yf.CjQ, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.HFI
    public void ZAy(final String str) {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.7
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF.this.ZAy(jSONObject, "jsb", str);
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "webview_jsb_start", jSONObject);
            }
        });
    }

    public YF() {
        this.ZAy = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.JXf = bool;
        this.f18649pc = bool;
        this.ys = bool;
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.ys
    public void ZAy(boolean z3) {
        this.ys = Boolean.valueOf(z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(JSONObject jSONObject, String str, Object obj, boolean z3) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z3) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(JSONObject jSONObject, String str, Object obj) {
        ZAy(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.length() >= 10) {
            return;
        }
        try {
            jSONArray.put(obj);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.pc.pc.HFI
    public void ZAy(final int i7) {
        com.bytedance.sdk.component.utils.JEb.ZAy().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.YF.24
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                YF.this.ZAy(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(jCurrentTimeMillis));
                YF.this.ZAy(jSONObject, "isWebViewCache", Integer.valueOf(i7));
                if (YF.this.ed != null) {
                    if (YF.this.ed.nsT()) {
                        YF.this.ZAy(jSONObject, "engine_version", "v3");
                    } else {
                        YF.this.ZAy(jSONObject, "engine_version", "v1");
                    }
                }
                YF yf = YF.this;
                yf.ZAy(yf.HFI, "before_webview_request", jSONObject);
            }
        });
    }
}
