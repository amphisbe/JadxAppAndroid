package com.mbridge.msdk.mbbanner.common.communication;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.impl.N;
import com.bytedance.applog.util.WebViewJsUtil;
import com.google.android.gms.ads.AdError;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.widget.MBAdChoice;
import com.ss.ttm.player.MediaPlayer;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class BannerExpandDialog extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FrameLayout f26173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WindVaneWebView f26174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f26175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f26176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<CampaignEx> f26177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.listener.a f26178i;
    private com.mbridge.msdk.mbsignalcommon.mraid.b j;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BannerExpandDialog.this.dismiss();
        }
    }

    public class b extends com.mbridge.msdk.mbsignalcommon.listener.b {

        public class a implements ValueCallback<String> {
            public a() {
            }

            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) {
            }
        }

        public b() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            super.a(webView, str);
            webView.evaluateJavascript(WebViewJsUtil.JS_URL_PREFIX + com.mbridge.msdk.setting.util.a.a().b(), new a());
            BannerExpandDialog.this.c();
        }
    }

    public class c implements com.mbridge.msdk.foundation.feedback.a {
        public c() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            BannerExpandDialog.this.a();
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            BannerExpandDialog.this.a();
        }
    }

    public class d implements DialogInterface.OnDismissListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (BannerExpandDialog.this.f26178i != null) {
                BannerExpandDialog.this.f26178i.a(false);
            }
            BannerExpandDialog.this.f26174e.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            BannerExpandDialog.this.f26173d.removeView(BannerExpandDialog.this.f26174e);
            BannerExpandDialog.this.f26174e.release();
            BannerExpandDialog.this.f26174e = null;
            BannerExpandDialog.this.f26178i = null;
        }
    }

    public class e implements com.mbridge.msdk.mbsignalcommon.mraid.b {
        public e() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
        public void close() {
            BannerExpandDialog.this.dismiss();
        }

        @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
        public void expand(String str, boolean z3) {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
        public CampaignEx getMraidCampaign() {
            return null;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
        public void open(String str) {
            try {
                if (BannerExpandDialog.this.f26174e == null || System.currentTimeMillis() - BannerExpandDialog.this.f26174e.lastTouchTime <= com.mbridge.msdk.click.utils.a.f24588d || !com.mbridge.msdk.click.utils.a.a((CampaignEx) BannerExpandDialog.this.f26177h.get(0), BannerExpandDialog.this.f26174e.getUrl(), com.mbridge.msdk.click.utils.a.f24585a)) {
                    p0.b("BannerExpandDialog", str);
                    if (BannerExpandDialog.this.f26177h.size() > 1) {
                        com.mbridge.msdk.foundation.controller.c.m().d().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                        str = null;
                    }
                    if (BannerExpandDialog.this.f26178i != null) {
                        BannerExpandDialog.this.f26178i.a(true, str);
                    }
                }
            } catch (Throwable th) {
                p0.b("BannerExpandDialog", MRAIDPresenter.OPEN, th);
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
        public void unload() {
            close();
        }

        @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
        public void useCustomClose(boolean z3) {
            try {
                BannerExpandDialog.this.f26175f.setVisibility(z3 ? 4 : 0);
            } catch (Throwable th) {
                p0.b("BannerExpandDialog", "useCustomClose", th);
            }
        }
    }

    public BannerExpandDialog(Context context, Bundle bundle, com.mbridge.msdk.mbbanner.common.listener.a aVar) {
        super(context);
        this.f26170a = "BannerExpandDialog";
        this.j = new e();
        if (bundle != null) {
            this.f26171b = bundle.getString("url");
            this.f26172c = bundle.getBoolean("shouldUseCustomClose");
        }
        this.f26178i = aVar;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        b();
    }

    public void setCampaignList(String str, List<CampaignEx> list) {
        this.f26176g = str;
        this.f26177h = list;
    }

    private void b() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f26173d = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        WindVaneWebView windVaneWebView = new WindVaneWebView(getContext().getApplicationContext());
        this.f26174e = windVaneWebView;
        windVaneWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f26173d.addView(this.f26174e);
        TextView textView = new TextView(getContext());
        this.f26175f = textView;
        textView.setBackgroundColor(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
        layoutParams.gravity = 8388661;
        layoutParams.setMargins(30, 30, 30, 30);
        this.f26175f.setLayoutParams(layoutParams);
        this.f26175f.setVisibility(this.f26172c ? 4 : 0);
        this.f26175f.setOnClickListener(new a());
        BitmapDrawable bitmapDrawableA = com.mbridge.msdk.foundation.controller.c.m().a(this.f26176g, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL);
        if (bitmapDrawableA != null) {
            ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
            u0.a(imageView, bitmapDrawableA, this.f26173d.getResources().getDisplayMetrics());
            this.f26173d.addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        }
        this.f26173d.addView(this.f26175f);
        setContentView(this.f26173d);
        a();
        this.f26174e.setWebViewListener(new b());
        this.f26174e.setObject(this.j);
        this.f26174e.loadUrl(this.f26171b);
        List<CampaignEx> list = this.f26177h;
        if (list != null && list.size() > 0) {
            CampaignEx campaignEx = this.f26177h.get(0);
            if (campaignEx != null) {
                a1.a(this.f26174e, campaignEx.getLocalRequestId(), campaignEx.getLocalAllowTrackClick());
            }
            if (campaignEx != null && campaignEx.getPrivacyButtonTemplateVisibility() != 0) {
                MBAdChoice mBAdChoice = new MBAdChoice(com.mbridge.msdk.foundation.controller.c.m().d());
                mBAdChoice.setCampaign(campaignEx);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(N.a(12.0f), N.a(12.0f));
                layoutParams2.gravity = 85;
                layoutParams2.bottomMargin = layoutParams.topMargin;
                layoutParams2.rightMargin = layoutParams.rightMargin;
                mBAdChoice.setFeedbackDialogEventListener(new c());
                this.f26173d.addView(mBAdChoice, layoutParams2);
            }
        }
        setOnDismissListener(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            int i7 = com.mbridge.msdk.foundation.controller.c.m().d().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, i7 == 2 ? "landscape" : i7 == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN);
            jSONObject.put("locked", "true");
            float fN = l0.n(com.mbridge.msdk.foundation.controller.c.m().d());
            float fM = l0.m(com.mbridge.msdk.foundation.controller.c.m().d());
            HashMap mapV = l0.v(com.mbridge.msdk.foundation.controller.c.m().d());
            int iIntValue = ((Integer) mapV.get("width")).intValue();
            int iIntValue2 = ((Integer) mapV.get("height")).intValue();
            HashMap map = new HashMap();
            map.put("placementType", "Interstitial");
            map.put("state", "expanded");
            map.put("viewable", "true");
            map.put("currentAppOrientation", jSONObject);
            this.f26174e.getLocationInWindow(new int[2]);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b(this.f26174e, r0[0], r0[1], r11.getWidth(), this.f26174e.getHeight());
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.f26174e, r0[0], r0[1], r5.getWidth(), this.f26174e.getHeight());
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b(this.f26174e, fN, fM);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.f26174e, iIntValue, iIntValue2);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.f26174e, map);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.f26174e);
        } catch (Throwable th) {
            p0.b("BannerExpandDialog", "notifyMraid", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            getWindow().setAttributes(attributes);
            getWindow().getDecorView().setSystemUiVisibility(4615);
        }
    }
}
