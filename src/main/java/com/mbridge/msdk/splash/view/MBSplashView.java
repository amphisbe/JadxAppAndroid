package com.mbridge.msdk.splash.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.bytedance.vodsetting.FetcherListener;
import com.google.android.gms.ads.AdError;
import com.mbridge.msdk.dycreator.listener.DyCountDownListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.c0;
import com.mbridge.msdk.foundation.tools.e1;
import com.mbridge.msdk.foundation.tools.g;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MBSplashView extends RelativeLayout {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static String f27979u = "MBSplashView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MBSplashWebview f27981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.splash.view.a f27982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ViewGroup f27983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f27984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f27985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f27987h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f27988i;
    private boolean j;
    private ViewGroup k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f27989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f27990m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f27991n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RelativeLayout.LayoutParams f27992o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.mbridge.msdk.splash.signal.b f27993p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DyCountDownListener f27994q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f27995r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnTouchListener f27996s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f27997t;

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return !MBSplashView.this.f27995r;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27999a;

        public b(CampaignEx campaignEx) {
            this.f27999a = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBSplashView.this.b(this.f27999a);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                p0.a(MBSplashView.f27979u, "webviewshow");
                String string = "";
                try {
                    int[] iArr = new int[2];
                    MBSplashView.this.f27981b.getLocationOnScreen(iArr);
                    p0.b(MBSplashView.f27979u, "coordinate:" + iArr[0] + "--" + iArr[1]);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("startX", u0.b(com.mbridge.msdk.foundation.controller.c.m().d(), (float) iArr[0]));
                    jSONObject.put("startY", u0.b(com.mbridge.msdk.foundation.controller.c.m().d(), (float) iArr[1]));
                    string = jSONObject.toString();
                } catch (Throwable th) {
                    p0.b(MBSplashView.f27979u, th.getMessage(), th);
                }
                int[] iArr2 = new int[2];
                MBSplashView.this.f27981b.getLocationInWindow(iArr2);
                MBSplashView.transInfoForMraid(MBSplashView.this.f27981b, iArr2[0], iArr2[1], MBSplashView.this.f27981b.getWidth(), MBSplashView.this.f27981b.getHeight());
                f.a().a((WebView) MBSplashView.this.f27981b, "webviewshow", Base64.encodeToString(string.toString().getBytes(), 2));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public MBSplashView(Context context) {
        this(context, null);
    }

    public static void transInfoForMraid(WebView webView, int i7, int i9, int i10, int i11) {
        p0.b(f27979u, "transInfoForMraid");
        try {
            int i12 = com.mbridge.msdk.foundation.controller.c.m().d().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, i12 == 2 ? "landscape" : i12 == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN);
            jSONObject.put("locked", "true");
            float fN = l0.n(com.mbridge.msdk.foundation.controller.c.m().d());
            float fM = l0.m(com.mbridge.msdk.foundation.controller.c.m().d());
            HashMap mapV = l0.v(com.mbridge.msdk.foundation.controller.c.m().d());
            int iIntValue = ((Integer) mapV.get("width")).intValue();
            int iIntValue2 = ((Integer) mapV.get("height")).intValue();
            HashMap map = new HashMap();
            map.put("placementType", "Interstitial");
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
            p0.b(f27979u, "transInfoForMraid", th);
        }
    }

    public void changeCloseBtnState(int i7) {
        View view = this.f27984e;
        if (view != null) {
            if (i7 == 2) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    public void clearResState() {
        this.j = false;
        this.f27988i = false;
        this.f27987h = false;
    }

    public void destroy() {
        removeAllViews();
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        MBSplashWebview mBSplashWebview = this.f27981b;
        if (mBSplashWebview == null || mBSplashWebview.isDestoryed()) {
            return;
        }
        this.f27981b.finishAdSession();
        com.mbridge.msdk.splash.signal.c.a(this.f27981b, "onSystemDestory", "");
        this.f27981b.release();
        this.f27981b = null;
    }

    public View.OnTouchListener getAllowClickSplashTouchListener() {
        return this.f27996s;
    }

    public View getCloseView() {
        return this.f27984e;
    }

    public ViewGroup getDevContainer() {
        return this.k;
    }

    public View getIconVg() {
        return this.f27985f;
    }

    public View getSplashNativeView() {
        return this.f27989l;
    }

    public com.mbridge.msdk.splash.signal.b getSplashSignalCommunicationImpl() {
        return this.f27993p;
    }

    public MBSplashWebview getSplashWebview() {
        return this.f27981b;
    }

    public boolean isAttach() {
        return this.f27991n;
    }

    public boolean isDynamicView() {
        return this.f27990m;
    }

    public boolean isH5Ready() {
        return this.f27987h;
    }

    public boolean isImageReady() {
        return this.j;
    }

    public boolean isVideoReady() {
        return this.f27988i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f27991n = true;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        b();
    }

    public void onPause() {
        View view = this.f27989l;
        if (view == null || !(view instanceof MBSplashNativeView)) {
            return;
        }
        ((MBSplashNativeView) view).setIsPause(true);
    }

    public void onResume() {
        View view = this.f27989l;
        if (view == null || !(view instanceof MBSplashNativeView)) {
            return;
        }
        ((MBSplashNativeView) view).setIsPause(false);
    }

    public void resetLoadState() {
        this.f27988i = false;
        this.f27987h = false;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setAllowClickSplash(boolean z3) {
        this.f27995r = z3;
        setOnTouchListener(this.f27996s);
    }

    public void setCloseView(View view) {
        this.f27984e = view;
        if (view != null) {
            view.setContentDescription("closeButton");
        }
    }

    public void setDevContainer(ViewGroup viewGroup) {
        this.k = viewGroup;
    }

    public void setDyCountDownListener(DyCountDownListener dyCountDownListener) {
        this.f27994q = dyCountDownListener;
    }

    public void setDynamicView(boolean z3) {
        this.f27990m = z3;
    }

    public void setH5Ready(boolean z3) {
        this.f27987h = z3;
    }

    public void setIconVg(View view, RelativeLayout.LayoutParams layoutParams) {
        this.f27985f = view;
        this.f27992o = layoutParams;
    }

    public void setImageReady(boolean z3) {
        this.j = z3;
    }

    public void setNotchPadding(int i7, int i9, int i10, int i11) {
        View view = this.f27989l;
        if (view != null && (view instanceof MBSplashNativeView)) {
            ((MBSplashNativeView) view).setNotchPadding(i7, i9, i10, i11);
        }
        if (this.f27981b != null) {
            f.a().a((WebView) this.f27981b, "oncutoutfetched", Base64.encodeToString(c0.a(FetcherListener.ErrorOverRetryTimesCode, i7, i9, i10, i11).getBytes(), 0));
        }
    }

    public void setSplashNativeView(View view) {
        if (view != null) {
            this.f27989l = view;
        }
    }

    public void setSplashSignalCommunicationImpl(com.mbridge.msdk.splash.signal.b bVar) {
        this.f27993p = bVar;
        MBSplashWebview mBSplashWebview = this.f27981b;
        if (mBSplashWebview != null) {
            mBSplashWebview.setObject(bVar);
        }
    }

    public void setSplashWebView() {
        if (this.f27981b == null) {
            try {
                MBSplashWebview mBSplashWebview = new MBSplashWebview(getContext());
                this.f27981b = mBSplashWebview;
                com.mbridge.msdk.splash.signal.b bVar = this.f27993p;
                if (bVar != null) {
                    mBSplashWebview.setObject(bVar);
                }
                com.mbridge.msdk.splash.view.a aVar = this.f27982c;
                if (aVar != null) {
                    this.f27981b.setWebViewClient(aVar);
                    return;
                }
                com.mbridge.msdk.splash.view.a aVar2 = new com.mbridge.msdk.splash.view.a();
                this.f27982c = aVar2;
                this.f27981b.setWebViewClient(aVar2);
            } catch (Throwable th) {
                p0.b(f27979u, th.getMessage());
            }
        }
    }

    public void setVideoReady(boolean z3) {
        this.f27988i = z3;
    }

    public void show(CampaignEx campaignEx) {
        ViewGroup viewGroup;
        if (this.f27993p != null && (viewGroup = this.k) != null && (viewGroup.getContext() instanceof Activity)) {
            this.f27993p.a(this.k.getContext());
            com.mbridge.msdk.splash.view.a aVar = this.f27982c;
            if (aVar != null) {
                aVar.a(this.f27993p.a());
            }
        }
        a(campaignEx);
        clearResState();
    }

    public void updateCountdown(int i7) {
        DyCountDownListener dyCountDownListener;
        View view;
        if (this.f27981b != null && !this.f27990m) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("countdown", i7);
                f.a().a((WebView) this.f27981b, "updateCountdown", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        if (this.f27990m && (view = this.f27989l) != null && (view instanceof MBSplashNativeView)) {
            ((MBSplashNativeView) view).updateCountDown(i7);
        }
        if (!this.f27990m || (dyCountDownListener = this.f27994q) == null) {
            return;
        }
        dyCountDownListener.getCountDownValue(i7);
    }

    public MBSplashView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void b() {
        setBackgroundColor(0);
        this.f27980a = getResources().getConfiguration().orientation;
    }

    public MBSplashView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f27995r = true;
        this.f27996s = new a();
        this.f27997t = true;
        b();
    }

    private void a(CampaignEx campaignEx) {
        View view;
        View view2;
        View view3;
        this.f27997t = true;
        if (this.f27985f == null) {
            if (this.f27990m && (view3 = this.f27989l) != null) {
                if (view3.getParent() != null) {
                    e1.a(this.f27989l);
                }
                addView(this.f27989l, new ViewGroup.LayoutParams(-1, -1));
            } else {
                MBSplashWebview mBSplashWebview = this.f27981b;
                if (mBSplashWebview != null && mBSplashWebview.getParent() == null) {
                    addView(this.f27981b, new ViewGroup.LayoutParams(-1, -1));
                }
                b(campaignEx);
            }
        } else {
            if (this.f27983d == null) {
                RelativeLayout relativeLayout = new RelativeLayout(getContext());
                this.f27983d = relativeLayout;
                relativeLayout.setId(2147482647);
            }
            if (this.f27980a == 2) {
                this.f27986g = u0.g(getContext());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(0, this.f27983d.getId());
                if (this.f27990m && (view2 = this.f27989l) != null) {
                    if (view2.getParent() != null) {
                        e1.a(this.f27989l);
                    }
                    addView(this.f27989l, layoutParams);
                } else {
                    MBSplashWebview mBSplashWebview2 = this.f27981b;
                    if (mBSplashWebview2 != null && mBSplashWebview2.getParent() == null) {
                        addView(this.f27981b, layoutParams);
                    }
                    b(campaignEx);
                }
                ViewGroup viewGroup = this.f27983d;
                if (viewGroup != null && viewGroup.getParent() == null) {
                    int i7 = this.f27992o.width;
                    e1.a(this.f27985f);
                    int i9 = this.f27986g / 4;
                    if (i7 > i9) {
                        this.f27983d.addView(this.f27985f, i9, -1);
                        i7 = i9;
                    } else {
                        this.f27983d.addView(this.f27985f, i7, -1);
                    }
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i7, -1);
                    layoutParams2.addRule(11);
                    layoutParams2.addRule(13);
                    addView(this.f27983d, layoutParams2);
                }
            } else {
                this.f27986g = u0.f(getContext());
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams3.addRule(2, this.f27983d.getId());
                if (this.f27990m && (view = this.f27989l) != null) {
                    if (view.getParent() != null) {
                        e1.a(this.f27989l);
                    }
                    addView(this.f27989l, layoutParams3);
                } else {
                    MBSplashWebview mBSplashWebview3 = this.f27981b;
                    if (mBSplashWebview3 != null && mBSplashWebview3.getParent() == null) {
                        addView(this.f27981b, layoutParams3);
                    }
                    b(campaignEx);
                }
                ViewGroup viewGroup2 = this.f27983d;
                if (viewGroup2 != null && viewGroup2.getParent() == null) {
                    int i10 = this.f27992o.height;
                    int i11 = this.f27986g / 4;
                    if (i10 > i11) {
                        i10 = i11;
                    }
                    e1.a(this.f27985f);
                    this.f27983d.addView(this.f27985f, -1, i10);
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, i10);
                    layoutParams4.addRule(12);
                    addView(this.f27983d, layoutParams4);
                }
            }
        }
        View view4 = this.f27984e;
        if (view4 != null) {
            if (view4.getParent() == null) {
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(u0.a(getContext(), 100.0f), u0.a(getContext(), 30.0f));
                layoutParams5.addRule(10);
                layoutParams5.addRule(11);
                layoutParams5.rightMargin = u0.a(getContext(), 10.0f);
                layoutParams5.topMargin = u0.a(getContext(), 10.0f);
                addView(this.f27984e, layoutParams5);
                return;
            }
            bringChildToFront(this.f27984e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(CampaignEx campaignEx) {
        MBSplashWebview mBSplashWebview = this.f27981b;
        if (mBSplashWebview != null) {
            if (!(campaignEx != null ? g.b(campaignEx, null, mBSplashWebview, campaignEx.getImpReportType()) : true)) {
                if (this.f27997t) {
                    this.f27997t = false;
                    this.f27981b.postDelayed(new b(campaignEx), 200L);
                    return;
                }
                return;
            }
            this.f27981b.setObject(this.f27993p);
            this.f27981b.post(new c());
        }
    }
}
