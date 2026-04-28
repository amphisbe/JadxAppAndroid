package com.bytedance.sdk.openadsdk.component.reward.ed;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.model.YF;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends ed {
    private final int GEA;
    private ViewGroup NJ;
    private String YF;
    private com.bytedance.sdk.openadsdk.component.reward.view.qQ uLe;

    public qQ(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        super(zAy);
        this.YF = "fullscreen_interstitial_ad";
        this.GEA = this.ed.GZ();
    }

    private com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI JXf(hjQ hjq) {
        if (hjq.Ds() == 4) {
            return new com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.pc(uLe.ZAy(), this.YF);
        }
        return null;
    }

    private void RMZ() {
        if (this.NJ == null) {
            return;
        }
        ZAy((View) this.uLe);
    }

    private void ZAy(ImageView imageView) {
        List<YF> listSSc;
        YF yf;
        hjQ hjq = this.ed;
        if (hjq == null || (listSSc = hjq.sSc()) == null || listSSc.size() <= 0 || (yf = listSSc.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.JEb.pc.ZAy(listSSc.get(0)).JXf(1).ZAy(com.bytedance.sdk.openadsdk.JEb.JXf.ZAy(this.ed, yf.ZAy(), imageView));
    }

    private void ed(hjQ hjq) {
        if (hjq == null || this.uLe == null) {
            return;
        }
        gp();
        ZAy((ImageView) this.uLe);
    }

    private void gp() {
        YF yf;
        List<YF> listSSc = this.ed.sSc();
        if (listSSc == null || listSSc.size() <= 0 || (yf = listSSc.get(0)) == null) {
            return;
        }
        try {
            int iEd = yf.ed();
            int iJXf = yf.JXf();
            if (iEd != 0 && iJXf != 0) {
                this.uLe.setRatio(iEd / iJXf);
                return;
            }
            int i7 = this.GEA;
            if (i7 == 33) {
                this.uLe.setRatio(1.0f);
            } else if (i7 == 3) {
                this.uLe.setRatio(1.91f);
            } else {
                this.uLe.setRatio(0.56f);
            }
        } catch (Exception e2) {
            VN.JXf("TTAD.RFTI", e2.getMessage());
        }
    }

    private void lU() {
        FrameLayout frameLayout = new FrameLayout(this.ZAy.DZJ);
        this.NJ = frameLayout;
        frameLayout.setId(NJ.RaE);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.NJ.setLayoutParams(layoutParams);
        View viewPar = this.ZAy.OB.par();
        if (viewPar != null) {
            layoutParams.bottomMargin = viewPar.getHeight();
        }
        com.bytedance.sdk.openadsdk.component.reward.view.qQ qQVar = new com.bytedance.sdk.openadsdk.component.reward.view.qQ(this.ZAy.DZJ);
        this.uLe = qQVar;
        qQVar.setId(NJ.ocr);
        FrameLayout.LayoutParams layoutParams2 = this.ZAy.ed.lAz() == 1 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        this.uLe.setLayoutParams(layoutParams2);
        this.NJ.addView(this.uLe);
        RMZ();
    }

    private boolean ms() {
        hjQ hjq = this.ed;
        return hjq != null && hjq.zEM() == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public boolean HFI() {
        return ms();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void qQ() {
        if (com.bytedance.sdk.openadsdk.core.model.VN.ed(this.ed)) {
            this.HFI.ed(8);
        }
        this.CjQ.JXf(false);
        this.CjQ.pc(false);
        if (this.ed.zEM() == 2) {
            this.CjQ.ZAy(false);
            this.HFI.HFI(8);
            return;
        }
        this.CjQ.ZAy(this.ed.PSH());
        if (this.ZAy.Re) {
            Message messageObtain = Message.obtain();
            messageObtain.what = AVMDLDataLoader.KeyIsMaxIpCountEachDomain;
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
            int iDvk = (int) (zAy.hjQ.Dvk() * 1000.0d);
            zAy.JEb = iDvk;
            messageObtain.arg1 = iDvk;
            this.ZAy.Bc.sendMessage(messageObtain);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public boolean ys() {
        return ms() || Ztl.qQ(this.ed);
    }

    public void ZAy(View view) {
        if (view == null || this.ZAy.DZJ == null || this.ed == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ed.ed zAy = this.QgL;
        if (zAy == null) {
            Activity activity = this.ZAy.DZJ;
            hjQ hjq = this.ed;
            String str = this.YF;
            zAy = new com.bytedance.sdk.openadsdk.core.ed.ZAy(activity, hjq, str, pOH.ZAy(str));
            zAy.ZAy(JXf(this.ed));
            HashMap map = new HashMap();
            if (Ztl.uLe(this.ed)) {
                map.put("click_scence", 3);
            } else {
                map.put("click_scence", 1);
            }
            zAy.ZAy(map);
        }
        Activity activity2 = this.ZAy.DZJ;
        if (activity2 != null) {
            zAy.ZAy(activity2);
        }
        view.setOnTouchListener(zAy);
        view.setOnClickListener(zAy);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void ZAy(FrameLayout frameLayout) {
        try {
            lU();
            ed(this.ed);
            frameLayout.addView(this.NJ);
        } catch (Exception e2) {
            Log.e("TTAD.RFTI", "bindAd: ", e2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void ZAy(com.bytedance.sdk.openadsdk.component.reward.view.JEb jEb) {
        if (com.bytedance.sdk.openadsdk.core.model.VN.ed(this.ed)) {
            pc.ZAy(jEb, this.ed);
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ZAy;
            zAy.th.ZAy((long) (zAy.hjQ.Dvk() * 1000.0d));
        } else {
            if (!com.bytedance.sdk.openadsdk.core.model.VN.pc(this.ed) && !com.bytedance.sdk.openadsdk.core.model.VN.ys(this.ed)) {
                super.ZAy(jEb);
                return;
            }
            pc.ed(jEb, this.ed);
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ZAy;
            zAy2.th.ZAy((long) (zAy2.hjQ.Dvk() * 1000.0d));
        }
    }

    public static boolean ZAy(hjQ hjq) {
        return !hjQ.ys(hjq) && hjq.zy() == 100.0f;
    }
}
