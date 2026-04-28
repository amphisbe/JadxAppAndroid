package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import b.C0821b;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.JEb;
import com.bytedance.sdk.openadsdk.core.model.QgL;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import o.AbstractC4089a;
import o.h;
import o.q;
import o.r;
import o.s;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AdActAction {
    private ActServiceConnection CjQ;
    private Long GEA;
    private hjQ JXf;
    private BindCustomTabsServiceCallback NJ;
    private Context ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18503pc;
    private r qQ;
    private String ys;
    private h HFI = null;
    private boolean JEb = false;
    private boolean cMH = false;
    private boolean par = false;
    private boolean QgL = false;
    private boolean TH = false;
    private long bzE = 0;
    private ed uLe = new ed() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.1
        @Override // com.bytedance.sdk.openadsdk.core.act.ed
        public void ZAy(final h hVar) {
            if (Dvk.HFI()) {
                AdActAction.this.ZAy(hVar);
            } else {
                Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AdActAction.this.ZAy(hVar);
                    }
                });
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.act.ed
        public void ZAy() {
            AdActAction.this.HFI = null;
            AdActAction.this.CjQ = null;
            AdActAction.this.qQ = null;
        }
    };
    public s ZAy = new PAGEngagementSignalsCallback();
    private AbstractC4089a YF = new PAGCustomTabsCallback();

    public interface BindCustomTabsServiceCallback {
        void onBindFail(int i7, String str);

        void onBindSuccess(r rVar);
    }

    public class PAGCustomTabsCallback extends AbstractC4089a {
        public PAGCustomTabsCallback() {
        }

        @Override // o.AbstractC4089a
        public void onNavigationEvent(int i7, Bundle bundle) {
            if (i7 == 1) {
                AdActAction.this.GEA = Long.valueOf(SystemClock.elapsedRealtime());
                if (AdActAction.this.QgL || AdActAction.this.JXf == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    AdActAction.this.ZAy("load_start", jSONObject, 0L);
                    AdActAction.this.QgL = true;
                    return;
                } catch (Throwable th) {
                    VN.JXf("AdActAction", th.getMessage());
                    return;
                }
            }
            if (i7 == 2) {
                if (AdActAction.this.cMH || AdActAction.this.GEA == null || AdActAction.this.JXf == null) {
                    return;
                }
                long jLongValue = AdActAction.this.GEA.longValue() - SystemClock.elapsedRealtime();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("first_page", true);
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.put("url", AdActAction.this.ys);
                    jSONObject2.put("preload_h5_type", AdActAction.this.JXf.RMZ());
                    AdActAction.this.ZAy("load_finish", jSONObject2, jLongValue);
                    AdActAction.this.cMH = true;
                    return;
                } catch (Throwable th2) {
                    VN.JXf("AdActAction", th2.getMessage());
                    return;
                }
            }
            if (i7 != 3) {
                if (i7 != 6) {
                    return;
                }
                AdActAction.this.ZAy();
                if (AdActAction.this.TH || AdActAction.this.JXf == null || AdActAction.this.par || AdActAction.this.cMH || AdActAction.this.GEA == null) {
                    return;
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(AdActAction.this.JXf, pOH.ZAy(AdActAction.this.JXf), SystemClock.elapsedRealtime() - AdActAction.this.GEA.longValue(), 0, 1);
                return;
            }
            if (AdActAction.this.par || AdActAction.this.JXf == null) {
                return;
            }
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.putOpt("render_type", "h5");
                jSONObject3.putOpt("render_type_2", 0);
                jSONObject3.put("url", AdActAction.this.ys);
                jSONObject3.put("preload_h5_type", AdActAction.this.JXf.RMZ());
                AdActAction.this.ZAy("load_fail", jSONObject3, 0L);
                AdActAction.this.par = true;
            } catch (Throwable th3) {
                VN.JXf("AdActAction", th3.getMessage());
            }
        }
    }

    public class PAGEngagementSignalsCallback implements s {
        public PAGEngagementSignalsCallback() {
        }

        @Override // o.s
        public void onGreatestScrollPercentageIncreased(int i7, Bundle bundle) {
        }

        @Override // o.s
        public void onSessionEnded(boolean z3, Bundle bundle) {
        }

        @Override // o.s
        public void onVerticalScrollEvent(boolean z3, Bundle bundle) {
            AdActAction.this.bzE = System.currentTimeMillis();
            if (AdActAction.this.JXf == null || AdActAction.this.JEb) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", AdActAction.this.ys);
                jSONObject.put("down_time", AdActAction.this.bzE);
                long jCurrentTimeMillis = System.currentTimeMillis();
                jSONObject.put("up_time", jCurrentTimeMillis);
                com.bytedance.sdk.openadsdk.pc.JXf.ed(AdActAction.this.JXf, "landingpage", "in_web_click", jSONObject, jCurrentTimeMillis - AdActAction.this.bzE);
            } catch (Throwable th) {
                VN.JXf("AdActAction", th.getMessage());
            }
            if (!TextUtils.isEmpty(hjQ.ZAy(AdActAction.this.ed, AdActAction.this.JXf))) {
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(CampaignEx.JSON_NATIVE_VIDEO_CLICK, AdActAction.this.JXf, new QgL.ZAy().ed(AdActAction.this.bzE).ZAy(System.currentTimeMillis()).ed(JEb.ed().ZAy() ? 1 : 2).JXf(DZJ.cMH(AdActAction.this.ed)).ZAy(DZJ.CjQ(AdActAction.this.ed)).ed(DZJ.JEb(AdActAction.this.ed)).ZAy(), "landingpage", true, (Map<String, Object>) new HashMap(), 2);
            }
            AdActAction.this.JEb = true;
        }
    }

    public AdActAction(Context context, hjQ hjq, String str, String str2) {
        this.ed = context;
        this.JXf = hjq;
        this.f18503pc = str;
        this.ys = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(h hVar) {
        this.HFI = hVar;
        this.qQ = hVar.c(this.YF);
        com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVarZAy = ZAy(9);
        try {
            r rVar = this.qQ;
            Bundle bundle = Bundle.EMPTY;
            Bundle bundleA = rVar.a(bundle);
            try {
                if (((C0821b) rVar.f35262b).b(rVar.f35263c, bundleA)) {
                    r rVar2 = this.qQ;
                    s sVar = this.ZAy;
                    Bundle bundleA2 = rVar2.a(bundle);
                    q qVar = new q(sVar);
                    try {
                        boolean zH = ((C0821b) rVar2.f35262b).h(rVar2.f35263c, qVar, bundleA2);
                        edVarZAy.JXf(1);
                        ZAy.ZAy(1);
                        if (zH) {
                            edVarZAy.pc(1);
                            ZAy.ed(1);
                        } else {
                            ZAy.ed(0);
                        }
                    } catch (SecurityException e2) {
                        throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e2);
                    }
                } else {
                    edVarZAy.JXf(0);
                    ZAy.ZAy(0);
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(edVarZAy);
                BindCustomTabsServiceCallback bindCustomTabsServiceCallback = this.NJ;
                if (bindCustomTabsServiceCallback != null) {
                    bindCustomTabsServiceCallback.onBindSuccess(this.qQ);
                }
            } catch (SecurityException e10) {
                throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e10);
            }
        } catch (Throwable th) {
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback2 = this.NJ;
            if (bindCustomTabsServiceCallback2 != null) {
                bindCustomTabsServiceCallback2.onBindFail(11, th.getMessage());
            }
        }
    }

    public void ZAy(BindCustomTabsServiceCallback bindCustomTabsServiceCallback) {
        this.NJ = bindCustomTabsServiceCallback;
        if (this.ed == null || this.JXf == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(ZAy(8));
            String strZAy = ZAy.ZAy(this.ed);
            if (strZAy == null) {
                return;
            }
            ActServiceConnection actServiceConnection = new ActServiceConnection(this.uLe);
            this.CjQ = actServiceConnection;
            h.a(this.ed, strZAy, actServiceConnection);
        } catch (Throwable th) {
            String message = th.getMessage();
            VN.JXf("AdActAction", message);
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback2 = this.NJ;
            if (bindCustomTabsServiceCallback2 != null) {
                bindCustomTabsServiceCallback2.onBindFail(10, message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy() {
        try {
            ActServiceConnection actServiceConnection = this.CjQ;
            if (actServiceConnection == null) {
                return;
            }
            this.ed.unbindService(actServiceConnection);
            this.HFI = null;
            this.qQ = null;
            this.CjQ = null;
        } catch (Throwable th) {
            VN.JXf("AdActAction", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(String str, final JSONObject jSONObject, final long j) {
        if (this.JXf == null || TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        hjQ hjq = this.JXf;
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(jCurrentTimeMillis, hjq, pOH.ZAy(hjq), str, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.2
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2;
                Throwable th;
                try {
                    jSONObject.put("is_playable", Ztl.ed(AdActAction.this.JXf) ? 1 : 0);
                    jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(AdActAction.this.JXf) ? 1 : 0);
                    jSONObject2 = new JSONObject();
                } catch (Throwable th2) {
                    jSONObject2 = null;
                    th = th2;
                }
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    long j9 = j;
                    if (j9 > 0) {
                        jSONObject2.put("duration", j9);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    VN.JXf("AdActAction", th.getMessage());
                }
                return jSONObject2;
            }
        });
    }

    private com.bytedance.sdk.openadsdk.GEA.ZAy.ed ZAy(int i7) {
        com.bytedance.sdk.openadsdk.GEA.ZAy.ed edVar = new com.bytedance.sdk.openadsdk.GEA.ZAy.ed();
        edVar.ZAy(this.f18503pc);
        edVar.ZAy(this.JXf);
        edVar.ed(pOH.ZAy(this.JXf));
        edVar.ZAy(i7);
        edVar.ZAy(false);
        edVar.ed(8);
        return edVar;
    }
}
