package com.mbridge.msdk.video.bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Base64;
import android.webkit.WebView;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.video.bt.component.d;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeBTLayout extends BTBaseView {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private WebView f29232p;

    public MBridgeBTLayout(Context context) {
        super(context);
    }

    public void broadcast(String str, JSONObject jSONObject) {
        if (this.f29232p != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Module.ResponseKey.Code, BTBaseView.f29115n);
                jSONObject2.put("id", getInstanceId());
                jSONObject2.put("eventName", str);
                jSONObject2.put("data", jSONObject);
                f.a().a(this.f29232p, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                d.c().a(this.f29232p, "broadcast", getInstanceId());
            }
        }
    }

    public WebView getBtWebView() {
        return this.f29232p;
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    public void init(Context context) {
    }

    public void notifyEvent(String str) {
        WebView webView = this.f29232p;
        if (webView != null) {
            BTBaseView.a(webView, str, this.f29120d);
        }
    }

    public void onBackPressed() {
        if (this.f29232p != null) {
            d.c().a(this.f29232p, "onSystemBackPressed", this.f29120d);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (this.f29232p != null) {
            try {
                CampaignEx campaignEx = this.f29118b;
                if (campaignEx == null || !campaignEx.isDynamicView()) {
                    JSONObject jSONObject = new JSONObject();
                    if (configuration.orientation == 2) {
                        jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, "landscape");
                    } else {
                        jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, "portrait");
                    }
                    jSONObject.put("instanceId", this.f29120d);
                    f.a().a(this.f29232p, AdUnitActivity.EXTRA_ORIENTATION, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    public void onDestory() {
    }

    public void setWebView(WebView webView) {
        this.f29232p = webView;
    }

    public MBridgeBTLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
