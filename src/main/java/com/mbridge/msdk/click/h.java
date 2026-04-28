package com.mbridge.msdk.click;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;

/* JADX INFO: loaded from: classes3.dex */
public class h extends AppletSchemeCallBack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NativeListener.NativeTrackingListener f24480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CampaignEx f24481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppletsModel f24482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f24483d;

    public h(NativeListener.NativeTrackingListener nativeTrackingListener, CampaignEx campaignEx, AppletsModel appletsModel, a aVar) {
        this.f24480a = nativeTrackingListener;
        this.f24481b = campaignEx;
        this.f24482c = appletsModel;
        this.f24483d = aVar;
    }

    @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
    public void onRequestFailed(int i7, String str, String str2) {
        CampaignEx campaignEx = this.f24481b;
        if (campaignEx == null || this.f24482c == null) {
            return;
        }
        try {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f24480a;
            if (nativeTrackingListener != null) {
                try {
                    nativeTrackingListener.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("DefaultAppletSchemeCallBack", e2.getMessage());
                    }
                }
            }
            this.f24482c.setUserClick(false);
            this.f24482c.setRequestingFinish();
            this.f24481b.setClickURL(str2);
            a aVar = this.f24483d;
            if (aVar != null) {
                try {
                    aVar.a(this.f24481b);
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("DefaultAppletSchemeCallBack", e10.getMessage());
                    }
                }
            }
        } catch (Exception e11) {
            if (MBridgeConstans.DEBUG) {
                p0.b("DefaultAppletSchemeCallBack", e11.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
    public void onRequestStart() {
    }

    @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
    public void onRequestSuccess(String str) {
        CampaignEx campaignEx = this.f24481b;
        if (campaignEx == null || this.f24482c == null) {
            return;
        }
        try {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f24480a;
            if (nativeTrackingListener != null) {
                try {
                    nativeTrackingListener.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("DefaultAppletSchemeCallBack", e2.getMessage());
                    }
                }
            }
            this.f24482c.setUserClick(false);
            this.f24482c.setRequestingFinish();
            this.f24481b.setDeepLinkUrl(str);
            a aVar = this.f24483d;
            if (aVar != null) {
                try {
                    aVar.a(this.f24481b);
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        p0.b("DefaultAppletSchemeCallBack", e10.getMessage());
                    }
                }
            }
        } catch (Exception e11) {
            if (MBridgeConstans.DEBUG) {
                p0.b("DefaultAppletSchemeCallBack", e11.getMessage());
            }
        }
    }
}
