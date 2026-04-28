package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.VN.qQ;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.Dvk;
import com.bytedance.sdk.openadsdk.core.Ztl;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.cMH;
import com.bytedance.sdk.openadsdk.pc.JXf;
import com.bytedance.sdk.openadsdk.pc.QgL;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.par;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TTPlayableLandingPageActivity extends TTBaseLandingPageActivity implements uH.ZAy, com.bytedance.sdk.openadsdk.core.QgL.pc.ed, com.bytedance.sdk.openadsdk.core.ed.pc {
    private static final qQ.ZAy NK = new qQ.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.1
    };
    private boolean Bc;
    private QgL DZJ;
    private ILoader Dvk;
    private cMH GEA;
    private com.bytedance.sdk.component.JEb.HFI HFI;
    private String NJ;
    private com.bytedance.sdk.openadsdk.core.ys.pc QgL;
    private String RMZ;
    private com.bytedance.sdk.openadsdk.VN.CjQ SEt;
    private com.bytedance.sdk.openadsdk.core.ys.pc TH;
    private int VN;
    private boolean Vgq;
    private com.bytedance.sdk.openadsdk.VN.ZAy.ZAy XC;
    private ms YF;
    Ztl ZAy;
    private com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI Ztl;
    private ms blP;
    private Context bzE;
    TTAdDislikeToast ed;
    private String lw;
    private String nZD;
    private com.bytedance.sdk.openadsdk.pc.pc.ys pOH;
    private com.bytedance.sdk.openadsdk.core.ys.pc par;
    private boolean uH;
    private String uLe;
    private hjQ ycf;
    private boolean qQ = true;
    private boolean JEb = false;
    private boolean cMH = true;
    final AtomicBoolean JXf = new AtomicBoolean(false);
    private final String hjQ = "embeded_ad";
    private final uH zJF = new uH(Looper.getMainLooper(), this);
    private final AtomicBoolean lU = new AtomicBoolean(false);
    private final AtomicInteger gp = new AtomicInteger(0);
    private final AtomicInteger ms = new AtomicInteger(0);
    private final AtomicInteger uBq = new AtomicInteger(0);
    private boolean OB = false;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    int f18353pc = -1;
    protected com.bytedance.sdk.openadsdk.QgL.ys ys = new com.bytedance.sdk.openadsdk.QgL.ys() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.8
        @Override // com.bytedance.sdk.openadsdk.QgL.ys
        public void ZAy() {
            if (!TTPlayableLandingPageActivity.this.isFinishing() && com.bytedance.sdk.openadsdk.core.model.Ztl.bzE(TTPlayableLandingPageActivity.this.ycf) && com.bytedance.sdk.openadsdk.core.model.Ztl.GEA(TTPlayableLandingPageActivity.this.ycf)) {
                TTPlayableLandingPageActivity.this.zJF.removeMessages(2);
                TTPlayableLandingPageActivity.this.zJF.sendMessage(TTPlayableLandingPageActivity.this.ZAy(1, 0));
            }
        }
    };
    private int bE = 1;

    private View QgL() {
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(this);
        jXf.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.XC = new com.bytedance.sdk.openadsdk.VN.ZAy.ZAy(this.bzE, this.ycf, this.bE, this.OB, jXf, true);
        int iEd = DZJ.ed(this, 5.0f);
        this.TH = new com.bytedance.sdk.openadsdk.core.ys.pc(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(DZJ.ed(this, 28.0f), DZJ.ed(this, 28.0f));
        layoutParams.rightMargin = DZJ.ed(this, 56.0f);
        layoutParams.topMargin = DZJ.ed(this, 20.0f);
        layoutParams.gravity = 8388661;
        this.TH.setLayoutParams(layoutParams);
        this.TH.setPadding(iEd, iEd, iEd, iEd);
        this.TH.setBackground(com.bytedance.sdk.openadsdk.core.widget.pc.ZAy());
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = this.TH;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        pcVar.setScaleType(scaleType);
        this.TH.setImageDrawable(par.ZAy(this, "tt_unmute_wrapper"));
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar2 = new com.bytedance.sdk.openadsdk.core.ys.pc(this);
        this.QgL = pcVar2;
        pcVar2.setPadding(iEd, iEd, iEd, iEd);
        this.QgL.setScaleType(scaleType);
        this.QgL.setBackground(com.bytedance.sdk.openadsdk.core.widget.pc.ZAy());
        this.QgL.setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(uLe.ZAy(), "tt_reward_full_feedback"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(DZJ.ed(this, 28.0f), DZJ.ed(this, 28.0f));
        layoutParams2.gravity = 8388661;
        layoutParams2.rightMargin = DZJ.ed(this, 16.0f);
        layoutParams2.topMargin = DZJ.ed(this, 20.0f);
        this.QgL.setLayoutParams(layoutParams2);
        this.par = new com.bytedance.sdk.openadsdk.core.ys.pc(this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(DZJ.ed(this, 28.0f), DZJ.ed(this, 28.0f));
        layoutParams3.gravity = 8388659;
        layoutParams3.topMargin = DZJ.ed(this, 20.0f);
        layoutParams3.leftMargin = DZJ.ed(this, 16.0f);
        this.par.setLayoutParams(layoutParams3);
        this.par.setPadding(iEd, iEd, iEd, iEd);
        this.par.setScaleType(ImageView.ScaleType.FIT_XY);
        this.par.setBackground(com.bytedance.sdk.openadsdk.core.widget.pc.ZAy());
        this.par.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(this, "tt_white_lefterbackicon_titlebar"));
        this.par.setVisibility(0);
        jXf.addView(this.TH);
        jXf.addView(this.QgL);
        jXf.addView(this.par);
        return jXf;
    }

    private void TH() {
        if (this.ycf.Ds() == 4) {
            this.Ztl = com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ.ZAy(this.bzE, "interaction");
        }
    }

    private void VN() {
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = this.par;
        if (pcVar != null) {
            pcVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTPlayableLandingPageActivity.this.pOH != null) {
                        TTPlayableLandingPageActivity.this.pOH.CjQ();
                    }
                    TTPlayableLandingPageActivity.this.zJF.sendMessage(TTPlayableLandingPageActivity.this.ZAy(4, 0));
                    TTPlayableLandingPageActivity.this.ZAy("playable_close");
                    TTPlayableLandingPageActivity.this.finish();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar2 = this.QgL;
        if (pcVar2 != null) {
            pcVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.JXf();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar3 = this.TH;
        if (pcVar3 != null) {
            pcVar3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.OB = !r2.OB;
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity.HFI(tTPlayableLandingPageActivity.OB);
                    if (TTPlayableLandingPageActivity.this.SEt != null) {
                        TTPlayableLandingPageActivity.this.SEt.ZAy(TTPlayableLandingPageActivity.this.OB);
                    }
                }
            });
        }
    }

    private void YF() {
        int i7 = uLe.pc().zJF(String.valueOf(this.ycf.mwh())).uLe;
        if (i7 >= 0) {
            this.zJF.sendEmptyMessageDelayed(1, ((long) i7) * 1000);
        } else {
            DZJ.ZAy((View) this.par, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hjQ() {
        TTAdDislikeToast tTAdDislikeToast = this.ed;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    private void lw() {
        TTAdDislikeToast tTAdDislikeToast = this.ed;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
        }
    }

    private void nZD() {
        super.onBackPressed();
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.pOH;
        if (ysVar != null) {
            ysVar.CjQ();
        }
    }

    private void ycf() {
        com.bytedance.sdk.openadsdk.core.ed.ZAy zAy = new com.bytedance.sdk.openadsdk.core.ed.ZAy(this, this.ycf, "embeded_ad", this.VN) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.ed.ZAy, com.bytedance.sdk.openadsdk.core.ed.ed, com.bytedance.sdk.openadsdk.core.ed.JXf
            public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
                hjQ hjq = ((com.bytedance.sdk.openadsdk.core.ed.ed) this).HFI;
                if (hjq == null || hjq.Zei() != 1 || z3) {
                    super.ZAy(view, f5, f10, f11, f12, sparseArray, z3);
                    TTPlayableLandingPageActivity.this.zJF();
                    TTPlayableLandingPageActivity.this.Vgq = true;
                    TTPlayableLandingPageActivity.this.uH = true;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.nZD);
                    } catch (JSONException e2) {
                        VN.ZAy("TTPWPActivity", "onClick JSON ERROR", e2);
                    }
                    com.bytedance.sdk.openadsdk.pc.JXf.ed(TTPlayableLandingPageActivity.this.ycf, ((com.bytedance.sdk.openadsdk.core.ed.ed) this).qQ, "click_playable_download_button_loading", jSONObject);
                }
            }
        };
        zAy.ZAy(this.Ztl);
        com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy2 = this.XC;
        if (zAy2 != null) {
            zAy2.ZAy(zAy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJF() {
        com.bytedance.sdk.openadsdk.core.uH.ZAy().ed(this.ycf);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public View GEA() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void JEb() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void NJ() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void SEt() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(int i7) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public List<hjQ> Ztl() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void blP() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void bzE() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void e_() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ed(boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void f_() {
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        nZD();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!bzE.ys()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(16777216);
            uLe.ed(this);
            ys();
        } catch (Throwable unused) {
        }
        ed(bundle);
        hjQ hjq = this.ycf;
        if (hjq == null) {
            return;
        }
        this.Bc = hjq.PYM();
        int iNJ = com.bytedance.sdk.openadsdk.core.model.Ztl.NJ(this.ycf);
        if (iNJ == 0) {
            setRequestedOrientation(14);
        } else if (iNJ == 1) {
            setRequestedOrientation(1);
        } else if (iNJ == 2) {
            setRequestedOrientation(0);
            this.bE = 2;
        }
        this.bzE = this;
        try {
            setContentView(QgL());
            VN();
            TH();
            ycf();
            this.XC.ZAy(this);
            this.XC.ZAy(false, (com.bytedance.sdk.openadsdk.QgL.HFI) null);
            YF();
            JXf.ZAy.ZAy(SystemClock.elapsedRealtime() - jElapsedRealtime, this.ycf, "embeded_ad", this.Dvk, this.RMZ);
            com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = this.XC;
            if (zAy != null) {
                zAy.ZAy();
            }
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.openadsdk.core.uH.ZAy().JXf(this.ycf);
        com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = this.XC;
        if (zAy != null) {
            zAy.pc();
        }
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.pOH;
        if (ysVar != null) {
            ysVar.ZAy(true);
            this.pOH.QgL();
        }
        this.zJF.removeCallbacksAndMessages(null);
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(this.RMZ)) {
            JXf.ZAy.ZAy(this.ms.get(), this.gp.get(), this.ycf);
        }
        com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(this.Dvk);
        com.bytedance.sdk.component.JEb.HFI hfi = this.HFI;
        if (hfi != null) {
            Dvk.ZAy(hfi.getWebView());
            this.HFI.NJ();
        }
        this.HFI = null;
        ms msVar = this.YF;
        if (msVar != null) {
            msVar.QgL();
        }
        ms msVar2 = this.blP;
        if (msVar2 != null) {
            msVar2.QgL();
        }
        com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.SEt;
        if (cjQ != null) {
            cjQ.Dvk();
        }
        QgL qgL = this.DZJ;
        if (qgL != null) {
            qgL.pc(true);
        }
        Ztl ztl = this.ZAy;
        if (ztl != null) {
            ztl.ed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ms msVar = this.YF;
        if (msVar != null) {
            msVar.ed(false);
        }
        com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.SEt;
        if (cjQ != null) {
            cjQ.ZAy(true);
            this.SEt.JXf(false);
        }
        com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = this.XC;
        if (zAy != null) {
            zAy.JXf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ms msVar = this.YF;
        if (msVar != null) {
            msVar.par();
            com.bytedance.sdk.component.JEb.HFI hfi = this.HFI;
            if (hfi != null) {
                this.YF.ed(hfi.getVisibility() == 0);
            }
        }
        ms msVar2 = this.blP;
        if (msVar2 != null) {
            msVar2.par();
        }
        com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.SEt;
        if (cjQ != null) {
            cjQ.JXf(true);
        }
        QgL qgL = this.DZJ;
        if (qgL != null) {
            qgL.qQ();
        }
        if (DeviceUtils.qQ() == 0) {
            this.OB = true;
        }
        HFI(this.OB);
        com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = this.XC;
        if (zAy != null) {
            zAy.ed();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int iZAy = this.ycf != null ? com.bytedance.sdk.openadsdk.core.uH.ZAy().ZAy(this.ycf) : -1;
            this.f18353pc = iZAy;
            bundle.putInt("meta_index", iZAy);
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.f18353pc >= 0) {
            com.bytedance.sdk.openadsdk.core.uH.ZAy().JXf(this.f18353pc);
            this.f18353pc = -1;
        }
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.pOH;
        if (ysVar != null) {
            ysVar.cMH();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.pOH;
        if (ysVar != null) {
            ysVar.JEb();
        }
        QgL qgL = this.DZJ;
        if (qgL != null) {
            qgL.CjQ();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void par() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void pc(boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void qQ() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void uLe() {
    }

    public void HFI(boolean z3) {
        try {
            this.OB = z3;
            this.TH.setImageDrawable(z3 ? par.ZAy(this.bzE, "tt_mute_wrapper") : par.ZAy(this.bzE, "tt_unmute_wrapper"));
            com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.SEt;
            if (cjQ != null) {
                cjQ.ZAy(z3);
            }
            com.bytedance.sdk.openadsdk.VN.ZAy.ZAy zAy = this.XC;
            if (zAy != null) {
                zAy.ZAy(z3);
            }
        } catch (Exception e2) {
            VN.JXf("TTPWPActivity", e2.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ed.pc
    public void ys(boolean z3) {
        com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI hfi;
        this.Vgq = true;
        this.uH = z3;
        if (!z3) {
            try {
                Toast.makeText(this.bzE, "Download later", 0).show();
            } catch (Throwable unused) {
            }
        }
        if (!this.uH || (hfi = this.Ztl) == null) {
            return;
        }
        hfi.JXf(this.ycf);
    }

    public void JXf() {
        if (this.ycf == null || isFinishing()) {
            return;
        }
        if (this.JXf.get()) {
            lw();
            return;
        }
        if (this.ZAy == null) {
            pc();
        }
        this.ZAy.ZAy(new Ztl.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.Ztl.ZAy
            public void ZAy() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.Ztl.ZAy
            public void ZAy(int i7, String str) {
                if (TTPlayableLandingPageActivity.this.JXf.get() || TextUtils.isEmpty(str)) {
                    return;
                }
                TTPlayableLandingPageActivity.this.JXf.set(true);
                TTPlayableLandingPageActivity.this.hjQ();
            }
        });
        Ztl ztl = this.ZAy;
        if (ztl != null) {
            ztl.ZAy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(String str, JSONObject jSONObject) {
    }

    public void pc() {
        hjQ hjq = this.ycf;
        if (hjq != null) {
            this.ZAy = new com.bytedance.sdk.openadsdk.JXf.JXf(this, hjq.ae(), this.ycf.bZe(), "", this.ycf);
        }
        if (this.ed == null) {
            this.ed = new TTAdDislikeToast(this);
            ((FrameLayout) findViewById(R.id.content)).addView(this.ed);
        }
    }

    private void ed(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                this.nZD = intent.getStringExtra("url");
                this.VN = intent.getIntExtra("source", -1);
                this.Vgq = intent.getBooleanExtra("ad_pending_download", false);
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.ycf = com.bytedance.sdk.openadsdk.core.ed.ZAy(new JSONObject(stringExtra));
                    } catch (Exception e2) {
                        VN.ZAy("TTPWPActivity", "TTPlayableLandingPageActivity - onCreate MultiGlobalInfo : ", e2);
                    }
                }
                this.NJ = intent.getStringExtra("adid");
                this.uLe = intent.getStringExtra("log_extra");
                this.RMZ = intent.getStringExtra("gecko_id");
                this.lw = intent.getStringExtra("web_title");
            } else {
                hjQ hjqZAy = com.bytedance.sdk.openadsdk.core.uH.ZAy().ZAy(com.bytedance.sdk.openadsdk.core.uH.ZAy(intent));
                this.ycf = hjqZAy;
                if (hjqZAy != null) {
                    this.nZD = hjqZAy.CjQ();
                    this.VN = this.ycf.cMH();
                    this.Vgq = this.ycf.QgL();
                    this.NJ = this.ycf.dsM();
                    this.uLe = this.ycf.ae();
                    this.RMZ = this.ycf.HhT();
                    this.lw = this.ycf.BVN();
                }
            }
        }
        if (bundle != null) {
            try {
                hjQ hjqZAy2 = com.bytedance.sdk.openadsdk.core.uH.ZAy().ZAy(bundle.getInt("meta_index", -1));
                this.ycf = hjqZAy2;
                if (hjqZAy2 != null) {
                    this.NJ = hjqZAy2.dsM();
                    this.uLe = this.ycf.ae();
                    this.RMZ = this.ycf.HhT();
                    this.lw = this.ycf.BVN();
                    this.nZD = this.ycf.CjQ();
                    this.VN = this.ycf.cMH();
                    this.Vgq = this.ycf.QgL();
                }
            } catch (Throwable unused) {
            }
        }
        if (this.ycf == null) {
            finish();
            return;
        }
        try {
            this.OB = uLe.pc().NJ(this.ycf.qzz().getCodeId());
        } catch (Throwable th) {
            VN.JXf("TTPWPActivity", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void ZAy(boolean z3) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean ZAy() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public boolean ZAy(long j, boolean z3) {
        return false;
    }

    public void ys() {
        DZJ.ZAy((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i7) {
                if (i7 == 0) {
                    try {
                        if (TTPlayableLandingPageActivity.this.isFinishing()) {
                            return;
                        }
                        TTPlayableLandingPageActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DZJ.ZAy((Activity) TTPlayableLandingPageActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e2) {
                        VN.JXf("TTPWPActivity", e2.getMessage());
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message ZAy(int i7, int i9) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.arg1 = i7;
        if (i7 == 3) {
            messageObtain.arg2 = i9;
        }
        return messageObtain;
    }

    @Override // com.bytedance.sdk.openadsdk.core.QgL.pc.ed
    public void HFI() {
        zJF();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(String str) {
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), this.ycf, "embeded_ad", str);
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        int i7 = message.what;
        if (i7 == 1) {
            DZJ.ZAy((View) this.par, 0);
            return;
        }
        if (i7 != 2) {
            return;
        }
        cMH cmh = this.GEA;
        if (cmh == null || !cmh.pc()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                int i9 = message.arg2;
                if (i9 != 0) {
                    jSONObject.put("remove_loading_page_reason", i9);
                }
                jSONObject.put("playable_url", this.nZD);
                cMH cmh2 = this.GEA;
                jSONObject.put("duration", cmh2 != null ? cmh2.getDisplayDuration() : 0L);
            } catch (JSONException e2) {
                VN.ZAy("TTPWPActivity", "handleMsg json error", e2);
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ed(this.ycf, "embeded_ad", "remove_loading_page", jSONObject);
            this.zJF.removeMessages(2);
            cMH cmh3 = this.GEA;
            if (cmh3 != null) {
                cmh3.JXf();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void ed() {
        nZD();
    }
}
