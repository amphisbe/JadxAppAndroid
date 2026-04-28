package com.mbridge.msdk.video.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.applovin.impl.N;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.videocommon.download.d;
import com.mbridge.msdk.videocommon.download.f;
import com.mbridge.msdk.videocommon.setting.b;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeAlertWebview extends MBridgeH5EndCardView {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private String f29583P;

    public MBridgeAlertWebview(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public RelativeLayout.LayoutParams getContentLayoutParams() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        return layoutParams;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView
    public String getURL() {
        if (TextUtils.isEmpty(this.unitId)) {
            return "";
        }
        String strC = b.b().a(c.m().b(), this.unitId, false).c();
        this.f29583P = strC;
        return !TextUtils.isEmpty(strC) ? d.a().a(this.f29583P) : "";
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView, com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        String url = getURL();
        if (!this.f29589e || this.f29586b == null || TextUtils.isEmpty(url)) {
            this.notifyListener.a(101, "");
            return;
        }
        com.mbridge.msdk.foundation.same.webview.a aVar = new com.mbridge.msdk.foundation.same.webview.a(this.f29586b);
        aVar.a(this.f29586b.getAppName());
        this.f29668p.setDownloadListener(aVar);
        this.f29668p.setCampaignId(this.f29586b.getId());
        setCloseVisible(8);
        this.f29668p.setApiManagerJSFactory(bVar);
        this.f29668p.setWebViewListener(new a());
        setHtmlSource(f.a().a(url));
        this.f29672t = false;
        if (TextUtils.isEmpty(this.f29671s)) {
            N.C("load url:", url, MBridgeBaseView.TAG);
            this.f29668p.loadUrl(url);
        } else {
            p0.a(MBridgeBaseView.TAG, "load html...");
            this.f29668p.loadDataWithBaseURL(url, this.f29671s, "text/html", "UTF-8", null);
        }
        this.f29668p.setBackgroundColor(0);
        setBackgroundColor(0);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardView, com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void webviewshow() {
        RelativeLayout relativeLayout = this.f29666n;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(0);
        }
        super.webviewshow();
        j.a(this.f29585a, this.f29586b, this.f29583P, this.unitId, 2, 1);
    }

    public MBridgeAlertWebview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public class a extends com.mbridge.msdk.mbsignalcommon.listener.b {
        public a() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            super.a(webView, str);
            p0.b("MBridgeAlertWebview", "finish+" + str);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7, String str, String str2) {
            super.a(webView, i7, str, str2);
            p0.b("MBridgeAlertWebview", "onReceivedError");
            if (MBridgeAlertWebview.this.f29673u) {
                return;
            }
            N.C("onReceivedError,url:", str2, MBridgeBaseView.TAG);
            MBridgeAlertWebview mBridgeAlertWebview = MBridgeAlertWebview.this;
            j.a(mBridgeAlertWebview.f29585a, mBridgeAlertWebview.f29586b, mBridgeAlertWebview.f29583P, MBridgeAlertWebview.this.unitId, 2, str, 1);
            MBridgeAlertWebview.this.f29673u = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7) {
            String strK;
            super.a(webView, i7);
            p0.b("MBridgeAlertWebview", "readyState  :  " + i7);
            MBridgeAlertWebview mBridgeAlertWebview = MBridgeAlertWebview.this;
            if (mBridgeAlertWebview.f29673u) {
                return;
            }
            boolean z3 = i7 == 1;
            mBridgeAlertWebview.f29672t = z3;
            if (z3) {
                strK = AbstractC3879d.k(i7, "readyState state is ");
            } else {
                strK = "";
            }
            String str = strK;
            MBridgeAlertWebview mBridgeAlertWebview2 = MBridgeAlertWebview.this;
            j.a(mBridgeAlertWebview2.f29585a, mBridgeAlertWebview2.f29586b, mBridgeAlertWebview2.f29583P, MBridgeAlertWebview.this.unitId, i7, str, 1);
        }
    }
}
