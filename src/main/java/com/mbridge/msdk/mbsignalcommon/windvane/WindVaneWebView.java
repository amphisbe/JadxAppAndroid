package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;

/* JADX INFO: loaded from: classes3.dex */
public class WindVaneWebView extends BaseWebView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected j f26694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected b f26695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f26696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f26697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f26698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f26699i;
    private c j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f26700l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CampaignEx f26701m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f26702n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f26703o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f26704p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f26705q;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WindVaneWebView.this.f26703o = true;
            WindVaneWebView.this.destroy();
        }
    }

    public WindVaneWebView(Context context) {
        super(context);
        this.f26703o = false;
        this.f26704p = 0.0f;
        this.f26705q = 0.0f;
    }

    public void clearWebView() {
        if (this.f26703o) {
            return;
        }
        loadUrl("about:blank");
    }

    public CampaignEx getCampaignEx() {
        return this.f26701m;
    }

    public String getCampaignId() {
        return this.f26699i;
    }

    public Object getJsObject(String str) {
        e eVar = this.f26696f;
        if (eVar == null) {
            return null;
        }
        return eVar.a(str);
    }

    public String getLocalRequestId() {
        return this.f26700l;
    }

    public Object getMraidObject() {
        return this.f26698h;
    }

    public Object getObject() {
        return this.f26697g;
    }

    public String getRid() {
        return this.k;
    }

    public b getSignalCommunication() {
        return this.f26695e;
    }

    public c getWebViewListener() {
        return this.j;
    }

    public boolean isDestoryed() {
        return this.f26703o;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.mbridge.msdk.mbsignalcommon.base.b bVar = this.mWebViewClient;
        if (bVar != null && (bVar.a() instanceof IntentFilter)) {
            String url = getUrl();
            if (!TextUtils.isEmpty(url) && url.contains("https://play.google.com")) {
                if (motionEvent.getAction() == 0) {
                    this.f26704p = motionEvent.getRawX();
                    this.f26705q = motionEvent.getRawY();
                } else {
                    float rawX = motionEvent.getRawX() - this.f26704p;
                    float y10 = motionEvent.getY() - this.f26705q;
                    if ((rawX >= 0.0f || rawX * (-1.0f) <= 48) && ((rawX <= 0.0f || rawX <= 48) && ((y10 >= 0.0f || (-1.0f) * y10 <= 48) && (y10 <= 0.0f || y10 <= 48)))) {
                        setClickable(false);
                        return true;
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void registerWindVanePlugin(Class cls) {
        e eVar = this.f26696f;
        if (eVar == null) {
            return;
        }
        eVar.a(cls.getSimpleName(), cls);
    }

    public void release() {
        try {
            if (!this.f26703o) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", Integer.valueOf(this.f26702n));
                if (this.f26701m != null) {
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000135", this.f26701m, eVar);
                }
            }
        } catch (Exception unused) {
        }
        try {
            setVisibility(8);
            removeAllViews();
            setDownloadListener(null);
            this.f26697g = null;
            if (u0.b(getContext()) == 0) {
                this.f26703o = true;
                destroy();
            } else {
                new Handler().postDelayed(new a(), r0 * 1000);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setApiManagerContext(Context context) {
        e eVar = this.f26696f;
        if (eVar != null) {
            eVar.a(context);
        }
    }

    public void setApiManagerJSFactory(Object obj) {
        e eVar = this.f26696f;
        if (eVar != null) {
            eVar.a(obj);
        }
    }

    public void setCampaignEx(CampaignEx campaignEx) {
        this.f26701m = campaignEx;
    }

    public void setCampaignId(String str) {
        this.f26699i = str;
    }

    public void setLocalRequestId(String str) {
        this.f26700l = str;
    }

    public void setMraidObject(Object obj) {
        this.f26698h = obj;
    }

    public void setObject(Object obj) {
        this.f26697g = obj;
    }

    public void setRid(String str) {
        this.k = str;
    }

    public void setSignalCommunication(b bVar) {
        this.f26695e = bVar;
        bVar.a(this);
    }

    public void setTempTypeForMetrics(int i7) {
        this.f26702n = i7;
    }

    public void setWebViewChromeClient(j jVar) {
        this.f26694d = jVar;
        setWebChromeClient(jVar);
    }

    public void setWebViewListener(c cVar) {
        this.j = cVar;
        j jVar = this.f26694d;
        if (jVar != null) {
            jVar.a(cVar);
        }
        com.mbridge.msdk.mbsignalcommon.base.b bVar = this.mWebViewClient;
        if (bVar != null) {
            bVar.a(cVar);
        }
    }

    public void setWebViewTransparent() {
        super.setTransparent();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.base.BaseWebView
    public void a() {
        super.a();
        getSettings().setSavePassword(false);
        getSettings().setUserAgentString(getSettings().getUserAgentString() + " WindVane/3.0.2");
        if (this.f26694d == null) {
            this.f26694d = new j(this);
        }
        setWebViewChromeClient(this.f26694d);
        k kVar = new k();
        this.mWebViewClient = kVar;
        setWebViewClient(kVar);
        if (this.f26695e == null) {
            b hVar = new h(this.f26598a);
            this.f26695e = hVar;
            setSignalCommunication(hVar);
        }
        this.f26696f = new e(this.f26598a, this);
    }

    public WindVaneWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26703o = false;
        this.f26704p = 0.0f;
        this.f26705q = 0.0f;
    }

    public WindVaneWebView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f26703o = false;
        this.f26704p = 0.0f;
        this.f26705q = 0.0f;
    }
}
