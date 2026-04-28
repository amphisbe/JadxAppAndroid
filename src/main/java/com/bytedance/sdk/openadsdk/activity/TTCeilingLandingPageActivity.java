package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.blP;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.core.uH;
import com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI;
import com.bytedance.sdk.openadsdk.pc.QgL;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.nZD;
import com.bytedance.sdk.openadsdk.utils.pOH;

/* JADX INFO: loaded from: classes.dex */
public class TTCeilingLandingPageActivity extends TTBaseLandingPageActivity {
    private int HFI;
    private QgL JEb;
    private ms JXf;
    ZAy ZAy;
    private com.bytedance.sdk.openadsdk.common.pc cMH;
    private hjQ ed;
    private com.bytedance.sdk.component.JEb.HFI par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18348pc;
    private String qQ;
    private String ys;

    public interface ZAy {
        void ZAy();
    }

    private void JXf() {
        ms msVar = new ms(this);
        this.JXf = msVar;
        msVar.ed(this.par).JXf(this.f18348pc).pc(this.ys).ZAy(this.ed).ed(this.HFI).ZAy(this.ed.ocr()).ys(this.ed.yt()).ZAy(this.par).ed("landingpage_split_ceiling");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!bzE.ys()) {
            finish();
            return;
        }
        Intent intent = getIntent();
        this.HFI = intent.getIntExtra("source", -1);
        hjQ hjqZAy = uH.ZAy().ZAy(uH.ZAy(intent));
        this.ed = hjqZAy;
        if (hjqZAy == null) {
            finish();
            return;
        }
        this.qQ = hjqZAy.CjQ();
        this.f18348pc = this.ed.dsM();
        this.ys = this.ed.ae();
        this.HFI = this.ed.qzz().getDurationSlotType() != 7 ? 5 : 7;
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(this);
        ZAy(this, jXf);
        setContentView(jXf);
        JXf();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        QgL qgL = this.JEb;
        if (qgL != null) {
            qgL.CjQ();
        }
    }

    private void ZAy(Context context, FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar;
        this.par = new com.bytedance.sdk.component.JEb.HFI(context);
        frameLayout.addView(this.par, new FrameLayout.LayoutParams(-1, -1));
        View viewEd = com.bytedance.sdk.openadsdk.core.widget.HFI.ed(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = DZJ.ed(context, 18.0f);
        layoutParams.rightMargin = DZJ.ed(context, 18.0f);
        frameLayout.addView(viewEd, layoutParams);
        final int iQQ = this.ed.nZD().qQ();
        if (iQQ != 3) {
            pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(DZJ.ed(context, 28.0f), DZJ.ed(context, 28.0f));
            layoutParams2.gravity = 8388659;
            layoutParams2.topMargin = DZJ.ed(context, 18.0f);
            layoutParams2.leftMargin = DZJ.ed(context, 18.0f);
            int iEd = DZJ.ed(context, 5.0f);
            pcVar.setPadding(iEd, iEd, iEd, iEd);
            pcVar.setScaleType(ImageView.ScaleType.FIT_XY);
            pcVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.pc.ZAy());
            pcVar.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(context, "tt_white_lefterbackicon_titlebar"));
            frameLayout.addView(pcVar, layoutParams2);
        } else {
            pcVar = null;
        }
        nZD.ZAy(this.par, this.qQ);
        final WebView webView = this.par.getWebView();
        viewEd.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTCeilingLandingPageActivity.this.finish();
            }
        });
        QgL qgL = new QgL(this.ed, webView, true);
        this.JEb = qgL;
        qgL.ZAy("landingpage_split_ceiling");
        final HFI.ZAy zAy = this.JEb.ZAy;
        if (pcVar != null) {
            pcVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int i7 = iQQ;
                    if (i7 == 1) {
                        TTCeilingLandingPageActivity.this.finish();
                    } else if (i7 != 2) {
                        return;
                    }
                    WebView webView2 = webView;
                    if (webView2 == null || !webView2.canGoBack()) {
                        TTCeilingLandingPageActivity.this.finish();
                        return;
                    }
                    webView.goBack();
                    HFI.ZAy zAy2 = zAy;
                    if (zAy2 != null) {
                        zAy2.ZAy();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.common.pc pcVarZAy = pOH.ZAy(this.ed, this.par, this, "landingpage_split_ceiling");
        this.cMH = pcVarZAy;
        if (pcVarZAy != null) {
            pcVarZAy.ZAy("landingpage_split_ceiling");
            this.cMH.ZAy();
        }
        pOH.ZAy(this.ed, this.par, true);
        this.ZAy = new ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.3
            @Override // com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.ZAy
            public void ZAy() {
                if (TTCeilingLandingPageActivity.this.ed.nZD().CjQ() == blP.ed) {
                    TTCeilingLandingPageActivity.this.finish();
                }
            }
        };
        com.bytedance.sdk.openadsdk.core.widget.ZAy.ys ysVar = new com.bytedance.sdk.openadsdk.core.widget.ZAy.ys(this, this.JXf, this.f18348pc, this.cMH, this.JEb, true, true, this.ZAy) { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                super.onPageFinished(webView2, str);
            }
        };
        ysVar.ZAy(this.ed);
        com.bytedance.sdk.openadsdk.core.widget.ZAy.pc pcVar2 = new com.bytedance.sdk.openadsdk.core.widget.ZAy.pc(this.JXf, this.JEb, this.cMH) { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.pc, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i7) {
                super.onProgressChanged(webView2, i7);
            }
        };
        com.bytedance.sdk.component.JEb.HFI hfi = this.par;
        if (hfi != null) {
            hfi.setWebViewClient(ysVar);
            this.par.setWebChromeClient(pcVar2);
        }
        if (webView != null) {
            webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.6
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (TTCeilingLandingPageActivity.this.JEb == null) {
                        return false;
                    }
                    TTCeilingLandingPageActivity.this.JEb.ZAy(motionEvent);
                    return false;
                }
            });
            webView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.7
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i7, int i9, int i10, int i11) {
                    if (TTCeilingLandingPageActivity.this.JEb != null) {
                        TTCeilingLandingPageActivity.this.JEb.ed(i9);
                    }
                }
            });
        }
    }
}
