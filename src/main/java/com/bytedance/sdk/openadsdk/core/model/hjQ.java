package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.utils.OB;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class hjQ {
    private int ATA;
    private int Al;
    private String Bc;
    protected int CjQ;
    private int CyS;
    private zJF DI;
    private TH Dh;
    private JSONObject Ds;
    private String Dvk;
    private int EQP;
    private blP FsW;
    private volatile boolean GZ;
    private boolean Gse;
    private boolean Hfu;
    private String INq;
    private int If;
    protected long JEb;
    private int JJJ;
    private boolean Jk;
    private String Jve;
    private PAGBannerSize LQN;
    private ZAy MG;
    private nZD MQh;
    private String Mr;
    private int Mxq;
    private String NK;
    private bzE NNl;
    private String NfI;
    private String OB;
    private String OKb;
    private String PSH;
    private com.bytedance.sdk.openadsdk.core.par.ZAy Pq;
    private gp QTp;
    private com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy Qy;
    private int RMZ;
    private boolean RaE;
    private int Re;
    private YF SEt;
    private String SZ;
    private int TGa;
    public long TH;
    private uLe UK;
    private String UP;
    private com.bytedance.sdk.openadsdk.core.model.ZAy VN;
    private JSONObject VR;
    private CjQ WM;
    private String XC;
    private String Xn;
    private boolean Xs;
    private ys YF;
    private int YK;
    private lU Ydj;
    private boolean Yh;
    private JSONObject Zj;
    private String Zv;
    private int aB;
    private boolean aM;
    private int ae;
    private JSONObject ag;
    private int as;
    private String bE;
    private String bkN;
    private String blP;
    private int cA;
    private Ztl dsM;
    private int fx;
    private JSONObject gMv;
    private int gp;
    private int hjQ;
    private String iXK;
    private boolean igG;
    private boolean jE;
    private com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed jPh;
    private com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed ju;
    private boolean lAz;
    private String lw;
    private uH mqH;
    private int ms;
    private long nEt;
    private String nZD;
    private String nk;
    private AdSlot nsT;
    private GEA oS;
    private Map<String, Object> pNG;
    private String pf;
    private String qOE;
    private String qld;
    private int qzz;
    private String ru;
    private int sSc;
    private int sV;
    private int sl;
    private com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed th;
    private YF uBq;
    private boolean uLe;
    private com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy ufH;
    private HFI uk;
    private String wiN;
    private int yZ;
    private boolean ycf;
    private int zJF;
    private qQ zKR;
    private String zy;
    public static final String ed = String.join("_", "is", pOH.lU());
    public static final String JXf = String.join("_", "is", pOH.lU(), "sample");

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public static final String f18552pc = String.join("_", pOH.lU(), "strategy");
    protected static int par = 330;
    private long NJ = 0;
    protected boolean ZAy = false;
    protected boolean ys = com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy;
    protected int HFI = com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ed;
    protected String qQ = com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.JXf;
    protected int cMH = 0;
    private final List<YF> Vgq = new ArrayList();
    private final List<String> uH = new ArrayList();
    private final List<FilterWord> Ztl = new ArrayList();
    private final OB lU = OB.JXf();
    public boolean QgL = false;
    private List<String> pOH = new ArrayList();
    private List<String> DZJ = new ArrayList();
    private String RW = "0";
    private String Zei = "";
    private int gon = 0;
    private int mtK = 2;
    private int zEM = -1;

    /* JADX INFO: renamed from: Ka, reason: collision with root package name */
    private int f18553Ka = 0;
    private int tbb = 0;
    private int bhT = 1;
    private par RUe = new par();
    private int ocr = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
    private int Tw = 0;
    private int DE = 1;
    private int tnr = 0;
    private int JA = 0;
    private int gK = 0;
    private int Ey = 1;
    private int DX = 1;
    private float Wml = 100.0f;
    private int OQ = 2;
    private int BVN = 1;
    private int Uw = 0;
    private int bZe = -1;
    private long HhT = -1;
    private int ojr = 0;
    private boolean sDZ = false;
    private int EuA = 0;
    private int dGj = 50;
    private int IN = -1;
    private final ed aKl = new ed();
    private boolean bC = false;
    private com.bytedance.sdk.openadsdk.ycf.ZAy.ed Bkt = null;
    protected int bzE = -1;
    protected int GEA = -1;
    private float Dte = -1.0f;

    public static class ZAy {
        private List<Integer> CjQ;
        private String HFI;
        private String JEb;
        private String JXf;
        private String QgL;
        private String TH;
        private String ZAy;
        private String bzE;
        private String cMH;
        private String ed;
        private String par;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private String f18554pc;
        private String qQ;
        private String ys;

        public static com.bytedance.sdk.component.adexpress.ZAy.JXf.pc ZAy(ZAy zAy, String str) {
            return com.bytedance.sdk.component.adexpress.ZAy.JXf.pc.ZAy().ZAy(zAy.pc()).ed(zAy.ys()).JXf(zAy.HFI()).pc(zAy.qQ()).ys(zAy.JXf()).HFI(str);
        }

        public static com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy ed(ZAy zAy, String str) {
            return new com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy().ZAy(zAy.pc()).ed(zAy.bzE()).JXf(zAy.TH()).pc(zAy.GEA()).ys(str);
        }

        public String CjQ() {
            return this.ys;
        }

        public String GEA() {
            return this.bzE;
        }

        public String HFI() {
            return this.JXf;
        }

        public String JEb() {
            return this.qQ;
        }

        public String JXf() {
            return this.HFI;
        }

        public boolean QgL() {
            return !TextUtils.isEmpty(this.cMH) && this.cMH.equals("v3");
        }

        public String TH() {
            return this.QgL;
        }

        public String bzE() {
            return this.TH;
        }

        public String cMH() {
            return this.par;
        }

        public String par() {
            return this.cMH;
        }

        public String pc() {
            return this.ZAy;
        }

        public String qQ() {
            return this.f18554pc;
        }

        public String ys() {
            return this.ed;
        }

        public void CjQ(String str) {
            this.qQ = str;
        }

        public void HFI(String str) {
            this.f18554pc = str;
        }

        public void JEb(String str) {
            this.par = str;
        }

        public void JXf(String str) {
            this.ZAy = str;
        }

        public void QgL(String str) {
            this.TH = str;
        }

        public void TH(String str) {
            this.bzE = str;
        }

        public void cMH(String str) {
            this.cMH = str;
        }

        public void par(String str) {
            this.QgL = str;
        }

        public void pc(String str) {
            this.ed = str;
        }

        public void qQ(String str) {
            this.ys = str;
        }

        public void ys(String str) {
            this.JXf = str;
        }

        public String ed() {
            return this.JEb;
        }

        public List<Integer> ZAy() {
            return this.CjQ;
        }

        public void ed(String str) {
            this.HFI = str;
        }

        public void ZAy(List<Integer> list) {
            this.CjQ = list;
        }

        public void ZAy(String str) {
            this.JEb = str;
        }
    }

    public hjQ() {
        com.bytedance.sdk.openadsdk.core.model.ZAy zAy = new com.bytedance.sdk.openadsdk.core.model.ZAy();
        this.VN = zAy;
        zAy.ZAy(this);
    }

    private static long CjQ(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optLong("uid", 0L);
        }
        return 0L;
    }

    private static double JEb(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    private com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy KG() {
        gp gpVarDE = DE();
        if (gpVarDE == null) {
            return null;
        }
        return new com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy().ZAy(gpVarDE.ZAy()).ed(gpVarDE.ed()).JXf(gpVarDE.JXf()).pc(gpVarDE.pc()).ys(mwh() + "_v3");
    }

    private com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy MDN() {
        ZAy zAyTw = Tw();
        if (zAyTw == null) {
            return null;
        }
        return ZAy.ed(zAyTw, String.valueOf(mwh()));
    }

    public static String ed(Context context, hjQ hjq) {
        return null;
    }

    public static boolean iXK(int i7) {
        return i7 == 44 || i7 == 43 || i7 == 30 || i7 == 40 || i7 == 41 || i7 == 39;
    }

    public pc AM() {
        pc pcVarBzE;
        ys ysVar = this.YF;
        if (ysVar != null) {
            pcVarBzE = ysVar.JXf();
        } else {
            com.bytedance.sdk.openadsdk.core.par.ZAy zAy = this.Pq;
            pcVarBzE = zAy != null ? zAy.bzE() : null;
        }
        if (pcVarBzE != null) {
            pcVarBzE.ZAy(this);
        }
        return pcVarBzE;
    }

    public int ATA() {
        return this.cA;
    }

    public Ztl Al() {
        return this.dsM;
    }

    public boolean Am() {
        return this.ys;
    }

    public String BVN() {
        return this.NK;
    }

    public int Bc() {
        if (this.IN < 0) {
            try {
                JSONObject jSONObjectDte = Dte();
                if (jSONObjectDte != null) {
                    this.IN = jSONObjectDte.optInt("is_drop_to_retargeting_sample", 0);
                } else {
                    this.IN = 0;
                }
            } catch (Throwable unused) {
                this.IN = 0;
            }
        }
        return this.IN;
    }

    public boolean Bkt() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVar = this.th;
        return edVar == null || edVar.blP() != 1;
    }

    public boolean Cxj() {
        return GQ() == 7;
    }

    public List<String> CyS() {
        return this.pOH;
    }

    public gp DE() {
        return this.QTp;
    }

    public int DI() {
        return this.Uw;
    }

    public YF DX() {
        return this.uBq;
    }

    public int DZJ() {
        return this.dGj;
    }

    public long Dh() {
        qQ qQVar = this.zKR;
        if (qQVar == null) {
            return 0L;
        }
        return qQVar.pc();
    }

    public int Dr() {
        int i7 = this.bzE;
        return i7 >= 0 ? i7 : com.bytedance.sdk.openadsdk.core.uLe.pc().YF(String.valueOf(mwh()));
    }

    public int Ds() {
        return this.RMZ;
    }

    public JSONObject Dte() {
        if (this.gMv == null) {
            try {
                if (!TextUtils.isEmpty(this.bkN)) {
                    this.gMv = new JSONObject(this.bkN);
                }
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.VN.JXf("MaterialMeta", e2.getMessage());
            }
        }
        return this.gMv;
    }

    public int Dvk() {
        try {
            JSONObject jSONObjectDte = Dte();
            if (jSONObjectDte != null) {
                return jSONObjectDte.optInt("rec_clk", 0);
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public int EQP() {
        return this.Mxq;
    }

    public boolean EuA() {
        int i7 = this.ojr;
        return (i7 == 1 || i7 == 3) && RaE() != null;
    }

    public boolean Ey() {
        return this.Mxq == 1;
    }

    public int FN() {
        return this.HFI;
    }

    public int Ffz() {
        String strValueOf;
        com.bytedance.sdk.openadsdk.core.model.ZAy zAyJXf = JXf();
        if (zAyJXf != null && zAyJXf.QgL() != null) {
            return zAyJXf.QgL().JEb();
        }
        if (qzz() != null) {
            strValueOf = qzz().getCodeId();
        } else {
            int iMwh = mwh();
            strValueOf = iMwh != 0 ? String.valueOf(iMwh) : null;
        }
        if (strValueOf != null) {
            return com.bytedance.sdk.openadsdk.core.uLe.pc().cMH(strValueOf);
        }
        return 30;
    }

    public String FsW() {
        return this.XC;
    }

    public boolean GEA() {
        return this.Gse;
    }

    public int GQ() {
        if (this.bZe < 0) {
            JSONObject jSONObjectDte = Dte();
            if (jSONObjectDte != null) {
                this.bZe = jSONObjectDte.optInt("ad_slot_type", 0);
            } else {
                this.bZe = 0;
            }
        }
        return this.bZe;
    }

    public int GZ() {
        return this.Al;
    }

    public int Gse() {
        return this.JA;
    }

    public String HFI() {
        ycf ycfVarQgL;
        com.bytedance.sdk.openadsdk.core.model.ZAy zAyJXf = JXf();
        if (zAyJXf == null || (ycfVarQgL = zAyJXf.QgL()) == null) {
            return null;
        }
        return ycfVarQgL.qQ();
    }

    public JSONObject Hfu() {
        JSONObject jSONObjectPc;
        JSONObject jSONObjectCMH;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("raw_response_info", mN());
            jSONObject.put("interaction_type", Ds());
            jSONObject.put("iv_skip_time", this.bzE);
            jSONObject.put("rv_skip_time", this.GEA);
            jSONObject.put(JXf, EQP());
            jSONObject.put("interaction_method", qld());
            jSONObject.put("lp_click_type", pBM());
            jSONObject.put("lp_click_interval", yer());
            jSONObject.put("proportion_watching", Ka());
            jSONObject.put(ed, Jve());
            jSONObject.put(f18552pc, NNl());
            jSONObject.put("target_url", qOE());
            jSONObject.put("app_log_url", Pq());
            jSONObject.put("settings_url", this.blP);
            jSONObject.put("gecko_id", HhT());
            jSONObject.put("extension", nk());
            jSONObject.put("ad_id", dsM());
            jSONObject.put("source", gK());
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPNAME, Zj());
            jSONObject.put("screenshot", If());
            jSONObject.put("dislike_control", ru());
            jSONObject.put("play_bar_show_time", MG());
            jSONObject.put("play_bar_style", TGa());
            jSONObject.put("if_block_lp", nEt());
            jSONObject.put("cache_sort", pf());
            jSONObject.put("if_sp_cache", gMv());
            jSONObject.put("render_control", zEM());
            jSONObject.put("mrc_report", this.ae);
            jSONObject.put("isMrcReportFinish", this.GZ);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cta", Zei());
            jSONObject2.put("other", bkN());
            jSONObject.put("set_click_type", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(CampaignEx.JSON_KEY_REWARD_NAME, gon());
            jSONObject3.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, mtK());
            jSONObject.put("reward_data", jSONObject3);
            if (!TextUtils.isEmpty(NJ()) && !TextUtils.isEmpty(uLe())) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("adchoices_icon", NJ());
                jSONObject4.put("adchoices_url", uLe());
                jSONObject.put("dsp_adchoices", jSONObject4);
            }
            YF yfDX = DX();
            if (yfDX != null && !TextUtils.isEmpty(yfDX.ZAy())) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("url", yfDX.ZAy());
                jSONObject5.put("height", yfDX.JXf());
                jSONObject5.put("width", yfDX.ed());
                jSONObject.put(RewardPlus.ICON, jSONObject5);
            }
            YF yfWml = Wml();
            if (yfWml != null && !TextUtils.isEmpty(yfWml.ZAy())) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("url", yfWml.ZAy());
                jSONObject6.put("height", yfWml.JXf());
                jSONObject6.put("width", yfWml.ed());
                jSONObject.put("cover_image", jSONObject6);
            }
            JSONObject jSONObjectOKb = OKb();
            if (jSONObjectOKb != null) {
                jSONObject.put("session_params", jSONObjectOKb);
            }
            JSONObject jSONObjectUP = UP();
            if (jSONObjectUP != null) {
                jSONObject.put("dynamic_configs", jSONObjectUP);
            }
            par parVarIgG = igG();
            if (parVarIgG != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("click_upper_content_area", parVarIgG.ZAy);
                jSONObject7.put("click_upper_non_content_area", parVarIgG.ed);
                jSONObject7.put("click_lower_content_area", parVarIgG.JXf);
                jSONObject7.put("click_lower_non_content_area", parVarIgG.f18558pc);
                jSONObject7.put("click_button_area", parVarIgG.ys);
                jSONObject7.put("click_video_area", parVarIgG.HFI);
                jSONObject.put("click_area", jSONObject7);
            }
            CjQ cjQVN = VN();
            if (cjQVN != null) {
                jSONObject.put("arbitrage_interceptor_params", cjQVN.qQ());
            }
            AdSlot adSlotQzz = qzz();
            if (adSlotQzz != null) {
                jSONObject.put("adslot", adSlotQzz.toJsonObj());
            }
            ZAy(this, jSONObject);
            List<String> listCyS = CyS();
            if (listCyS != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = listCyS.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("show_url", jSONArray);
            }
            List<String> listAB = aB();
            if (listAB != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it2 = listAB.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next());
                }
                jSONObject.put(CampaignEx.JSON_KEY_CLICK_URL, jSONArray2);
            }
            List<String> listOQ = OQ();
            if (listOQ != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it3 = listOQ.iterator();
                while (it3.hasNext()) {
                    jSONArray3.put(it3.next());
                }
                jSONObject.put("play_start", jSONArray3);
            }
            jSONObject.put("phone_num", as());
            jSONObject.put(CampaignEx.JSON_KEY_TITLE, BVN());
            jSONObject.put("description", Uw());
            jSONObject.put("ext", ae());
            jSONObject.put("image_mode", GZ());
            jSONObject.put("cover_click_area", tbb());
            jSONObject.put("intercept_flag", pNG());
            jSONObject.put("button_text", sl());
            jSONObject.put("ad_logo", Yh());
            jSONObject.put("video_adaptation", Gse());
            jSONObject.put("feed_video_opentype", th());
            jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, lAz());
            jSONObject.put(TextureRenderKeys.KEY_IS_ASPECT_RATIO, zy());
            ed(this, jSONObject);
            TH thUK = UK();
            if (thUK != null) {
                JSONObject jSONObject8 = new JSONObject();
                jSONObject8.put("deeplink_url", thUK.ZAy());
                jSONObject8.put("fallback_url", thUK.ed());
                jSONObject8.put("fallback_type", thUK.JXf());
                jSONObject.put(CampaignEx.JSON_KEY_DEEP_LINK_URL, jSONObject8);
            }
            jSONObject.put("is_web_jump_ip", this.cMH);
            uH uHVarBGt = bGt();
            if (uHVarBGt != null && (jSONObjectCMH = uHVarBGt.cMH()) != null) {
                jSONObject.put("oem", jSONObjectCMH);
            }
            zJF zjfGA = gA();
            if (zjfGA != null && (jSONObjectPc = zjfGA.pc()) != null) {
                jSONObject.put("multi_ad_scene", jSONObjectPc);
            }
            List<FilterWord> listBZe = bZe();
            if (listBZe != null) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator<FilterWord> it4 = listBZe.iterator();
                while (it4.hasNext()) {
                    JSONObject jSONObjectEd = ed(it4.next());
                    if (jSONObjectEd != null) {
                        jSONArray4.put(jSONObjectEd);
                    }
                }
                jSONObject.put("filter_words", jSONArray4);
            }
            Al().ZAy(jSONObject);
            jSONObject.put("count_down", ATA());
            jSONObject.put("expiration_time", wiN());
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarAKl = aKl();
            if (edVarAKl != null) {
                jSONObject.put("video", edVarAKl.YF());
            }
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVarBC = bC();
            if (edVarBC != null) {
                jSONObject.put("h265_video", edVarBC.YF());
            }
            jSONObject.put("video_encode_type", Ydj());
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("if_send_click", tnr());
            jSONObject.put("download_conf", jSONObject9);
            if (oS() != null) {
                JSONObject jSONObject10 = new JSONObject();
                Set<Map.Entry<String, Object>> setEntrySet = oS().entrySet();
                if (!setEntrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : setEntrySet) {
                        jSONObject10.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject10);
            }
            ZAy zAyTw = Tw();
            if (zAyTw != null) {
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("id", zAyTw.pc());
                jSONObject11.put("md5", zAyTw.ys());
                jSONObject11.put("url", zAyTw.HFI());
                jSONObject11.put("data", zAyTw.qQ());
                jSONObject11.put("diff_data", zAyTw.CjQ());
                jSONObject11.put("version", zAyTw.JXf());
                jSONObject11.put("dynamic_creative", zAyTw.JEb());
                jSONObject11.put("engine_version", zAyTw.par());
                jSONObject11.put("ugen_data", zAyTw.GEA());
                jSONObject11.put("ugen_md5", zAyTw.bzE());
                jSONObject11.put("ugen_url", zAyTw.TH());
                jSONObject.put("tpl_info", jSONObject11);
            }
            gp gpVar = this.QTp;
            if (gpVar != null) {
                jSONObject.put("tpl_info_v3", gpVar.qQ());
            }
            jSONObject.put("dynamic_creative", JJJ());
            jSONObject.put("creative_extra", bhT());
            jSONObject.put("market_url", zKR());
            jSONObject.put("auction_price", aM());
            jSONObject.put("ad_info", cA());
            jSONObject.put("is_package_open", Qy());
            jSONObject.put("playable_duration_time", QTp());
            jSONObject.put("playable_endcard_close_time", ag());
            jSONObject.put("endcard_close_time", sDZ());
            JSONObject jSONObject12 = new JSONObject();
            jSONObject12.put("render_sequence", ju());
            jSONObject12.put("backup_render_control", jPh());
            jSONObject12.put("reserve_time", sV());
            jSONObject12.put("render_thread", fx());
            jSONObject.put("render", jSONObject12);
            if (this.MQh == null) {
                nZD nzd = new nZD();
                this.MQh = nzd;
                nzd.ZAy("");
                this.MQh.ZAy(10L);
                this.MQh.ed(20L);
                this.MQh.JXf(10L);
                this.MQh.pc(20L);
            }
            JSONObject jSONObject13 = new JSONObject();
            jSONObject13.put("onlylp_loading_maxtime", this.MQh.ZAy());
            jSONObject13.put("straight_lp_showtime", this.MQh.ed());
            jSONObject13.put("onlyagg_loading_maxtime", this.MQh.JXf());
            jSONObject13.put("straight_agg_showtime", this.MQh.pc());
            jSONObject13.put("loading_text", this.MQh.ys());
            blP blp = this.FsW;
            if (blp != null) {
                jSONObject13 = blp.ZAy(jSONObject13);
            }
            jSONObject.put("interaction_method_params", jSONObject13);
            JSONObject jSONObject14 = new JSONObject();
            jSONObject14.put("splash_clickarea", RW());
            jSONObject14.put("splash_layout_id", uk());
            jSONObject14.put("load_wait_time", Dh());
            qQ qQVar = this.zKR;
            jSONObject14.put("skip_time", qQVar != null ? qQVar.ZAy() : 0);
            jSONObject.put("splash_control", jSONObject14);
            if (Jk()) {
                jSONObject.put("dsp_html", this.INq);
            }
            if (EuA()) {
                jSONObject.put("vast_json", this.Pq.cMH());
            }
            jSONObject.put("dsp_material_type", vi());
            jSONObject.put("deep_link_appname", this.XC);
            jSONObject.put("landing_page_download_clicktype", this.yZ);
            GEA gea = this.oS;
            if (gea != null) {
                jSONObject.put("dsp_style", gea.JXf());
            }
            jSONObject.put("identificationOverlayContent", this.PSH);
            if (this.ufH != null) {
                JSONObject jSONObject15 = new JSONObject();
                jSONObject15.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, this.ufH.ZAy(this.Qy));
                jSONObject.put("ugen", jSONObject15);
            }
            jSONObject.put("preload_h5_type", RMZ());
            jSONObject.put("hasReportShow", this.Jk);
            jSONObject.put("endcard_creative", this.Xn);
            jSONObject.put("image_stay", this.YK);
            jSONObject.put("ad_label", this.aKl.HFI());
            JSONObject jSONObject16 = new JSONObject();
            jSONObject16.put("enable", this.ys);
            jSONObject16.put("wait_time", this.HFI);
            jSONObject16.put("label", this.qQ);
            jSONObject.put("ev", jSONObject16);
            jSONObject.put("ad_label", this.aKl.HFI());
            if (this.LQN != null) {
                JSONObject jSONObject17 = new JSONObject();
                jSONObject17.put("width", this.LQN.getWidth());
                jSONObject17.put("height", this.LQN.getHeight());
                jSONObject.put("banner", jSONObject17);
            }
            if (!TextUtils.isEmpty(this.zy)) {
                jSONObject.put("gdid_encrypted", this.zy);
            }
            ys ysVar = this.YF;
            if (ysVar != null) {
                jSONObject.put("ad_tracks", ysVar.ed());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public float Hg() {
        float f5 = this.Dte;
        if (f5 > 0.0f) {
            return f5;
        }
        gp gpVar = this.QTp;
        if (gpVar != null) {
            String strPc = gpVar.pc();
            if (TextUtils.isEmpty(strPc)) {
                strPc = com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy().ZAy("adv3", this.QTp.ZAy(), this.QTp.ed());
            }
            if (strPc != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(strPc).optJSONObject(TtmlNode.TAG_BODY);
                    if (jSONObjectOptJSONObject != null) {
                        float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("ratio");
                        this.Dte = fOptDouble;
                        return fOptDouble;
                    }
                } catch (JSONException unused) {
                }
            }
        }
        this.Dte = 0.0f;
        return 0.0f;
    }

    public long Hgo() {
        return this.TH;
    }

    public String HhT() {
        return this.Jve;
    }

    public boolean Hyx() {
        return GQ() == 3 || GQ() == 4;
    }

    public boolean IN() {
        return this.ae == 1;
    }

    public String INq() {
        return this.blP;
    }

    public boolean If() {
        return this.igG;
    }

    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed JA() {
        return this.th;
    }

    public JSONObject JJJ() {
        return this.ag;
    }

    public boolean JX() {
        return GQ() == 8;
    }

    public com.bytedance.sdk.openadsdk.core.model.ZAy JXf() {
        return this.VN;
    }

    public boolean Jk() {
        return this.ojr == 2;
    }

    public int Jve() {
        return this.sV;
    }

    public int Ka() {
        return this.zEM;
    }

    public int Kf() {
        Map<String, Object> map = this.pNG;
        if (map == null) {
            return 0;
        }
        try {
            Object obj = map.get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null) {
                return Integer.parseInt(obj.toString());
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public int LQN() {
        return this.TGa;
    }

    public int MG() {
        return this.ocr;
    }

    public String MQh() {
        return this.Bc;
    }

    public boolean Mr() {
        return this.sV == 1;
    }

    public boolean Mxq() {
        return this.GZ;
    }

    public String NJ() {
        return this.OKb;
    }

    public String NK() {
        JSONObject jSONObjectDte;
        if (this.nk == null && (jSONObjectDte = Dte()) != null) {
            this.nk = jSONObjectDte.optString(BidResponsedEx.KEY_CID, "");
        }
        return this.nk;
    }

    public int NNl() {
        return this.fx;
    }

    public boolean NeL() {
        blP blp;
        if (this.nsT == null || (blp = this.FsW) == null) {
            return false;
        }
        return blp.ZAy(!TextUtils.isEmpty(r0.getBidAdm()));
    }

    public com.bytedance.sdk.component.adexpress.ZAy.JXf.pc NfI() {
        ZAy zAyTw = Tw();
        if (zAyTw == null) {
            return null;
        }
        return ZAy.ZAy(zAyTw, String.valueOf(mwh()));
    }

    public boolean OB() {
        return this.Jk;
    }

    public List<hjQ> OEd() {
        return this.VN.pc();
    }

    public JSONObject OKb() {
        return this.Zj;
    }

    public List<String> OQ() {
        return this.uH;
    }

    public int PMK() {
        String strValueOf;
        com.bytedance.sdk.openadsdk.core.model.ZAy zAyJXf = JXf();
        if (zAyJXf != null && zAyJXf.QgL() != null) {
            return zAyJXf.QgL().JEb();
        }
        if (qzz() != null) {
            strValueOf = qzz().getCodeId();
        } else {
            int iMwh = mwh();
            strValueOf = iMwh != 0 ? String.valueOf(iMwh) : null;
        }
        if (strValueOf != null) {
            return com.bytedance.sdk.openadsdk.core.uLe.pc().YF(strValueOf);
        }
        return 5;
    }

    public boolean PSH() {
        return !EuA() && ru() == 1;
    }

    public boolean PU() {
        return this.bC;
    }

    public boolean PYM() {
        return true;
    }

    public String Pq() {
        return this.qld;
    }

    public int QTp() {
        int i7 = this.as;
        if (i7 > 0) {
            return i7;
        }
        return 20;
    }

    public boolean QgL() {
        return this.ycf;
    }

    public int Qy() {
        return this.sSc;
    }

    public int RMZ() {
        return this.EuA;
    }

    public void RQ() {
        this.lU.ys();
        HFI(false);
    }

    public boolean RU() {
        return qzz() != null && qzz().getDurationSlotType() == 8 && Jk();
    }

    public boolean RUe() {
        return tbb() == 100 || this.gp == 20;
    }

    public int RW() {
        qQ qQVar = this.zKR;
        if (qQVar == null) {
            return 2;
        }
        return qQVar.ed();
    }

    public com.bytedance.sdk.openadsdk.core.par.ZAy RaE() {
        return this.Pq;
    }

    public boolean Re() {
        return this.tnr == 1;
    }

    public boolean Ri() {
        return this.sDZ;
    }

    public boolean SEt() {
        return this.RaE;
    }

    public int SZ() {
        return this.yZ;
    }

    public int TGa() {
        if (EuA()) {
            return 5;
        }
        if (zy() != 100.0f || zEM() == 2) {
            return 0;
        }
        return this.Tw;
    }

    public int TH() {
        return this.cMH;
    }

    public int Tkq() {
        int i7 = this.GEA;
        return i7 >= 0 ? i7 : com.bytedance.sdk.openadsdk.core.uLe.pc().JEb(String.valueOf(mwh()));
    }

    public ZAy Tw() {
        return this.MG;
    }

    public TH UK() {
        return this.Dh;
    }

    public JSONObject UP() {
        return this.Ds;
    }

    public boolean Ua() {
        return this.QgL;
    }

    public String Ud() {
        JSONObject jSONObjectDte;
        String strOptString = this.wiN;
        if (TextUtils.isEmpty(strOptString) && (jSONObjectDte = Dte()) != null) {
            strOptString = jSONObjectDte.optString("req_id", "");
            ms(strOptString);
        }
        return strOptString == null ? "" : strOptString;
    }

    public String Uw() {
        return this.bE;
    }

    public CjQ VN() {
        return this.WM;
    }

    public HFI VR() {
        return this.uk;
    }

    public String Vgq() {
        return this.ru;
    }

    public boolean Vxg() {
        zJF zjf = this.DI;
        return zjf != null && zjf.ZAy() == 1;
    }

    public GEA WM() {
        return this.oS;
    }

    public YF Wml() {
        return this.SEt;
    }

    public boolean XC() {
        if (this.bZe <= 0) {
            this.bZe = GQ();
        }
        int i7 = this.bZe;
        return (i7 == 7 || i7 == 8) && !ys(this) && qld() != 21 && this.YK == 1;
    }

    public uLe Xn() {
        return this.UK;
    }

    public String Xs() {
        return this.INq;
    }

    public boolean YF() {
        return (TextUtils.isEmpty(NJ()) || TextUtils.isEmpty(uLe())) ? false : true;
    }

    public String YGJ() {
        return this.qQ;
    }

    public void YK() {
        this.GZ = true;
    }

    public int Yb() {
        return this.GEA;
    }

    public int Ydj() {
        return this.sl;
    }

    public int Yh() {
        return this.DE;
    }

    public int ZAy() {
        qQ qQVarYZ = yZ();
        if (qQVarYZ != null) {
            return qQVarYZ.ZAy();
        }
        return -1;
    }

    public long ZPE() {
        if (this.HhT < 0) {
            JSONObject jSONObjectDte = Dte();
            if (jSONObjectDte != null) {
                this.HhT = jSONObjectDte.optLong("ad_id", 0L);
            } else {
                this.HhT = 0L;
            }
        }
        return this.HhT;
    }

    public int Zei() {
        return this.OQ;
    }

    public String Zj() {
        return this.Zv;
    }

    public com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy Ztl() {
        return this.ufH;
    }

    public void Zv() {
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVar = this.th;
        if (edVar == null || TextUtils.isEmpty(edVar.QgL())) {
            return;
        }
        try {
            if (!this.th.QgL().contains("style_id")) {
                this.Hfu = false;
            } else {
                this.Hfu = true;
                this.ru = Uri.parse(this.th.QgL()).getQueryParameters("style_id").get(0);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf(th.getMessage(), new Object[0]);
        }
    }

    public List<String> aB() {
        return this.DZJ;
    }

    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed aKl() {
        return this.jPh;
    }

    public String aM() {
        return this.Mr;
    }

    public String ae() {
        return this.bkN;
    }

    public int ag() {
        return this.CyS;
    }

    public PAGBannerSize ah() {
        return this.LQN;
    }

    public String as() {
        return this.OB;
    }

    public OB axB() {
        return this.lU;
    }

    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed bC() {
        return this.ju;
    }

    public String bE() {
        return this.Xn;
    }

    public uH bGt() {
        return this.mqH;
    }

    public List<FilterWord> bZe() {
        return this.Ztl;
    }

    public String bhT() {
        return this.pf;
    }

    public int bkN() {
        return this.BVN;
    }

    public nZD blP() {
        return this.MQh;
    }

    public boolean bzE() {
        return this.aM;
    }

    public String cA() {
        return this.qOE;
    }

    public int cMH() {
        return this.hjQ;
    }

    public boolean cjO() {
        int i7 = this.gp;
        return (i7 == 2 || i7 == 1) && 3 == this.RMZ;
    }

    public int dGj() {
        JSONObject jSONObject = this.VR;
        if (jSONObject != null) {
            return jSONObject.optInt("easy_playable_skip_duration", 0);
        }
        return 0;
    }

    public String dsM() {
        return this.RW;
    }

    public double el() {
        return JEb(Dte());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hjQ.class == obj.getClass()) {
            hjQ hjq = (hjQ) obj;
            if (this.RW.equals(hjq.dsM()) && this.bkN.equals(hjq.ae())) {
                return true;
            }
        }
        return false;
    }

    public int fx() {
        return this.If;
    }

    public zJF gA() {
        return this.DI;
    }

    public String gK() {
        return this.iXK;
    }

    public int gMv() {
        return this.EQP;
    }

    public String gon() {
        return this.Zei;
    }

    public void gp() {
        this.jE = true;
    }

    public String hjQ() {
        return this.zy;
    }

    public par igG() {
        return this.RUe;
    }

    public boolean jBV() {
        int i7 = this.ms;
        return i7 == 44 || i7 == 43;
    }

    public boolean jE() {
        return EuA() || this.YF != null;
    }

    public int jPh() {
        return this.bhT;
    }

    public ed jQ() {
        return this.aKl;
    }

    public int ju() {
        return this.tbb;
    }

    public boolean kKJ() {
        GEA gea;
        return EuA() && !xt() && (gea = this.oS) != null && gea.ZAy() == 1;
    }

    public int lAz() {
        if (this.DX != 2) {
            this.DX = 1;
        }
        return this.DX;
    }

    public lU lB() {
        return this.Ydj;
    }

    public com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy lU() {
        return this.Qy;
    }

    public boolean lw() {
        return this.lAz;
    }

    public String mN() {
        return this.SZ;
    }

    public com.bytedance.sdk.component.JEb.ed.ZAy mqH() {
        com.bytedance.sdk.component.JEb.ed.ZAy zAy = new com.bytedance.sdk.component.JEb.ed.ZAy();
        zAy.ZAy(this.qzz);
        zAy.ed(this.RW);
        zAy.ZAy(ae());
        return zAy;
    }

    public boolean ms() {
        return this.jE;
    }

    public int mtK() {
        return this.gon;
    }

    public int mwh() {
        JSONObject jSONObjectDte = Dte();
        if (jSONObjectDte != null) {
            return jSONObjectDte.optInt("rit", 0);
        }
        return 0;
    }

    public int nEt() {
        return this.tnr;
    }

    public blP nZD() {
        return this.FsW;
    }

    public JSONObject nk() {
        return this.VR;
    }

    public ys noE() {
        return this.YF;
    }

    public boolean nsT() {
        ZAy zAy = this.MG;
        if (zAy != null) {
            return !TextUtils.isEmpty(zAy.par());
        }
        int i7 = this.tbb;
        return i7 == 9 || i7 == 10;
    }

    public Map<String, Object> oS() {
        return this.pNG;
    }

    public int ocr() {
        return this.qzz;
    }

    public boolean ojr() {
        if (this.Vgq.isEmpty()) {
            return false;
        }
        if (this.Al == 4 && this.Vgq.size() < 3) {
            return false;
        }
        Iterator<YF> it = this.Vgq.iterator();
        while (it.hasNext()) {
            if (!it.next().ys()) {
                return false;
            }
        }
        return true;
    }

    public int pBM() {
        return this.CjQ;
    }

    public int pNG() {
        return this.JJJ;
    }

    public boolean pOH() {
        return this.Xs;
    }

    public boolean par() {
        return this.uLe;
    }

    public String pc() {
        int iUyq = uyq();
        return iUyq != 1 ? iUyq != 3 ? iUyq != 5 ? iUyq != 7 ? iUyq != 8 ? "unknown" : "fullscreen_interstitial_ad" : "rewarded_video" : "embeded_ad" : "open_ad" : "banner_ad";
    }

    public int pf() {
        return this.Ey;
    }

    public String qOE() {
        return this.Dvk;
    }

    public long qQ() {
        return this.NJ;
    }

    public boolean qW() {
        return GQ() == 5;
    }

    public int qld() {
        return this.ms;
    }

    public AdSlot qzz() {
        return this.nsT;
    }

    public int ru() {
        return this.f18553Ka;
    }

    public int sDZ() {
        return this.aB;
    }

    public List<YF> sSc() {
        return this.Vgq;
    }

    public int sV() {
        return this.ATA;
    }

    public String sl() {
        if (!TextUtils.isEmpty(this.Bc)) {
            return this.Bc;
        }
        Context contextZAy = com.bytedance.sdk.openadsdk.core.uLe.ZAy();
        int iDs = Ds();
        if (iDs != 2 && iDs != 3) {
            if (iDs == 4) {
                return contextZAy != null ? com.bytedance.sdk.component.utils.hjQ.ZAy(contextZAy, "tt_video_download_apk") : this.Bc;
            }
            if (iDs != 8) {
                return this.Bc;
            }
        }
        return contextZAy != null ? com.bytedance.sdk.component.utils.hjQ.ZAy(contextZAy, "tt_video_mobile_go_detail") : this.Bc;
    }

    public boolean tA() {
        return GQ() == 1;
    }

    public boolean tIT() {
        return this.ZAy;
    }

    public void tVt() {
        if (!TextUtils.isEmpty(aM())) {
            bzE("0");
        }
        Map<String, Object> mapOS = oS();
        if (mapOS == null || !mapOS.containsKey("price")) {
            return;
        }
        mapOS.put("price", "0");
    }

    public int tbb() {
        return this.Re;
    }

    public int th() {
        return this.gK;
    }

    public int tnr() {
        bzE bze = this.NNl;
        if (bze == null) {
            return 0;
        }
        return bze.ZAy();
    }

    public void uBq() {
        this.RaE = true;
    }

    public boolean uH() {
        return this.Hfu;
    }

    public String uLe() {
        return this.UP;
    }

    public JSONObject ufH() {
        JSONObject jSONObjectHfu = Hfu();
        JSONObject jSONObjectULe = com.bytedance.sdk.openadsdk.core.settings.TH.JA().uLe(String.valueOf(mwh()));
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObjectHfu);
            jSONObject.put("creatives", jSONArray);
            jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, 1);
            jSONObject.put("processing_time_ms", 100);
            jSONObject.put("request_id", "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
            jSONObject.put("s_receive_ts", 1);
            jSONObject.put("s_send_ts", 1);
            jSONObject.put("status_code", 20000);
            jSONObject.put("core_settings", jSONObjectULe);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.VN.JXf("MaterialMeta", "toJsonObjPlus", e2.getMessage());
        }
        return jSONObject;
    }

    public int uk() {
        if (zJF()) {
            return 5;
        }
        if (Jk()) {
            return 4;
        }
        qQ qQVar = this.zKR;
        if (qQVar == null) {
            return 1;
        }
        return qQVar.JXf();
    }

    public int uyq() {
        return this.bZe;
    }

    public int vi() {
        return this.ojr;
    }

    public long wiN() {
        return this.nEt;
    }

    public boolean xt() {
        return this.lU.ZAy > 0;
    }

    public com.bytedance.sdk.openadsdk.ycf.ZAy.ed xx() {
        return this.Bkt;
    }

    public qQ yZ() {
        return this.zKR;
    }

    public String ycf() {
        return this.PSH;
    }

    public long yer() {
        return this.JEb;
    }

    public boolean ys() {
        int iIXK = iXK();
        return ((pOH() && Ztl.JXf(this) && iIXK != 43 && iIXK != 44) || zEM() != 2 || iIXK == 33 || iIXK == 5 || iIXK == 6 || iIXK == 19 || iIXK == 12) ? false : true;
    }

    public String yt() {
        HFI hfiVR = VR();
        if (hfiVR == null || TextUtils.isEmpty(hfiVR.ZAy())) {
            return null;
        }
        return hfiVR.ZAy();
    }

    public int zEM() {
        int i7 = this.gp;
        if (i7 == 5 || i7 == 6 || i7 == 33) {
            return 1;
        }
        if (RU()) {
            return 2;
        }
        return this.mtK;
    }

    public boolean zJF() {
        List<Integer> listZAy;
        return (Tw() == null || (listZAy = Tw().ZAy()) == null || !listZAy.contains(57)) ? false : true;
    }

    public String zKR() {
        return this.NfI;
    }

    public float zy() {
        if (this.Wml <= 0.0f) {
            this.Wml = 100.0f;
        }
        return (this.Wml * 1000.0f) / 1000.0f;
    }

    public static boolean JXf(hjQ hjq) {
        return (hjq == null || hjq.JA() == null || hjq.JA().pc() != 7 || Ztl.qQ(hjq)) ? false : true;
    }

    public static boolean qQ(hjQ hjq) {
        Object obj;
        if (hjq == null) {
            return false;
        }
        try {
            Map<String, Object> mapOS = hjq.oS();
            if (mapOS == null || (obj = mapOS.get(TTAdConstant.SDK_BIDDING_TYPE)) == null) {
                return false;
            }
            return 2 == Integer.parseInt(obj.toString());
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public void Al(int i7) {
        this.GEA = i7;
    }

    public String CjQ() {
        return this.nZD;
    }

    public void DZJ(int i7) {
        this.ATA = Math.max(0, i7);
    }

    public void Dh(int i7) {
        this.bzE = i7;
    }

    public void GEA(int i7) {
        this.bhT = i7;
    }

    public String JEb() {
        return this.lw;
    }

    public void NJ(int i7) {
        this.JA = i7;
    }

    public void OB(int i7) {
        this.aB = i7;
    }

    public void QgL(String str) {
        this.Zei = str;
    }

    public void RMZ(int i7) {
        this.cA = i7;
    }

    public void RW(int i7) {
        this.CjQ = i7;
    }

    public void SEt(int i7) {
        this.as = i7;
    }

    public void TH(String str) {
        this.qOE = str;
    }

    public void VN(int i7) {
        this.ocr = i7;
    }

    public void Vgq(int i7) {
        this.RMZ = i7;
    }

    public void YF(int i7) {
        this.Tw = i7;
    }

    public void Ztl(int i7) {
        this.fx = i7;
    }

    public void bE(int i7) {
        this.TGa = i7;
    }

    public void blP(int i7) {
        this.JJJ = i7;
    }

    public void bzE(int i7) {
        this.tbb = i7;
    }

    public void cMH(String str) {
        this.PSH = str;
    }

    public int ed() {
        return this.zJF;
    }

    public void gp(int i7) {
        this.DX = i7;
    }

    public void hjQ(int i7) {
        this.Re = i7;
    }

    public int iXK() {
        return this.gp;
    }

    public void lU(int i7) {
        this.Al = i7;
    }

    public void lw(int i7) {
        this.EQP = i7;
    }

    public void ms(int i7) {
        this.f18553Ka = i7;
    }

    public void nZD(int i7) {
        this.Ey = i7;
    }

    public void pOH(int i7) {
        this.ae = i7;
    }

    public void par(String str) {
        this.Xn = str;
    }

    public void uBq(int i7) {
        this.sSc = i7;
    }

    public void uH(int i7) {
        this.sV = i7;
    }

    public void uLe(int i7) {
        this.DE = i7;
    }

    public void yZ(int i7) {
        this.ojr = i7;
    }

    public void ycf(int i7) {
        this.qzz = i7;
    }

    private String Dvk(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return com.bytedance.sdk.component.utils.NJ.ZAy(str);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("MaterialMeta", "generate icon key error", th.getMessage());
            return null;
        }
    }

    public static JSONObject JXf(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str);
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.VN.JXf("MaterialMeta", e2.getMessage());
            }
        }
        return null;
    }

    public static boolean ed(hjQ hjq) {
        return (ZAy(hjq) || JXf(hjq)) ? false : true;
    }

    public void CjQ(String str) {
        this.UP = str;
    }

    public void GEA(String str) {
        this.pf = str;
    }

    public void JEb(String str) {
        this.zy = str;
    }

    public void NJ(String str) {
        this.iXK = str;
    }

    public void QgL(int i7) {
        this.tnr = i7;
    }

    public void RMZ(String str) {
        this.XC = str;
    }

    public void SEt(String str) {
        if (TextUtils.isEmpty(str)) {
            this.qQ = com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.JXf;
        } else {
            this.qQ = str;
        }
    }

    public void TH(int i7) {
        this.gK = i7;
    }

    public void VN(String str) {
        this.NK = str;
    }

    public void Vgq(String str) {
        this.bkN = str;
    }

    public void YF(String str) {
        this.Dvk = str;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        if (zAy != null) {
            this.VN = zAy;
        }
    }

    public void Ztl(String str) {
        this.NfI = str;
    }

    public void blP(String str) {
        this.OB = str;
    }

    public void bzE(String str) {
        this.Mr = str;
    }

    public void cMH(int i7) {
        this.zEM = i7;
    }

    public String gp(String str) {
        JSONObject jSONObjectDte = Dte();
        return jSONObjectDte != null ? jSONObjectDte.optString("rit", str) : str;
    }

    public void hjQ(String str) {
        this.RW = str;
    }

    public void lU(String str) {
        this.INq = str;
    }

    public void lw(String str) {
        this.Bc = str;
    }

    public void ms(String str) {
        this.wiN = str;
    }

    public void nZD(String str) {
        this.bE = str;
    }

    public void par(int i7) {
        this.mtK = i7;
    }

    public void uBq(String str) {
        this.SZ = str;
    }

    public void uH(String str) {
        this.Jve = str;
    }

    public void uLe(String str) {
        this.Zv = str;
    }

    public void ycf(String str) {
        this.qld = str;
    }

    public static boolean HFI(hjQ hjq) {
        if (hjq == null) {
            return false;
        }
        int iGZ = hjq.GZ();
        return iGZ == 5 || iGZ == 15 || iGZ == 50;
    }

    public static double ed(String str) {
        return JEb(JXf(str));
    }

    public static boolean ys(hjQ hjq) {
        if (hjq == null) {
            return false;
        }
        int iGZ = hjq.GZ();
        return hjq.EuA() || iGZ == 5 || iGZ == 15 || iGZ == 50;
    }

    public void CjQ(boolean z3) {
        this.Xs = z3;
    }

    public void JEb(int i7) {
        this.gon = i7;
    }

    public void QgL(boolean z3) {
        this.ZAy = z3;
    }

    public void TH(boolean z3) {
        this.bC = z3;
    }

    public void ZAy(int i7) {
        this.zJF = i7;
    }

    public void bzE(boolean z3) {
        this.ys = z3;
    }

    public void cMH(boolean z3) {
        this.QgL = z3;
    }

    public void par(boolean z3) {
        this.sDZ = z3;
    }

    public void uk(int i7) {
        if (i7 < 0 || i7 > 30) {
            i7 = 6;
        }
        this.HFI = i7;
    }

    public void zJF(int i7) {
        this.Mxq = i7;
    }

    public void CjQ(int i7) {
        this.gp = i7;
    }

    public void HFI(String str) {
        this.lw = str;
    }

    public void JEb(boolean z3) {
        this.igG = z3;
    }

    public void NK(int i7) {
        this.If = i7;
    }

    public void ZAy(long j) {
        this.NJ = j;
    }

    public void zJF(String str) {
        this.blP = str;
    }

    public static boolean ZAy(hjQ hjq, boolean z3, boolean z7, boolean z10, boolean z11) {
        if (ZAy(hjq) || z11 || hjq == null || hjq.JA() == null || TextUtils.isEmpty(hjq.JA().QgL())) {
            return false;
        }
        return JXf(hjq) ? z10 : (hjq.JA() == null || hjq.JA().ZAy() != 1) ? z3 : z7;
    }

    public void Dvk(int i7) {
        this.CyS = i7;
    }

    public void HFI(boolean z3) {
        this.lAz = z3;
    }

    public void JXf(int i7) {
        this.cMH = i7;
    }

    public void XC(int i7) {
        this.sl = i7;
    }

    public void ed(int i7) {
        this.hjQ = i7;
    }

    public void qQ(String str) {
        this.OKb = str;
    }

    public void ys(String str) {
        this.nZD = str;
    }

    public void Bc(int i7) {
        this.Uw = i7;
    }

    public void HFI(int i7) {
        this.YK = i7;
    }

    public void JXf(boolean z3) {
        this.aM = z3;
    }

    public void ed(boolean z3) {
        this.ycf = z3;
    }

    public void qQ(boolean z3) {
        this.Jk = z3;
    }

    public void ys(boolean z3) {
        this.Yh = z3;
    }

    public static boolean pc(hjQ hjq) {
        return (hjq == null || hjq.JA() == null || hjq.JA().ZAy() != 1) ? false : true;
    }

    public void HFI(JSONObject jSONObject) {
        this.VR = jSONObject;
    }

    public void JXf(YF yf) {
        this.Vgq.add(yf);
    }

    public void Zv(int i7) {
        this.yZ = i7;
    }

    public void ed(com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy zAy) {
        this.Qy = zAy;
        com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy().ZAy(zAy, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
    }

    public void qQ(int i7) {
        ZAy(i7, -1);
    }

    public void ys(int i7) {
        this.dGj = i7;
    }

    public void JXf(JSONObject jSONObject) {
        this.Zj = jSONObject;
    }

    public void qQ(JSONObject jSONObject) {
        this.aKl.ZAy(jSONObject);
    }

    public void ys(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.RMZ = 4;
        this.RW = jSONObject.optString("id");
        this.iXK = jSONObject.optString("source");
        HFI hfi = new HFI();
        this.uk = hfi;
        hfi.JXf(jSONObject.optString("pkg_name"));
        this.uk.ed(jSONObject.optString("name"));
        this.uk.ZAy(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
    }

    public static boolean ZAy(hjQ hjq) {
        return (hjq == null || hjq.JA() == null || hjq.JA().pc() != 1) ? false : true;
    }

    public static int pc(String str) {
        return ZAy(JXf(str));
    }

    public void JXf(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVar) {
        this.ju = edVar;
    }

    public void ed(double d9) {
        if (d9 != 2.0d && d9 != 1.0d) {
            this.OQ = 2;
        } else {
            this.OQ = (int) d9;
        }
    }

    public static com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed ZAy(String str, hjQ hjq) {
        hjq.Bc(0);
        int iGQ = hjq.GQ();
        int i7 = 3;
        if (iGQ == 3) {
            i7 = 4;
        } else if (iGQ == 7) {
            i7 = 1;
        } else if (iGQ == 8) {
            i7 = 2;
        }
        com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVar = new com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed(str, hjq.aKl(), hjq.bC(), hjq.DI(), hjq.Ydj(), i7);
        edVar.ZAy(com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("video_error_conf", 0));
        return edVar;
    }

    public void JXf(long j) {
        this.TH = j;
    }

    public void pc(boolean z3) {
        this.Gse = z3;
    }

    public void ed(JSONObject jSONObject) {
        this.ag = jSONObject;
    }

    public void pc(int i7) {
        this.EuA = i7;
    }

    public void ed(YF yf) {
        this.SEt = yf;
    }

    public void pc(JSONObject jSONObject) {
        this.Ds = jSONObject;
    }

    public void ed(long j) {
        this.nEt = j;
    }

    public void pc(long j) {
        this.JEb = j;
    }

    public static long ZAy(String str) {
        return CjQ(JXf(str));
    }

    private JSONObject ed(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", filterWord.getId());
                jSONObject.put("name", filterWord.getName());
                jSONObject.put("is_selected", filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<FilterWord> it = filterWord.getOptions().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(ed(it.next()));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("options", jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static int ZAy(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("ut", 0);
        }
        return 0;
    }

    public static String ZAy(Context context, hjQ hjq) {
        if (context == null || hjq == null || !((hjq.GQ() == 8 || hjq.GQ() == 7) && hjq.RUe())) {
            return null;
        }
        String strEd = ed(context, hjq);
        if (TextUtils.isEmpty(strEd) || com.bytedance.sdk.openadsdk.core.act.ZAy.ZAy() != 1) {
            return null;
        }
        return strEd;
    }

    public void ZAy(boolean z3) {
        this.uLe = z3;
    }

    public void ZAy(CjQ cjQ) {
        this.WM = cjQ;
    }

    public void ZAy(nZD nzd) {
        this.MQh = nzd;
    }

    public void ZAy(blP blp) {
        this.FsW = blp;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.cMH.CjQ.ZAy zAy) {
        this.ufH = zAy;
        com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy().ZAy(zAy, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
    }

    public void ed(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVar) {
        this.jPh = edVar;
    }

    public static void ed(hjQ hjq, JSONObject jSONObject) throws JSONException {
        HFI hfiVR = hjq.VR();
        if (hfiVR != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(TTVideoEngineInterface.PLAY_API_KEY_APPNAME, hfiVR.ed());
            jSONObject2.put(CampaignEx.JSON_KEY_PACKAGE_NAME, hfiVR.JXf());
            jSONObject2.put(DownloadModel.DOWNLOAD_URL, hfiVR.ZAy());
            jSONObject2.put("score", hfiVR.pc());
            jSONObject2.put("comment_num", hfiVR.ys());
            jSONObject2.put(CampaignEx.JSON_KEY_APP_SIZE, hfiVR.HFI());
            jSONObject2.put("app_category", hfiVR.qQ());
            jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject2);
        }
    }

    public void ZAy(qQ qQVar) {
        this.zKR = qQVar;
    }

    public void ZAy(Ztl ztl) {
        this.dsM = ztl;
    }

    public void ZAy(int i7, int i9) {
        this.ms = i7;
        this.gp = i7;
        if (this.nsT == null) {
            this.gp = 0;
            return;
        }
        if (i9 <= 0) {
            i9 = GQ();
        }
        if (this.nsT.getDurationSlotType() != 3 && i9 != 3) {
            if (this.nsT.getDurationSlotType() != 7 && this.nsT.getDurationSlotType() != 8 && i9 != 7 && i9 != 8) {
                if (!this.Xs && Ztl.ed(this)) {
                    this.gp = 4;
                    return;
                }
                if (this.ms == 4 && !Ztl.ed(this)) {
                    this.gp = 0;
                }
                int i10 = this.ms;
                if (i10 == 41) {
                    this.gp = 41;
                    return;
                }
                if (i7 >= 5) {
                    this.gp = 0;
                    return;
                }
                if (i10 == 2 && Ds() != 3) {
                    this.gp = 0;
                    return;
                } else {
                    if (i7 == 0 || (i7 == 1 && Ds() != 3)) {
                        this.gp = 0;
                        return;
                    }
                    return;
                }
            }
            if (!this.Xs) {
                if (Ztl.JXf(this)) {
                    this.gp = 12;
                    return;
                } else if (Ztl.ed(this)) {
                    this.gp = 9;
                    return;
                }
            }
            if (this.ms == 5 && !VN.pc(this)) {
                this.gp = 7;
            }
            if (this.ms == 6 && !VN.ed(this)) {
                this.gp = 7;
            }
            if (this.ms == 8 && tbb() != 100) {
                this.gp = 7;
            }
            if (this.ms == 19 && TextUtils.isEmpty(this.Dvk)) {
                this.gp = 7;
            }
            if (this.ms == 20 && TextUtils.isEmpty(this.Dvk)) {
                this.gp = 7;
            }
            if (this.ms == 38 && !VN.JXf(this)) {
                this.gp = 7;
            }
            if (i7 < 5) {
                this.gp = 7;
                return;
            }
            return;
        }
        this.gp = 14;
    }

    public void ZAy(double d9) {
        if (d9 != 2.0d && d9 != 1.0d) {
            this.BVN = 1;
        } else {
            this.BVN = (int) d9;
        }
    }

    public void ZAy(par parVar) {
        this.RUe = parVar;
    }

    public void ZAy(AdSlot adSlot) {
        this.nsT = adSlot;
    }

    public void ZAy(ZAy zAy) {
        this.MG = zAy;
        com.bytedance.sdk.component.adexpress.ZAy.JXf.pc pcVarNfI = NfI();
        if (pcVarNfI != null && !nsT()) {
            com.bytedance.sdk.component.adexpress.ZAy.ed.ed.ZAy(pcVarNfI);
        }
        if (zAy == null || TextUtils.isEmpty(zAy.TH())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy().ZAy(MDN(), "ad");
    }

    public void ZAy(gp gpVar) {
        this.QTp = gpVar;
        if (gpVar == null || TextUtils.isEmpty(gpVar.JXf())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.ZAy().ZAy(KG(), "adv3");
    }

    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVar) {
        this.th = edVar;
    }

    public void ZAy(bzE bze) {
        this.NNl = bze;
    }

    public void ZAy(YF yf) {
        ZAy(yf, par);
        String strDvk = Dvk(yf.ZAy());
        if (!TextUtils.isEmpty(strDvk)) {
            yf.ed(strDvk);
        }
        this.uBq = yf;
    }

    private void ZAy(YF yf, int i7) {
        if (yf != null) {
            try {
                if (TextUtils.isEmpty(yf.ZAy())) {
                    return;
                }
                if (yf.ed() == 0 && yf.JXf() == 0) {
                    yf.ZAy(i7);
                    yf.ed(i7);
                    return;
                }
                if (yf.ed() == 0) {
                    if (yf.JXf() > i7) {
                        yf.ed(i7);
                        yf.ZAy(i7);
                        return;
                    } else {
                        yf.ZAy(yf.JXf());
                        return;
                    }
                }
                if (yf.JXf() == 0) {
                    if (yf.ed() > i7) {
                        yf.ed(i7);
                        yf.ZAy(i7);
                        return;
                    } else {
                        yf.ed(yf.ed());
                        return;
                    }
                }
                if (yf.ed() > yf.JXf()) {
                    if (yf.ed() > i7) {
                        yf.ed((int) (i7 / (yf.ed() / yf.JXf())));
                        yf.ZAy(i7);
                        return;
                    }
                    return;
                }
                if (yf.JXf() > i7) {
                    yf.ZAy((int) (i7 * (yf.ed() / yf.JXf())));
                    yf.ed(i7);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void ZAy(HFI hfi) {
        this.uk = hfi;
    }

    public void ZAy(TH th) {
        this.Dh = th;
    }

    public void ZAy(FilterWord filterWord) {
        this.Ztl.add(filterWord);
    }

    public void ZAy(Map<String, Object> map) {
        this.pNG = map;
    }

    public void ZAy(float f5) {
        this.Wml = f5;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.par.ZAy zAy) {
        this.Pq = zAy;
    }

    public void ZAy(uLe ule) {
        this.UK = ule;
    }

    public void ZAy(GEA gea) {
        this.oS = gea;
    }

    public void ZAy(uH uHVar) {
        this.mqH = uHVar;
    }

    public void ZAy(PAGBannerSize pAGBannerSize) {
        this.LQN = pAGBannerSize;
    }

    public void ZAy(zJF zjf) {
        this.DI = zjf;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.ycf.ZAy.ed edVar) {
        this.Bkt = edVar;
    }

    public void ZAy(lU lUVar) {
        this.Ydj = lUVar;
    }

    public void ZAy(ys ysVar) {
        this.YF = ysVar;
    }

    public static void ZAy(hjQ hjq, JSONObject jSONObject) throws JSONException {
        List<YF> listSSc = hjq.sSc();
        if (listSSc != null) {
            JSONArray jSONArray = new JSONArray();
            for (YF yf : listSSc) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", yf.ZAy());
                jSONObject2.put("height", yf.JXf());
                jSONObject2.put("width", yf.ed());
                jSONObject2.put("image_preview", yf.HFI());
                jSONObject2.put("image_key", yf.qQ());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("image", jSONArray);
        }
    }
}
