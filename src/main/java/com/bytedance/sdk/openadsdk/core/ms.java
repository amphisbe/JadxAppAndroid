package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.core.model.NJ;
import com.bytedance.sdk.openadsdk.pc.ZAy;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.vodsetting.Module;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ms implements com.bytedance.sdk.component.adexpress.ys.ed, uH.ZAy, com.bytedance.sdk.openadsdk.cMH.ed {
    private static final Map<String, Boolean> JEb;
    private com.bytedance.sdk.openadsdk.QgL.qQ Bc;
    private com.bytedance.sdk.openadsdk.core.widget.ys CjQ;
    private String DZJ;
    private JXf Dh;
    private com.bytedance.sdk.openadsdk.pc.pc.ys Dvk;
    private String GEA;
    private int NJ;
    private com.bytedance.sdk.component.ZAy.uLe OB;
    private WeakReference<View> QgL;
    private com.bytedance.sdk.openadsdk.QgL.cMH RMZ;
    private com.bytedance.sdk.openadsdk.core.QgL.pc.ed RW;
    private String TH;
    private com.bytedance.sdk.component.adexpress.ed.par VN;
    private com.bytedance.sdk.openadsdk.QgL.ys Vgq;
    private boolean XC;
    private com.bytedance.sdk.openadsdk.core.model.hjQ YF;
    protected Map<String, Object> ZAy;
    private com.bytedance.sdk.openadsdk.core.ed.pc Ztl;
    private boolean Zv;
    private com.bytedance.sdk.openadsdk.core.widget.ZAy.ZAy bE;
    private JSONObject blP;
    private int bzE;
    private com.bytedance.sdk.openadsdk.cMH.JXf cMH;
    boolean ed;
    private com.bytedance.sdk.openadsdk.cMH.pc hjQ;
    private com.bytedance.sdk.openadsdk.QgL.JXf lU;
    private JSONObject lw;
    private HashMap<String, cMH> ms;
    private com.bytedance.sdk.openadsdk.core.CjQ.GEA nZD;
    private com.bytedance.sdk.openadsdk.QgL.ed pOH;
    private String par;
    private String qQ;
    private JSONObject uH;
    private ZAy uk;
    private Context yZ;
    private com.bytedance.sdk.openadsdk.QgL.ZAy ycf;
    private WeakReference<com.bytedance.sdk.component.JEb.HFI> ys;
    private com.bytedance.sdk.openadsdk.QgL.HFI zJF;
    private boolean uLe = true;
    private boolean gp = true;
    private boolean uBq = false;
    private boolean SEt = false;
    boolean JXf = false;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    boolean f18564pc = false;
    private boolean NK = false;
    private final com.bytedance.sdk.component.utils.uH HFI = new com.bytedance.sdk.component.utils.uH(Looper.getMainLooper(), this);

    public static class JXf implements Runnable {
        private final com.bytedance.sdk.openadsdk.core.CjQ.GEA ZAy;
        private final JSONObject ed;

        public JXf(com.bytedance.sdk.openadsdk.core.CjQ.GEA gea, JSONObject jSONObject) {
            this.ZAy = gea;
            this.ed = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            ms.ed(this.ZAy, this.ed);
        }
    }

    public interface ZAy {
        void ZAy();
    }

    public static class ed {
        public String JXf;
        public String ZAy;
        public String ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        public JSONObject f18565pc;
        public int ys;
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        JEb = concurrentHashMap;
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put("log_event", bool);
        concurrentHashMap.put("private", bool);
        concurrentHashMap.put("dispatch_message", bool);
        concurrentHashMap.put("custom_event", bool);
        concurrentHashMap.put("log_event_v3", bool);
    }

    public ms(Context context) {
        this.yZ = context;
    }

    private void GEA(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.QgL.JXf jXf = this.lU;
        if (jXf == null || jSONObject == null) {
            return;
        }
        jXf.ZAy(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt(Module.ResponseKey.Code, -1), jSONObject.optString("msg", ""));
    }

    private WebView NJ() {
        com.bytedance.sdk.component.JEb.HFI hfi;
        WeakReference<com.bytedance.sdk.component.JEb.HFI> weakReference = this.ys;
        if (weakReference == null || (hfi = weakReference.get()) == null) {
            return null;
        }
        return hfi.getWebView();
    }

    private void QgL(JSONObject jSONObject) throws Exception {
        ZAy(jSONObject, this.YF);
    }

    private void TH(JSONObject jSONObject) throws Exception {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.Ztl.par(this.YF))) {
            return;
        }
        jSONObject.put("playable_style", com.bytedance.sdk.openadsdk.core.model.Ztl.par(this.YF));
    }

    private void VN() {
        com.bytedance.sdk.openadsdk.QgL.cMH cmh = this.RMZ;
        if (cmh == null) {
            return;
        }
        cmh.ZAy();
    }

    private void Vgq() {
        if (this.cMH == null) {
            this.cMH = com.bytedance.sdk.openadsdk.cMH.ZAy.ZAy(this, this.YF);
        }
    }

    private static List<String> YF() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    private Context blP() {
        WeakReference<com.bytedance.sdk.component.JEb.HFI> weakReference = this.ys;
        Activity activityZAy = (weakReference == null || weakReference.get() == null) ? null : com.bytedance.sdk.component.utils.ed.ZAy(this.ys.get());
        return activityZAy == null ? this.yZ : activityZAy;
    }

    private void bzE(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar;
        if (jSONObject == null || (ysVar = this.Dvk) == null) {
            return;
        }
        ysVar.ed(jSONObject);
    }

    private void hjQ() {
        if (this.yZ == null || TextUtils.isEmpty(uLe.pc().gp())) {
            return;
        }
        TTWebsiteActivity.ZAy(this.yZ, this.YF, this.DZJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lw() {
        com.bytedance.sdk.openadsdk.core.CjQ.GEA gea = this.nZD;
        if (gea != null) {
            gea.ZAy();
        }
    }

    private void nZD() {
        com.bytedance.sdk.openadsdk.QgL.cMH cmh = this.RMZ;
        if (cmh == null) {
            return;
        }
        cmh.ed();
    }

    private JSONObject uLe() {
        try {
            View view = this.QgL.get();
            com.bytedance.sdk.component.JEb.HFI hfi = this.ys.get();
            if (view != null && hfi != null) {
                int[] iArrEd = DZJ.ed(view);
                int[] iArrEd2 = DZJ.ed((View) hfi);
                if (iArrEd != null && iArrEd2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(TextureRenderKeys.KEY_IS_X, DZJ.JXf(uLe.ZAy(), iArrEd[0] - iArrEd2[0]));
                    jSONObject.put(TextureRenderKeys.KEY_IS_Y, DZJ.JXf(uLe.ZAy(), iArrEd[1] - iArrEd2[1]));
                    jSONObject.put(SRStrategy.MEDIAINFO_KEY_WIDTH, DZJ.JXf(uLe.ZAy(), view.getWidth()));
                    jSONObject.put("h", DZJ.JXf(uLe.ZAy(), view.getHeight()));
                    jSONObject.put("isExist", true);
                    return jSONObject;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private JSONObject ycf() {
        return ed(this.YF);
    }

    private boolean zJF() {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.YF;
        if (hjq == null || hjq.OKb() == null || com.bytedance.sdk.openadsdk.core.model.Ztl.ed(this.YF) || this.uBq || this.YF.OKb().optInt("parent_type") != 2) {
            return false;
        }
        int iGQ = this.YF.GQ();
        if (iGQ != 8 && iGQ != 7) {
            return false;
        }
        this.uBq = true;
        return true;
    }

    public void CjQ() {
        com.bytedance.sdk.openadsdk.core.CjQ.GEA gea = this.nZD;
        if (gea != null) {
            gea.ed();
        }
    }

    public boolean HFI() {
        return this.JXf;
    }

    public boolean JEb() {
        return this.NK;
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            QgL(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            ed(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public boolean cMH() {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.YF;
        return hjq != null && hjq.tnr() == 1;
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public void changeVideoState(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            com.bytedance.sdk.openadsdk.utils.Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ms.4
                @Override // java.lang.Runnable
                public void run() {
                    ms.this.NJ(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public void clickEvent(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            com.bytedance.sdk.openadsdk.utils.Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ms.5
                @Override // java.lang.Runnable
                public void run() {
                    ms.this.ys(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            VN(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        uLe(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public String getData(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.lw.toString();
        }
        try {
            JSONObject jSONObjectZAy = com.bytedance.sdk.openadsdk.core.CjQ.ZAy.ed.ZAy(this.lw, new JSONObject(str));
            return jSONObjectZAy == null ? this.lw.toString() : jSONObjectZAy.toString();
        } catch (Exception unused) {
            return this.lw.toString();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public String getTemplateInfo() {
        ZAy("getTemplateInfo", true);
        try {
            JSONObject jSONObject = this.lw;
            if (jSONObject != null) {
                jSONObject.put("setting", ycf());
                com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.YF;
                if (hjq != null && hjq.UP() != null) {
                    this.lw.put("dynamic_configs", this.YF.UP());
                }
                com.bytedance.sdk.openadsdk.core.model.hjQ hjq2 = this.YF;
                if (hjq2 != null) {
                    this.lw.put("extension", hjq2.nk());
                }
            }
            ZAy("getTemplateInfo", false);
            return this.lw.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public void initRenderFinish() {
        com.bytedance.sdk.openadsdk.utils.Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ms.7
            @Override // java.lang.Runnable
            public void run() {
                if (ms.this.bE != null) {
                    ms.this.bE.ZAy();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public void muteVideo(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JXf jXf = this.Dh;
            if (jXf != null) {
                com.bytedance.sdk.openadsdk.utils.Dvk.ed(jXf);
            }
            JXf jXf2 = new JXf(this.nZD, jSONObject);
            this.Dh = jXf2;
            com.bytedance.sdk.openadsdk.utils.Dvk.ZAy(jXf2);
        } catch (Exception unused) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.AndroidObject", "");
        }
    }

    public void par() {
        zJF();
    }

    public void qQ() {
        com.bytedance.sdk.openadsdk.QgL.JXf jXf;
        if (this.Zv && (jXf = this.lU) != null) {
            jXf.ZAy();
            return;
        }
        Context context = this.yZ;
        if ((context instanceof Activity) && com.bytedance.sdk.openadsdk.utils.lw.ZAy((Activity) context)) {
            ((Activity) this.yZ).finish();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            YF(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public void skipVideo() {
        com.bytedance.sdk.openadsdk.utils.Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ms.6
            @Override // java.lang.Runnable
            public void run() {
                ms.this.lw();
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    @JavascriptInterface
    public void videoFrameChanged(String str) {
        if (this.Bc == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            com.bytedance.sdk.component.adexpress.ed.bzE bze = new com.bytedance.sdk.component.adexpress.ed.bzE();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("videoInfo");
            if (jSONObjectOptJSONObject != null) {
                double dOptDouble = jSONObjectOptJSONObject.optDouble(TextureRenderKeys.KEY_IS_X);
                double dOptDouble2 = jSONObjectOptJSONObject.optDouble(TextureRenderKeys.KEY_IS_Y);
                double dOptDouble3 = jSONObjectOptJSONObject.optDouble("width");
                double dOptDouble4 = jSONObjectOptJSONObject.optDouble("height");
                if (blP(jSONObjectOptJSONObject)) {
                    bze.ZAy((float) jSONObjectOptJSONObject.optDouble("borderRadiusTopLeft"));
                    bze.ed((float) jSONObjectOptJSONObject.optDouble("borderRadiusTopRight"));
                    bze.JXf((float) jSONObjectOptJSONObject.optDouble("borderRadiusBottomLeft"));
                    bze.pc((float) jSONObjectOptJSONObject.optDouble("borderRadiusBottomRight"));
                }
                bze.JXf(dOptDouble);
                bze.pc(dOptDouble2);
                bze.ys(dOptDouble3);
                bze.HFI(dOptDouble4);
            }
            com.bytedance.sdk.openadsdk.QgL.qQ qQVar = this.Bc;
            if (qQVar != null) {
                qQVar.ZAy(bze);
            }
        } catch (Throwable unused) {
        }
    }

    private void JEb(String str) {
        int iIndexOf;
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    WebView webViewNJ = NJ();
                    if (webViewNJ != null) {
                        com.bytedance.sdk.component.utils.bzE.ZAy(webViewNJ, "javascript:ToutiaoJSBridge._fetchQueue()");
                        return;
                    }
                    return;
                }
                if (!str.startsWith("bytedance://private/setresult/") || (iIndexOf = str.indexOf(38, 30)) <= 0) {
                    return;
                }
                String strSubstring = str.substring(30, iIndexOf);
                String strSubstring2 = str.substring(iIndexOf + 1);
                if (!strSubstring.equals("SCENE_FETCHQUEUE") || strSubstring2.length() <= 0) {
                    return;
                }
                qQ(strSubstring2);
            } catch (Exception unused) {
            }
        }
    }

    private void YF(JSONObject jSONObject) {
        int i7;
        double dOptDouble;
        double dOptDouble2;
        boolean z3;
        double d9;
        ms msVar = this;
        if (msVar.VN == null || jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = msVar.Dvk;
        if (ysVar != null) {
            ysVar.NJ();
        }
        com.bytedance.sdk.component.adexpress.ed.bzE bze = new com.bytedance.sdk.component.adexpress.ed.bzE();
        bze.ZAy(1);
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isRenderSuc");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AdSize");
            if (jSONObjectOptJSONObject != null) {
                dOptDouble = jSONObjectOptJSONObject.optDouble("width");
                dOptDouble2 = jSONObjectOptJSONObject.optDouble("height");
            } else {
                dOptDouble = 0.0d;
                dOptDouble2 = 0.0d;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("videoInfo");
            if (jSONObjectOptJSONObject2 != null) {
                try {
                    double dOptDouble3 = jSONObjectOptJSONObject2.optDouble(TextureRenderKeys.KEY_IS_X);
                    double dOptDouble4 = jSONObjectOptJSONObject2.optDouble(TextureRenderKeys.KEY_IS_Y);
                    z3 = zOptBoolean;
                    double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("width");
                    double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("height");
                    if (msVar.blP(jSONObjectOptJSONObject2)) {
                        d9 = dOptDouble2;
                        bze.ZAy((float) jSONObjectOptJSONObject2.optDouble("borderRadiusTopLeft"));
                        bze.ed((float) jSONObjectOptJSONObject2.optDouble("borderRadiusTopRight"));
                        bze.JXf((float) jSONObjectOptJSONObject2.optDouble("borderRadiusBottomLeft"));
                        bze.pc((float) jSONObjectOptJSONObject2.optDouble("borderRadiusBottomRight"));
                    } else {
                        d9 = dOptDouble2;
                    }
                    bze.JXf(dOptDouble3);
                    bze.pc(dOptDouble4);
                    bze.ys(dOptDouble5);
                    bze.HFI(dOptDouble6);
                } catch (Exception unused) {
                    i7 = 101;
                    msVar = this;
                    bze.ed(i7);
                    bze.ZAy(CjQ.ZAy(i7));
                    msVar.VN.ZAy(bze);
                }
            } else {
                z3 = zOptBoolean;
                d9 = dOptDouble2;
            }
            try {
                String strOptString = jSONObject.optString("msg", CjQ.ZAy(101));
                int iOptInt = jSONObject.optInt(Module.ResponseKey.Code, 101);
                try {
                    bze.ZAy(z3);
                    bze.ZAy(dOptDouble);
                    bze.ed(d9);
                    bze.ZAy(strOptString);
                    bze.ed(iOptInt);
                    msVar = this;
                    msVar.VN.ZAy(bze);
                } catch (Exception unused2) {
                    msVar = this;
                    i7 = 101;
                    bze.ed(i7);
                    bze.ZAy(CjQ.ZAy(i7));
                    msVar.VN.ZAy(bze);
                }
            } catch (Exception unused3) {
                msVar = this;
                i7 = 101;
                bze.ed(i7);
                bze.ZAy(CjQ.ZAy(i7));
                msVar.VN.ZAy(bze);
            }
        } catch (Exception unused4) {
        }
    }

    public void HFI(String str) {
        this.DZJ = str;
    }

    public ms JXf(String str) {
        this.par = str;
        return this;
    }

    public void QgL() {
        com.bytedance.sdk.openadsdk.cMH.JXf jXf = this.cMH;
        if (jXf != null) {
            jXf.ZAy();
        }
        JXf jXf2 = this.Dh;
        if (jXf2 != null) {
            com.bytedance.sdk.openadsdk.utils.Dvk.ed(jXf2);
            this.Dh = null;
        }
        this.yZ = null;
        this.RW = null;
    }

    public void par(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("sendLogV3") { // from class: com.bytedance.sdk.openadsdk.core.ms.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extJson");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("category") && jSONObjectOptJSONObject.has(ITTVideoEngineEventSource.KEY_TAG) && jSONObjectOptJSONObject.has("label")) {
                    String strOptString = jSONObjectOptJSONObject.optString("category");
                    String strOptString2 = jSONObjectOptJSONObject.optString(ITTVideoEngineEventSource.KEY_TAG);
                    String strOptString3 = jSONObjectOptJSONObject.optString("label");
                    long jOptLong = jSONObject.optLong(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                    long jOptLong2 = jSONObject.optLong("extValue");
                    try {
                        jSONObjectOptJSONObject.put("ua_policy", ms.this.NJ);
                    } catch (Exception unused) {
                    }
                    new ZAy.C0147ZAy(System.currentTimeMillis(), ms.this.YF).pc(strOptString).ed(strOptString2).JXf(strOptString3).ys(String.valueOf(jOptLong)).HFI(String.valueOf(jOptLong2)).ZAy(jSONObjectOptJSONObject).ZAy((com.bytedance.sdk.openadsdk.pc.ed.ZAy) null);
                }
            }
        });
    }

    public com.bytedance.sdk.openadsdk.core.model.hjQ pc() {
        return this.YF;
    }

    public boolean ys() {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.YF;
        return hjq != null && hjq.Re();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean CjQ(String str) {
        if (!TextUtils.isEmpty(str) && "click_other".equals(str)) {
            return cMH();
        }
        return true;
    }

    private void VN(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Uri uri = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(uri.getScheme().toLowerCase())) {
                com.bytedance.sdk.openadsdk.utils.blP.ZAy(uri, this);
            }
        } catch (Exception unused) {
        }
    }

    private void lw(JSONObject jSONObject) {
        WebView webViewNJ;
        if (jSONObject == null || (webViewNJ = NJ()) == null) {
            return;
        }
        com.bytedance.sdk.component.utils.bzE.ZAy(webViewNJ, "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject + ")");
    }

    private void nZD(JSONObject jSONObject) {
        if (jSONObject == null || this.hjQ == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                this.hjQ.ZAy(true, jSONArrayOptJSONArray);
            } else {
                this.hjQ.ZAy(false, null);
            }
        } catch (Exception unused) {
            this.hjQ.ZAy(false, null);
        }
    }

    public void GEA() {
        com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar = this.RW;
        if (edVar != null) {
            edVar.SEt();
        }
    }

    public void HFI(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjqZAy = com.bytedance.sdk.openadsdk.core.ed.ZAy(jSONObject);
        if (hjqZAy != null) {
            boolean zYs = com.bytedance.sdk.openadsdk.core.model.VN.ys(this.YF);
            ZAy(hjqZAy, zYs ? pOH.ed(this.bzE) : this.DZJ, !zYs);
        }
    }

    public void JXf() {
        com.bytedance.sdk.component.ZAy.uLe ule = this.OB;
        if (ule == null) {
            return;
        }
        ule.ZAy();
        this.OB = null;
    }

    public void TH() {
        ZAy zAy = this.uk;
        if (zAy != null) {
            zAy.ZAy();
        }
    }

    public com.bytedance.sdk.openadsdk.core.QgL.pc.ed bzE() {
        return this.RW;
    }

    public void cMH(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.ZAy zAyJXf;
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt(TextureRenderKeys.KEY_IS_INDEX);
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.YF;
        if (hjq == null || (zAyJXf = hjq.JXf()) == null) {
            return;
        }
        List<com.bytedance.sdk.openadsdk.core.model.hjQ> listPc = zAyJXf.pc();
        if (iOptInt < 0 || iOptInt >= listPc.size()) {
            return;
        }
        ZAy(listPc.get(iOptInt), this.DZJ, false);
        com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar = this.RW;
        if (edVar != null) {
            edVar.HFI();
        }
    }

    public ms pc(String str) {
        this.TH = str;
        return this;
    }

    public ms ys(String str) {
        this.GEA = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NJ(JSONObject jSONObject) {
        if (this.nZD == null || jSONObject == null) {
            return;
        }
        try {
            this.nZD.ZAy(jSONObject.optInt("stateType", -1));
        } catch (Exception unused) {
        }
    }

    private boolean blP(JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject hjQ(JSONObject jSONObject) {
        if (this.ZAy != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String strOptString = jSONObject.optString("ad_extra_data", null);
                if (strOptString != null) {
                    jSONObject2 = new JSONObject(strOptString);
                }
                for (Map.Entry<String, Object> entry : this.ZAy.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.VN.JXf(e2.toString(), new Object[0]);
            }
        }
        return jSONObject;
    }

    public ms ed(String str) {
        this.qQ = str;
        return this;
    }

    public void pc(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("zoom_type", 1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("videoInfo");
        com.bytedance.sdk.component.adexpress.ed.bzE bze = new com.bytedance.sdk.component.adexpress.ed.bzE();
        if (jSONObjectOptJSONObject != null) {
            double dOptDouble = jSONObjectOptJSONObject.optDouble(TextureRenderKeys.KEY_IS_X);
            double dOptDouble2 = jSONObjectOptJSONObject.optDouble(TextureRenderKeys.KEY_IS_Y);
            double dOptDouble3 = jSONObjectOptJSONObject.optDouble("width");
            double dOptDouble4 = jSONObjectOptJSONObject.optDouble("height");
            bze.JXf(dOptDouble);
            bze.pc(dOptDouble2);
            bze.ys(dOptDouble3);
            bze.HFI(dOptDouble4);
        }
        com.bytedance.sdk.openadsdk.core.CjQ.GEA gea = this.nZD;
        if (gea != null) {
            gea.ZAy(iOptInt, bze);
        }
    }

    public void ys(JSONObject jSONObject) {
        String str;
        double d9;
        double d10;
        double dOptDouble;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.component.utils.VN.ZAy("TTAD.AndroidObject", "trigger Class1 method1");
        try {
            String strOptString = jSONObject.optString("adId");
            int iOptInt = jSONObject.optInt("areaType", 1);
            String strOptString2 = jSONObject.optString("clickAreaType");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("clickInfo");
            double d17 = 0.0d;
            if (jSONObjectOptJSONObject2 != null) {
                double dOptDouble2 = jSONObjectOptJSONObject2.optDouble("down_x", 0.0d);
                dOptDouble = jSONObjectOptJSONObject2.optDouble("down_y", 0.0d);
                double dOptDouble3 = jSONObjectOptJSONObject2.optDouble("up_x", 0.0d);
                double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("up_y", 0.0d);
                double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("down_time", 0.0d);
                double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("up_time", 0.0d);
                double dOptDouble7 = jSONObjectOptJSONObject2.optDouble("button_x", 0.0d);
                double dOptDouble8 = jSONObjectOptJSONObject2.optDouble("button_y", 0.0d);
                double dOptDouble9 = jSONObjectOptJSONObject2.optDouble("button_width", 0.0d);
                double dOptDouble10 = jSONObjectOptJSONObject2.optDouble("button_height", 0.0d);
                jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("rectInfo");
                d16 = dOptDouble10;
                d17 = dOptDouble2;
                d10 = dOptDouble3;
                d11 = dOptDouble5;
                d12 = dOptDouble6;
                d13 = dOptDouble7;
                d14 = dOptDouble8;
                d15 = dOptDouble9;
                str = strOptString;
                d9 = dOptDouble4;
            } else {
                str = strOptString;
                d9 = 0.0d;
                d10 = 0.0d;
                dOptDouble = 0.0d;
                d11 = 0.0d;
                d12 = 0.0d;
                d13 = 0.0d;
                d14 = 0.0d;
                d15 = 0.0d;
                d16 = 0.0d;
                jSONObjectOptJSONObject = null;
            }
            com.bytedance.sdk.openadsdk.core.model.NJ njZAy = new NJ.ZAy().pc((float) d17).JXf((float) dOptDouble).ed((float) d10).ZAy((float) d9).ed((long) d11).ZAy((long) d12).pc((int) d13).ys((int) d14).HFI((int) d15).qQ((int) d16).ZAy(strOptString2).ZAy((SparseArray<JXf.ZAy>) null).ZAy(true).ed(iOptInt).ZAy(jSONObjectOptJSONObject).ZAy(jSONObject.optInt("clickAreaCategory", -1)).ed(jSONObjectOptJSONObject2).ZAy();
            com.bytedance.sdk.component.adexpress.ed.par parVar = this.VN;
            if (parVar != null) {
                parVar.ZAy(null, iOptInt, njZAy);
            }
            ZAy(str, iOptInt, njZAy);
        } catch (Exception unused) {
            com.bytedance.sdk.component.adexpress.ed.par parVar2 = this.VN;
            if (parVar2 != null) {
                parVar2.ZAy(null, -1, null);
            }
        }
    }

    private void qQ(String str) {
        try {
            JSONArray jSONArray = new JSONArray(new String(Base64.decode(str, 2)));
            int length = jSONArray.length();
            for (int i7 = 0; i7 < length; i7++) {
                ed edVar = new ed();
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                    if (jSONObjectOptJSONObject != null) {
                        edVar.ZAy = jSONObjectOptJSONObject.optString("__msg_type", null);
                        edVar.ed = jSONObjectOptJSONObject.optString("__callback_id", null);
                        edVar.JXf = jSONObjectOptJSONObject.optString("func");
                        edVar.f18565pc = jSONObjectOptJSONObject.optJSONObject(MetricsSQLiteCacheKt.METRICS_PARAMS);
                        edVar.ys = jSONObjectOptJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(edVar.ZAy) && !TextUtils.isEmpty(edVar.JXf)) {
                    Message messageObtainMessage = this.HFI.obtainMessage(11);
                    messageObtainMessage.obj = edVar;
                    this.HFI.sendMessage(messageObtainMessage);
                }
            }
        } catch (Exception unused2) {
        }
    }

    public com.bytedance.sdk.component.ZAy.uLe ed() {
        return this.OB;
    }

    public JSONObject CjQ(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.sdk.openadsdk.core.CjQ.GEA gea = this.nZD;
        if (gea != null) {
            try {
                jSONObject2.put("state", gea.ZAy(jSONObject) ? 1 : 0);
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    public void JXf(JSONObject jSONObject) {
        YF.ZAy(blP(), this.yZ instanceof Activity, jSONObject, this.YF, this.DZJ, this.bzE, NJ(), this.CjQ);
    }

    public ms ed(com.bytedance.sdk.component.JEb.HFI hfi) {
        this.ys = new WeakReference<>(hfi);
        return this;
    }

    public ms ed(boolean z3) {
        this.SEt = z3;
        return this;
    }

    public ms ZAy(com.bytedance.sdk.openadsdk.core.widget.ZAy.ZAy zAy) {
        this.bE = zAy;
        return this;
    }

    public ms ed(int i7) {
        this.bzE = i7;
        return this;
    }

    public static void ed(JSONObject jSONObject) throws Exception {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = YF().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("appName", com.bytedance.sdk.openadsdk.common.ed.ZAy());
        jSONObject.put("innerAppName", com.bytedance.sdk.openadsdk.common.ed.ys());
        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, com.bytedance.sdk.openadsdk.common.ed.ed());
        jSONObject.put("sdkEdition", com.bytedance.sdk.openadsdk.common.ed.JXf());
        jSONObject.put("appVersion", com.bytedance.sdk.openadsdk.common.ed.pc());
        jSONObject.put("netType", com.bytedance.sdk.openadsdk.common.ed.HFI());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", com.bytedance.sdk.openadsdk.common.ed.ZAy(uLe.ZAy()));
        if (DeviceUtils.ed(uLe.ZAy())) {
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, "Android_Pad");
        } else {
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, "Android");
        }
        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, Build.VERSION.RELEASE);
    }

    public ms ZAy(com.bytedance.sdk.openadsdk.core.widget.ys ysVar) {
        this.CjQ = ysVar;
        return this;
    }

    public com.bytedance.sdk.openadsdk.QgL.ed ZAy() {
        return this.pOH;
    }

    private boolean uLe(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.CjQ.GEA gea = this.nZD;
        if (gea != null && jSONObject != null) {
            double dJXf = gea.JXf();
            double dPc = this.nZD.pc();
            int iYs = this.nZD.ys();
            com.bytedance.sdk.component.utils.VN.ZAy("TTAD.TopLayoutHelper", "current:", Double.valueOf(dJXf), "state", Integer.valueOf(iYs), "countdownTime", Double.valueOf(dPc));
            try {
                jSONObject.put("currentTime", dJXf / 1000.0d);
                if (dPc > 0.0d) {
                    jSONObject.put("countDownTime", dPc / 1000.0d);
                }
                jSONObject.put("state", iYs);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public void JXf(boolean z3) {
        this.JXf = z3;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.QgL.ed edVar) {
        this.pOH = edVar;
    }

    private void JXf(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", NotificationCompat.CATEGORY_EVENT);
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            lw(jSONObject2);
        } catch (Exception unused) {
        }
    }

    public ms ZAy(com.bytedance.sdk.component.JEb.HFI hfi) {
        WebView webView;
        if (hfi == null || (webView = hfi.getWebView()) == null) {
            return this;
        }
        try {
            com.bytedance.sdk.component.ZAy.uLe uleEd = com.bytedance.sdk.component.ZAy.uLe.ZAy(webView).ZAy(new com.bytedance.sdk.openadsdk.par.ZAy()).ZAy("ToutiaoJSBridge").ZAy(new com.bytedance.sdk.component.ZAy.QgL() { // from class: com.bytedance.sdk.openadsdk.core.ms.1
                @Override // com.bytedance.sdk.component.ZAy.QgL
                public <T> T ZAy(String str, Type type) {
                    return null;
                }

                @Override // com.bytedance.sdk.component.ZAy.QgL
                public <T> String ZAy(T t10) {
                    return null;
                }
            }).ZAy(JEb.ed().uLe()).ed(true).ZAy().ed();
            this.OB = uleEd;
            com.bytedance.sdk.openadsdk.par.ZAy.qQ.ZAy(uleEd, this);
            com.bytedance.sdk.openadsdk.par.ZAy.ZAy.ZAy(this.OB, this);
            com.bytedance.sdk.openadsdk.par.ZAy.ed.ZAy(this.OB, this);
            com.bytedance.sdk.openadsdk.par.ZAy.JXf.ZAy(this.OB, this);
            com.bytedance.sdk.openadsdk.par.ZAy.HFI.ZAy(this.OB, this);
            com.bytedance.sdk.openadsdk.par.ZAy.JEb.ZAy(this.OB, this);
            com.bytedance.sdk.openadsdk.par.ZAy.QgL.ZAy(this.OB, this);
            com.bytedance.sdk.openadsdk.par.ZAy.cMH.ZAy(this.OB, hfi);
            com.bytedance.sdk.openadsdk.par.ZAy.CjQ.ZAy(this.OB, this);
            com.bytedance.sdk.openadsdk.par.ZAy.ys.ZAy(this.OB, this.lw);
            com.bytedance.sdk.openadsdk.par.ZAy.pc.ZAy(this.OB, this);
            com.bytedance.sdk.openadsdk.par.ZAy.GEA.ZAy(this.OB, hfi, this, this.YF);
            com.bytedance.sdk.openadsdk.par.ZAy.par.ZAy(this.OB, this, this.YF);
            com.bytedance.sdk.openadsdk.par.ZAy.TH.ZAy(this.OB, this);
            com.bytedance.sdk.openadsdk.par.ZAy.bzE.ZAy(this.OB, this);
        } catch (Exception unused) {
        }
        return this;
    }

    public JSONObject JEb(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar = this.RW;
            if (edVar != null) {
                List<com.bytedance.sdk.openadsdk.core.model.hjQ> listZtl = edVar.Ztl();
                for (int i7 = 0; i7 < listZtl.size(); i7++) {
                    jSONArray.put(JXf(listZtl.get(i7)));
                }
            }
            jSONObject2.put("creatives", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public void pc(boolean z3) {
        this.XC = z3;
    }

    public void JXf(int i7) {
        com.bytedance.sdk.openadsdk.core.CjQ.GEA gea = this.nZD;
        if (gea != null) {
            gea.ed(i7);
        }
    }

    public JSONObject qQ(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.sdk.openadsdk.core.CjQ.GEA gea = this.nZD;
        if (gea != null) {
            try {
                jSONObject2.put("state", gea.ed(jSONObject) ? 1 : 0);
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    private JSONObject JXf(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", "1");
        jSONObject2.put(BidResponsedEx.KEY_CID, hjq.NK());
        jSONObject2.put("req_id", hjq.Ud());
        jSONObject2.put("ad_id", hjq.dsM());
        jSONObject2.put("log_extra", hjq.ae());
        jSONObject2.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.TH.JA().bkN());
        jSONObject.put("ad_info", jSONObject2);
        jSONObject.put("endcard_creative", hjq.bE());
        jSONObject.put("dynamic_creative", hjq.JJJ());
        jSONObject.put(CampaignEx.JSON_KEY_TITLE, hjq.BVN());
        com.bytedance.sdk.openadsdk.core.model.hjQ.ZAy(hjq, jSONObject);
        com.bytedance.sdk.openadsdk.core.model.hjQ.ed(hjq, jSONObject);
        jSONObject.put("source", hjq.gK());
        jSONObject.put("button_text", hjq.MQh());
        com.bytedance.sdk.openadsdk.core.model.TH thUK = hjq.UK();
        if (thUK != null) {
            jSONObject.put("deeplink_url", thUK.ZAy());
        }
        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPNAME, hjq.Zj());
        jSONObject.put("has_show", hjq.OB() ? 1 : 0);
        jSONObject.put("has_click", hjq.xt() ? 1 : 0);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(com.bytedance.sdk.openadsdk.core.CjQ.GEA gea, JSONObject jSONObject) {
        if (gea == null || jSONObject == null) {
            return;
        }
        try {
            gea.ZAy(jSONObject.optBoolean("mute", false), !jSONObject.has("mute") ? "jsb_def" : "jsb_web");
        } catch (Exception unused) {
        }
    }

    public static JSONObject ed(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        int iMwh;
        boolean zNJ;
        JSONObject jSONObject = new JSONObject();
        if (uLe.pc() == null) {
            return jSONObject;
        }
        if (hjq != null) {
            try {
                iMwh = hjq.mwh();
            } catch (Exception unused) {
            }
        } else {
            iMwh = 0;
        }
        int iGQ = hjq != null ? hjq.GQ() : 0;
        int iTkq = hjq != null ? hjq.Tkq() : 0;
        int iDr = hjq != null ? hjq.Dr() : 0;
        boolean zYs = uLe.pc().ys(String.valueOf(iMwh));
        boolean z3 = uLe.pc().QgL(String.valueOf(iMwh)) == 1;
        if (iGQ != 7 && iGQ != 8) {
            zNJ = uLe.pc().ed(String.valueOf(iMwh));
        } else {
            zNJ = uLe.pc().NJ(String.valueOf(iMwh));
        }
        jSONObject.put("voice_control", zNJ);
        jSONObject.put("rv_skip_time", iTkq);
        jSONObject.put("fv_skip_show", zYs);
        jSONObject.put("iv_skip_time", iDr);
        jSONObject.put("show_dislike", hjq != null && hjq.PSH());
        jSONObject.put("video_adaptation", hjq != null ? hjq.Gse() : 0);
        if (hjq != null && hjq.UP() != null) {
            jSONObject.put("dynamic_configs", hjq.UP());
        }
        if (com.bytedance.sdk.openadsdk.core.model.VN.JXf(hjq)) {
            jSONObject.put("skip_change_to_close", true);
        } else {
            jSONObject.put("skip_change_to_close", z3);
        }
        jSONObject.put("bar_render_platform", hjq.pOH() ? 1 : 0);
        return jSONObject;
    }

    public ms ZAy(com.bytedance.sdk.openadsdk.pc.pc.ys ysVar) {
        this.Dvk = ysVar;
        return this;
    }

    public ms ZAy(boolean z3) {
        this.ed = z3;
        return this;
    }

    public ms ZAy(View view) {
        this.QgL = new WeakReference<>(view);
        return this;
    }

    public ms ZAy(int i7) {
        this.NJ = i7;
        return this;
    }

    public ms ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        this.YF = hjq;
        if (hjq != null) {
            this.blP = hjq.OKb();
        }
        return this;
    }

    public ms ZAy(com.bytedance.sdk.openadsdk.QgL.JXf jXf) {
        this.lU = jXf;
        return this;
    }

    public ms ZAy(com.bytedance.sdk.openadsdk.QgL.cMH cmh) {
        this.RMZ = cmh;
        return this;
    }

    public ms ZAy(Map<String, Object> map) {
        this.ZAy = map;
        return this;
    }

    public ms ZAy(com.bytedance.sdk.component.adexpress.ed.par parVar) {
        this.VN = parVar;
        return this;
    }

    public void ys(boolean z3) {
        this.Zv = z3;
    }

    public ms ZAy(com.bytedance.sdk.openadsdk.core.CjQ.GEA gea) {
        this.nZD = gea;
        return this;
    }

    public ms ZAy(JSONObject jSONObject) {
        this.lw = jSONObject;
        return this;
    }

    public ms ZAy(com.bytedance.sdk.openadsdk.QgL.ZAy zAy) {
        this.ycf = zAy;
        return this;
    }

    public ms ZAy(com.bytedance.sdk.openadsdk.QgL.HFI hfi) {
        this.zJF = hfi;
        return this;
    }

    public ms ZAy(com.bytedance.sdk.openadsdk.QgL.ys ysVar) {
        this.Vgq = ysVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", TextureRenderKeys.KEY_IS_CALLBACK);
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            lw(jSONObject2);
        } catch (Exception unused) {
        }
    }

    public ms ZAy(com.bytedance.sdk.openadsdk.QgL.qQ qQVar) {
        this.Bc = qQVar;
        return this;
    }

    public static void ZAy(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) throws Exception {
        String strDsM = hjq.dsM();
        if (!TextUtils.isEmpty(strDsM)) {
            jSONObject.put(BidResponsedEx.KEY_CID, strDsM);
        }
        String strAe = hjq.ae();
        if (!TextUtils.isEmpty(strAe)) {
            jSONObject.put("log_extra", strAe);
        }
        String strYt = hjq.yt();
        if (!TextUtils.isEmpty(strYt)) {
            jSONObject.put(DownloadModel.DOWNLOAD_URL, strYt);
        }
        jSONObject.put("dc", TextUtils.isEmpty(uLe.pc().SEt()) ? uLe.pc().SEt() : "TX");
        jSONObject.put(MediaFormat.KEY_LANGUAGE, QgL.ed());
        jSONObject.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.TH.JA().bkN());
    }

    public void ed(final Uri uri) {
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if ("private".equals(host) || "dispatch_message".equals(host)) {
                    JEb(uri.toString());
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("log_event_handleUri") { // from class: com.bytedance.sdk.openadsdk.core.ms.2
                @Override // java.lang.Runnable
                public void run() {
                    long j;
                    String strZAy;
                    JSONObject jSONObject;
                    String queryParameter = uri.getQueryParameter("category");
                    String queryParameter2 = uri.getQueryParameter(ITTVideoEngineEventSource.KEY_TAG);
                    ms.this.DZJ = queryParameter2;
                    String queryParameter3 = uri.getQueryParameter("label");
                    if (ms.this.CjQ(queryParameter3)) {
                        long j9 = 0;
                        try {
                            j = Long.parseLong(uri.getQueryParameter(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                        } catch (Exception unused) {
                            j = 0;
                        }
                        try {
                            j9 = Long.parseLong(uri.getQueryParameter("ext_value"));
                        } catch (Exception unused2) {
                        }
                        long j10 = j9;
                        JSONObject jSONObjectHjQ = null;
                        try {
                            String queryParameter4 = uri.getQueryParameter(GearStrategyConsts.EV_EXTRA_INFO);
                            if (!TextUtils.isEmpty(queryParameter4)) {
                                JSONObject jSONObject2 = new JSONObject(queryParameter4);
                                try {
                                    jSONObject2.putOpt("ua_policy", Integer.valueOf(ms.this.NJ));
                                } catch (Throwable unused3) {
                                }
                                jSONObjectHjQ = jSONObject2;
                            }
                        } catch (Throwable unused4) {
                        }
                        if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(queryParameter3)) {
                            jSONObjectHjQ = ms.this.hjQ(jSONObjectHjQ);
                        }
                        if ("landing_perf_error".equals(queryParameter3) || "landing_perf_stats".equals(queryParameter3)) {
                            try {
                                JSONObject jSONObject3 = new JSONObject();
                                for (String str : uri.getQueryParameterNames()) {
                                    try {
                                        if (GearStrategyConsts.EV_EXTRA_INFO.equals(str)) {
                                            jSONObject3.put("ad_extra_data", new JSONObject(uri.getQueryParameter(str)).optString("ad_extra_data"));
                                        } else {
                                            jSONObject3.put(str, uri.getQueryParameter(str));
                                        }
                                    } catch (Exception unused5) {
                                    }
                                }
                                strZAy = ms.this.qQ;
                                jSONObject = jSONObject3;
                            } catch (Exception unused6) {
                                return;
                            }
                        } else {
                            strZAy = ms.this.ZAy(queryParameter2, queryParameter3);
                            jSONObject = jSONObjectHjQ;
                        }
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(ms.this.YF, queryParameter, strZAy, queryParameter3, j, j10, jSONObject, com.bytedance.sdk.openadsdk.core.model.VN.ys(ms.this.YF));
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:211:0x035f A[PHI: r3
  0x035f: PHI (r3v22 org.json.JSONObject) = (r3v15 org.json.JSONObject), (r3v23 org.json.JSONObject) binds: [B:228:0x03aa, B:210:0x035d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject ZAy(com.bytedance.sdk.openadsdk.core.ms.ed r23, int r24) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ms.ZAy(com.bytedance.sdk.openadsdk.core.ms$ed, int):org.json.JSONObject");
    }

    private void ZAy(JSONObject jSONObject, boolean z3, String str) {
        com.bytedance.sdk.openadsdk.core.widget.ys ysVar;
        if (z3) {
            try {
                String strOptString = jSONObject.optString("ad_extra_data");
                if (TextUtils.isEmpty(strOptString) || new JSONObject(strOptString).optInt("agg_request_type", -1) != 1 || !CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str) || (ysVar = this.CjQ) == null) {
                    return;
                }
                ysVar.ZAy();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.ZAy("TTAD.AndroidObject", "callAggClickListener faile", th);
            }
        }
    }

    private boolean ZAy(JSONObject jSONObject, JSONObject jSONObject2) {
        String strOptString;
        int iOptInt;
        String strOptString2;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("landingStyle");
            strOptString = jSONObject.optString("url");
            strOptString2 = jSONObject.optString("fallback_url");
        } else {
            strOptString = null;
            iOptInt = -1;
            strOptString2 = null;
        }
        boolean z3 = false;
        if (iOptInt != 1) {
            if (iOptInt == 2) {
                try {
                    if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) {
                        jSONObject2.put("empty_url", 1);
                    } else if (!com.bytedance.sdk.component.utils.YF.ZAy(strOptString2)) {
                        jSONObject2.put("invalid_url", 1);
                    }
                } catch (JSONException e2) {
                    com.bytedance.sdk.component.utils.VN.ZAy("TTAD.AndroidObject", "handleUrl, EX2->: ", e2);
                }
            }
            return z3;
        }
        if (!com.bytedance.sdk.component.utils.YF.ZAy(strOptString)) {
            try {
                jSONObject2.put("invalid_url", 1);
            } catch (JSONException e10) {
                com.bytedance.sdk.component.utils.VN.ZAy("TTAD.AndroidObject", "handleUrl, EX1->: ", e10);
            }
            return z3;
        }
        z3 = true;
        return z3;
    }

    private void ZAy(String str, boolean z3) {
        if (this.Dvk == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z3) {
            this.Dvk.ZAy(str);
        } else {
            this.Dvk.ed(str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ys.ed
    public void ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("time");
            String strOptString = jSONObject.optString("flag");
            com.bytedance.sdk.openadsdk.core.CjQ.GEA gea = this.nZD;
            if (gea != null) {
                gea.ZAy(iOptInt, strOptString);
            }
        } catch (JSONException unused) {
            com.bytedance.sdk.component.utils.VN.JXf("TTAD.AndroidObject", "requestPauseVideo json exception");
        }
    }

    public void ZAy(final ed edVar, final JSONObject jSONObject) {
        if (edVar == null) {
            return;
        }
        try {
            ZAy(edVar.f18565pc, new com.bytedance.sdk.openadsdk.QgL.pc() { // from class: com.bytedance.sdk.openadsdk.core.ms.8
                @Override // com.bytedance.sdk.openadsdk.QgL.pc
                public void ZAy(boolean z3, com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
                    if (!z3) {
                        ms.this.ed(edVar.ed, jSONObject);
                        return;
                    }
                    try {
                        jSONObject.put("creatives", ms.ZAy(zAy));
                        ms.this.ed(edVar.ed, jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    private boolean ZAy(String str, int i7, com.bytedance.sdk.openadsdk.core.model.NJ nj) {
        HashMap<String, cMH> map;
        if (TextUtils.isEmpty(str) || (map = this.ms) == null || map.get(str) == null) {
            return false;
        }
        throw null;
    }

    public void ZAy(JSONObject jSONObject, final com.bytedance.sdk.openadsdk.QgL.pc pcVar) {
        JSONObject jSONObjectOptJSONObject;
        if (pcVar == null) {
            return;
        }
        try {
            final com.bytedance.sdk.openadsdk.QgL.pc pcVar2 = new com.bytedance.sdk.openadsdk.QgL.pc() { // from class: com.bytedance.sdk.openadsdk.core.ms.9
                @Override // com.bytedance.sdk.openadsdk.QgL.pc
                public void ZAy(final boolean z3, final com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
                    com.bytedance.sdk.openadsdk.utils.Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ms.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            pcVar.ZAy(z3, zAy);
                        }
                    });
                }
            };
            if (this.YF != null && !TextUtils.isEmpty(this.TH)) {
                int iGQ = this.YF.GQ();
                AdSlot adSlotQzz = this.YF.qzz();
                com.bytedance.sdk.openadsdk.core.model.Vgq vgq = new com.bytedance.sdk.openadsdk.core.model.Vgq();
                vgq.HFI = true;
                if (this.YF.Tw() != null || this.YF.DE() != null) {
                    vgq.JEb = 2;
                }
                JSONObject jSONObject2 = this.blP;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                if (jSONObject != null && jSONObject.has("session_params") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("session_params")) != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObjectOptJSONObject.opt(next));
                    }
                }
                vgq.qQ = jSONObject2;
                if (jSONObject != null && jSONObject.has("common_params")) {
                    if (vgq.CjQ == null) {
                        vgq.CjQ = new JSONObject();
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("common_params");
                    if (jSONObjectOptJSONObject2 != null) {
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            vgq.CjQ.put(next2, jSONObjectOptJSONObject2.opt(next2));
                        }
                    }
                }
                if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
                    uLe.JXf().ZAy(adSlotQzz, vgq, iGQ, (VN) new nZD() { // from class: com.bytedance.sdk.openadsdk.core.ms.10
                        @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
                        public void ZAy(int i7, String str) {
                            pcVar2.ZAy(false, null);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
                        public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                            ms.this.ZAy(zAy, jXf, pcVar2);
                        }
                    });
                    return;
                } else {
                    uLe.JXf().ZAy(adSlotQzz, vgq, iGQ, new lw.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.ms.11
                        @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
                        public void ZAy(int i7, String str) {
                            pcVar2.ZAy(false, null);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
                        public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                            ms.this.ZAy(zAy, jXf, pcVar2);
                        }
                    });
                    return;
                }
            }
            pcVar2.ZAy(false, null);
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.ZAy("TTAD.AndroidObject", "get ads error", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf, com.bytedance.sdk.openadsdk.QgL.pc pcVar) {
        if (zAy.pc() != null && !zAy.pc().isEmpty()) {
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq = zAy.pc().get(0);
            if (hjq != null) {
                this.blP = hjq.OKb();
            }
            pcVar.ZAy(true, zAy);
            return;
        }
        pcVar.ZAy(false, null);
        jXf.ZAy(-3);
        jXf.JXf(7);
        com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
    }

    public static JSONArray ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjqHFI;
        if (zAy == null || !zAy.ys() || (hjqHFI = zAy.HFI()) == null || TextUtils.isEmpty(hjqHFI.mN())) {
            return null;
        }
        try {
            return new JSONObject(hjqHFI.mN()).optJSONArray("creatives");
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean ZAy(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            if (!"bytedance".equals(uri.getScheme())) {
                return false;
            }
            if (JEb.containsKey(uri.getHost())) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ZAy(String str, String str2) {
        if (com.bytedance.sdk.openadsdk.core.model.VN.ys(this.YF)) {
            if ("show".equals(str2)) {
                return pOH.ZAy(this.bzE);
            }
            return "aggregate_page";
        }
        if (com.bytedance.sdk.openadsdk.core.model.Ztl.ys(this.YF)) {
            return this.qQ;
        }
        if (this.lU != null) {
            return pOH.ZAy(this.bzE);
        }
        return this.VN == null ? pOH.ed(this.bzE) : str;
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        if (message != null && message.what == 11) {
            Object obj = message.obj;
            if (obj instanceof ed) {
                try {
                    ZAy((ed) obj, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.cMH.ed
    public void ZAy(String str, JSONObject jSONObject) {
        JXf(str, jSONObject);
    }

    private void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str, boolean z3) {
        com.bytedance.sdk.openadsdk.core.ed.ZAy zAy = new com.bytedance.sdk.openadsdk.core.ed.ZAy(uLe.ZAy(), hjq, str, this.bzE);
        zAy.ZAy(com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ.ZAy(uLe.ZAy(), str));
        if (!z3) {
            zAy.ZAy(false);
        }
        zAy.onClick(null);
    }

    public void ZAy(JSONObject jSONObject, String str) {
        com.bytedance.sdk.openadsdk.core.CjQ.GEA gea = this.nZD;
        if (gea != null) {
            gea.ZAy(str, jSONObject);
            return;
        }
        com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar = this.RW;
        if (edVar != null) {
            edVar.ZAy(str, jSONObject);
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.QgL.pc.ed edVar) {
        this.RW = edVar;
    }

    public void ZAy(ZAy zAy) {
        this.uk = zAy;
    }
}
