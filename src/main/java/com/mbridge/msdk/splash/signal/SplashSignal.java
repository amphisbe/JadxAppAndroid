package com.mbridge.msdk.splash.signal;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbsignalcommon.windvane.AbsFeedBackForH5;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SplashSignal extends AbsFeedBackForH5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f27877h = "SplashSignal";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f27878i = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f27879g;

    public void getFileInfo(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            c.a(obj, new JSONObject(str));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void handlerH5Exception(Object obj, String str) {
        if (obj != null) {
            try {
                WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f26708b;
                if (windVaneWebView == null || windVaneWebView.getWebViewListener() == null) {
                    return;
                }
                windVaneWebView.getWebViewListener().a(windVaneWebView, 0, str.toString(), windVaneWebView.getUrl());
            } catch (Throwable th) {
                p0.b(f27877h, "handlerH5Exception", th);
            }
        }
    }

    public void increaseOfferFrequence(Object obj, String str) {
        try {
            c.b(obj, new JSONObject(str));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void init(Object obj, String str) {
        N.B(MobileAdsBridgeBase.initializeMethodName, str, f27877h);
        b bVar = this.f27879g;
        if (bVar != null) {
            bVar.init(obj, str);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.g
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        super.initialize(context, windVaneWebView);
        try {
            if (windVaneWebView.getObject() == null || !(windVaneWebView.getObject() instanceof b)) {
                return;
            }
            this.f27879g = (b) windVaneWebView.getObject();
        } catch (Throwable th) {
            p0.b(f27877h, MobileAdsBridgeBase.initializeMethodName, th);
        }
    }

    public void install(Object obj, String str) {
        b bVar = this.f27879g;
        if (bVar != null) {
            bVar.install(obj, str);
        }
    }

    public void onSignalCommunication(Object obj, String str) {
        try {
            p0.b(f27877h, "onSignalCommunication");
            b bVar = this.f27879g;
            if (bVar != null) {
                bVar.c(obj, str);
            }
        } catch (Throwable th) {
            p0.b(f27877h, "onSignalCommunication", th);
        }
    }

    public void openURL(Object obj, String str) {
        N.B("openURL", str, f27877h);
        b bVar = this.f27879g;
        if (bVar != null) {
            bVar.openURL(obj, str);
        }
    }

    public void pauseCountDown(Object obj, String str) {
        try {
            p0.b(f27877h, "pauseCountDown");
            b bVar = this.f27879g;
            if (bVar != null) {
                bVar.e(obj, str);
            }
        } catch (Throwable th) {
            p0.b(f27877h, "pauseCountDown", th);
        }
    }

    public void readyStatus(Object obj, String str) {
        if (obj != null) {
            try {
                int iOptInt = new JSONObject(str).optInt("isReady", 1);
                WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f26708b;
                if (windVaneWebView == null || windVaneWebView.getWebViewListener() == null) {
                    return;
                }
                windVaneWebView.getWebViewListener().a(windVaneWebView, iOptInt);
            } catch (Throwable th) {
                p0.b(f27877h, "readyStatus", th);
            }
        }
    }

    public void reportUrls(Object obj, String str) {
        try {
            p0.b(f27877h, "reportUrls");
            b bVar = this.f27879g;
            if (bVar != null) {
                bVar.reportUrls(obj, str);
            }
        } catch (Throwable th) {
            p0.b(f27877h, "reportUrls", th);
        }
    }

    public void resetCountdown(Object obj, String str) {
        N.B("resetCountdown", str, f27877h);
        b bVar = this.f27879g;
        if (bVar != null) {
            bVar.a(obj, str);
        }
    }

    public void resumeCountDown(Object obj, String str) {
        try {
            p0.b(f27877h, "resumeCountDown");
            b bVar = this.f27879g;
            if (bVar != null) {
                bVar.f(obj, str);
            }
        } catch (Throwable th) {
            p0.b(f27877h, "resumeCountDown", th);
        }
    }

    public void sendImpressions(Object obj, String str) {
        try {
            p0.b(f27877h, "sendImpressions");
            b bVar = this.f27879g;
            if (bVar != null) {
                bVar.d(obj, str);
            }
        } catch (Throwable th) {
            p0.b(f27877h, "sendImpressions", th);
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        N.B("toggleCloseBtn", str, f27877h);
        b bVar = this.f27879g;
        if (bVar != null) {
            bVar.toggleCloseBtn(obj, str);
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        N.B("triggerCloseBtn", str, f27877h);
        b bVar = this.f27879g;
        if (bVar != null) {
            bVar.triggerCloseBtn(obj, str);
        }
    }
}
