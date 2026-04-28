package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import R1.j;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.JEb.HFI;
import com.bytedance.sdk.openadsdk.core.Dvk;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class YF implements com.bytedance.sdk.openadsdk.QgL.CjQ {
    private volatile boolean CjQ;
    private com.bytedance.sdk.openadsdk.core.ed.qQ HFI;
    private final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy JEb;
    private com.bytedance.sdk.component.JEb.HFI JXf;
    private final Activity ZAy;
    private int cMH;
    private final hjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ImageView f18434pc;
    private final AtomicBoolean qQ = new AtomicBoolean(false);
    private boolean ys;

    public YF(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        this.JEb = zAy;
        this.ed = zAy.ed;
        this.ZAy = zAy.DZJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf() {
        ZAy(Integer.MAX_VALUE, (String) null);
    }

    private void pc() {
        this.JXf.ys();
        ZAy(this.JXf);
        this.JXf.setDisplayZoomControls(false);
        this.JXf.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.YF.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i7) {
                super.onProgressChanged(webView, i7);
                if (i7 == 100) {
                    YF.this.JXf();
                }
            }
        });
        this.JXf.setWebViewClient(new HFI.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.YF.4
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                YF.this.JXf();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    YF.this.ZAy(webResourceResponse.getStatusCode(), webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : null);
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (YF.this.ZAy(str)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
    }

    public void ed() {
        DeviceUtils.AudioInfoReceiver.ed(this);
        com.bytedance.sdk.component.JEb.HFI hfi = this.JXf;
        if (hfi != null) {
            Dvk.ZAy(hfi.getWebView());
        }
    }

    public void ZAy() {
        DeviceUtils.AudioInfoReceiver.ZAy(this);
        this.cMH = DeviceUtils.qQ();
        if (this.ed.RaE() != null) {
            this.HFI = new com.bytedance.sdk.openadsdk.core.ed.qQ("VAST_END_CARD", this.ed.RaE()) { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.YF.1
            };
            com.bytedance.sdk.openadsdk.core.par.JXf JXf = this.ed.RaE().JXf();
            if (JXf != null) {
                String strYs = JXf.ys();
                if (!TextUtils.isEmpty(strYs)) {
                    this.ys = true;
                    this.f18434pc = (ImageView) this.JEb.pOH.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.CjQ);
                    ZAy(JXf.ed(), JXf.JXf());
                    com.bytedance.sdk.openadsdk.JEb.pc.ZAy(strYs).ZAy(JXf.ed()).ed(JXf.JXf()).ys(DZJ.ys(com.bytedance.sdk.openadsdk.core.uLe.ZAy())).pc(DZJ.JXf(com.bytedance.sdk.openadsdk.core.uLe.ZAy())).JXf(1).ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(this.ed, strYs, new ZAy(this.f18434pc, strYs, this, this.qQ)));
                    return;
                }
                com.bytedance.sdk.component.JEb.HFI hfi = (com.bytedance.sdk.component.JEb.HFI) this.JEb.pOH.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.JEb);
                this.JXf = hfi;
                if (hfi == null) {
                    return;
                }
                pc();
                String strPc = JXf.pc();
                if (strPc != null) {
                    this.ys = true;
                    if (strPc.startsWith("http")) {
                        this.JXf.a_(strPc);
                        return;
                    }
                    String strZAy = com.bytedance.sdk.openadsdk.core.par.ys.ZAy(strPc);
                    String str = TextUtils.isEmpty(strZAy) ? strPc : strZAy;
                    this.JXf.setDefaultTextEncodingName("UTF -8");
                    this.JXf.ZAy(null, str, "text/html", "UTF-8", null);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.QgL.CjQ
    public void ed(int i7) {
        int i9 = this.cMH;
        if (i9 == 0 && i7 > 0) {
            this.ed.RaE().ZAy().JEb(this.JEb.hjQ.QgL());
        } else if (i9 > 0 && i7 == 0) {
            this.ed.RaE().ZAy().CjQ(this.JEb.hjQ.QgL());
        }
        this.cMH = i7;
    }

    public static class ZAy implements com.bytedance.sdk.component.ys.NJ {
        private final WeakReference<YF> JXf;
        private final WeakReference<ImageView> ZAy;
        private final String ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final AtomicBoolean f18435pc;

        public ZAy(ImageView imageView, String str, YF yf, AtomicBoolean atomicBoolean) {
            this.ZAy = new WeakReference<>(imageView);
            this.ed = str;
            this.JXf = new WeakReference<>(yf);
            this.f18435pc = atomicBoolean;
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
            YF yf;
            ImageView imageView = this.ZAy.get();
            if (imageView == null || (yf = this.JXf.get()) == null || parVar == null) {
                return;
            }
            Object objEd = parVar.ed();
            if (objEd == null) {
                yf.ZAy(-1, this.ed);
                return;
            }
            if (objEd instanceof Bitmap) {
                imageView.setImageBitmap((Bitmap) objEd);
            } else if (objEd instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28 && j.x(objEd)) {
                    j.h(objEd).start();
                }
                imageView.setImageDrawable((Drawable) objEd);
            }
            this.f18435pc.set(true);
            yf.JXf();
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(int i7, String str, Throwable th) {
            YF yf;
            ImageView imageView = this.ZAy.get();
            if (imageView == null || (yf = this.JXf.get()) == null) {
                return;
            }
            imageView.setVisibility(8);
            yf.ZAy(-2, this.ed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final int i7, final String str) {
        if (this.CjQ) {
            return;
        }
        this.CjQ = true;
        if (i7 == Integer.MAX_VALUE) {
            hjQ hjq = this.ed;
            com.bytedance.sdk.openadsdk.pc.JXf.ed(hjq, hjq.pc(), "load_vast_endcard_success", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("load_vast_endcard_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.YF.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reason_code", i7);
                        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
                        String str2 = str;
                        if (str2 != null) {
                            jSONObject.put("url", str2);
                        }
                        com.bytedance.sdk.openadsdk.pc.JXf.ed(YF.this.ed, YF.this.ed.pc(), "load_vast_endcard_fail", jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    private void ZAy(com.bytedance.sdk.component.JEb.HFI hfi) {
        hfi.setVerticalScrollBarEnabled(false);
        hfi.setHorizontalScrollBarEnabled(false);
        hfi.setMixedContentMode(0);
        hfi.setJavaScriptEnabled(true);
        hfi.setJavaScriptCanOpenWindowsAutomatically(true);
        hfi.setDomStorageEnabled(true);
        hfi.setDatabaseEnabled(true);
        hfi.setCacheMode(-1);
        hfi.setAllowFileAccess(false);
        hfi.setSupportZoom(true);
        hfi.setBuiltInZoomControls(true);
        hfi.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        hfi.setUseWideViewPort(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ZAy(String str) {
        hjQ hjq;
        if (str == null || (hjq = this.ed) == null || hjq.RaE() == null || this.HFI == null) {
            return false;
        }
        this.ed.RaE().HFI(str);
        this.HFI.onClick(this.JXf);
        return true;
    }

    private void ZAy(int i7, int i9) {
        if (i7 == 0 || i9 == 0 || this.f18434pc == null) {
            return;
        }
        int iJXf = DZJ.JXf((Context) this.ZAy);
        int iYs = DZJ.ys(this.ZAy);
        if (i7 / i9 <= iJXf / iYs) {
            iJXf = (int) Math.ceil(r5 * r4);
        } else {
            iYs = (int) Math.ceil(r5 / r4);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f18434pc.getLayoutParams();
        layoutParams.width = iJXf;
        layoutParams.height = iYs;
        layoutParams.gravity = 17;
        this.f18434pc.setLayoutParams(layoutParams);
        this.f18434pc.setOnClickListener(this.HFI);
        this.f18434pc.setOnTouchListener(this.HFI);
    }

    public boolean ZAy(NJ nj) {
        com.bytedance.sdk.openadsdk.core.par.JXf JXf;
        if (!this.ys) {
            return false;
        }
        if (this.f18434pc != null && this.qQ.get()) {
            this.f18434pc.setVisibility(0);
        } else {
            com.bytedance.sdk.component.JEb.HFI hfi = this.JXf;
            if (hfi != null) {
                hfi.setVisibility(0);
                if (this.JXf.getWebView() != null) {
                    this.JXf.getWebView().setOnTouchListener(this.HFI);
                }
            }
        }
        hjQ hjq = this.ed;
        if (hjq == null || hjq.RaE() == null || (JXf = this.ed.RaE().JXf()) == null) {
            return true;
        }
        JXf.ed(nj != null ? nj.QgL() : -1L);
        return true;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.ed.ys ysVar) {
        com.bytedance.sdk.openadsdk.core.ed.qQ qQVar = this.HFI;
        if (qQVar != null) {
            qQVar.ZAy(ysVar);
        }
    }
}
