package com.bytedance.sdk.component.adexpress.dynamic.pc;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private boolean Al;
    private long BVN = -1;
    private double Bc;
    private float CjQ;
    private int CyS;
    private JSONObject DE;
    private boolean DX;
    private int DZJ;
    private String Dh;
    private int Ds;
    private boolean Dvk;
    private int EQP;
    private int Ey;
    private String GEA;
    private boolean Gse;
    private float HFI;
    private boolean JA;
    private float JEb;
    private JSONObject JJJ;
    private float JXf;
    private String Jve;

    /* JADX INFO: renamed from: Ka, reason: collision with root package name */
    private int f18212Ka;
    private int MG;
    private int Mr;
    private String NJ;
    private int NK;
    private int NNl;
    private int NfI;
    private int OB;
    private String OQ;
    private double QgL;
    private String RMZ;
    private boolean RUe;
    private boolean RW;
    private int Re;
    private String SEt;
    private int TGa;
    private String TH;
    private boolean Tw;
    private String Uw;
    private String VN;
    private int Vgq;
    private String Wml;
    private int XC;
    private String YF;
    private int Yh;
    private float ZAy;
    private String Zei;
    private int Zj;
    private double Ztl;
    private boolean Zv;
    private String aB;
    private String aM;
    private int as;
    private int bE;
    private boolean bhT;
    private boolean bkN;
    private String blP;
    private String bzE;
    private int cA;
    private float cMH;
    private float ed;
    private JSONObject gK;
    private int gMv;
    private JSONObject gon;
    private String gp;
    private String hjQ;
    private boolean iXK;
    private int igG;
    private String jPh;
    private int ju;
    private double lU;
    private String lw;
    private String ms;
    private int mtK;
    private int nEt;
    private String nZD;
    private double nsT;
    private int ocr;
    private int pNG;
    private int pOH;
    private double par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18213pc;
    private int pf;
    private boolean qOE;
    private float qQ;
    private boolean qld;
    private List<ZAy> qzz;
    private int sSc;
    private String sl;
    private boolean tbb;
    private int th;
    private String tnr;
    private String uBq;
    private int uH;
    private String uLe;
    private int uk;
    private int yZ;
    private String ycf;
    private boolean ys;
    private boolean zEM;
    private boolean zJF;

    public static HFI ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HFI hfi = new HFI();
        hfi.ed(jSONObject.optString("adType", "embeded"));
        hfi.GEA(jSONObject.optString("clickArea", "creative"));
        hfi.NJ(jSONObject.optString("clickTigger", CampaignEx.JSON_NATIVE_VIDEO_CLICK));
        hfi.JXf(jSONObject.optString(TtmlNode.ATTR_TTS_FONT_FAMILY, "PingFangSC"));
        hfi.pc(jSONObject.optString(TtmlNode.ATTR_TTS_TEXT_ALIGN, TtmlNode.LEFT));
        hfi.ys(jSONObject.optString(TtmlNode.ATTR_TTS_COLOR, "#999999"));
        hfi.HFI(jSONObject.optString("bgColor", "transparent"));
        hfi.qQ(jSONObject.optString("bgImgUrl", ""));
        hfi.uH(jSONObject.optString("bgImgData", ""));
        hfi.CjQ(jSONObject.optString("borderColor", "#000000"));
        hfi.JEb(jSONObject.optString("borderStyle", "solid"));
        hfi.cMH(jSONObject.optString("heightMode", "auto"));
        hfi.par(jSONObject.optString("widthMode", "fixed"));
        hfi.QgL(jSONObject.optString("interactText", ""));
        hfi.JXf(jSONObject.optBoolean("isShowBgControl", false));
        hfi.TH(jSONObject.optString("interactBgColor", ""));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("interactPosition");
        if (jSONObjectOptJSONObject != null) {
            hfi.qQ(jSONObjectOptJSONObject.optInt("translateY", 0));
            hfi.CjQ(jSONObjectOptJSONObject.optInt("translateX", 0));
            hfi.pc(jSONObjectOptJSONObject.optDouble("scaleX", 0.0d));
            hfi.ys(jSONObjectOptJSONObject.optDouble("scaleY", 0.0d));
        }
        hfi.bzE(jSONObject.optString("interactType", ""));
        hfi.ys(jSONObject.optInt("interactSlideDirection", -1));
        hfi.uLe(jSONObject.optString("justifyHorizontal", "space-around"));
        hfi.YF(jSONObject.optString("justifyVertical", "flex-start"));
        hfi.ed(jSONObject.optDouble("timingStart"));
        hfi.JXf(jSONObject.optDouble("timingEnd"));
        hfi.pc((float) jSONObject.optDouble("width", 0.0d));
        hfi.JXf((float) jSONObject.optDouble("height", 0.0d));
        hfi.ZAy((float) jSONObject.optDouble("borderRadius", 0.0d));
        hfi.ed((float) jSONObject.optDouble("borderSize", 0.0d));
        hfi.ed(jSONObject.optBoolean("interactValidate", false));
        hfi.JEb((float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE, 0.0d));
        hfi.ys((float) jSONObject.optDouble("paddingBottom", 0.0d));
        hfi.HFI((float) jSONObject.optDouble("paddingLeft", 0.0d));
        hfi.qQ((float) jSONObject.optDouble("paddingRight", 0.0d));
        hfi.CjQ((float) jSONObject.optDouble("paddingTop", 0.0d));
        hfi.pc(jSONObject.optBoolean("lineFeed", false));
        hfi.JEb(jSONObject.optInt("lineCount", 0));
        hfi.HFI(jSONObject.optDouble("lineHeight", 1.2d));
        hfi.bzE(jSONObject.optInt("letterSpacing", 0));
        hfi.ys(jSONObject.optBoolean("isDataFixed", false));
        hfi.GEA(jSONObject.optInt(TtmlNode.ATTR_TTS_FONT_WEIGHT));
        hfi.HFI(jSONObject.optBoolean("lineLimit"));
        hfi.NJ(jSONObject.optInt("position"));
        hfi.blP(jSONObject.optString("align"));
        hfi.qQ(jSONObject.optBoolean("useLeft"));
        hfi.CjQ(jSONObject.optBoolean("useRight"));
        hfi.JEb(jSONObject.optBoolean("useTop"));
        hfi.cMH(jSONObject.optBoolean("useBottom"));
        hfi.VN(jSONObject.optString("data"));
        hfi.ed(jSONObject.optJSONObject("i18n"));
        hfi.QgL(jSONObject.optInt("marginLeft"));
        hfi.TH(jSONObject.optInt("marginRight"));
        hfi.cMH(jSONObject.optInt("marginTop"));
        hfi.par(jSONObject.optInt("marginBottom"));
        hfi.uLe(jSONObject.optInt("tagMaxCount"));
        hfi.par(jSONObject.optBoolean("allowTextFlow"));
        hfi.YF(jSONObject.optInt("textFlowType"));
        hfi.blP(jSONObject.optInt("textFlowDuration"));
        hfi.VN(jSONObject.optInt(TtmlNode.LEFT));
        hfi.nZD(jSONObject.optInt(TtmlNode.RIGHT));
        hfi.lw(jSONObject.optInt("top"));
        hfi.hjQ(jSONObject.optInt("bottom"));
        hfi.nZD(jSONObject.optString("alignItems", "flex-start"));
        hfi.lw(jSONObject.optString("direction", ""));
        hfi.ZAy(jSONObject.optBoolean("loop", false));
        hfi.ycf(jSONObject.optInt("zIndex"));
        hfi.lU(jSONObject.optInt("interactVisibleTime"));
        hfi.zJF(jSONObject.optInt("interactHiddenTime"));
        hfi.TH(jSONObject.optBoolean("interactEnableMask"));
        hfi.bzE(jSONObject.optBoolean("interactWontHide"));
        hfi.ZAy(jSONObject.optString("bgGradient"));
        hfi.gp(jSONObject.optInt("areaType"));
        hfi.ms(jSONObject.optInt("interactSlideThreshold", 0));
        hfi.Dvk(jSONObject.optInt("interactBottomDistance", com.bytedance.sdk.component.adexpress.pc.ed() ? 0 : 120));
        hfi.YF(jSONObject.optBoolean("openPlayableLandingPage", false));
        hfi.JXf(jSONObject.optJSONObject("video"));
        hfi.pc(jSONObject.optJSONObject("image"));
        hfi.uBq(jSONObject.optInt("borderShadowExtent"));
        hfi.GEA(jSONObject.optBoolean("bgGauseBlur"));
        hfi.SEt(jSONObject.optInt("bgGauseBlurRadius"));
        hfi.NJ(jSONObject.optBoolean("showTimeProgress", false));
        hfi.uLe(jSONObject.optBoolean("showPlayButton", false));
        hfi.ZAy(jSONObject.optDouble("bgColorCg", 0.0d));
        hfi.HFI(jSONObject.optInt("bgMaterialCenterCalcColor", 0));
        hfi.ed(jSONObject.optInt("borderTopLeftRadius", 0));
        hfi.ZAy(jSONObject.optInt("borderTopRightRadius", 0));
        hfi.pc(jSONObject.optInt("borderBottomLeftRadius", 0));
        hfi.JXf(jSONObject.optInt("borderBottomRightRadius", 0));
        hfi.ys(jSONObject.optJSONObject("interactI18n"));
        hfi.ycf(jSONObject.optString("imageObjectFit"));
        hfi.zJF(jSONObject.optString("interactTitle"));
        hfi.RMZ(jSONObject.optInt("interactTextPositionTop"));
        hfi.hjQ(jSONObject.optString("imageLottieTosPath"));
        hfi.QgL(jSONObject.optBoolean("animationsLoop"));
        hfi.Vgq(jSONObject.optInt("lottieAppNameMaxLength"));
        hfi.Ztl(jSONObject.optInt("lottieAdDescMaxLength"));
        hfi.uH(jSONObject.optInt("lottieAdTitleMaxLength"));
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animations");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i7);
                    ZAy zAy = new ZAy();
                    zAy.JXf(jSONObject2.optString("animationType"));
                    zAy.ZAy(jSONObject2.optDouble("animationDuration"));
                    zAy.ed(jSONObject2.optDouble("animationScaleX"));
                    zAy.JXf(jSONObject2.optDouble("animationScaleY"));
                    zAy.pc(jSONObject2.optString("animationTimeFunction"));
                    zAy.pc(jSONObject2.optDouble("animationDelay"));
                    zAy.HFI(jSONObject2.optInt("animationIterationCount"));
                    zAy.ys(jSONObject2.optString("animationDirection"));
                    zAy.ys(jSONObject2.optDouble("animationInterval"));
                    zAy.ZAy(jSONObject2.optInt("animationBorderWidth"));
                    zAy.ZAy(jSONObject2.optLong("key"));
                    zAy.ed(jSONObject2.optInt("animationEffectWidth"));
                    zAy.JXf(jSONObject2.optInt("animationSwing", 1));
                    zAy.pc(jSONObject2.optInt("animationTranslateX"));
                    zAy.ys(jSONObject2.optInt("animationTranslateY"));
                    zAy.ed(jSONObject2.optString("animationRippleBackgroundColor"));
                    zAy.ZAy(jSONObject2.optString("animationScaleDirection"));
                    zAy.qQ(jSONObject2.optInt("animationFadeStart"));
                    zAy.CjQ(jSONObject2.optInt("animationFadeEnd"));
                    zAy.HFI(jSONObject2.optString("animationFillMode"));
                    zAy.JEb(jSONObject2.optInt("animationBounceHeight"));
                    if (hfi.blP() > 0.0d) {
                        zAy.pc(zAy.bzE() + hfi.blP());
                    }
                    arrayList.add(zAy);
                }
                hfi.ZAy(arrayList);
            }
            if (jSONObject.has("triggerSlideMinDistance")) {
                hfi.Vgq(jSONObject.optString("triggerSlideDirection", "0"));
                hfi.ZAy(jSONObject.optLong("triggerSlideMinDistance", 0L));
            }
        } catch (Exception unused) {
        }
        return hfi;
    }

    private void uH(String str) {
        this.Uw = str;
    }

    public int Al() {
        return this.XC;
    }

    public boolean Bc() {
        return this.Dvk;
    }

    public double CjQ() {
        return this.nsT;
    }

    public void CyS() {
        ZAy(this, this.DE);
    }

    public String DE() {
        return this.Jve;
    }

    public String DX() {
        return this.tnr;
    }

    public String DZJ() {
        return this.ms;
    }

    public double Dh() {
        return this.Bc;
    }

    public int Ds() {
        return this.pf;
    }

    public double Dvk() {
        return this.lU;
    }

    public int EQP() {
        return this.gMv;
    }

    public boolean Ey() {
        return this.tbb;
    }

    public float GEA() {
        return this.qQ;
    }

    public int Gse() {
        return this.cA;
    }

    public JSONObject HFI() {
        return this.gK;
    }

    public int JA() {
        List<ZAy> list = this.qzz;
        if (list == null) {
            return 0;
        }
        for (ZAy zAy : list) {
            if ("translate".equals(zAy.JEb()) && zAy.qQ() < 0) {
                return -zAy.qQ();
            }
        }
        return 0;
    }

    public int JEb() {
        return this.Zj;
    }

    public boolean JJJ() {
        return this.JA;
    }

    public int JXf() {
        return this.Ey;
    }

    public boolean Jve() {
        return this.RUe;
    }

    public boolean Ka() {
        return this.qld;
    }

    public int MG() {
        return this.Yh;
    }

    public boolean Mr() {
        return this.bhT;
    }

    public float NJ() {
        return this.CjQ;
    }

    public String NK() {
        return this.uBq;
    }

    public int NNl() {
        return this.ocr;
    }

    public int NfI() {
        return this.NNl;
    }

    public String OB() {
        return this.RMZ;
    }

    public long OQ() {
        return this.BVN;
    }

    public float QgL() {
        return this.ed;
    }

    public String RMZ() {
        return this.ycf;
    }

    public int RUe() {
        return this.as;
    }

    public int RW() {
        return this.NK;
    }

    public JSONObject Re() {
        return this.gon;
    }

    public double SEt() {
        return this.Ztl;
    }

    public int TGa() {
        return this.th;
    }

    public boolean TH() {
        return this.ys;
    }

    public boolean Tw() {
        return this.DX;
    }

    public double VN() {
        return this.QgL;
    }

    public String Vgq() {
        return this.blP;
    }

    public boolean Wml() {
        return this.Tw;
    }

    public int XC() {
        return this.OB;
    }

    public float YF() {
        return this.cMH;
    }

    public int Yh() {
        return this.Re;
    }

    public int Zei() {
        return this.uk;
    }

    public int Zj() {
        return this.MG;
    }

    public String Ztl() {
        return this.lw;
    }

    public int Zv() {
        return this.pOH;
    }

    public String aB() {
        return this.OQ;
    }

    public int aM() {
        return this.nEt;
    }

    public void as() {
        ZAy(this, this.JJJ);
    }

    public String bE() {
        return this.SEt;
    }

    public int bhT() {
        return this.sSc;
    }

    public boolean bkN() {
        return this.RW;
    }

    public double blP() {
        return this.par;
    }

    public float bzE() {
        return this.HFI;
    }

    public String cA() {
        return this.Zei;
    }

    public String cMH() {
        return this.sl;
    }

    public int ed() {
        return this.Ds;
    }

    public int gK() {
        return this.pNG;
    }

    public String gMv() {
        return this.Wml;
    }

    public String gon() {
        return this.Dh;
    }

    public boolean gp() {
        return this.zJF;
    }

    public String hjQ() {
        return this.uLe;
    }

    public boolean iXK() {
        return this.Zv;
    }

    public int igG() {
        return this.ju;
    }

    public int jPh() {
        return this.f18212Ka;
    }

    public boolean ju() {
        return this.zEM;
    }

    public String lU() {
        return this.hjQ;
    }

    public String lw() {
        return this.NJ;
    }

    public int ms() {
        return this.Vgq;
    }

    public boolean mtK() {
        return this.Al;
    }

    public boolean nEt() {
        return this.bkN;
    }

    public String nZD() {
        return this.GEA;
    }

    public int nsT() {
        return this.igG;
    }

    public int ocr() {
        return this.CyS;
    }

    public String pNG() {
        return this.aM;
    }

    public String pOH() {
        return this.gp;
    }

    public float par() {
        return this.ZAy;
    }

    public int pc() {
        return this.EQP;
    }

    public int pf() {
        return this.TGa;
    }

    public JSONObject qOE() {
        return this.DE;
    }

    public int qQ() {
        return this.NfI;
    }

    public int qld() {
        return this.yZ;
    }

    public String qzz() {
        return this.jPh;
    }

    public String sSc() {
        return this.aB;
    }

    public boolean tbb() {
        return this.qOE;
    }

    public int th() {
        return this.mtK;
    }

    public List<ZAy> tnr() {
        return this.qzz;
    }

    public int uBq() {
        return this.uH;
    }

    public float uLe() {
        return this.JEb;
    }

    public int uk() {
        return this.bE;
    }

    public int yZ() {
        return this.DZJ;
    }

    public String ycf() {
        return this.YF;
    }

    public int ys() {
        return this.Mr;
    }

    public boolean zEM() {
        return this.iXK;
    }

    public String zJF() {
        return this.Uw;
    }

    public void CjQ(float f5) {
        this.JEb = f5;
    }

    public void Dvk(int i7) {
        this.ocr = i7;
    }

    public void GEA(String str) {
        this.gp = str;
    }

    public void HFI(int i7) {
        this.Zj = i7;
    }

    public void JEb(float f5) {
        this.cMH = f5;
    }

    public void JXf(int i7) {
        this.EQP = i7;
    }

    public void NJ(String str) {
        this.ms = str;
    }

    public void QgL(String str) {
        this.hjQ = str;
    }

    public void RMZ(int i7) {
        this.NNl = i7;
    }

    public void SEt(int i7) {
        this.gMv = i7;
    }

    public void TH(String str) {
        this.ycf = str;
    }

    public void VN(String str) {
        this.Zei = str;
    }

    public void Vgq(int i7) {
        this.sSc = i7;
    }

    public void YF(String str) {
        this.SEt = str;
    }

    public void Ztl(int i7) {
        this.CyS = i7;
    }

    public void blP(String str) {
        this.Dh = str;
    }

    public void bzE(String str) {
        this.RMZ = str;
    }

    public void cMH(String str) {
        this.nZD = str;
    }

    public void ed(int i7) {
        this.Ey = i7;
    }

    public void gp(int i7) {
        this.pNG = i7;
    }

    public void hjQ(int i7) {
        this.ju = i7;
    }

    public void lU(int i7) {
        this.igG = i7;
    }

    public void lw(int i7) {
        this.th = i7;
    }

    public void ms(int i7) {
        this.MG = i7;
    }

    public void nZD(int i7) {
        this.Re = i7;
    }

    public void par(String str) {
        this.lw = str;
    }

    public void pc(int i7) {
        this.Mr = i7;
    }

    public void qQ(float f5) {
        this.CjQ = f5;
    }

    public void uBq(int i7) {
        this.pf = i7;
    }

    public String uH() {
        return this.nZD;
    }

    public void uLe(String str) {
        this.uBq = str;
    }

    public void ycf(int i7) {
        this.Yh = i7;
    }

    public void ys(int i7) {
        this.NfI = i7;
    }

    public void zJF(int i7) {
        this.TGa = i7;
    }

    public void CjQ(String str) {
        this.blP = str;
    }

    public void GEA(int i7) {
        this.yZ = i7;
    }

    public void HFI(float f5) {
        this.qQ = f5;
    }

    public void JEb(String str) {
        this.VN = str;
    }

    public void JXf(float f5) {
        this.JXf = f5;
    }

    public void NJ(int i7) {
        this.uk = i7;
    }

    public void QgL(int i7) {
        this.NK = i7;
    }

    public void TH(int i7) {
        this.bE = i7;
    }

    public void VN(int i7) {
        this.cA = i7;
    }

    public void Vgq(String str) {
        this.OQ = str;
    }

    public void YF(int i7) {
        this.f18212Ka = i7;
    }

    public void blP(int i7) {
        this.nEt = i7;
    }

    public void bzE(int i7) {
        this.XC = i7;
    }

    public void cMH(int i7) {
        this.pOH = i7;
    }

    public void ed(float f5) {
        this.ed = f5;
    }

    public void hjQ(String str) {
        this.Wml = str;
    }

    public void lw(String str) {
        this.aM = str;
    }

    public void nZD(String str) {
        this.jPh = str;
    }

    public void par(int i7) {
        this.DZJ = i7;
    }

    public void pc(float f5) {
        this.f18213pc = f5;
    }

    public void qQ(String str) {
        this.YF = str;
    }

    public void uH(int i7) {
        this.as = i7;
    }

    public void uLe(int i7) {
        this.mtK = i7;
    }

    public void ycf(String str) {
        this.Jve = str;
    }

    public void ys(float f5) {
        this.HFI = f5;
    }

    public void zJF(String str) {
        this.aB = str;
    }

    public void CjQ(int i7) {
        this.uH = i7;
    }

    public void GEA(boolean z3) {
        this.tbb = z3;
    }

    public void HFI(String str) {
        this.uLe = str;
    }

    public void JEb(int i7) {
        this.OB = i7;
    }

    public void JXf(double d9) {
        this.QgL = d9;
    }

    public void NJ(boolean z3) {
        this.bhT = z3;
    }

    public void QgL(boolean z3) {
        this.qOE = z3;
    }

    public void TH(boolean z3) {
        this.DX = z3;
    }

    public void YF(boolean z3) {
        this.Tw = z3;
    }

    public void bzE(boolean z3) {
        this.JA = z3;
    }

    public void cMH(boolean z3) {
        this.bkN = z3;
    }

    public void ed(boolean z3) {
        this.ys = z3;
    }

    public void par(boolean z3) {
        this.zEM = z3;
    }

    public void pc(String str) {
        this.GEA = str;
    }

    public void qQ(int i7) {
        this.Vgq = i7;
    }

    public void uLe(boolean z3) {
        this.RUe = z3;
    }

    public void ys(String str) {
        this.NJ = str;
    }

    public void CjQ(boolean z3) {
        this.iXK = z3;
    }

    public void HFI(double d9) {
        this.Bc = d9;
    }

    public void JEb(boolean z3) {
        this.qld = z3;
    }

    public void JXf(String str) {
        this.bzE = str;
    }

    public void ed(double d9) {
        this.par = d9;
    }

    public void pc(double d9) {
        this.Ztl = d9;
    }

    public void qQ(boolean z3) {
        this.Al = z3;
    }

    public void ys(double d9) {
        this.lU = d9;
    }

    public void HFI(boolean z3) {
        this.RW = z3;
    }

    public void JXf(boolean z3) {
        this.zJF = z3;
    }

    public void ed(String str) {
        this.TH = str;
    }

    public void pc(boolean z3) {
        this.Dvk = z3;
    }

    public void ys(boolean z3) {
        this.Zv = z3;
    }

    public void JXf(JSONObject jSONObject) {
        this.JJJ = jSONObject;
    }

    public void ed(JSONObject jSONObject) {
        this.gon = jSONObject;
    }

    public void pc(JSONObject jSONObject) {
        this.DE = jSONObject;
    }

    public void ys(JSONObject jSONObject) {
        this.gK = jSONObject;
    }

    public boolean ZAy() {
        return this.Gse;
    }

    public void ZAy(boolean z3) {
        this.Gse = z3;
    }

    public void ZAy(int i7) {
        this.Ds = i7;
    }

    public void ZAy(double d9) {
        this.nsT = d9;
    }

    public void ZAy(String str) {
        this.sl = str;
    }

    public void ZAy(float f5) {
        this.ZAy = f5;
    }

    public void ZAy(List<ZAy> list) {
        this.qzz = list;
    }

    public void ZAy(long j) {
        this.BVN = j;
    }

    private void ZAy(HFI hfi, JSONObject jSONObject) {
        String next;
        if (hfi == null || jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            next = itKeys.next();
            next.getClass();
            switch (next) {
                case "isShowBgControl":
                    hfi.JXf(jSONObject.optBoolean(next, false));
                    break;
                case "clickArea":
                    hfi.GEA(jSONObject.optString(next));
                    break;
                case "triggerSlideDirection":
                    hfi.Vgq(jSONObject.optString(next));
                    break;
                case "bgImgUrl":
                    hfi.qQ(jSONObject.optString(next));
                    break;
                case "lineCount":
                    hfi.JEb(jSONObject.optInt(next));
                    break;
                case "openPlayableLandingPage":
                    hfi.YF(jSONObject.optBoolean(next));
                    break;
                case "lineLimit":
                    hfi.HFI(jSONObject.optBoolean(next));
                    break;
                case "interactBgColor":
                    hfi.TH(jSONObject.optString(next));
                    break;
                case "paddingLeft":
                    hfi.HFI((float) jSONObject.optDouble(next));
                    break;
                case "adType":
                    hfi.ed(jSONObject.optString(next));
                    break;
                case "bottom":
                    hfi.hjQ(jSONObject.optInt(next));
                    break;
                case "fontFamily":
                    hfi.JXf(jSONObject.optString(next));
                    break;
                case "height":
                    hfi.JXf((float) jSONObject.optDouble(next));
                    break;
                case "textAlign":
                    hfi.pc(jSONObject.optString(next));
                    break;
                case "alignItems":
                    hfi.nZD(jSONObject.optString(next));
                    break;
                case "interactValidate":
                    hfi.ed(jSONObject.optBoolean(next));
                    break;
                case "marginTop":
                    hfi.cMH(jSONObject.optInt(next));
                    break;
                case "useBottom":
                    hfi.cMH(jSONObject.optBoolean(next));
                    break;
                case "triggerSlideMinDistance":
                    hfi.ZAy(jSONObject.optLong(next));
                    break;
                case "direction":
                    hfi.lw(jSONObject.optString(next));
                    break;
                case "tagMaxCount":
                    hfi.uLe(jSONObject.optInt(next));
                    break;
                case "interactHiddenTime":
                    hfi.zJF(jSONObject.optInt(next));
                    break;
                case "useTop":
                    hfi.JEb(jSONObject.optBoolean(next));
                    break;
                case "fontWeight":
                    hfi.GEA(jSONObject.optInt(next));
                    break;
                case "zIndex":
                    hfi.ycf(jSONObject.optInt(next));
                    break;
                case "timingStart":
                    hfi.ed(jSONObject.optDouble(next));
                    break;
                case "lineHeight":
                    hfi.HFI(jSONObject.optDouble(next));
                    break;
                case "textFlowDuration":
                    hfi.blP(jSONObject.optInt(next));
                    break;
                case "useRight":
                    hfi.CjQ(jSONObject.optBoolean(next));
                    break;
                case "marginBottom":
                    hfi.par(jSONObject.optInt(next));
                    break;
                case "bgColor":
                    hfi.HFI(jSONObject.optString(next));
                    break;
                case "useLeft":
                    hfi.qQ(jSONObject.optBoolean(next));
                    break;
                case "widthMode":
                    hfi.par(jSONObject.optString(next));
                    break;
                case "top":
                    hfi.lw(jSONObject.optInt(next));
                    break;
                case "data":
                    hfi.VN(jSONObject.optString(next));
                    break;
                case "left":
                    hfi.VN(jSONObject.optInt(next));
                    break;
                case "loop":
                    hfi.ZAy(jSONObject.optBoolean(next));
                    break;
                case "paddingTop":
                    hfi.CjQ((float) jSONObject.optDouble(next));
                    break;
                case "align":
                    hfi.blP(jSONObject.optString(next));
                    break;
                case "color":
                    hfi.ys(jSONObject.optString(next));
                    break;
                case "right":
                    hfi.nZD(jSONObject.optInt(next));
                    break;
                case "width":
                    hfi.pc((float) jSONObject.optDouble(next));
                    break;
                case "timingEnd":
                    hfi.JXf(jSONObject.optDouble(next));
                    break;
                case "paddingBottom":
                    hfi.ys((float) jSONObject.optDouble(next));
                    break;
                case "allowTextFlow":
                    hfi.par(jSONObject.optBoolean(next));
                    break;
                case "interactWontHide":
                    hfi.bzE(jSONObject.optBoolean(next));
                    break;
                case "fontSize":
                    hfi.JEb((float) jSONObject.optDouble(next));
                    break;
                case "justifyVertical":
                    hfi.YF(jSONObject.optString(next));
                    break;
                case "interactVisibleTime":
                    hfi.lU(jSONObject.optInt(next));
                    break;
                case "paddingRight":
                    hfi.qQ((float) jSONObject.optDouble(next));
                    break;
                case "borderColor":
                    hfi.CjQ(jSONObject.optString(next));
                    break;
                case "borderStyle":
                    hfi.JEb(jSONObject.optString(next));
                    break;
                case "position":
                    hfi.NJ(jSONObject.optInt(next));
                    break;
                case "isDataFixed":
                    hfi.ys(jSONObject.optBoolean(next));
                    break;
                case "marginRight":
                    hfi.TH(jSONObject.optInt(next));
                    break;
                case "justifyHorizontal":
                    hfi.uLe(jSONObject.optString(next));
                    break;
                case "interactPosition":
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject == null) {
                        break;
                    } else {
                        hfi.qQ(jSONObjectOptJSONObject.optInt("translateY", 0));
                        hfi.CjQ(jSONObjectOptJSONObject.optInt("translateX", 0));
                        hfi.pc(jSONObjectOptJSONObject.optDouble("scaleX", 0.0d));
                        hfi.ys(jSONObjectOptJSONObject.optDouble("scaleY", 0.0d));
                        break;
                    }
                    break;
                case "lineFeed":
                    hfi.pc(jSONObject.optBoolean(next));
                    break;
                case "interactText":
                    hfi.QgL(jSONObject.optString(next));
                    break;
                case "interactType":
                    hfi.bzE(jSONObject.optString(next));
                    break;
                case "borderRadius":
                    hfi.ZAy((float) jSONObject.optDouble(next));
                    break;
                case "clickTigger":
                    hfi.NJ(jSONObject.optString(next));
                    break;
                case "heightMode":
                    hfi.cMH(jSONObject.optString(next));
                    break;
                case "textFlowType":
                    hfi.YF(jSONObject.optInt(next));
                    break;
                case "borderSize":
                    hfi.ed((float) jSONObject.optDouble(next));
                    break;
                case "marginLeft":
                    hfi.QgL(jSONObject.optInt(next));
                    break;
                case "letterSpacing":
                    hfi.bzE(jSONObject.optInt(next));
                    break;
            }
        }
    }
}
