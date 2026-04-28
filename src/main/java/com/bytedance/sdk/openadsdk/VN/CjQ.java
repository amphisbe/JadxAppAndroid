package com.bytedance.sdk.openadsdk.VN;

import Z1.a;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kuaishou.weapon.p0.g;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import m.AbstractC3879d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private int Al;
    private boolean BVN;
    private String Bc;
    private final Handler CjQ;
    private boolean CyS;
    private JSONObject DE;
    private int DX;
    private String DZJ;
    private int Dh;
    private int Ds;
    private long Dvk;
    private int EQP;
    private int Ey;
    private ed GEA;
    private ViewTreeObserver.OnGlobalLayoutListener GZ;
    private WeakReference<View> Gse;
    private final String HFI;
    private boolean HhT;
    private List<JSONObject> INq;
    private float JA;
    private Runnable JEb;
    private String JJJ;
    public final String JXf;
    private int Jve;

    /* JADX INFO: renamed from: Ka, reason: collision with root package name */
    private long f18327Ka;
    private JSONObject MG;
    private String MQh;
    private int Mr;
    private boolean NJ;
    private String NK;
    private int NNl;
    private float NfI;
    private long OB;
    private boolean OQ;
    private boolean Pq;
    private final Handler QgL;
    private long RMZ;
    private JSONObject RUe;
    private int RW;
    private int Re;
    private long SEt;
    private com.bytedance.sdk.openadsdk.VN.ZAy TGa;
    private Runnable TH;
    private String Tw;
    private volatile boolean UK;
    private String Uw;
    private String VN;
    private boolean VR;
    private long Vgq;
    private int Wml;
    private int XC;
    private boolean YF;
    private HFI Yh;
    public final String ZAy;
    private int Zei;
    private int Zj;
    private int Ztl;
    private int Zv;
    private boolean aB;
    private WebView aM;
    private volatile boolean ae;
    private boolean as;
    private String bE;
    private int bZe;
    private Map<String, String> bhT;
    private boolean bkN;
    private Set<String> blP;
    private Runnable bzE;
    private JSONObject cA;
    private Runnable cMH;
    private String dsM;
    public final String ed;
    private int gK;
    private String gMv;
    private int gon;
    private long gp;
    private boolean hjQ;
    private int iXK;
    private JXf igG;
    private Context jPh;
    private ZAy ju;
    private long lU;
    private boolean lw;
    private long ms;
    private int mtK;
    private long nEt;
    private String nZD;
    private String nsT;
    private String ocr;
    private int pNG;
    private long pOH;
    private Runnable par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public final String f18328pc;
    private String pf;
    private String qOE;
    private final String qQ;
    private String qld;
    private int qzz;
    private boolean sSc;
    private String sl;
    private String tbb;
    private int th;
    private float tnr;
    private long uBq;
    private long uH;
    private boolean uLe;
    private int uk;
    private boolean yZ;
    private boolean ycf;
    public final String ys;
    private int zEM;
    private String zJF;

    public enum ZAy {
        LAND_PAGE,
        FEED,
        OTHER,
        FEED_AWEME
    }

    private CjQ(Context context, WebView webView, JXf jXf, com.bytedance.sdk.openadsdk.VN.ZAy zAy, ZAy zAy2) {
        this.HFI = "playable_stuck_check_ping";
        this.qQ = "playable_apply_media_permission_callback";
        this.CjQ = new Handler(Looper.getMainLooper());
        this.QgL = new Handler(Looper.getMainLooper());
        this.NJ = true;
        this.uLe = true;
        this.YF = true;
        this.ZAy = "PL_sdk_playable_global_viewable";
        this.ed = "PL_sdk_page_screen_blank";
        this.JXf = "PL_sdk_playable_destroy_analyze_summary";
        this.f18328pc = "PL_sdk_playable_hardware_dialog_cancel";
        this.ys = "PL_sdk_playable_hardware_dialog_setting";
        this.blP = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.VN = null;
        this.nZD = "embeded_ad";
        this.lw = true;
        this.hjQ = true;
        this.ycf = false;
        this.zJF = "";
        this.Vgq = 10L;
        this.uH = 10L;
        this.Ztl = 700;
        this.lU = 0L;
        this.RMZ = 0L;
        this.gp = -1L;
        this.ms = -1L;
        this.uBq = -1L;
        this.SEt = -1L;
        this.Dvk = -1L;
        this.OB = -1L;
        this.pOH = -1L;
        this.DZJ = "";
        this.NK = "";
        this.bE = "";
        this.Bc = "";
        this.XC = 0;
        this.Zv = 0;
        this.yZ = false;
        this.RW = 0;
        this.uk = -1;
        this.Dh = 0;
        this.Al = 0;
        this.iXK = 0;
        this.qld = null;
        this.bkN = false;
        this.Zei = 0;
        this.gon = 0;
        this.mtK = 0;
        this.zEM = 0;
        this.f18327Ka = 0L;
        this.nEt = 0L;
        this.Re = -2;
        this.th = 0;
        this.qzz = 0;
        this.pNG = 0;
        this.MG = new JSONObject();
        this.bhT = new HashMap();
        this.RUe = new JSONObject();
        this.JJJ = "";
        this.NfI = 0.0f;
        this.tnr = 0.0f;
        this.CyS = false;
        this.BVN = false;
        this.Pq = false;
        this.INq = new ArrayList();
        this.VR = true;
        this.UK = true;
        this.ae = true;
        this.GZ = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) CjQ.this.Gse.get();
                    if (view == null) {
                        return;
                    }
                    CjQ.this.ed(view);
                } catch (Throwable th) {
                    qQ.ZAy("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.bZe = -1;
        this.Re = 0;
        this.ju = zAy2;
        this.aM = webView;
        JEb.ZAy(webView);
        ZAy(webView);
        ZAy(context, jXf, zAy);
    }

    private void Bc() {
        Runnable runnable;
        Runnable runnable2;
        this.GEA.ZAy(System.currentTimeMillis());
        Handler handler = this.QgL;
        if (handler != null) {
            int i7 = this.Re;
            if (i7 == 0 && (runnable2 = this.TH) != null) {
                handler.post(runnable2);
            } else if ((i7 == 1 || i7 == 2) && (runnable = this.bzE) != null) {
                handler.post(runnable);
            }
            this.GEA.ZAy(500);
        }
    }

    private void NK() {
        this.GEA = new ed(this, this.Ztl);
        this.JEb = new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.5
            @Override // java.lang.Runnable
            public void run() {
                if (CjQ.this.lw) {
                    CjQ.this.lw = false;
                    CjQ.this.CjQ.removeCallbacks(CjQ.this.cMH);
                    CjQ.this.ZAy(2, "ContainerLoadTimeOut");
                }
            }
        };
        this.cMH = new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.6
            @Override // java.lang.Runnable
            public void run() {
                if (CjQ.this.lw) {
                    CjQ.this.lw = false;
                    CjQ.this.UK = false;
                    CjQ.this.CjQ.removeCallbacks(CjQ.this.JEb);
                    CjQ.this.ZAy(3, "JSSDKLoadTimeOut");
                }
            }
        };
        this.TH = new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.7
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                if (CjQ.this.aM != null) {
                    CjQ.this.aM.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.7.1
                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            if (CjQ.this.GEA != null) {
                                CjQ.this.GEA.ZAy(System.currentTimeMillis());
                            }
                        }
                    });
                }
                if (CjQ.this.QgL != null) {
                    CjQ.this.QgL.postDelayed(this, 500L);
                }
            }
        };
        this.bzE = new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.8
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                CjQ.this.ZAy("playable_stuck_check_ping", new JSONObject());
                if (CjQ.this.QgL != null) {
                    CjQ.this.QgL.postDelayed(this, 500L);
                }
            }
        };
        this.par = new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.9
            @Override // java.lang.Runnable
            public void run() {
                if (CjQ.this.nEt <= 0) {
                    CjQ.this.ed(1, "Clicking on the hot zone causes the program to freeze.");
                } else {
                    if (CjQ.this.nEt - CjQ.this.f18327Ka > CjQ.this.Ztl) {
                        CjQ.this.ed(1, "Clicking on the hot zone causes the program to freeze.");
                        return;
                    }
                    CjQ.this.ms();
                    CjQ.this.f18327Ka = 0L;
                    CjQ.this.nEt = 0L;
                }
            }
        };
    }

    public static /* synthetic */ int QgL(CjQ cjQ) {
        int i7 = cjQ.XC;
        cjQ.XC = i7 + 1;
        return i7;
    }

    public static /* synthetic */ int TH(CjQ cjQ) {
        int i7 = cjQ.Zv;
        cjQ.Zv = i7 + 1;
        return i7;
    }

    private void bE() {
        String str;
        if (this.RUe == null || (str = this.ocr) == null || str.contains("/cid_")) {
            return;
        }
        String strOptString = this.RUe.optString(BidResponsedEx.KEY_CID);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        String host = Uri.parse(this.ocr).getHost();
        if (TextUtils.isEmpty(host)) {
            this.ocr = a.m(new StringBuilder(), this.ocr, "/cid_", strOptString);
        } else {
            this.ocr = this.ocr.replace(host, AbstractC3879d.n(host, "/cid_", strOptString));
        }
    }

    public int DZJ() {
        return this.bZe;
    }

    public void Dvk() {
        if (this.Pq) {
            return;
        }
        this.Pq = true;
        this.RMZ = 0L;
        this.uLe = true;
        SEt();
        try {
            View view = this.Gse.get();
            if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.GZ);
            }
        } catch (Throwable unused) {
        }
        try {
            this.Yh.ed();
        } catch (Throwable unused2) {
        }
        try {
            ed edVar = this.GEA;
            if (edVar != null) {
                edVar.ZAy();
                this.GEA = null;
            }
            Handler handler = this.QgL;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th) {
            th.toString();
        }
        try {
            if (!TextUtils.isEmpty(this.ocr)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("playable_all_times", this.XC);
                jSONObject.put("playable_hit_times", this.Zv);
                int i7 = this.XC;
                if (i7 > 0) {
                    jSONObject.put("playable_hit_ratio", ((double) this.Zv) / (((double) i7) * 1.0d));
                } else {
                    jSONObject.put("playable_hit_ratio", 0);
                }
                JXf("PL_sdk_preload_times", jSONObject);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (!TextUtils.isEmpty(this.ocr)) {
                if (this.gp != -1) {
                    this.lU += System.currentTimeMillis() - this.gp;
                    this.gp = -1L;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_user_play_duration", this.lU);
                JXf("PL_sdk_user_play_duration", jSONObject2);
            }
        } catch (Throwable unused4) {
        }
        this.UK = false;
        this.ae = false;
        this.CjQ.removeCallbacks(this.JEb);
        this.CjQ.removeCallbacks(this.cMH);
        this.CjQ.removeCallbacksAndMessages(null);
    }

    public JSONObject GEA() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_type", this.ju.ordinal());
            jSONObject.put("safe_area_top_height", this.NfI);
            jSONObject.put("safe_area_bottom_height", this.tnr);
            jSONObject.put("playable_enter_from", this.Al);
            jSONObject.put("playable_retry_count", this.Dh);
            jSONObject.put("playable_card_session", this.DZJ);
            jSONObject.put("playable_video_session", this.NK);
            jSONObject.put("playable_network_type", NJ());
            jSONObject.put("aweme_id", this.Bc);
            return jSONObject;
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "playableInfo error", th);
            return new JSONObject();
        }
    }

    public String NJ() {
        com.bytedance.sdk.openadsdk.VN.ZAy zAy;
        if (TextUtils.isEmpty(this.bE) && (zAy = this.TGa) != null) {
            this.bE = zAy.ZAy().toString();
        }
        return this.bE;
    }

    public int OB() {
        return (this.ms == -1 || !this.as) ? 1 : 2;
    }

    public void RMZ() {
        int i7;
        int i9 = this.Re;
        if (i9 == 0 || i9 == 1 || i9 == 2) {
            if (this.UK) {
                this.CjQ.postDelayed(this.JEb, this.Vgq * 1000);
            }
            if ((this.ae && QgL(this.ocr)) || (i7 = this.Re) == 1 || i7 == 2) {
                this.CjQ.postDelayed(this.cMH, this.uH * 1000);
            }
        }
    }

    public void SEt() {
        this.qzz = 0;
        this.pNG = 0;
        this.JA = 0.0f;
        this.gK = 0;
        this.Zj = 0;
        this.Ds = 0;
        this.Ey = 0;
        this.EQP = 0;
        this.Mr = 0;
        this.Jve = 0;
        this.NNl = 0;
        this.DX = 0;
        this.Wml = 0;
    }

    public JSONObject VN() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", this.JA);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.gK);
            jSONObject2.put("height", this.Zj);
            jSONObject.put("screen", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(TextureRenderKeys.KEY_IS_X, this.Ey);
            jSONObject3.put(TextureRenderKeys.KEY_IS_Y, this.Ds);
            jSONObject3.put("width", this.EQP);
            jSONObject3.put("height", this.Mr);
            jSONObject.put("webview", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(TextureRenderKeys.KEY_IS_X, this.NNl);
            jSONObject4.put(TextureRenderKeys.KEY_IS_Y, this.Jve);
            jSONObject4.put("width", this.DX);
            jSONObject4.put("height", this.Wml);
            jSONObject.put("visible", jSONObject4);
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "getViewport error", th);
        }
        return jSONObject;
    }

    public void Vgq() {
        if (this.TGa != null) {
            ZAy zAy = ZAy.LAND_PAGE;
        }
    }

    public JSONObject YF() {
        if (this.MG.isNull("width")) {
            View view = this.Gse.get();
            if (view == null) {
                return this.MG;
            }
            ed(view);
        }
        return this.MG;
    }

    public void Ztl() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.Dvk > 0) {
                jSONObject.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.Dvk);
            } else {
                jSONObject.put("playable_material_first_frame_show_duration", 0L);
            }
            if (this.uBq > 0) {
                jSONObject.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.uBq);
            } else {
                jSONObject.put("playable_material_first_frame_load_duration", 0L);
            }
            JXf("PL_sdk_material_first_frame_show", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public JSONObject blP() {
        return this.RUe;
    }

    public JSONObject bzE() {
        boolean zZAy;
        boolean zZAy2;
        try {
            boolean z3 = true;
            if (Build.VERSION.SDK_INT >= 33) {
                zZAy = ys.ZAy(this.jPh, "android.permission.READ_MEDIA_IMAGES");
                zZAy2 = true;
            } else {
                zZAy = ys.ZAy(this.jPh, g.f21398i);
                zZAy2 = ys.ZAy(this.jPh, g.j);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHasRead", zZAy);
            jSONObject.put("isHasWrite", zZAy2);
            if (!zZAy || !zZAy2) {
                z3 = false;
            }
            jSONObject.put("result", z3);
            return jSONObject;
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public void gp() {
        this.ae = false;
        this.CjQ.removeCallbacks(this.cMH);
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.uBq > 0) {
                jSONObject.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.uBq);
            } else {
                jSONObject.put("playable_jssdk_load_success_duration", 0L);
            }
            JXf("PL_sdk_jssdk_load_success", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void hjQ() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.Dvk > 0) {
                jSONObject.put("playable_material_interactable_duration", System.currentTimeMillis() - this.Dvk);
            } else {
                jSONObject.put("playable_material_interactable_duration", 0L);
            }
            if (this.uBq > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.uBq;
                this.pOH = jCurrentTimeMillis;
                jSONObject.put("playable_material_interactable_load_duration", jCurrentTimeMillis);
            } else {
                jSONObject.put("playable_material_interactable_load_duration", 0L);
            }
            JXf("PL_sdk_material_interactable", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void lU() {
        ed edVar;
        this.nEt = System.currentTimeMillis();
        int i7 = this.Re;
        if ((i7 == 1 || i7 == 2) && (edVar = this.GEA) != null) {
            edVar.ZAy(System.currentTimeMillis());
        }
    }

    public void lw() {
        com.bytedance.sdk.openadsdk.VN.ZAy zAy = this.TGa;
        if (zAy != null) {
            zAy.JXf();
        }
    }

    public void ms() {
        if (this.hjQ) {
            this.OB = System.currentTimeMillis();
            if (this.ju == ZAy.FEED_AWEME) {
                if (this.as && this.th == 3) {
                    ed edVar = this.GEA;
                    if (edVar != null && edVar.ed()) {
                        Bc();
                        return;
                    } else {
                        if (this.GEA == null) {
                            this.GEA = new ed(this, this.Ztl);
                            Bc();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.as && this.th == 2) {
                ed edVar2 = this.GEA;
                if (edVar2 != null && edVar2.ed()) {
                    Bc();
                } else if (this.GEA == null) {
                    this.GEA = new ed(this, this.Ztl);
                    Bc();
                }
            }
        }
    }

    public void nZD() {
        com.bytedance.sdk.openadsdk.VN.ZAy zAy = this.TGa;
        if (zAy != null) {
            zAy.ed();
        }
    }

    public String pOH() {
        return "function playable_callJS(){return \"Android call the JS method is callJS\";}";
    }

    public void uBq() {
        try {
            ed edVar = this.GEA;
            if (edVar != null) {
                edVar.ZAy();
            }
            Handler handler = this.QgL;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public void uH() {
        if (this.TGa != null) {
            ZAy zAy = ZAy.LAND_PAGE;
        }
    }

    public com.bytedance.sdk.openadsdk.VN.ZAy uLe() {
        return this.TGa;
    }

    public void ycf() {
        this.uk = 2;
    }

    public void zJF() {
        this.bkN = true;
    }

    private boolean QgL(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("/union-fe/playable/") || str.contains("/union-fe-sg/playable/") || str.contains("/union-fe-i18n/playable/");
    }

    public boolean CjQ() {
        return this.sSc;
    }

    public String HFI() {
        return this.tbb;
    }

    public boolean JEb() {
        return this.as;
    }

    public JSONObject JXf() {
        return this.DE;
    }

    public JSONObject TH() {
        try {
            boolean zZAy = ys.ZAy(this.jPh, "android.permission.CAMERA");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zZAy);
            return jSONObject;
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public JSONObject cMH() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.aB);
            return jSONObject;
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "getPlayableClickStatus error", th);
            return new JSONObject();
        }
    }

    public Set<String> par() {
        return this.Yh.ZAy();
    }

    public String pc() {
        return this.gMv;
    }

    public String qQ() {
        return this.qOE;
    }

    public String ys() {
        return this.pf;
    }

    public JSONObject CjQ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (iOptInt == 1) {
            jSONObject2.put("result", ys.ed(this.jPh, "android.permission.RECORD_AUDIO"));
        } else {
            if (iOptInt != 2) {
                if (iOptInt == 3) {
                    jSONObject2.put("result", ys.ZAy(this.jPh));
                }
                return jSONObject2;
            }
            jSONObject2.put("result", ys.ed(this.jPh, "android.permission.CAMERA"));
        }
        return jSONObject2;
    }

    public CjQ HFI(String str) {
        this.nZD = str;
        return this;
    }

    public void JEb(String str) {
        WebView webView;
        boolean z3 = this.th == -1;
        this.th = 2;
        if (!z3) {
            this.Tw = str;
            JSONObject jSONObject = new JSONObject();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.SEt = jCurrentTimeMillis;
                long j = this.uBq;
                jSONObject.put("playable_html_load_start_duration", j != -1 ? jCurrentTimeMillis - j : 0L);
                jSONObject.put("playable_has_show", OB());
            } catch (Throwable th) {
                qQ.ZAy("PlayablePlugin", "reportUrlLoadFinish error", th);
            }
            JXf("PL_sdk_html_load_finish", jSONObject);
        }
        this.UK = false;
        this.CjQ.removeCallbacks(this.JEb);
        try {
            if (this.Re == 0) {
                if (this.NJ && (webView = this.aM) != null) {
                    this.NJ = false;
                    webView.evaluateJavascript(pOH(), new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.11
                        @Override // android.webkit.ValueCallback
                        public /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                        }
                    });
                }
                ms();
            }
        } catch (Throwable th2) {
            qQ.ZAy("PlayablePlugin", "crashMonitor error", th2);
        }
    }

    public CjQ JXf(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_style", str);
            this.DE = jSONObject;
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "setPlayableStyle error", th);
        }
        return this;
    }

    public JSONObject QgL() {
        try {
            boolean zZAy = ys.ZAy(this.jPh, "android.permission.RECORD_AUDIO");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zZAy);
            return jSONObject;
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public void par(String str) {
        this.CjQ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.3
            @Override // java.lang.Runnable
            public void run() {
                CjQ.TH(CjQ.this);
            }
        });
    }

    public CjQ pc(String str) {
        this.tbb = str;
        return this;
    }

    public CjQ qQ(String str) {
        int iIndexOf;
        String strDecode;
        this.JJJ = str;
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
                String host = uri.getHost();
                if (!"webview".equalsIgnoreCase(host) && (host == null || !host.contains("webview"))) {
                    if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                        if (this.Re == -1) {
                            ed(2);
                        } else {
                            ed(1);
                        }
                    }
                } else {
                    ed(0);
                    String queryParameter = uri.getQueryParameter("url");
                    if (!TextUtils.isEmpty(queryParameter) && (strDecode = Uri.decode(queryParameter)) != null) {
                        int iIndexOf2 = strDecode.indexOf("?");
                        str = iIndexOf2 != -1 ? strDecode.substring(0, iIndexOf2) : strDecode;
                    }
                }
            } else {
                ed(0);
                if (str != null && (iIndexOf = str.indexOf("?")) != -1) {
                    str = str.substring(0, iIndexOf);
                }
            }
        } catch (Throwable unused) {
        }
        this.ocr = str;
        return this;
    }

    public CjQ ys(String str) {
        this.qOE = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(View view) {
        if (view == null) {
            return;
        }
        try {
            if (this.qzz == view.getWidth() && this.pNG == view.getHeight()) {
                return;
            }
            this.qzz = view.getWidth();
            this.pNG = view.getHeight();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.qzz);
            jSONObject.put("height", this.pNG);
            ZAy("resize", jSONObject);
            this.MG = jSONObject;
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "resetViewDataJsonByView error", th);
        }
    }

    public void HFI(JSONObject jSONObject) {
        ed(2, jSONObject != null ? jSONObject.optString("error_msg", "The material directly invokes the exception pocket mask on the client") : "The material directly invokes the exception pocket mask on the client");
    }

    public CjQ pc(boolean z3) {
        this.aB = z3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.aB);
            ZAy("change_playable_click", jSONObject);
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "setPlayableClick error", th);
        }
        return this;
    }

    public void ys(JSONObject jSONObject) {
        this.cA = jSONObject;
        this.iXK++;
        uBq();
        this.CjQ.removeCallbacks(this.par);
        if (this.hjQ) {
            this.OB = System.currentTimeMillis();
            this.f18327Ka = System.currentTimeMillis();
            this.nEt = 0L;
            int i7 = this.Re;
            if (i7 == 0) {
                WebView webView = this.aM;
                if (webView != null) {
                    webView.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.10
                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            CjQ.this.nEt = System.currentTimeMillis();
                        }
                    });
                }
            } else if (i7 == 1 || i7 == 2) {
                ZAy("playable_stuck_check_ping", new JSONObject());
            }
            this.CjQ.postDelayed(this.par, this.Ztl);
        }
    }

    private void ZAy(Context context, JXf jXf, com.bytedance.sdk.openadsdk.VN.ZAy zAy) {
        this.VN = UUID.randomUUID().toString();
        this.jPh = context;
        this.TGa = zAy;
        this.igG = jXf;
        cMH.ZAy(zAy);
        this.Yh = new HFI(this);
        NK();
        if (this.aM == null) {
            this.bZe = 4;
            this.CjQ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.4
                @Override // java.lang.Runnable
                public void run() {
                    CjQ.this.ZAy(5, "webview is null");
                }
            });
        }
    }

    public void cMH(String str) {
        this.CjQ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.2
            @Override // java.lang.Runnable
            public void run() {
                CjQ.QgL(CjQ.this);
            }
        });
    }

    public void HFI(boolean z3) {
        this.HhT = z3;
    }

    public CjQ JXf(boolean z3) {
        if (this.bZe == -1 || this.as == z3) {
            return this;
        }
        this.as = z3;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.as) {
                jSONObject.put("playable_background_show_type", this.gon);
            }
        } catch (JSONException unused) {
        }
        JXf(this.as ? "PL_sdk_viewable_true" : "PL_sdk_viewable_false", jSONObject);
        if (this.ms == -1 && this.as) {
            this.ms = System.currentTimeMillis();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("render_type", this.bZe == 1 ? 1 : 2);
                int i7 = this.bZe;
                if (i7 != -1) {
                    jSONObject2.put("webview_state", i7);
                }
            } catch (JSONException unused2) {
            }
            JXf("PL_sdk_page_show", jSONObject2);
        }
        if (this.ms != -1 && !this.as && !this.CyS) {
            this.CyS = true;
        }
        if (this.as) {
            this.gp = System.currentTimeMillis();
        } else if (this.gp != -1) {
            this.lU += System.currentTimeMillis() - this.gp;
            this.gp = -1L;
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("viewStatus", this.as);
            ZAy("viewableChange", jSONObject3);
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "setViewable error", th);
        }
        if (this.as) {
            ms();
        } else {
            uBq();
        }
        return this;
    }

    public void pc(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.qld = jSONObject.optString("section");
        }
    }

    private String pc(String str, String str2) {
        String str3 = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", str, Uri.encode(str2));
        this.ocr = str3;
        return str3;
    }

    public void CjQ(String str) {
        this.th = 1;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.uBq = jCurrentTimeMillis;
            long j = this.ms;
            jSONObject.put("playable_page_show_duration", j != -1 ? jCurrentTimeMillis - j : 0L);
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "reportUrlLoadStart error", th);
        }
        JXf("PL_sdk_html_load_start", jSONObject);
        this.UK = true;
        this.ae = true;
        if (this.VR) {
            RMZ();
            this.UK = false;
            this.ae = false;
        }
        if (this.uLe) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                if (ys.ZAy(this.jPh, ys.QgL)) {
                    stringBuffer.append("Microphone_");
                    stringBuffer2.append("1");
                    if (ys.ed(this.jPh, "android.permission.RECORD_AUDIO")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (ys.ZAy(this.jPh, ys.par)) {
                    stringBuffer.append("Magetometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (ys.ZAy(this.jPh, ys.cMH)) {
                    stringBuffer.append("Accelerometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (ys.ZAy(this.jPh, ys.JEb)) {
                    stringBuffer.append("Gyro_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (ys.ZAy(this.jPh, ys.CjQ)) {
                    stringBuffer.append("Camera_");
                    stringBuffer2.append("1");
                    if (ys.ed(this.jPh, "android.permission.CAMERA")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (ys.ZAy(this.jPh, ys.qQ)) {
                    stringBuffer.append("Photo");
                    stringBuffer2.append("1");
                    if (ys.ZAy(this.jPh)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_available_hardware_name", stringBuffer.toString());
                jSONObject2.put("playable_available_hardware_code", stringBuffer2.toString());
                jSONObject2.put("playable_available_hardware_auth_code", stringBuffer3.toString());
                JXf("PL_sdk_hardware_detect", jSONObject2);
                this.uLe = false;
            } catch (Throwable th2) {
                qQ.ZAy("PlayablePlugin", "Hardware detect error", th2);
            }
        }
    }

    public JSONObject pc(String str, JSONObject jSONObject) {
        System.currentTimeMillis();
        if (qQ.ZAy() && jSONObject != null) {
            jSONObject.toString();
        }
        JSONObject jSONObjectZAy = this.Yh.ZAy(str, jSONObject);
        if (qQ.ZAy()) {
            System.currentTimeMillis();
            if (jSONObjectZAy != null) {
                jSONObjectZAy.toString();
            }
        }
        return jSONObjectZAy;
    }

    public Map<String, String> ed() {
        return this.bhT;
    }

    public CjQ ed(String str) {
        this.gMv = str;
        return this;
    }

    public void ZAy(View view) {
        if (view == null) {
            return;
        }
        try {
            this.Gse = new WeakReference<>(view);
            ed(view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.GZ);
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "setViewForScreenSize error", th);
        }
    }

    public CjQ ed(boolean z3) {
        this.OQ = z3;
        return this;
    }

    public CjQ ed(long j) {
        if (j <= 0) {
            this.uH = 10L;
        } else {
            this.uH = j;
        }
        return this;
    }

    private void ys(String str, JSONObject jSONObject) {
        try {
            int i7 = this.Re;
            if (i7 == 0) {
                if (this.ju != ZAy.LAND_PAGE && !QgL(this.ocr)) {
                    bE();
                }
                jSONObject.put("playable_url", this.ocr);
            } else if (i7 == 3 || i7 == 4) {
                jSONObject.put("playable_url", pc(this.MQh, this.dsM));
            } else if (i7 == 1 || i7 == 2) {
                jSONObject.put("playable_url", JXf(this.Uw, this.sl));
            }
            jSONObject.put("playable_render_type", this.Re);
            if (this.TGa != null) {
                if (this.Re == 0 && (this.ju != ZAy.LAND_PAGE || QgL(this.ocr))) {
                    this.TGa.ZAy(jSONObject);
                } else if (this.Re != 0) {
                    this.TGa.ZAy(jSONObject);
                }
            }
        } catch (JSONException unused) {
        }
    }

    public void ed(JSONObject jSONObject) {
        if (this.TGa != null) {
            try {
                jSONObject.optBoolean("isPrevent", false);
            } catch (Exception unused) {
            }
        }
    }

    public Context ZAy() {
        return this.jPh;
    }

    public CjQ ZAy(String str, String str2) {
        this.bhT.put(str, str2);
        return this;
    }

    public void ed(String str, String str2) {
        Bitmap bitmapZAy;
        if (TextUtils.isEmpty(str2) || (bitmapZAy = ys.ZAy(str2)) == null) {
            return;
        }
        MediaStore.Images.Media.insertImage(this.jPh.getContentResolver(), bitmapZAy, str, "");
    }

    public CjQ ZAy(String str) {
        this.pf = str;
        return this;
    }

    public void JEb(JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("success", true);
            if (zOptBoolean) {
                this.th = 3;
                ms();
            } else {
                this.th = -2;
            }
            if (zOptBoolean || !this.lw) {
                return;
            }
            this.lw = false;
            this.UK = false;
            this.ae = false;
            this.CjQ.removeCallbacks(this.JEb);
            this.CjQ.removeCallbacks(this.cMH);
            ZAy(4, "CaseRenderFail");
        }
    }

    public CjQ ZAy(boolean z3) {
        this.sSc = z3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.sSc);
            ZAy("volumeChange", jSONObject);
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "setIsMute error", th);
        }
        return this;
    }

    public CjQ ed(int i7) {
        this.Re = i7;
        return this;
    }

    public JSONObject qQ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (iOptInt == 1) {
            return QgL();
        }
        if (iOptInt != 2) {
            return iOptInt != 3 ? jSONObject2 : bzE();
        }
        return TH();
    }

    public void ed(int i7, String str) {
        this.uk = i7;
        if (this.cA == null) {
            this.cA = new JSONObject();
        }
        try {
            this.cA.put("playable_stuck_type", i7);
            this.cA.put("playable_stuck_reason", str);
            if (this.OB > 0) {
                this.cA.put("playable_stuck_duration", System.currentTimeMillis() - this.OB);
            } else {
                this.cA.put("playable_stuck_duration", 0L);
            }
        } catch (Throwable unused) {
        }
        JXf("PL_sdk_page_stuck", this.cA);
        uBq();
        if (this.TGa == null || i7 != 2) {
            return;
        }
        this.cA = new JSONObject();
    }

    public CjQ ZAy(long j) {
        if (j <= 0) {
            this.Vgq = 10L;
        } else {
            this.Vgq = j;
        }
        return this;
    }

    public void ZAy(int i7) {
        this.bZe = i7;
    }

    public CjQ ys(boolean z3) {
        this.VR = z3;
        return this;
    }

    public void ZAy(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.VN.ZAy zAy = this.TGa;
        if (zAy == null || zAy.ed(jSONObject) || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("resource_base64");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        int iOptInt = jSONObject.optInt("resource_type", -1);
        String strOptString2 = jSONObject.optString("resource_name", "playable_media");
        if (iOptInt == 1) {
            ed(strOptString2, strOptString);
        }
    }

    public CjQ JXf(JSONObject jSONObject) {
        this.RUe = jSONObject;
        return this;
    }

    private void JXf(int i7, String str) {
        com.bytedance.sdk.openadsdk.VN.ZAy zAy = this.TGa;
        if (zAy != null) {
            zAy.ZAy(i7, str);
        }
    }

    public void ZAy(String str, JSONObject jSONObject) {
        if (qQ.ZAy() && jSONObject != null) {
            jSONObject.toString();
        }
        JXf jXf = this.igG;
        if (jXf != null) {
            jXf.ZAy(str, jSONObject);
        }
    }

    public void ed(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ys(str, jSONObject);
    }

    private String JXf(String str, String str2) {
        String queryParameter;
        String queryParameter2;
        if (TextUtils.isEmpty(this.nsT) && !TextUtils.isEmpty(this.JJJ)) {
            Uri uri = Uri.parse(this.JJJ);
            String host = uri.getHost();
            if (!"lynxview".equalsIgnoreCase(host) && (host == null || !host.contains("lynxview"))) {
                queryParameter = "";
                queryParameter2 = "";
            } else {
                queryParameter = uri.getQueryParameter("surl");
                queryParameter2 = uri.getQueryParameter("playable_hash");
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(uri.getScheme()).authority(host).appendQueryParameter("surl", queryParameter);
            if (!TextUtils.isEmpty(queryParameter2)) {
                builderAppendQueryParameter.appendQueryParameter("playable_hash", queryParameter2);
            }
            this.nsT = builderAppendQueryParameter.toString();
        }
        return this.nsT;
    }

    public CjQ ZAy(float f5) {
        this.JA = f5;
        return this;
    }

    public void ZAy(int i7, String str) {
        uBq();
        JXf(i7, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i7);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "reportRenderFatal error", th);
        }
        JXf("PL_sdk_global_faild", jSONObject);
    }

    public void ZAy(int i7, String str, String str2) {
        this.th = -1;
        this.Tw = str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i7);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
            jSONObject.put("playable_has_show", OB());
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "onWebReceivedError error", th);
        }
        JXf("PL_sdk_html_load_error", jSONObject);
        if (this.lw) {
            this.lw = false;
            this.UK = false;
            this.ae = false;
            this.CjQ.removeCallbacks(this.JEb);
            this.CjQ.removeCallbacks(this.cMH);
            ZAy(1, "ContainerLoadFail");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void JXf(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.yZ && this.Zv > 0) {
                this.yZ = true;
            }
            if ("PL_sdk_html_load_start".equals(str) || "PL_sdk_html_load_finish".equals(str) || "PL_sdk_html_load_error".equals(str)) {
                jSONObject.put("usecache", this.HhT ? 1 : 0);
            }
            jSONObject.put("playable_event", str);
            jSONObject.put("playable_ts", System.currentTimeMillis());
            jSONObject.put("playable_viewable", this.as);
            jSONObject.put("playable_session_id", this.VN);
            int i7 = this.Re;
            if (i7 == 0) {
                if (this.ju != ZAy.LAND_PAGE && !QgL(this.ocr)) {
                    bE();
                }
                jSONObject.put("playable_url", this.ocr);
            } else if (i7 == 3 || i7 == 4) {
                jSONObject.put("playable_url", pc(this.MQh, this.dsM));
            } else if (i7 == 1 || i7 == 2) {
                jSONObject.put("playable_url", JXf(this.Uw, this.sl));
            }
            jSONObject.put("playable_full_url", this.JJJ);
            jSONObject.put("playable_replay_count", this.RW);
            jSONObject.put("playable_is_prerender", this.OQ);
            jSONObject.put("playable_is_preload", this.yZ);
            jSONObject.put("playable_render_type", this.Re);
            jSONObject.put("playable_scenes_type", this.ju.ordinal());
            String str2 = "";
            jSONObject.put("playable_gecko_key", TextUtils.isEmpty(this.Uw) ? "" : this.Uw);
            if (!TextUtils.isEmpty(this.sl)) {
                str2 = this.sl;
            }
            jSONObject.put("playable_gecko_channel", str2);
            jSONObject.put("playable_sdk_version", "6.6.0");
            jSONObject.put("playable_minigamelite_id", this.MQh);
            jSONObject.put("playable_minigamelite_schema", this.dsM);
            jSONObject.put("playable_is_debug", this.BVN);
            jSONObject.put("playable_retry_count", this.Dh);
            jSONObject.put("playable_enter_from", this.Al);
            jSONObject.put("playable_sequence", this.iXK);
            jSONObject.put("playable_current_section", this.qld);
            jSONObject.put("is_playable_finish", this.bkN);
            jSONObject.put("playable_card_session", this.DZJ);
            jSONObject.put("playable_video_session", this.NK);
            jSONObject.put("playable_network_type", NJ());
            jSONObject.put("playable_lynx_version", this.zJF);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_extra_data", jSONObject);
            jSONObject2.put(ITTVideoEngineEventSource.KEY_TAG, this.nZD);
            jSONObject2.put("nt", 4);
            jSONObject2.put("category", "umeng");
            jSONObject2.put("is_ad_event", "1");
            jSONObject2.put("refer", "playable");
            jSONObject2.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, this.RUe.opt(BidResponsedEx.KEY_CID));
            jSONObject2.put("log_extra", this.RUe.opt("log_extra"));
            int i9 = this.Re;
            if (i9 != -1 && i9 != -2) {
                if (this.TGa != null) {
                    List<JSONObject> list = this.INq;
                    if (list != null && !list.isEmpty()) {
                        Iterator<JSONObject> it = this.INq.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObjectOptJSONObject = it.next().optJSONObject("ad_extra_data");
                            if (jSONObjectOptJSONObject != null) {
                                jSONObjectOptJSONObject.put("playable_render_type", this.Re);
                                jSONObjectOptJSONObject.put("playable_url", this.ocr);
                            }
                            this.TGa.ZAy(jSONObjectOptJSONObject);
                        }
                        this.INq.clear();
                    }
                    if (this.Re == 0 && (this.ju != ZAy.LAND_PAGE || QgL(this.ocr))) {
                        this.TGa.ZAy(jSONObject);
                        return;
                    } else {
                        if (this.Re != 0) {
                            this.TGa.ZAy(jSONObject);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.INq == null) {
                this.INq = new ArrayList();
            }
            this.INq.add(jSONObject2);
        } catch (Throwable th) {
            qQ.ZAy("PlayablePlugin", "reportEvent error", th);
        }
    }

    public void ZAy(boolean z3, String str, int i7) {
        if (z3) {
            this.th = -1;
            this.Tw = str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_code", i7);
                jSONObject.put("playable_msg", "url load error");
                jSONObject.put("playable_fail_url", str);
                jSONObject.put("playable_has_show", OB());
            } catch (Throwable th) {
                qQ.ZAy("PlayablePlugin", "onWebReceivedHttpError error", th);
            }
            JXf("PL_sdk_html_load_error", jSONObject);
            if (this.lw) {
                this.lw = false;
                this.UK = false;
                this.ae = false;
                this.CjQ.removeCallbacks(this.JEb);
                this.CjQ.removeCallbacks(this.cMH);
                ZAy(1, "ContainerLoadFail");
            }
        }
    }

    private CjQ(Context context, int i7, JXf jXf, com.bytedance.sdk.openadsdk.VN.ZAy zAy) {
        this.HFI = "playable_stuck_check_ping";
        this.qQ = "playable_apply_media_permission_callback";
        this.CjQ = new Handler(Looper.getMainLooper());
        this.QgL = new Handler(Looper.getMainLooper());
        this.NJ = true;
        this.uLe = true;
        this.YF = true;
        this.ZAy = "PL_sdk_playable_global_viewable";
        this.ed = "PL_sdk_page_screen_blank";
        this.JXf = "PL_sdk_playable_destroy_analyze_summary";
        this.f18328pc = "PL_sdk_playable_hardware_dialog_cancel";
        this.ys = "PL_sdk_playable_hardware_dialog_setting";
        this.blP = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.VN = null;
        this.nZD = "embeded_ad";
        this.lw = true;
        this.hjQ = true;
        this.ycf = false;
        this.zJF = "";
        this.Vgq = 10L;
        this.uH = 10L;
        this.Ztl = 700;
        this.lU = 0L;
        this.RMZ = 0L;
        this.gp = -1L;
        this.ms = -1L;
        this.uBq = -1L;
        this.SEt = -1L;
        this.Dvk = -1L;
        this.OB = -1L;
        this.pOH = -1L;
        this.DZJ = "";
        this.NK = "";
        this.bE = "";
        this.Bc = "";
        this.XC = 0;
        this.Zv = 0;
        this.yZ = false;
        this.RW = 0;
        this.uk = -1;
        this.Dh = 0;
        this.Al = 0;
        this.iXK = 0;
        this.qld = null;
        this.bkN = false;
        this.Zei = 0;
        this.gon = 0;
        this.mtK = 0;
        this.zEM = 0;
        this.f18327Ka = 0L;
        this.nEt = 0L;
        this.Re = -2;
        this.th = 0;
        this.qzz = 0;
        this.pNG = 0;
        this.MG = new JSONObject();
        this.bhT = new HashMap();
        this.RUe = new JSONObject();
        this.JJJ = "";
        this.NfI = 0.0f;
        this.tnr = 0.0f;
        this.CyS = false;
        this.BVN = false;
        this.Pq = false;
        this.INq = new ArrayList();
        this.VR = true;
        this.UK = true;
        this.ae = true;
        this.GZ = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.VN.CjQ.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) CjQ.this.Gse.get();
                    if (view == null) {
                        return;
                    }
                    CjQ.this.ed(view);
                } catch (Throwable th) {
                    qQ.ZAy("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.bZe = -1;
        this.Re = i7;
        this.ju = ZAy.LAND_PAGE;
        ZAy(context, jXf, zAy);
    }

    public static CjQ ZAy(Context context, WebView webView, JXf jXf, com.bytedance.sdk.openadsdk.VN.ZAy zAy) {
        if (jXf == null || zAy == null) {
            return null;
        }
        if (webView == null) {
            return new CjQ(context, 0, jXf, zAy);
        }
        return new CjQ(context, webView, jXf, zAy, ZAy.LAND_PAGE);
    }
}
