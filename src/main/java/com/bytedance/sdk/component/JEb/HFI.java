package com.bytedance.sdk.component.JEb;

import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.bytedance.sdk.component.JEb.ZAy;
import com.bytedance.sdk.component.utils.ycf;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.vungle.ads.internal.model.AdPayload;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends FrameLayout {
    private static JXf DZJ;
    private float CjQ;
    private AtomicBoolean Dvk;
    private View GEA;
    private JSONObject HFI;
    private float JEb;
    public int JXf;
    private ZAy.InterfaceC0075ZAy NJ;
    private long NK;
    private AtomicBoolean OB;
    private long QgL;
    private ed RMZ;
    private AtomicBoolean SEt;
    private boolean TH;
    private boolean VN;
    private float Vgq;
    private List<String> YF;
    public int ZAy;
    private float Ztl;
    private long bE;
    private com.bytedance.sdk.component.JEb.pc blP;
    private volatile WebView bzE;
    private long cMH;
    public int ed;
    private ycf gp;
    private boolean hjQ;
    private int lU;
    private boolean lw;
    private AttributeSet ms;
    private boolean nZD;
    private pc pOH;
    private long par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.JEb.ed.ZAy f18141pc;
    private boolean qQ;
    private Context uBq;
    private float uH;
    private com.bytedance.sdk.component.JEb.ZAy uLe;
    private boolean ycf;
    private String ys;
    private WebViewClient zJF;

    public interface JXf {
        WebView createWebView(Context context, AttributeSet attributeSet, int i7);
    }

    public static class ZAy extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(final WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (webView == null) {
                return true;
            }
            webView.post(new Runnable() { // from class: com.bytedance.sdk.component.JEb.HFI.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ViewGroup viewGroup = (ViewGroup) webView.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(webView);
                        }
                        webView.destroy();
                    } catch (Exception unused) {
                    }
                }
            });
            return true;
        }
    }

    public interface ed {
    }

    public interface pc {
    }

    public HFI(Context context) {
        this(ZAy(context), false);
    }

    private static void JXf(Context context) {
    }

    private void VN() {
        try {
            WebSettings settings = this.bzE.getSettings();
            if (settings != null) {
                settings.setSavePassword(false);
            }
        } catch (Throwable unused) {
        }
    }

    private static Context ZAy(Context context) {
        return context;
    }

    private void blP() {
        if (this.bzE == null) {
            return;
        }
        try {
            this.bzE.removeJavascriptInterface("searchBoxJavaBridge_");
            this.bzE.removeJavascriptInterface("accessibility");
            this.bzE.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable unused) {
        }
    }

    private void nZD() {
        if (this.gp == null) {
            this.OB.set(false);
            this.gp = new ycf(getContext());
        }
        new Object() { // from class: com.bytedance.sdk.component.JEb.HFI.1
        };
        this.OB.set(true);
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            WebView.setDataDirectorySuffix(str);
        }
    }

    public static void setWebViewProvider(JXf jXf) {
        DZJ = jXf;
    }

    public void CjQ() {
        try {
            this.bzE.reload();
        } catch (Throwable unused) {
        }
    }

    public void GEA() {
        if (this.bzE == null) {
            return;
        }
        try {
            this.bzE.onPause();
        } catch (Throwable unused) {
        }
    }

    public void HFI() {
        if (this.bzE != null) {
            removeAllViews();
            setBackground(null);
            try {
                this.bzE.setId(520093704);
            } catch (Throwable unused) {
            }
            addView(this.bzE, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public boolean JEb() {
        if (this.bzE == null) {
            return false;
        }
        try {
            return this.bzE.canGoBack();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void NJ() {
        if (this.bzE == null) {
            return;
        }
        try {
            this.bzE.destroy();
        } catch (Throwable unused) {
        }
    }

    public void QgL() {
        try {
            this.bzE.goForward();
        } catch (Throwable unused) {
        }
    }

    public void TH() {
        if (this.bzE != null) {
            this.bzE.onResume();
        }
    }

    public void YF() {
        try {
            this.bzE.pauseTimers();
        } catch (Throwable unused) {
        }
    }

    public void a_(String str) {
        try {
            setJavaScriptEnabled(str);
            this.bzE.loadUrl(str);
        } catch (Throwable unused) {
        }
    }

    public void b_(String str) {
        try {
            this.bzE.removeJavascriptInterface(str);
        } catch (Throwable unused) {
        }
    }

    public void bzE() {
        try {
            this.bzE.clearHistory();
        } catch (Throwable unused) {
        }
    }

    public void cMH() {
        try {
            this.bzE.goBack();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.bzE == null) {
            return;
        }
        try {
            this.bzE.computeScroll();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean ed() {
        return this.nZD;
    }

    public View getArbitrageLoadingView() {
        return this.GEA;
    }

    public int getContentHeight() {
        if (this.bzE == null) {
            return 0;
        }
        try {
            return this.bzE.getContentHeight();
        } catch (Throwable unused) {
            return 1;
        }
    }

    public long getLandingPageClickBegin() {
        return this.NK;
    }

    public long getLandingPageClickEnd() {
        return this.bE;
    }

    public com.bytedance.sdk.component.JEb.ed.ZAy getMaterialMeta() {
        return this.f18141pc;
    }

    public String getOriginalUrl() {
        String url;
        if (this.bzE == null) {
            return null;
        }
        try {
            String originalUrl = this.bzE.getOriginalUrl();
            return (originalUrl == null || !originalUrl.startsWith("data:text/html") || (url = this.bzE.getUrl()) == null) ? originalUrl : url.startsWith(AdPayload.FILE_SCHEME) ? url : originalUrl;
        } catch (Throwable unused) {
            return null;
        }
    }

    public int getProgress() {
        if (this.bzE == null) {
            return 0;
        }
        try {
            return this.bzE.getProgress();
        } catch (Throwable unused) {
            return 100;
        }
    }

    public String getUrl() {
        if (this.bzE == null) {
            return null;
        }
        try {
            return this.bzE.getUrl();
        } catch (Throwable unused) {
            return null;
        }
    }

    public String getUserAgentString() {
        if (this.bzE == null) {
            return "";
        }
        try {
            return this.bzE.getSettings().getUserAgentString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public WebView getWebView() {
        return this.bzE;
    }

    public WebViewClient getWebViewClient() {
        return this.zJF;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public boolean l_() {
        return this.VN;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.SEt.set(true);
        if (!this.Dvk.get() || this.OB.get()) {
            return;
        }
        nZD();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.SEt.set(false);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent viewParentZAy;
        try {
            ZAy(motionEvent);
            boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if ((motionEvent.getActionMasked() == 2 || motionEvent.getActionMasked() == 0) && this.TH && (viewParentZAy = ZAy(this)) != null) {
                viewParentZAy.requestDisallowInterceptTouchEvent(true);
            }
            return zOnInterceptTouchEvent;
        } catch (Throwable unused) {
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
    }

    public boolean par() {
        if (this.bzE == null) {
            return false;
        }
        try {
            return this.bzE.canGoForward();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean pc() {
        return this.hjQ;
    }

    public void qQ() {
        try {
            this.bzE.stopLoading();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        try {
            this.bzE.removeAllViews();
        } catch (Throwable unused) {
        }
    }

    public void setAllowFileAccess(boolean z3) {
        try {
            this.bzE.getSettings().setAllowFileAccess(z3);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setAlpha(float f5) {
        try {
            super.setAlpha(f5);
            this.bzE.setAlpha(f5);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        try {
            this.bzE.setBackgroundColor(i7);
        } catch (Throwable unused) {
        }
    }

    public void setBuiltInZoomControls(boolean z3) {
        try {
            this.bzE.getSettings().setBuiltInZoomControls(z3);
        } catch (Throwable unused) {
        }
    }

    public void setCacheMode(int i7) {
        try {
            this.bzE.getSettings().setCacheMode(i7);
        } catch (Throwable unused) {
        }
    }

    public void setCalculationMethod(int i7) {
        this.lU = i7;
    }

    public void setDatabaseEnabled(boolean z3) {
        try {
            this.bzE.getSettings().setDatabaseEnabled(z3);
        } catch (Throwable unused) {
        }
    }

    public void setDeepShakeValue(float f5) {
        this.uH = f5;
    }

    public void setDefaultFontSize(int i7) {
        try {
            this.bzE.getSettings().setDefaultFontSize(i7);
        } catch (Throwable unused) {
        }
    }

    public void setDefaultTextEncodingName(String str) {
        try {
            this.bzE.getSettings().setDefaultTextEncodingName(str);
        } catch (Throwable unused) {
        }
    }

    public void setDisplayZoomControls(boolean z3) {
        try {
            this.bzE.getSettings().setDisplayZoomControls(z3);
        } catch (Throwable unused) {
        }
    }

    public void setDomStorageEnabled(boolean z3) {
        try {
            this.bzE.getSettings().setDomStorageEnabled(z3);
        } catch (Throwable unused) {
        }
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            this.bzE.setDownloadListener(downloadListener);
        } catch (Throwable unused) {
        }
    }

    public void setIsPreventTouchEvent(boolean z3) {
        this.TH = z3;
    }

    public void setJavaScriptCanOpenWindowsAutomatically(boolean z3) {
        try {
            this.bzE.getSettings().setJavaScriptCanOpenWindowsAutomatically(z3);
        } catch (Throwable unused) {
        }
    }

    public void setJavaScriptEnabled(boolean z3) {
        try {
            this.bzE.getSettings().setJavaScriptEnabled(z3);
        } catch (Throwable unused) {
        }
    }

    public void setLandingPage(boolean z3) {
        this.qQ = z3;
    }

    public void setLandingPageClickBegin(long j) {
        this.NK = j;
    }

    public void setLandingPageClickEnd(long j) {
        this.bE = j;
    }

    @Override // android.view.View
    public void setLayerType(int i7, Paint paint) {
        try {
            this.bzE.setLayerType(i7, paint);
        } catch (Throwable unused) {
        }
    }

    public void setLayoutAlgorithm(WebSettings.LayoutAlgorithm layoutAlgorithm) {
        try {
            this.bzE.getSettings().setLayoutAlgorithm(layoutAlgorithm);
        } catch (Throwable unused) {
        }
    }

    public void setLoadWithOverviewMode(boolean z3) {
        try {
            this.bzE.getSettings().setLoadWithOverviewMode(z3);
        } catch (Throwable unused) {
        }
    }

    public void setLpPreRender(boolean z3) {
        this.VN = z3;
    }

    public void setMaterialMeta(com.bytedance.sdk.component.JEb.ed.ZAy zAy) {
        this.f18141pc = zAy;
    }

    public void setMixedContentMode(int i7) {
        try {
            this.bzE.getSettings().setMixedContentMode(i7);
        } catch (Throwable unused) {
        }
    }

    public void setNetworkAvailable(boolean z3) {
        try {
            this.bzE.setNetworkAvailable(z3);
        } catch (Throwable unused) {
        }
    }

    public void setOnShakeListener(ed edVar) {
        this.RMZ = edVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i7) {
        try {
            this.bzE.setOverScrollMode(i7);
            super.setOverScrollMode(i7);
        } catch (Throwable unused) {
        }
    }

    public void setPreError(boolean z3) {
        this.ycf = z3;
    }

    public void setPreFinish(boolean z3) {
        this.lw = z3;
    }

    public void setPreProgressHundred(boolean z3) {
        this.hjQ = z3;
    }

    public void setPreStart(boolean z3) {
        this.nZD = z3;
    }

    public void setRecycler(boolean z3) {
        if (this.bzE == null || !(this.bzE instanceof ys)) {
            return;
        }
        ((ys) this.bzE).setRecycler(z3);
    }

    public void setShakeValue(float f5) {
        this.Vgq = f5;
    }

    public void setSupportZoom(boolean z3) {
        try {
            this.bzE.getSettings().setSupportZoom(z3);
        } catch (Throwable unused) {
        }
    }

    public void setTag(String str) {
        this.ys = str;
        com.bytedance.sdk.component.JEb.ZAy zAy = this.uLe;
        if (zAy != null) {
            zAy.ZAy(str);
        }
        com.bytedance.sdk.component.JEb.pc pcVar = this.blP;
        if (pcVar != null) {
            pcVar.ZAy(str);
        }
    }

    public void setTouchStateListener(pc pcVar) {
        this.pOH = pcVar;
    }

    public void setUseWideViewPort(boolean z3) {
        try {
            this.bzE.getSettings().setUseWideViewPort(z3);
        } catch (Throwable unused) {
        }
    }

    public void setUserAgentString(String str) {
        try {
            this.bzE.getSettings().setUserAgentString(str);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        try {
            super.setVisibility(i7);
            this.bzE.setVisibility(i7);
        } catch (Throwable unused) {
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            this.bzE.setWebChromeClient(webChromeClient);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            if (webViewClient instanceof pc) {
                setTouchStateListener((pc) webViewClient);
            } else {
                setTouchStateListener(null);
            }
            if (webViewClient == 0) {
                webViewClient = new ZAy();
            }
            this.zJF = webViewClient;
            this.bzE.setWebViewClient(new qQ(this.NJ, webViewClient, this.YF));
        } catch (Throwable unused) {
        }
    }

    public void setWriggleValue(float f5) {
        this.Ztl = f5;
    }

    public void uLe() {
        try {
            this.bzE.clearView();
        } catch (Throwable unused) {
        }
    }

    public void ys() {
        try {
            this.bzE = ZAy(this.ms, 0);
            HFI();
            ed(ZAy(this.uBq));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public HFI(Context context, boolean z3) {
        super(ZAy(context));
        this.CjQ = 0.0f;
        this.JEb = 0.0f;
        this.cMH = 0L;
        this.par = 0L;
        this.QgL = 0L;
        this.TH = false;
        this.Vgq = 20.0f;
        this.Ztl = 50.0f;
        this.SEt = new AtomicBoolean();
        this.Dvk = new AtomicBoolean();
        this.OB = new AtomicBoolean();
        this.uBq = context;
        if (z3) {
            return;
        }
        try {
            this.bzE = ZAy((AttributeSet) null, 0);
            HFI();
        } catch (Throwable unused) {
        }
        ed(ZAy(context));
    }

    private void ed(Context context) {
        JXf(context);
        VN();
        blP();
    }

    private void setJavaScriptEnabled(String str) {
        WebSettings settings;
        try {
            if (TextUtils.isEmpty(str) || (settings = this.bzE.getSettings()) == null) {
                return;
            }
            if (Uri.parse(str).getScheme().equalsIgnoreCase("file")) {
                settings.setJavaScriptEnabled(false);
            } else {
                settings.setJavaScriptEnabled(true);
            }
        } catch (Throwable unused) {
        }
    }

    public boolean JXf() {
        return this.lw;
    }

    public void ZAy(boolean z3, int i7, int i9, List<Integer> list, int i10, List<String> list2) {
        if (z3 && this.bzE != null && (this.bzE instanceof ys)) {
            this.uLe = new com.bytedance.sdk.component.JEb.ZAy(this.uBq, i7, i9, list, i10);
            this.YF = list2;
            if (!TextUtils.isEmpty(this.ys)) {
                this.uLe.ZAy(this.ys);
            }
            ((ys) this.bzE).setTouchListenerProxy(this.uLe);
            this.NJ = this.uLe.ZAy();
        }
    }

    @Override // android.view.View
    public String getTag() {
        return this.ys;
    }

    private static boolean JXf(View view) {
        try {
            Class<?> clsLoadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ScrollingView");
            if (clsLoadClass != null) {
                if (clsLoadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> clsLoadClass2 = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            if (clsLoadClass2 != null) {
                return clsLoadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    private static boolean ed(View view) {
        try {
            Class<?> clsLoadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ViewPager");
            if (clsLoadClass != null) {
                if (clsLoadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> clsLoadClass2 = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            if (clsLoadClass2 != null) {
                return clsLoadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public void ZAy(int i7, long j) {
        if (this.bzE == null || !(this.bzE instanceof ys)) {
            return;
        }
        this.blP = new com.bytedance.sdk.component.JEb.pc(this.uBq, this.uLe, i7, j, this);
        if (!TextUtils.isEmpty(this.ys)) {
            this.blP.ZAy(this.ys);
        }
        ((ys) this.bzE).setTouchListenerProxy(this.blP);
    }

    public void ZAy(boolean z3, View view) {
        if (z3) {
            this.GEA = view;
            view.setVisibility(8);
            View view2 = this.GEA;
            if (view2 == null || view2.getParent() != null) {
                return;
            }
            addView(this.GEA, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    private WebView ZAy(AttributeSet attributeSet, int i7) {
        JXf jXf = DZJ;
        if (jXf != null) {
            return jXf.createWebView(getContext(), attributeSet, i7);
        }
        if (attributeSet == null) {
            return new WebView(ZAy(this.uBq));
        }
        return new WebView(ZAy(this.uBq), attributeSet);
    }

    public void ZAy(String str, Map<String, String> map) {
        try {
            setJavaScriptEnabled(str);
            this.bzE.loadUrl(str, map);
        } catch (Throwable unused) {
        }
    }

    public void ZAy(String str, String str2, String str3, String str4, String str5) {
        try {
            setJavaScriptEnabled(str);
            this.bzE.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } catch (Throwable unused) {
        }
    }

    public void ZAy(boolean z3) {
        try {
            this.bzE.clearCache(z3);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewParent ZAy(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof AbsListView) || (parent instanceof ScrollView) || (parent instanceof HorizontalScrollView) || !(parent instanceof View)) {
            return parent;
        }
        View view2 = (View) parent;
        return (ed(view2) || JXf(view2)) ? parent : ZAy(view2);
    }

    public void ZAy(Object obj, String str) {
        try {
            this.bzE.addJavascriptInterface(obj, str);
        } catch (Throwable unused) {
        }
    }

    private void ZAy(MotionEvent motionEvent) {
        if (!this.qQ || this.f18141pc == null) {
            return;
        }
        if ((this.ys == null && this.HFI == null) || motionEvent == null) {
            return;
        }
        try {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.CjQ = motionEvent.getRawX();
                this.JEb = motionEvent.getRawY();
                this.cMH = System.currentTimeMillis();
                this.HFI = new JSONObject();
                if (this.bzE != null) {
                    this.NK = this.cMH;
                    return;
                }
                return;
            }
            if (action == 1 || action == 3) {
                this.HFI.put("start_x", String.valueOf(this.CjQ));
                this.HFI.put("start_y", String.valueOf(this.JEb));
                this.HFI.put("offset_x", String.valueOf(motionEvent.getRawX() - this.CjQ));
                this.HFI.put("offset_y", String.valueOf(motionEvent.getRawY() - this.JEb));
                this.HFI.put("url", String.valueOf(getUrl()));
                this.HFI.put(ITTVideoEngineEventSource.KEY_TAG, "");
                this.par = System.currentTimeMillis();
                if (this.bzE != null) {
                    this.bE = this.par;
                }
                this.HFI.put("down_time", this.cMH);
                this.HFI.put("up_time", this.par);
                if (com.bytedance.sdk.component.JEb.ZAy.ZAy.ZAy().ed() != null) {
                    long j = this.QgL;
                    long j9 = this.cMH;
                    if (j != j9) {
                        this.QgL = j9;
                        com.bytedance.sdk.component.JEb.ZAy.ZAy.ZAy().ed().ZAy(this.f18141pc, this.ys, "in_web_click", this.HFI, this.par - this.cMH);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
