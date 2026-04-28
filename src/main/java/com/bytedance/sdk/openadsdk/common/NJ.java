package com.bytedance.sdk.openadsdk.common;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.ss.texturerender.TextureRenderKeys;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NJ {
    private HFI.ZAy CjQ;
    private ImageView HFI;
    private final hjQ JXf;
    private final LinearLayout ZAy;
    private final com.bytedance.sdk.component.JEb.HFI ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final String f18385pc;
    private ImageView qQ;
    private final Context ys;

    public NJ(Context context, LinearLayout linearLayout, com.bytedance.sdk.component.JEb.HFI hfi, hjQ hjq, String str) {
        this.ys = context;
        this.ZAy = linearLayout;
        this.ed = hfi;
        this.JXf = hjq;
        this.f18385pc = str;
        JXf();
    }

    private void JXf() {
        this.HFI = (ImageView) this.ZAy.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.aM);
        this.qQ = (ImageView) this.ZAy.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Gse);
        ImageView imageView = (ImageView) this.ZAy.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Yh);
        ImageView imageView2 = (ImageView) this.ZAy.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.TGa);
        this.HFI.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.NJ.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (NJ.this.ed == null || !NJ.this.ed.JEb()) {
                    return;
                }
                if (NJ.this.CjQ != null) {
                    NJ.this.CjQ.ZAy();
                }
                NJ.this.ZAy(ToolBar.BACKWARD);
                NJ.this.ed.cMH();
            }
        });
        this.qQ.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.NJ.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (NJ.this.ed == null || !NJ.this.ed.par()) {
                    return;
                }
                NJ.this.ZAy(ToolBar.FORWARD);
                NJ.this.ed.QgL();
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.NJ.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (NJ.this.ed != null) {
                    NJ.this.ed(ToolBar.REFRESH);
                    NJ.this.ed.CjQ();
                }
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.NJ.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (NJ.this.ed != null) {
                    NJ.this.ed("external_btn_click");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    String url = NJ.this.ed.getUrl();
                    if (TextUtils.isEmpty(url)) {
                        return;
                    }
                    intent.setData(Uri.parse(url));
                    com.bytedance.sdk.component.utils.ed.ZAy(NJ.this.ys, intent, null);
                }
            }
        });
        this.ZAy.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.NJ.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.HFI.setClickable(false);
        this.qQ.setClickable(false);
        ImageView imageView3 = this.HFI;
        int color = Color.parseColor("#A8FFFFFF");
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        imageView3.setColorFilter(color, mode);
        this.qQ.setColorFilter(Color.parseColor("#A8FFFFFF"), mode);
    }

    public void ZAy(WebView webView, HFI.ZAy zAy) {
        this.CjQ = zAy;
        try {
            if (this.HFI != null) {
                if (webView.canGoBack()) {
                    this.HFI.setClickable(true);
                    this.HFI.clearColorFilter();
                } else {
                    this.HFI.setClickable(false);
                    this.HFI.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
            if (this.qQ != null) {
                if (webView.canGoForward()) {
                    this.qQ.setClickable(true);
                    this.qQ.clearColorFilter();
                } else {
                    this.qQ.setClickable(false);
                    this.qQ.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void ed() {
        if (this.ZAy.getAlpha() == 1.0f) {
            ObjectAnimator.ofFloat(this.ZAy, TextureRenderKeys.KEY_IS_ALPHA, 1.0f, 0.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(String str) {
        WebBackForwardList webBackForwardListCopyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.ed.getWebView() != null && (webBackForwardListCopyBackForwardList = this.ed.getWebView().copyBackForwardList()) != null) {
                String url = webBackForwardListCopyBackForwardList.getItemAtIndex(webBackForwardListCopyBackForwardList.getCurrentIndex()).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.ed.getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("first_page", Integer.valueOf(webBackForwardListCopyBackForwardList.getCurrentIndex() == 0 ? 1 : 0));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), this.JXf, this.f18385pc, str, jSONObject, (com.bytedance.sdk.openadsdk.pc.qQ) null, (com.bytedance.sdk.openadsdk.pc.ed.ZAy) null);
    }

    public void ZAy() {
        if (this.ZAy.getAlpha() == 0.0f) {
            ObjectAnimator.ofFloat(this.ZAy, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(String str) {
        WebBackForwardList webBackForwardListCopyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.ed.getWebView() != null && (webBackForwardListCopyBackForwardList = this.ed.getWebView().copyBackForwardList()) != null) {
                int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
                String url = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.ed.getUrl();
                }
                String url2 = "";
                if (str.equals(ToolBar.BACKWARD)) {
                    url2 = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex - 1).getUrl();
                }
                int i7 = 1;
                if (str.equals(ToolBar.FORWARD)) {
                    url2 = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex + 1).getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("next_url", url2);
                if (webBackForwardListCopyBackForwardList.getCurrentIndex() != 0) {
                    i7 = 0;
                }
                jSONObject2.putOpt("first_page", Integer.valueOf(i7));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), this.JXf, this.f18385pc, str, jSONObject, (com.bytedance.sdk.openadsdk.pc.qQ) null, (com.bytedance.sdk.openadsdk.pc.ed.ZAy) null);
    }
}
