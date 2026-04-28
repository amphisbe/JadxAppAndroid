package com.mbridge.msdk.advanced.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.N;
import com.google.android.gms.ads.AdError;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.widget.MBAdChoice;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MBNativeAdvancedView extends RelativeLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f24396i = "MBAdvancedNativeView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MBNativeAdvancedWebview f24397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f24398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    MBAdChoice f24402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.advanced.signal.b f24403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f24404h;

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                p0.a(MBNativeAdvancedView.f24396i, "webviewshow");
                String string = "";
                try {
                    int[] iArr = new int[2];
                    MBNativeAdvancedView.this.f24397a.getLocationOnScreen(iArr);
                    p0.b(MBNativeAdvancedView.f24396i, "coordinate:" + iArr[0] + "--" + iArr[1]);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("startX", u0.b(c.m().d(), (float) iArr[0]));
                    jSONObject.put("startY", u0.b(c.m().d(), (float) iArr[1]));
                    string = jSONObject.toString();
                } catch (Throwable th) {
                    p0.b(MBNativeAdvancedView.f24396i, th.getMessage(), th);
                }
                f.a().a((WebView) MBNativeAdvancedView.this.f24397a, "webviewshow", Base64.encodeToString(string.toString().getBytes(), 2));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public MBNativeAdvancedView(Context context) {
        this(context, null);
    }

    private void b() {
        MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f24397a;
        if (mBNativeAdvancedWebview != null && mBNativeAdvancedWebview.getParent() == null) {
            addView(this.f24397a, new ViewGroup.LayoutParams(-1, -1));
        }
        c();
        View view = this.f24398b;
        if (view != null) {
            if (view.getParent() == null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(u0.a(getContext(), 28.0f), u0.a(getContext(), 16.0f));
                layoutParams.addRule(10);
                layoutParams.addRule(11);
                layoutParams.rightMargin = u0.a(getContext(), 2.0f);
                layoutParams.topMargin = u0.a(getContext(), 2.0f);
                addView(this.f24398b, layoutParams);
            } else {
                bringChildToFront(this.f24398b);
            }
        }
        if (this.f24402f == null) {
            MBAdChoice mBAdChoice = new MBAdChoice(getContext());
            this.f24402f = mBAdChoice;
            mBAdChoice.setFeedbackDialogEventListener(new a());
        }
    }

    private void c() {
        int[] iArr = new int[2];
        this.f24397a.getLocationInWindow(iArr);
        MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f24397a;
        transInfoForMraid(mBNativeAdvancedWebview, iArr[0], iArr[1], mBNativeAdvancedWebview.getWidth(), this.f24397a.getHeight());
        MBNativeAdvancedWebview mBNativeAdvancedWebview2 = this.f24397a;
        if (mBNativeAdvancedWebview2 != null) {
            mBNativeAdvancedWebview2.setObject(this.f24403g);
            this.f24397a.post(new b());
        }
    }

    public static void transInfoForMraid(WebView webView, int i7, int i9, int i10, int i11) {
        p0.b(f24396i, "transInfoForMraid");
        try {
            int i12 = c.m().d().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, i12 == 2 ? "landscape" : i12 == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN);
            jSONObject.put("locked", "true");
            float fN = l0.n(c.m().d());
            float fM = l0.m(c.m().d());
            HashMap mapV = l0.v(c.m().d());
            int iIntValue = ((Integer) mapV.get("width")).intValue();
            int iIntValue2 = ((Integer) mapV.get("height")).intValue();
            HashMap map = new HashMap();
            map.put("placementType", "inline");
            map.put("state", DataLoaderHelper.PRELOAD_DEFAULT_SCENE);
            map.put("viewable", "true");
            map.put("currentAppOrientation", jSONObject);
            float f5 = i7;
            float f10 = i9;
            float f11 = i10;
            float f12 = i11;
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b(webView, f5, f10, f11, f12);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(webView, f5, f10, f11, f12);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b(webView, fN, fM);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(webView, iIntValue, iIntValue2);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(webView, map);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(webView);
        } catch (Throwable th) {
            p0.b(f24396i, "transInfoForMraid", th);
        }
    }

    public void changeCloseBtnState(int i7) {
        View view = this.f24398b;
        if (view != null) {
            if (i7 == 2) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    public void clearResState() {
        this.f24401e = false;
        this.f24400d = false;
        this.f24399c = false;
    }

    public void clearResStateAndRemoveClose() {
        clearResState();
        View view = this.f24398b;
        if (view != null && view.getParent() != null) {
            removeView(this.f24398b);
        }
        MBAdChoice mBAdChoice = this.f24402f;
        if (mBAdChoice == null || mBAdChoice.getParent() == null) {
            return;
        }
        removeView(this.f24402f);
    }

    public void destroy() {
        removeAllViews();
        MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f24397a;
        if (mBNativeAdvancedWebview != null && !mBNativeAdvancedWebview.isDestoryed()) {
            this.f24397a.release();
            com.mbridge.msdk.advanced.signal.a.a(this.f24397a, "onSystemDestory", "");
        }
        if (this.f24404h != null) {
            this.f24404h = null;
        }
    }

    public com.mbridge.msdk.advanced.signal.b getAdvancedNativeSignalCommunicationImpl() {
        return this.f24403g;
    }

    public MBNativeAdvancedWebview getAdvancedNativeWebview() {
        return this.f24397a;
    }

    public View getCloseView() {
        return this.f24398b;
    }

    public boolean isEndCardReady() {
        return this.f24401e;
    }

    public boolean isH5Ready() {
        return this.f24399c;
    }

    public boolean isVideoReady() {
        return this.f24400d;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void resetLoadState() {
        this.f24401e = false;
        this.f24400d = false;
        this.f24399c = false;
    }

    public void setAdChoiceCampaign(CampaignEx campaignEx) {
        MBAdChoice mBAdChoice = this.f24402f;
        if (mBAdChoice != null) {
            mBAdChoice.setCampaign(campaignEx);
            if (this.f24402f.getParent() != null) {
                bringChildToFront(this.f24402f);
                return;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(N.a(6.0f), N.a(6.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(12);
            addView(this.f24402f, layoutParams);
        }
    }

    public void setAdvancedNativeSignalCommunicationImpl(com.mbridge.msdk.advanced.signal.b bVar) {
        this.f24403g = bVar;
        MBNativeAdvancedWebview mBNativeAdvancedWebview = this.f24397a;
        if (mBNativeAdvancedWebview != null) {
            mBNativeAdvancedWebview.setObject(bVar);
        }
    }

    public void setAdvancedNativeWebview(MBNativeAdvancedWebview mBNativeAdvancedWebview) {
        this.f24397a = mBNativeAdvancedWebview;
        com.mbridge.msdk.advanced.signal.b bVar = this.f24403g;
        if (bVar != null) {
            mBNativeAdvancedWebview.setObject(bVar);
        }
    }

    public void setCloseView(View view) {
        this.f24398b = view;
        if (view != null) {
            view.setContentDescription("closeButton");
        }
    }

    public void setEndCardReady(boolean z3) {
        this.f24401e = z3;
    }

    public void setH5Ready(boolean z3) {
        this.f24399c = z3;
    }

    public void setVideoReady(boolean z3) {
        this.f24400d = z3;
    }

    public void show() {
        b();
        clearResState();
    }

    public MBNativeAdvancedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBNativeAdvancedView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24404h = context;
    }

    public class a implements com.mbridge.msdk.foundation.feedback.a {
        public a() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b(MBNativeAdvancedView.f24396i, th.getMessage(), th);
                string = "";
            }
            f.a().a((WebView) MBNativeAdvancedView.this.getAdvancedNativeWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b(MBNativeAdvancedView.f24396i, th.getMessage(), th);
                string = "";
            }
            f.a().a((WebView) MBNativeAdvancedView.this.getAdvancedNativeWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b(MBNativeAdvancedView.f24396i, th.getMessage(), th);
                string = "";
            }
            f.a().a((WebView) MBNativeAdvancedView.this.getAdvancedNativeWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }
    }
}
