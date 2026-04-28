package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.GEA;
import com.bytedance.sdk.openadsdk.common.NJ;
import com.bytedance.sdk.openadsdk.common.QgL;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.bzE;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.sdk.openadsdk.utils.par;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TTVideoLandingPageLink2Activity extends TTVideoLandingPageActivity implements com.bytedance.sdk.openadsdk.cMH.pc {
    private QgL Al;

    /* JADX INFO: renamed from: Ka, reason: collision with root package name */
    private boolean f18357Ka;
    TTAdDislikeToast RW;
    private com.bytedance.sdk.openadsdk.common.pc Re;
    private TextView Zei;
    private boolean bkN;
    private LinearLayout cA;
    private TextView gon;
    private View iXK;
    private com.bytedance.sdk.openadsdk.core.widget.ZAy.ys ju;
    private long mtK;
    private NJ nEt;
    private View qld;
    private PAGLogoView th;
    GEA yZ;
    private boolean zEM = false;
    final AtomicBoolean uk = new AtomicBoolean(false);
    final AtomicBoolean Dh = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public void NJ() {
        QgL qgL = this.Al;
        if (qgL != null) {
            qgL.ed();
        }
    }

    private void YF() {
        try {
            if (this.yZ == null) {
                GEA gea = new GEA(this.ys, this.GEA);
                this.yZ = gea;
                gea.setDislikeSource("landing_page");
                this.yZ.setCallback(new GEA.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.6
                    @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                    public void ZAy(View view) {
                        TTVideoLandingPageLink2Activity.this.uk.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                    public void ed(View view) {
                        TTVideoLandingPageLink2Activity.this.uk.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                    public void ZAy(FilterWord filterWord) {
                        if (TTVideoLandingPageLink2Activity.this.Dh.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTVideoLandingPageLink2Activity.this.Dh.set(true);
                        TTVideoLandingPageLink2Activity.this.blP();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.yZ);
            if (this.RW == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.ys);
                this.RW = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTVideoLandingPageLink2Activity", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void blP() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.RW) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    private void uLe() {
        TTAdDislikeToast tTAdDislikeToast = this.RW;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        QgL qgL = this.Al;
        if (qgL != null) {
            qgL.ZAy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        hjQ hjq;
        com.bytedance.sdk.component.JEb.HFI hfi;
        super.onCreate(bundle);
        if (!bzE.ys() || (hjq = this.GEA) == null || (hfi = ((TTVideoLandingPageActivity) this).ZAy) == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.common.pc pcVarZAy = pOH.ZAy(hjq, hfi, this.ys, this.RMZ);
        this.Re = pcVarZAy;
        if (pcVarZAy != null) {
            pcVarZAy.ZAy("landingpage_split_screen");
        }
        this.f18357Ka = uLe.pc().blP();
        if (((TTVideoLandingPageActivity) this).ZAy.getWebView() != null) {
            ((TTVideoLandingPageActivity) this).ZAy.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.1
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i7, int i9, int i10, int i11) {
                    com.bytedance.sdk.openadsdk.pc.QgL qgL = TTVideoLandingPageLink2Activity.this.pOH;
                    if (qgL != null) {
                        qgL.ed(i9);
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.widget.ZAy.ys ysVar = new com.bytedance.sdk.openadsdk.core.widget.ZAy.ys(this.ys, this.JEb, this.HFI, this.Re, this.pOH, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.7
            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    if (TTVideoLandingPageLink2Activity.this.iXK != null && !TTVideoLandingPageLink2Activity.this.bkN) {
                        TTVideoLandingPageLink2Activity.this.iXK.setVisibility(8);
                    }
                    if (TTVideoLandingPageLink2Activity.this.cA != null) {
                        TTVideoLandingPageLink2Activity.this.cA.setVisibility(0);
                    }
                    TTVideoLandingPageLink2Activity.this.zEM = true;
                    TTVideoLandingPageLink2Activity.this.NJ();
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(tTVideoLandingPageLink2Activity.GEA, tTVideoLandingPageLink2Activity.RMZ, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.mtK, true);
                } catch (Throwable unused) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                TTVideoLandingPageLink2Activity.this.mtK = System.currentTimeMillis();
            }
        };
        this.ju = ysVar;
        ysVar.ZAy(this.GEA);
        ((TTVideoLandingPageActivity) this).ZAy.setWebViewClient(this.ju);
        ((TTVideoLandingPageActivity) this).ZAy.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.pc(this.JEb, this.pOH, this.Re) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.8
            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.pc, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i7) {
                super.onProgressChanged(webView, i7);
                if (TTVideoLandingPageLink2Activity.this.f18357Ka && TTVideoLandingPageLink2Activity.this.nEt != null && i7 == 100) {
                    TTVideoLandingPageLink2Activity.this.nEt.ZAy(webView, TTVideoLandingPageLink2Activity.this.Bc);
                }
                if (TTVideoLandingPageLink2Activity.this.Al != null) {
                    TTVideoLandingPageLink2Activity.this.Al.ZAy(i7);
                }
            }
        });
        TextView textView = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Qy);
        if (textView != null && this.GEA.blP() != null) {
            textView.setText(this.GEA.blP().ys());
        }
        hjQ hjq2 = this.GEA;
        bzE.JXf().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTVideoLandingPageLink2Activity.this.bkN = true;
                    if (TTVideoLandingPageLink2Activity.this.Al != null) {
                        TTVideoLandingPageLink2Activity.this.Al.ed();
                    }
                    TTVideoLandingPageLink2Activity.this.qld.setVisibility(0);
                    if (TTVideoLandingPageLink2Activity.this.th != null) {
                        TTVideoLandingPageLink2Activity.this.th.setVisibility(0);
                    }
                    if (TTVideoLandingPageLink2Activity.this.zEM) {
                        return;
                    }
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    com.bytedance.sdk.openadsdk.pc.JXf.ZAy(tTVideoLandingPageLink2Activity.GEA, tTVideoLandingPageLink2Activity.RMZ, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.mtK, false);
                } catch (Exception unused) {
                }
            }
        }, (hjq2 == null || hjq2.blP() == null) ? 10000L : this.GEA.blP().ZAy() * 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        NJ();
        if (!this.bkN && this.pOH != null && ((TTVideoLandingPageActivity) this).ZAy != null && this.Al.getVisibility() == 8) {
            this.pOH.ZAy(((TTVideoLandingPageActivity) this).ZAy);
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void GEA() {
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(this.GEA, "landingpage_split_screen", "click_video", (JSONObject) null);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public void HFI() {
        if (!qQ()) {
            try {
                ImageView imageView = new ImageView(this);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.GEA.sSc().get(0), imageView, this.GEA);
                this.par.setVisibility(0);
                this.par.removeAllViews();
                this.par.addView(imageView);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        com.bytedance.sdk.openadsdk.pc.JXf.ed(TTVideoLandingPageLink2Activity.this.GEA, "landingpage_split_screen");
                    }
                });
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.HFI();
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = this.TH;
        if (hfi != null) {
            if (hfi.getNativeVideoController() != null) {
                this.TH.getNativeVideoController().ZAy(false);
                this.TH.getNativeVideoController().HFI(false);
                this.par.setClickable(true);
                this.par.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.3
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() != 0) {
                            return false;
                        }
                        TTVideoLandingPageLink2Activity.this.GEA();
                        return false;
                    }
                });
            }
            this.TH.getNativeVideoController().ZAy(new JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.4
                @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
                public void ZAy() {
                }

                @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
                public void ed(long j, int i7) {
                }

                @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
                public void ZAy(long j, int i7) {
                }

                @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ZAy
                public void ZAy(long j, long j9) {
                    if (TTVideoLandingPageLink2Activity.this.Zei != null) {
                        int iMax = (int) Math.max(0L, (j9 - j) / 1000);
                        TTVideoLandingPageLink2Activity.this.Zei.setText(String.valueOf(iMax));
                        if (iMax <= 0) {
                            TTVideoLandingPageLink2Activity.this.Zei.setVisibility(8);
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public View JXf() {
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(this);
        if (Build.VERSION.SDK_INT >= 35) {
            ysVar.setFitsSystemWindows(true);
        }
        ysVar.setOrientation(1);
        ysVar.setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(this);
        ysVar.addView(jXf, new LinearLayout.LayoutParams(-1, DZJ.ed(this, 220.0f)));
        View jXf2 = new com.bytedance.sdk.openadsdk.core.ys.JXf(this);
        jXf2.setId(com.bytedance.sdk.openadsdk.utils.NJ.OB);
        jXf.addView(jXf2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(this);
        ysVar2.setOrientation(0);
        ysVar2.setPadding(0, DZJ.ed(this, 20.0f), 0, 0);
        jXf.addView(ysVar2, new FrameLayout.LayoutParams(-1, -2));
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        ysVar2.addView(view, layoutParams);
        com.bytedance.sdk.openadsdk.core.widget.GEA gea = new com.bytedance.sdk.openadsdk.core.widget.GEA(this);
        gea.setId(520093713);
        gea.setGravity(17);
        gea.setText(com.bytedance.sdk.component.utils.hjQ.ZAy(this, "tt_reward_feedback"));
        gea.setTextColor(-1);
        gea.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, DZJ.ed(this, 28.0f));
        int iEd = DZJ.ed(this, 16.0f);
        layoutParams2.rightMargin = iEd;
        layoutParams2.leftMargin = iEd;
        ysVar2.addView(gea, layoutParams2);
        com.bytedance.sdk.openadsdk.core.widget.bzE bze = new com.bytedance.sdk.openadsdk.core.widget.bzE(this);
        bze.setId(com.bytedance.sdk.openadsdk.utils.NJ.pOH);
        bze.setPadding(DZJ.ed(this, 7.0f), DZJ.ed(this, 7.0f), DZJ.ed(this, 7.0f), DZJ.ed(this, 7.0f));
        bze.setImageResource(com.bytedance.sdk.component.utils.hjQ.pc(this, "tt_video_close_drawable"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(DZJ.ed(this, 28.0f), DZJ.ed(this, 28.0f));
        layoutParams3.rightMargin = DZJ.ed(this, 12.0f);
        ysVar2.addView(bze, layoutParams3);
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(this);
        qQVar.setVisibility(8);
        qQVar.setId(com.bytedance.sdk.openadsdk.utils.NJ.DZJ);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = DZJ.ed(this, 10.0f);
        ysVar.addView(qQVar, layoutParams4);
        com.bytedance.sdk.openadsdk.core.widget.ZAy zAy = new com.bytedance.sdk.openadsdk.core.widget.ZAy(this);
        zAy.setId(com.bytedance.sdk.openadsdk.utils.NJ.NK);
        zAy.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        zAy.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(DZJ.ed(this, 44.0f), DZJ.ed(this, 44.0f));
        layoutParams5.addRule(9);
        layoutParams5.leftMargin = DZJ.ed(this, 5.0f);
        qQVar.addView(zAy, layoutParams5);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(this);
        int i7 = com.bytedance.sdk.openadsdk.utils.NJ.bE;
        cjQ.setId(i7);
        cjQ.setBackground(par.ZAy(this, "tt_circle_solid_mian"));
        cjQ.setGravity(17);
        cjQ.setTextColor(-1);
        cjQ.setTextSize(2, 19.0f);
        cjQ.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(DZJ.ed(this, 44.0f), DZJ.ed(this, 44.0f));
        layoutParams6.addRule(9);
        layoutParams6.leftMargin = DZJ.ed(this, 5.0f);
        qQVar.addView(cjQ, layoutParams6);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(this);
        cjQ2.setId(com.bytedance.sdk.openadsdk.utils.NJ.Bc);
        cjQ2.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        cjQ2.setEllipsize(truncateAt);
        cjQ2.setTextColor(Color.parseColor("#e5000000"));
        cjQ2.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(15);
        layoutParams7.leftMargin = DZJ.ed(this, 5.0f);
        layoutParams7.rightMargin = DZJ.ed(this, 80.0f);
        layoutParams7.addRule(1, i7);
        qQVar.addView(cjQ2, layoutParams7);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ3 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(this);
        cjQ3.setId(com.bytedance.sdk.openadsdk.utils.NJ.XC);
        cjQ3.setClickable(true);
        cjQ3.setMaxLines(1);
        cjQ3.setEllipsize(truncateAt);
        cjQ3.setFocusable(true);
        cjQ3.setGravity(17);
        cjQ3.setText(com.bytedance.sdk.component.utils.hjQ.ZAy(this, "tt_video_mobile_go_detail"));
        cjQ3.setTextColor(-1);
        cjQ3.setTextSize(2, 14.0f);
        cjQ3.setPadding(DZJ.ed(this, 2.0f), DZJ.ed(this, 2.0f), DZJ.ed(this, 2.0f), DZJ.ed(this, 2.0f));
        cjQ3.setBackground(par.ZAy(this, "tt_ad_cover_btn_begin_bg"));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(DZJ.ed(this, 90.0f), DZJ.ed(this, 36.0f));
        layoutParams8.addRule(11);
        layoutParams8.addRule(15);
        layoutParams8.rightMargin = DZJ.ed(this, 5.0f);
        qQVar.addView(cjQ3, layoutParams8);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf3 = new com.bytedance.sdk.openadsdk.core.ys.JXf(this);
        ysVar.addView(jXf3, new LinearLayout.LayoutParams(-1, -1));
        View hfi = new com.bytedance.sdk.component.JEb.HFI(this);
        hfi.setId(com.bytedance.sdk.openadsdk.utils.NJ.Zv);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams9.topMargin = DZJ.ed(this, 2.0f);
        jXf3.addView(hfi, layoutParams9);
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar2 = new com.bytedance.sdk.openadsdk.core.ys.qQ(this);
        qQVar2.setId(com.bytedance.sdk.openadsdk.utils.NJ.yZ);
        qQVar2.setBackgroundColor(Color.parseColor("#F8F8F8"));
        jXf3.addView(qQVar2, new FrameLayout.LayoutParams(-1, -1));
        View qgL = new QgL(this);
        qgL.setId(com.bytedance.sdk.openadsdk.utils.NJ.RW);
        qQVar2.addView(qgL, new RelativeLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar3 = new com.bytedance.sdk.openadsdk.core.ys.ys(this);
        ysVar3.setId(com.bytedance.sdk.openadsdk.utils.NJ.Dvk);
        ysVar3.setOrientation(1);
        ysVar3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams10.addRule(13);
        qQVar2.addView(ysVar3, layoutParams10);
        com.bytedance.sdk.openadsdk.core.widget.uLe ule = new com.bytedance.sdk.openadsdk.core.widget.uLe(this);
        ule.setId(com.bytedance.sdk.openadsdk.utils.NJ.uk);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(DZJ.ed(this, 80.0f), DZJ.ed(this, 80.0f));
        layoutParams11.gravity = 17;
        ysVar3.addView(ule, layoutParams11);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ4 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(this);
        cjQ4.setId(com.bytedance.sdk.openadsdk.utils.NJ.Dh);
        cjQ4.setTextColor(Color.parseColor("#161823"));
        cjQ4.setTextSize(0, DZJ.ed(this, 24.0f));
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.gravity = 17;
        layoutParams12.topMargin = DZJ.ed(this, 12.0f);
        ysVar3.addView(cjQ4, layoutParams12);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ5 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(this);
        cjQ5.setId(com.bytedance.sdk.openadsdk.utils.NJ.Al);
        cjQ5.setTextColor(Color.parseColor("#80161823"));
        cjQ5.setTextSize(0, DZJ.ed(this, 16.0f));
        cjQ5.setTextAlignment(4);
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams13.gravity = 17;
        int iEd2 = DZJ.ed(this, 60.0f);
        layoutParams13.rightMargin = iEd2;
        layoutParams13.leftMargin = iEd2;
        layoutParams13.topMargin = DZJ.ed(this, 8.0f);
        ysVar3.addView(cjQ5, layoutParams13);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ6 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(this);
        cjQ6.setId(com.bytedance.sdk.openadsdk.utils.NJ.iXK);
        cjQ6.setGravity(17);
        cjQ6.setTextColor(-1);
        cjQ6.setText(com.bytedance.sdk.component.utils.hjQ.ZAy(this, "tt_video_mobile_go_detail"));
        cjQ6.setBackground(par.ZAy(this, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(DZJ.ed(this, 255.0f), DZJ.ed(this, 44.0f));
        layoutParams14.gravity = 17;
        layoutParams14.topMargin = DZJ.ed(this, 32.0f);
        ysVar3.addView(cjQ6, layoutParams14);
        PAGLogoView pAGLogoView = new PAGLogoView(this);
        this.th = pAGLogoView;
        pAGLogoView.setId(com.bytedance.sdk.openadsdk.utils.NJ.qld);
        this.th.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, DZJ.ed(this, 14.0f));
        layoutParams15.addRule(12);
        layoutParams15.leftMargin = DZJ.ed(this, 18.0f);
        layoutParams15.bottomMargin = DZJ.ed(this, 61.0f);
        qQVar2.addView(this.th, layoutParams15);
        View bze2 = new com.bytedance.sdk.openadsdk.common.bzE(this, new bzE.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.10
            @Override // com.bytedance.sdk.openadsdk.common.bzE.ZAy
            public View ZAy(Context context) {
                return new com.bytedance.sdk.openadsdk.common.qQ(context);
            }
        });
        bze2.setId(com.bytedance.sdk.openadsdk.utils.NJ.bkN);
        FrameLayout.LayoutParams layoutParams16 = new FrameLayout.LayoutParams(-1, DZJ.ed(this, 48.0f));
        layoutParams16.gravity = 81;
        jXf3.addView(bze2, layoutParams16);
        View bze3 = new com.bytedance.sdk.openadsdk.common.bzE(this, new bzE.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.11
            @Override // com.bytedance.sdk.openadsdk.common.bzE.ZAy
            public View ZAy(Context context) {
                return new com.bytedance.sdk.openadsdk.common.CjQ(context);
            }
        });
        bze3.setId(com.bytedance.sdk.openadsdk.utils.NJ.Zei);
        FrameLayout.LayoutParams layoutParams17 = new FrameLayout.LayoutParams(-1, DZJ.ed(this, 44.0f));
        layoutParams17.gravity = 80;
        jXf3.addView(bze3, layoutParams17);
        return ysVar;
    }

    public void bzE() {
        if (isFinishing()) {
            return;
        }
        if (this.Dh.get()) {
            uLe();
            return;
        }
        if (this.yZ == null) {
            YF();
        }
        GEA gea = this.yZ;
        if (gea != null) {
            gea.ZAy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public void par() {
        super.par();
        hjQ hjq = this.GEA;
        if (hjq != null) {
            hjq.cMH(true);
        }
        TextView textView = this.gon;
        if (textView != null) {
            textView.setText(pc());
            this.gon.setClickable(true);
            this.gon.setOnClickListener(this.Zv);
            this.gon.setOnTouchListener(this.Zv);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public boolean qQ() {
        int i7 = this.QgL;
        return i7 == 5 || i7 == 15 || i7 == 50;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public void ys() {
        super.ys();
        TextView textView = (TextView) findViewById(520093713);
        if (textView != null) {
            textView.setText(com.bytedance.sdk.component.utils.hjQ.ZAy(uLe.ZAy(), "tt_reward_feedback"));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTVideoLandingPageLink2Activity.this.bzE();
                }
            });
        }
        this.Zei = (TextView) findViewById(520093714);
        this.Al = (QgL) findViewById(com.bytedance.sdk.openadsdk.utils.NJ.RW);
        this.iXK = findViewById(com.bytedance.sdk.openadsdk.utils.NJ.yZ);
        this.qld = findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Dvk);
        TextView textView2 = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Dh);
        TextView textView3 = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Al);
        com.bytedance.sdk.openadsdk.core.widget.uLe ule = (com.bytedance.sdk.openadsdk.core.widget.uLe) findViewById(com.bytedance.sdk.openadsdk.utils.NJ.uk);
        this.gon = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.NJ.iXK);
        if (this.GEA.DX() != null && !TextUtils.isEmpty(this.GEA.DX().ZAy())) {
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.GEA.DX(), ule, this.GEA);
        }
        textView2.setText(this.GEA.gK());
        textView3.setText(this.GEA.Uw());
        View viewFindViewById = findViewById(com.bytedance.sdk.openadsdk.utils.NJ.qld);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                TTWebsiteActivity.ZAy(tTVideoLandingPageLink2Activity.ys, tTVideoLandingPageLink2Activity.GEA, tTVideoLandingPageLink2Activity.RMZ);
            }
        });
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.GEA);
        }
        com.bytedance.sdk.component.JEb.HFI hfi = ((TTVideoLandingPageActivity) this).ZAy;
        if (hfi != null && hfi.getWebView() != null) {
            pOH.ZAy(this.GEA, ((TTVideoLandingPageActivity) this).ZAy);
        }
        boolean zBlP = uLe.pc().blP();
        this.f18357Ka = zBlP;
        if (zBlP) {
            ((com.bytedance.sdk.openadsdk.common.bzE) findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Zei)).setVisibility(0);
            LinearLayout linearLayout = (LinearLayout) findViewById(com.bytedance.sdk.openadsdk.utils.NJ.jPh);
            this.cA = linearLayout;
            linearLayout.setVisibility(8);
            this.nEt = new NJ(this, this.cA, ((TTVideoLandingPageActivity) this).ZAy, this.GEA, "landingpage_split_screen");
            if (((TTVideoLandingPageActivity) this).ZAy.getWebView() != null) {
                ((TTVideoLandingPageActivity) this).ZAy.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.14
                    float ZAy = 0.0f;

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 0) {
                            this.ZAy = motionEvent.getY();
                        }
                        com.bytedance.sdk.openadsdk.pc.QgL qgL = TTVideoLandingPageLink2Activity.this.pOH;
                        if (qgL != null) {
                            qgL.ZAy(motionEvent);
                        }
                        if (TTVideoLandingPageLink2Activity.this.Re != null) {
                            TTVideoLandingPageLink2Activity.this.Re.ZAy(motionEvent);
                        }
                        if (motionEvent.getAction() == 2) {
                            float y10 = motionEvent.getY();
                            float f5 = this.ZAy;
                            if (y10 - f5 > 8.0f) {
                                if (TTVideoLandingPageLink2Activity.this.nEt != null) {
                                    TTVideoLandingPageLink2Activity.this.nEt.ZAy();
                                }
                                return false;
                            }
                            if (y10 - f5 < -8.0f && TTVideoLandingPageLink2Activity.this.nEt != null) {
                                TTVideoLandingPageLink2Activity.this.nEt.ed();
                            }
                        }
                        return false;
                    }
                });
            }
        } else if (((TTVideoLandingPageActivity) this).ZAy.getWebView() != null) {
            ((TTVideoLandingPageActivity) this).ZAy.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    com.bytedance.sdk.openadsdk.pc.QgL qgL = TTVideoLandingPageLink2Activity.this.pOH;
                    if (qgL != null) {
                        qgL.ZAy(motionEvent);
                    }
                    if (TTVideoLandingPageLink2Activity.this.Re == null) {
                        return false;
                    }
                    TTVideoLandingPageLink2Activity.this.Re.ZAy(motionEvent);
                    return false;
                }
            });
        }
        QgL qgL = this.Al;
        if (qgL != null) {
            qgL.ZAy(this.GEA);
        }
    }
}
