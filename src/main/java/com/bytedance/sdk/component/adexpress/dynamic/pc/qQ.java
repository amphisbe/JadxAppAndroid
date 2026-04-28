package com.bytedance.sdk.component.adexpress.dynamic.pc;

import android.graphics.Color;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.ys.par;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qQ {
    private String HFI;
    public JSONObject JXf;
    public int ZAy;
    public String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private HFI f18218pc;
    private ys ys;

    public qQ(ys ysVar) {
        this.ys = ysVar;
        this.ZAy = ysVar.ZAy();
        this.ed = ysVar.JXf();
        this.JXf = ysVar.ys().Re();
        this.HFI = ysVar.pc();
        if (com.bytedance.sdk.component.adexpress.pc.JXf() == 1) {
            this.f18218pc = ysVar.qQ();
        } else {
            this.f18218pc = ysVar.ys();
        }
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            this.f18218pc = ysVar.ys();
        }
    }

    private boolean igG() {
        return (com.bytedance.sdk.component.adexpress.pc.ed() && (this.ys.ed().contains("logo-union") || this.ys.ed().contains("logounion") || this.ys.ed().contains("logoad"))) || "logo-union".equals(this.ys.ed()) || "logounion".equals(this.ys.ed()) || "logoad".equals(this.ys.ed());
    }

    private boolean qzz() {
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.ed) && this.ed.contains("adx:")) || par.ed();
    }

    public String Al() {
        return this.f18218pc.lU();
    }

    public boolean Bc() {
        return this.f18218pc.Tw();
    }

    public int CjQ() {
        String strNZD = this.f18218pc.nZD();
        if (TtmlNode.LEFT.equals(strNZD)) {
            return 17;
        }
        if (TtmlNode.CENTER.equals(strNZD)) {
            return 4;
        }
        return TtmlNode.RIGHT.equals(strNZD) ? 3 : 2;
    }

    public int DZJ() {
        return this.f18218pc.aM();
    }

    public boolean Dh() {
        return this.f18218pc.JJJ();
    }

    public String Dvk() {
        return this.f18218pc.cMH();
    }

    public float GEA() {
        return this.f18218pc.par();
    }

    public int Gse() {
        return this.f18218pc.bhT();
    }

    public String HFI() {
        return this.ZAy == 0 ? !TextUtils.isEmpty(this.ed) ? this.ed : this.JXf.optString(com.bytedance.sdk.component.adexpress.pc.qQ.JXf(com.bytedance.sdk.component.adexpress.pc.ZAy())) : "";
    }

    public int JEb() {
        int iCjQ = CjQ();
        if (iCjQ == 4) {
            return 17;
        }
        return iCjQ == 3 ? 8388613 : 8388611;
    }

    public int JXf() {
        return (int) this.f18218pc.GEA();
    }

    public double Ka() {
        return this.f18218pc.SEt();
    }

    public int NJ() {
        return ZAy(this.f18218pc.Vgq());
    }

    public int NK() {
        return this.f18218pc.jPh();
    }

    public String OB() {
        return this.f18218pc.DZJ();
    }

    public String QgL() {
        return this.HFI;
    }

    public int RMZ() {
        return this.f18218pc.JXf();
    }

    public int RW() {
        return this.f18218pc.nsT();
    }

    public String Re() {
        return this.f18218pc.sSc();
    }

    public int SEt() {
        return this.f18218pc.JEb();
    }

    public String TGa() {
        return this.f18218pc.zJF();
    }

    public double TH() {
        if (this.ZAy == 11) {
            try {
                return !com.bytedance.sdk.component.adexpress.pc.ed() ? (int) r0 : Double.parseDouble(this.ed);
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    public boolean VN() {
        return this.f18218pc.Ey();
    }

    public long Vgq() {
        return this.f18218pc.OQ();
    }

    public int XC() {
        return this.f18218pc.qQ();
    }

    public int YF() {
        return this.f18218pc.Ds();
    }

    public boolean Yh() {
        return this.f18218pc.JJJ();
    }

    public int ZAy() {
        return (int) this.f18218pc.bzE();
    }

    public boolean Zei() {
        return this.f18218pc.gp();
    }

    public int Ztl() {
        return ZAy(this.f18218pc.hjQ());
    }

    public int Zv() {
        return this.f18218pc.Zj();
    }

    public int aM() {
        return this.f18218pc.RUe();
    }

    public String bE() {
        return this.f18218pc.OB();
    }

    public boolean bkN() {
        return this.f18218pc.TH();
    }

    public int blP() {
        return this.f18218pc.EQP();
    }

    public double bzE() {
        return this.f18218pc.blP();
    }

    public int cA() {
        return this.f18218pc.NfI();
    }

    public String cMH() {
        int i7 = this.ZAy;
        return (i7 == 2 || i7 == 13) ? this.ed : "";
    }

    public int ed() {
        return (int) this.f18218pc.uLe();
    }

    public String gon() {
        return this.f18218pc.RMZ();
    }

    public int gp() {
        return this.f18218pc.ed();
    }

    public int hjQ() {
        return this.f18218pc.XC();
    }

    public String iXK() {
        return this.f18218pc.DE();
    }

    public int jPh() {
        return this.f18218pc.ocr();
    }

    public boolean ju() {
        return this.f18218pc.tbb();
    }

    public double lU() {
        return this.f18218pc.CjQ();
    }

    public boolean lw() {
        return this.f18218pc.Bc();
    }

    public int ms() {
        return this.f18218pc.ys();
    }

    public int mtK() {
        return this.f18218pc.ms();
    }

    public double nEt() {
        return this.f18218pc.Dvk();
    }

    public String nZD() {
        return this.f18218pc.ycf();
    }

    public boolean pOH() {
        return this.f18218pc.ju();
    }

    public String par() {
        return this.ZAy == 1 ? this.ed : "";
    }

    public int pc() {
        return (int) this.f18218pc.NJ();
    }

    public int qQ() {
        return ZAy(this.f18218pc.lw());
    }

    public String qld() {
        return this.f18218pc.DX();
    }

    public String th() {
        return this.f18218pc.gMv();
    }

    public int uBq() {
        return this.f18218pc.pc();
    }

    public int uH() {
        String strPOH = this.f18218pc.pOH();
        if ("skip-with-time-skip-btn".equals(this.ys.ed()) || "skip".equals(this.ys.ed()) || TextUtils.equals("skip-with-countdowns-skip-btn", this.ys.ed())) {
            return 6;
        }
        if (!"skip-with-time-countdown".equals(this.ys.ed()) && !"skip-with-time".equals(this.ys.ed())) {
            if (this.ZAy == 10 && TextUtils.equals(this.f18218pc.DZJ(), CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
                return 5;
            }
            if (igG() && qzz()) {
                return 0;
            }
            if (igG()) {
                return 7;
            }
            if ("feedback-dislike".equals(this.ys.ed())) {
                return 3;
            }
            if (!TextUtils.isEmpty(strPOH) && !strPOH.equals(DevicePublicKeyStringDef.NONE)) {
                if (strPOH.equals("video") || (this.ys.ZAy() == 7 && TextUtils.equals(strPOH, "normal"))) {
                    return (com.bytedance.sdk.component.adexpress.pc.ed() && this.ys.ys() != null && this.ys.ys().Jve()) ? 11 : 4;
                }
                if (strPOH.equals("normal")) {
                    return 1;
                }
                return (strPOH.equals("creative") || "slide".equals(this.f18218pc.DZJ())) ? 2 : 0;
            }
        }
        return 0;
    }

    public float uLe() {
        return this.f18218pc.QgL();
    }

    public int uk() {
        return this.f18218pc.pf();
    }

    public int yZ() {
        return this.f18218pc.NNl();
    }

    public String ycf() {
        return this.f18218pc.pOH();
    }

    public float ys() {
        return this.f18218pc.YF();
    }

    public int zEM() {
        return this.f18218pc.uBq();
    }

    public String zJF() {
        return this.f18218pc.aB();
    }

    public static float[] ed(String str) {
        String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",");
        return (strArrSplit == null || strArrSplit.length != 4) ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : new float[]{Float.parseFloat(strArrSplit[0]), Float.parseFloat(strArrSplit[1]), Float.parseFloat(strArrSplit[2]), Float.parseFloat(strArrSplit[3])};
    }

    public void ZAy(float f5) {
        this.f18218pc.ZAy(f5);
    }

    public static int ZAy(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str)) {
            return -16777216;
        }
        if (str.equals("transparent")) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (str.startsWith("rgba") && (strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",")) != null) {
            try {
                if (strArrSplit.length == 4) {
                    return (((int) ((Float.parseFloat(strArrSplit[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(strArrSplit[0])) << 16) | (((int) Float.parseFloat(strArrSplit[1])) << 8) | ((int) Float.parseFloat(strArrSplit[2]));
                }
            } catch (NumberFormatException unused) {
                return 0;
            }
        }
        return -16777216;
    }

    public boolean ZAy(int i7) {
        ys ysVar = this.ys;
        if (ysVar == null) {
            return false;
        }
        if (i7 == 1) {
            this.f18218pc = ysVar.qQ();
        } else {
            this.f18218pc = ysVar.ys();
        }
        return this.f18218pc != null;
    }
}
