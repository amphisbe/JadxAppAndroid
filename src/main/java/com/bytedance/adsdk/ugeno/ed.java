package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.QgL;
import com.bytedance.adsdk.ugeno.pc.HFI;
import com.bytedance.adsdk.ugeno.pc.JEb;
import com.bytedance.adsdk.ugeno.qQ.CjQ;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed extends com.bytedance.adsdk.ugeno.ed.ZAy<com.bytedance.adsdk.ugeno.HFI.ed> implements com.bytedance.adsdk.ugeno.HFI.JXf {
    private int BVN;
    private float CyS;
    private boolean DE;
    private int DX;
    private float Ds;
    private float EQP;
    private float Ey;
    private float JA;
    private int JJJ;
    private boolean Jve;
    private boolean MQh;
    private float Mr;
    private int NNl;
    private boolean NfI;
    private int OQ;
    private int Pq;
    private boolean Uw;
    private String Wml;
    private String Zj;
    private float aB;
    private float as;
    private boolean dsM;
    private String gK;
    private float qOE;
    private JSONArray sSc;
    private boolean sl;
    private float tnr;

    public ed(Context context) {
        super(context);
        this.JJJ = 0;
        this.DE = true;
        this.NfI = true;
        this.tnr = 500.0f;
        this.JA = 2000.0f;
        this.gK = "slide";
        this.Zj = "dot";
        this.Ds = 8.0f;
        this.Ey = 8.0f;
        this.EQP = 50.0f;
        this.Mr = 90.0f;
        this.Jve = false;
        this.NNl = Color.parseColor("#666666");
        this.DX = Color.parseColor("#ffffff");
        this.Wml = "row";
        this.qOE = 1.0f;
        this.as = 0.0f;
        this.CyS = 0.0f;
        this.aB = 0.0f;
        this.OQ = 0;
        this.BVN = 0;
        this.Uw = true;
        this.sl = false;
        this.MQh = true;
        float fZAy = CjQ.ZAy(this.ed, 8.0f);
        this.Ds = fZAy;
        this.Ey = fZAy;
    }

    private void CjQ(int i7) {
        JEb jEb = this.nsT;
        if (jEb == null) {
            return;
        }
        jEb.ZAy("SwiperView://slide", Integer.valueOf(this.Pq), Integer.valueOf(i7), Integer.valueOf(!this.dsM ? 1 : 0));
    }

    private int bkN() {
        if (this.OQ == 1) {
            List<com.bytedance.adsdk.ugeno.ed.JXf<View>> list = ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
        JSONArray jSONArray = this.sSc;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    private void iXK() {
        List<com.bytedance.adsdk.ugeno.ed.JXf<View>> list = ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy;
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.adsdk.ugeno.ed.JXf<View> jXf = ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy.get(0);
        if (this.sSc == null) {
            return;
        }
        for (int i7 = 0; i7 < this.sSc.length(); i7++) {
            QgL qgL = new QgL(this.ed);
            ZAy(qgL);
            qgL.ZAy(this.gMv);
            try {
                JSONObject jSONObjectOptJSONObject = this.sSc.optJSONObject(i7);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        this.f17235pc.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.f17235pc.put("$item", jSONObjectOptJSONObject);
                    }
                    ((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).ZAy(qgL.ZAy(jXf.RMZ(), this.f17235pc, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void qQ(int i7) {
        if (this.nsT == null) {
            return;
        }
        if (this.Pq == 0 && i7 == bkN() - 1) {
            this.nsT.ZAy("SwiperView://reloop", 1);
            Log.d("BaseSwiper", "onPageSelected: reloop monitor FIRST_TO_LAST");
        }
        if (this.Pq == bkN() - 1 && i7 == 0) {
            this.nsT.ZAy("SwiperView://reloop", 0);
            Log.d("BaseSwiper", "onPageSelected: reloop monitor LAST_TO_FIRST");
        }
    }

    private void qld() {
        for (int i7 = 0; i7 < ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy.size(); i7++) {
            com.bytedance.adsdk.ugeno.ed.JXf<View> jXf = ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy.get(i7);
            if (jXf != null) {
                QgL qgL = new QgL(this.ed);
                ZAy(qgL);
                qgL.ZAy(this.gMv);
                ((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).ZAy(qgL.ZAy(jXf.RMZ(), this.f17235pc, (JSONObject) null));
            }
        }
    }

    public void JXf() {
        ((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).TH(((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).getCurrentItem() + 1);
    }

    public void pc() {
        ((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).TH(((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).getCurrentItem() - 1);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public View ZAy() {
        com.bytedance.adsdk.ugeno.HFI.ed edVar = new com.bytedance.adsdk.ugeno.HFI.ed(this.ed);
        this.ys = edVar;
        edVar.ZAy((pc) this);
        return this.ys;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy, com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        super.ed();
        ((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).JXf((int) this.tnr).ys(this.sl).ZAy(this.Zj).ZAy(this.Ds).ed(this.Ey).JXf(this.EQP).pc(this.Mr).ed(this.Wml).ZAy(this.JJJ).ed().pc(this.DE).ZAy(this.NfI).ed((int) this.tnr).pc((int) this.JA).ed(this.Uw).JXf(this.Jve).HFI(this.NNl).ys(this.DX).CjQ((int) this.CyS).JEb((int) this.aB).qQ((int) this.as).ys(this.qOE).JXf(this.gK).TH(this.BVN);
        ((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).setOnPageChangeListener(this);
        if (this.OQ == 1) {
            qld();
        } else {
            iXK();
        }
        ((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).JXf();
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy
    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        if (jXf == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy.add(jXf);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy
    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, ViewGroup.LayoutParams layoutParams) {
        if (jXf == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy.add(jXf);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(String str, String str2) {
        super.ZAy(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.getClass();
        switch (str) {
            case "startIndex":
                this.BVN = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0);
                break;
            case "indicatorColor":
                this.NNl = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2, this.NNl);
                break;
            case "indicatorStyle":
                this.Zj = str2;
                break;
            case "indicatorWidth":
                this.Ds = CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 8.0f));
                break;
            case "indicatorHeight":
                this.Ey = CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 8.0f));
                break;
            case "nextMargin":
                this.aB = CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f));
                break;
            case "driveMode":
                this.OQ = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0);
                break;
            case "effect":
                this.gK = str2;
                break;
            case "direction":
                if (TextUtils.equals(str2, "vertical")) {
                    this.JJJ = 1;
                    break;
                } else {
                    this.JJJ = 0;
                    break;
                }
                break;
            case "disableOnInteraction":
                this.sl = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, false);
                break;
            case "indicator":
                this.Jve = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, false);
                break;
            case "indicatorX":
                this.EQP = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 50.0f);
                break;
            case "indicatorY":
                this.Mr = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 90.0f);
                break;
            case "previousMargin":
                this.CyS = CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f));
                break;
            case "loop":
                this.DE = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, true);
                break;
            case "delay":
                this.JA = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 2000.0f);
                break;
            case "speed":
                this.tnr = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 500.0f);
                break;
            case "indicatorDirection":
                this.Wml = str2;
                break;
            case "allowTouchMove":
                this.Uw = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, true);
                break;
            case "pageCount":
                this.qOE = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 1.0f);
                break;
            case "pageMargin":
                this.as = CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.DX = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2, this.DX);
                break;
            case "autoplay":
                this.NfI = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, true);
                break;
            case "dataList":
                this.sSc = com.bytedance.adsdk.ugeno.qQ.ed.ZAy(str2, (JSONArray) null);
                break;
        }
    }

    public void ZAy(int i7) {
        if (((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).getCurrentItem() != i7) {
            ((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).TH(i7);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.HFI.JXf
    public void ZAy(boolean z3, int i7, float f5, int i9) {
        Log.d("BaseSwiper", "onPageScrolled: loop=" + z3 + "; position=" + i7 + "; positionOffset=" + f5 + "; positionOffsetPixels=" + i9);
        ZAy(z3, i7, f5);
    }

    @Override // com.bytedance.adsdk.ugeno.HFI.JXf
    public void ZAy(boolean z3, int i7, int i9, boolean z7, boolean z10) {
        if (this.Pq != i7) {
            qQ(i7);
            CjQ(i7);
            this.Pq = i7;
        }
        Log.d("BaseSwiper", "onPageSelected: loop=" + z3 + "; position=" + i7 + "; loopPosition=" + i9 + "; isFirst=" + z7 + "; isLast=" + z10);
    }

    @Override // com.bytedance.adsdk.ugeno.HFI.JXf
    public void ZAy(boolean z3, int i7) {
        if (i7 == 0) {
            if (!z3) {
                this.MQh = true;
            }
            this.dsM = false;
        } else if (i7 == 1) {
            this.dsM = true;
        }
        Log.d("BaseSwiper", "onPageScrollStateChanged: loop=" + z3 + "; state=" + i7);
    }

    private void ZAy(boolean z3, int i7, float f5) {
        if (this.nsT != null && !z3 && i7 == bkN() - 1 && f5 == 0.0f && this.MQh) {
            this.nsT.ZAy("SwiperView://finish", new Object[0]);
            Log.d("BaseSwiper", "onPageScrolled: finish monitor");
            this.MQh = false;
        }
    }

    private void ZAy(QgL qgL) {
        if (this.sl) {
            qgL.ZAy(new com.bytedance.adsdk.ugeno.core.ys() { // from class: com.bytedance.adsdk.ugeno.ed.1
                @Override // com.bytedance.adsdk.ugeno.core.ys
                public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, List<HFI.ZAy> list) {
                    if ((TextUtils.equals(str, "tap") || TextUtils.equals(str, "slide") || TextUtils.equals(str, "touchStart") || TextUtils.equals(str, "touchEnd")) && ((com.bytedance.adsdk.ugeno.ed.JXf) ed.this).ys != null) {
                        ((com.bytedance.adsdk.ugeno.HFI.ed) ((com.bytedance.adsdk.ugeno.ed.JXf) ed.this).ys).HFI();
                    }
                }
            });
        }
    }
}
