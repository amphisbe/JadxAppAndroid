package com.bytedance.sdk.openadsdk.activity;

import Z1.a;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.applovin.impl.N;
import com.bytedance.sdk.component.JEb.HFI;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.uLe;
import com.bytedance.sdk.openadsdk.core.Dvk;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uH;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.par;
import com.ss.ttm.player.C;
import java.net.URLEncoder;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class TTWebsiteActivity extends TTBaseActivity {
    private WebView JXf;
    private String ZAy = null;
    private uLe ed;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String strPc;
        String str;
        String str2;
        hjQ hjq;
        String stringExtra;
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.uLe.ed(getApplicationContext());
        if (!bzE.ys()) {
            finish();
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            stringExtra = getIntent().getStringExtra("_extra_meta");
            String stringExtra2 = getIntent().getStringExtra("_extra_glo_d");
            String stringExtra3 = getIntent().getStringExtra("_privacy_url");
            strPc = getIntent().getStringExtra("_privacy_title");
            str = stringExtra3;
            str2 = stringExtra2;
            hjq = null;
        } else {
            hjQ hjqZAy = uH.ZAy().ZAy(uH.ZAy(getIntent()));
            if (hjqZAy == null) {
                finish();
                return;
            }
            String strHjQ = hjqZAy.hjQ();
            String strJXf = hjqZAy.jQ().JXf();
            strPc = hjqZAy.jQ().pc();
            str = strJXf;
            str2 = strHjQ;
            hjq = hjqZAy;
            stringExtra = null;
        }
        if (TextUtils.isEmpty(str)) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(this);
        if (Build.VERSION.SDK_INT >= 35) {
            ysVar.setFitsSystemWindows(true);
        }
        ysVar.setBackgroundColor(-1);
        ysVar.setId(520093726);
        ysVar.setOrientation(1);
        ysVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(ysVar);
            int iEd = DZJ.ed(this, 5.0f);
            int iEd2 = DZJ.ed(this, 8.0f);
            int iEd3 = DZJ.ed(this, 10.0f);
            int iEd4 = DZJ.ed(this, 12.0f);
            int iEd5 = DZJ.ed(this, 14.0f);
            int iEd6 = DZJ.ed(this, 20.0f);
            int iEd7 = DZJ.ed(this, 24.0f);
            int iEd8 = DZJ.ed(this, 40.0f);
            int iEd9 = DZJ.ed(this, 44.0f);
            String str3 = str2;
            int iEd10 = DZJ.ed(this, 191.0f);
            String str4 = str;
            com.bytedance.sdk.openadsdk.core.ys.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(this);
            final String str5 = stringExtra;
            qQVar.setGravity(15);
            final hjQ hjq2 = hjq;
            qQVar.setLayoutParams(new LinearLayout.LayoutParams(-1, iEd9));
            com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(this);
            pcVar.setId(520093720);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iEd8, iEd9);
            layoutParams.setMarginStart(iEd2);
            pcVar.setLayoutParams(layoutParams);
            pcVar.setClickable(true);
            pcVar.setFocusable(true);
            pcVar.setPadding(iEd5, iEd4, iEd5, iEd4);
            pcVar.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(this, "tt_ad_arrow_backward"));
            final com.bytedance.sdk.openadsdk.core.ys.pc pcVar2 = new com.bytedance.sdk.openadsdk.core.ys.pc(this);
            String str6 = strPc;
            pcVar2.setId(520093716);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iEd8, iEd9);
            layoutParams2.addRule(17, 520093720);
            pcVar2.setLayoutParams(layoutParams2);
            pcVar2.setClickable(true);
            pcVar2.setFocusable(true);
            pcVar2.setPadding(iEd4, iEd5, iEd4, iEd5);
            pcVar2.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(this, "tt_ad_xmark"));
            com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(this);
            cjQ.setId(NJ.pNG);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iEd10, iEd7);
            layoutParams3.setMarginStart(iEd);
            layoutParams3.addRule(15);
            layoutParams3.addRule(16, 520093741);
            layoutParams3.addRule(17, 520093716);
            cjQ.setLayoutParams(layoutParams3);
            cjQ.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            cjQ.setGravity(17);
            cjQ.setSingleLine(true);
            cjQ.setTextColor(Color.parseColor("#222222"));
            cjQ.setTextSize(17.0f);
            com.bytedance.sdk.openadsdk.core.ys.pc pcVar3 = new com.bytedance.sdk.openadsdk.core.ys.pc(this);
            pcVar3.setId(520093741);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iEd8, iEd9);
            layoutParams4.addRule(16, 520093742);
            pcVar3.setLayoutParams(layoutParams4);
            pcVar3.setPadding(iEd3, iEd4, iEd3, iEd4);
            pcVar3.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(this, "tt_ad_link"));
            com.bytedance.sdk.openadsdk.core.ys.pc pcVar4 = new com.bytedance.sdk.openadsdk.core.ys.pc(this);
            pcVar4.setId(520093742);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iEd8, iEd9);
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(iEd2);
            pcVar4.setLayoutParams(layoutParams5);
            pcVar4.setPadding(iEd4, iEd6, iEd4, iEd6);
            pcVar4.setImageDrawable(com.bytedance.sdk.component.utils.hjQ.JXf(this, "tt_ad_threedots"));
            final com.bytedance.sdk.openadsdk.core.ys.HFI hfi = new com.bytedance.sdk.openadsdk.core.ys.HFI(this, null, R.style.Widget.ProgressBar.Horizontal);
            hfi.setId(520093743);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, DZJ.ed(this, 2.0f));
            layoutParams6.addRule(12);
            hfi.setLayoutParams(layoutParams6);
            hfi.setProgress(1);
            hfi.setProgressDrawable(par.ZAy(this, "tt_privacy_progress_style"));
            View view = new View(this);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, DZJ.ed(this, 1.0f));
            layoutParams7.addRule(12);
            view.setLayoutParams(layoutParams7);
            qQVar.addView(pcVar);
            qQVar.addView(pcVar2);
            qQVar.addView(cjQ);
            qQVar.addView(pcVar3);
            qQVar.addView(pcVar4);
            qQVar.addView(hfi);
            qQVar.addView(view);
            ysVar.addView(qQVar);
            try {
                WebView webView = new WebView(getApplicationContext());
                this.JXf = webView;
                webView.setBackgroundColor(-1);
                ysVar.addView(this.JXf, new ViewGroup.LayoutParams(-1, -1));
                pcVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.JXf.canGoBack()) {
                            TTWebsiteActivity.this.JXf.goBack();
                        } else {
                            TTWebsiteActivity.this.finish();
                        }
                    }
                });
                pcVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.this.finish();
                    }
                });
                pcVar2.setVisibility(4);
                pcVar2.setClickable(false);
                if (!TextUtils.isEmpty(str6)) {
                    cjQ.setText(str6);
                }
                pcVar3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        String url = TTWebsiteActivity.this.JXf.getUrl();
                        if (TextUtils.isEmpty(url)) {
                            return;
                        }
                        intent.setData(Uri.parse(url));
                        com.bytedance.sdk.component.utils.ed.ZAy(TTWebsiteActivity.this, intent, null);
                    }
                });
                pcVar4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.ed == null) {
                            TTWebsiteActivity.this.ed = new uLe(TTWebsiteActivity.this);
                            TTWebsiteActivity.this.ed.ZAy(str5, hjq2);
                            TTWebsiteActivity.this.ed.setCanceledOnTouchOutside(false);
                        }
                        TTWebsiteActivity.this.ed.show();
                    }
                });
                this.ZAy = str4;
                if (!TextUtils.isEmpty(str3)) {
                    String strEncode = URLEncoder.encode(str3);
                    if (this.ZAy.contains("?")) {
                        this.ZAy = a.m(new StringBuilder(), this.ZAy, "&gdid_encrypted=", strEncode);
                    } else {
                        this.ZAy = a.m(new StringBuilder(), this.ZAy, "?gdid_encrypted=", strEncode);
                    }
                }
                if (this.ZAy == null) {
                    finish();
                    return;
                }
                WebSettings settings = this.JXf.getSettings();
                settings.setMixedContentMode(0);
                try {
                    settings.setJavaScriptEnabled(true);
                    settings.setDomStorageEnabled(true);
                    settings.setSavePassword(false);
                    settings.setAllowFileAccess(false);
                } catch (Throwable unused) {
                }
                try {
                    this.JXf.loadUrl(this.ZAy, N.q("Referer", TTAdConstant.REQUEST_HEAD_REFERER));
                } catch (Throwable unused2) {
                    this.JXf.loadUrl(this.ZAy);
                }
                this.JXf.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.5
                    @Override // android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView2, int i7) {
                        super.onProgressChanged(webView2, i7);
                        if (hfi == null || TTWebsiteActivity.this.isFinishing()) {
                            return;
                        }
                        if (i7 != 100) {
                            hfi.setVisibility(0);
                            hfi.setProgress(i7);
                            return;
                        }
                        hfi.setVisibility(8);
                        if (webView2.canGoBack()) {
                            pcVar2.setVisibility(0);
                            pcVar2.setClickable(true);
                        } else {
                            pcVar2.setVisibility(4);
                            pcVar2.setClickable(false);
                        }
                    }
                });
                this.JXf.setWebViewClient(new HFI.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.6
                    @Override // android.webkit.WebViewClient
                    public void onPageFinished(WebView webView2, String str7) {
                        super.onPageFinished(webView2, str7);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                        super.onReceivedError(webView2, webResourceRequest, webResourceError);
                        webResourceError.getErrorCode();
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                        super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                        Objects.toString(webResourceResponse);
                    }

                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView2, String str7) {
                        try {
                            Uri uri = Uri.parse(str7);
                            if (!YF.ZAy(str7)) {
                                try {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(uri);
                                    intent.addFlags(C.ENCODING_PCM_MU_LAW);
                                    com.bytedance.sdk.component.utils.ed.ZAy(TTWebsiteActivity.this, intent, null);
                                    return true;
                                } catch (Throwable unused3) {
                                    return true;
                                }
                            }
                        } catch (Throwable unused4) {
                        }
                        return super.shouldOverrideUrlLoading(webView2, str7);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedError(WebView webView2, int i7, String str7, String str8) {
                        super.onReceivedError(webView2, i7, str7, str8);
                    }
                });
                com.bytedance.sdk.openadsdk.core.widget.ZAy.JXf.ed(this.JXf);
            } catch (Exception e2) {
                VN.ZAy("TTAD.TTWebsiteActivity", "onCreate: ", e2);
                finish();
            }
        } catch (Throwable unused3) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        Dvk.ZAy(this.JXf);
        super.onDestroy();
    }

    public static void ZAy(Context context, hjQ hjq, String str) {
        if (context == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), hjq, str, "open_policy");
        if (TextUtils.isEmpty(hjq.jQ().JXf())) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) TTWebsiteActivity.class);
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            intent.putExtra("_extra_meta", hjq.ufH().toString());
            intent.putExtra("_extra_glo_d", hjq.hjQ());
            intent.putExtra("_privacy_url", hjq.jQ().JXf());
            intent.putExtra("_privacy_title", hjq.jQ().pc());
        } else {
            intent.putExtra("meta_index", uH.ZAy().ZAy(hjq));
        }
        com.bytedance.sdk.component.utils.ed.ZAy(context, intent, null);
    }
}
