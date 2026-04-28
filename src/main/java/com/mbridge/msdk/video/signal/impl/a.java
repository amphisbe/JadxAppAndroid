package com.mbridge.msdk.video.signal.impl;

import android.app.Activity;
import com.applovin.impl.N;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.video.signal.a;
import com.ss.ttvideoengine.log.VideoEventOneOutSync;
import v7.AbstractC4530b;
import v7.C4529a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements com.mbridge.msdk.video.signal.d {
    protected String j;
    protected com.mbridge.msdk.videocommon.setting.c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected com.mbridge.msdk.click.a f30283l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f30274a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f30275b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f30276c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f30277d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f30278e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f30279f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f30280g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f30281h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f30282i = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a.InterfaceC0299a f30284m = new C0300a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f30285n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f30286o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AbstractC4530b f30287p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private w7.b f30288q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C4529a f30289r = null;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.signal.impl.a$a, reason: collision with other inner class name */
    public static class C0300a implements a.InterfaceC0299a {
        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void a(boolean z3) {
            p0.a("DefaultJSCommon", "onStartInstall");
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDismissLoading(Campaign campaign) {
            p0.a("DefaultJSCommon", "onDismissLoading,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadFinish(Campaign campaign) {
            p0.a("DefaultJSCommon", "onDownloadFinish,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadProgress(int i7) {
            p0.a("DefaultJSCommon", "onDownloadProgress,progress:" + i7);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadStart(Campaign campaign) {
            p0.a("DefaultJSCommon", "onDownloadStart,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            p0.a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void onInitSuccess() {
            p0.a("DefaultJSCommon", "onInitSuccess");
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public boolean onInterceptDefaultLoadingDialog() {
            p0.a("DefaultJSCommon", "onInterceptDefaultLoadingDialog");
            return false;
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            p0.a("DefaultJSCommon", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onShowLoading(Campaign campaign) {
            p0.a("DefaultJSCommon", "onShowLoading,campaign:" + campaign);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            p0.a("DefaultJSCommon", "onStartRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void a(int i7, String str) {
            p0.a("DefaultJSCommon", "onH5Error,code:" + i7 + "，msg:" + str);
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void a() {
            p0.a("DefaultJSCommon", "videoLocationReady");
        }
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(boolean z3) {
        p0.a("DefaultJSCommon", "setIsShowingTransparent:" + z3);
        this.f30275b = z3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void b(int i7) {
        this.f30276c = i7;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void c(int i7) {
        this.f30278e = i7;
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void click(int i7, String str) {
        p0.a("DefaultJSCommon", "click:type" + i7 + ",pt:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void d(int i7) {
        p0.a("DefaultJSCommon", "setAlertDialogRole " + i7);
        this.f30281h = i7;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void e(int i7) {
        this.f30277d = i7;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public String f(int i7) {
        p0.a("DefaultJSCommon", "getSDKInfo");
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void g(int i7) {
        this.f30285n = i7;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void h() {
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void handlerH5Exception(int i7, String str) {
        p0.a("DefaultJSCommon", "handlerH5Exception,code=" + i7 + ",msg:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.a
    public int i() {
        return this.f30282i;
    }

    public C4529a j() {
        return this.f30289r;
    }

    public AbstractC4530b k() {
        return this.f30287p;
    }

    public int l() {
        if (this.f30276c == 0 && this.f30275b) {
            this.f30276c = 1;
        }
        return this.f30276c;
    }

    public int m() {
        if (this.f30277d == 0 && this.f30275b) {
            this.f30277d = 1;
        }
        return this.f30277d;
    }

    public int n() {
        if (this.f30278e == 0 && this.f30275b) {
            this.f30278e = 1;
        }
        return this.f30278e;
    }

    public w7.b o() {
        return this.f30288q;
    }

    public boolean p() {
        return this.f30275b;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void release() {
        p0.a("DefaultJSCommon", "release");
        com.mbridge.msdk.click.a aVar = this.f30283l;
        if (aVar != null) {
            aVar.a(false);
            this.f30283l.a((NativeListener.NativeTrackingListener) null);
            this.f30283l.c();
        }
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setActivity(Activity activity) {
        p0.a("DefaultJSCommon", "setActivity ");
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setAdEvents(C4529a c4529a) {
        this.f30289r = c4529a;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setAdSession(AbstractC4530b abstractC4530b) {
        this.f30287p = abstractC4530b;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setRewardUnitSetting(com.mbridge.msdk.videocommon.setting.c cVar) {
        p0.a("DefaultJSCommon", "setSetting:" + cVar);
        this.k = cVar;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setUnitId(String str) {
        N.C("setUnitId:", str, "DefaultJSCommon");
        this.j = str;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setVideoEvents(w7.b bVar) {
        this.f30288q = bVar;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void setWebViewFront(int i7) {
        this.f30280g = i7;
    }

    public static class b implements a.InterfaceC0299a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.video.signal.d f30290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a.InterfaceC0299a f30291b;

        public b(com.mbridge.msdk.video.signal.d dVar, a.InterfaceC0299a interfaceC0299a) {
            this.f30290a = dVar;
            this.f30291b = interfaceC0299a;
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void a(boolean z3) {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            if (interfaceC0299a != null) {
                interfaceC0299a.a(z3);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDismissLoading(Campaign campaign) {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            if (interfaceC0299a != null) {
                interfaceC0299a.onDismissLoading(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadFinish(Campaign campaign) {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            if (interfaceC0299a != null) {
                interfaceC0299a.onDownloadFinish(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadProgress(int i7) {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            if (interfaceC0299a != null) {
                interfaceC0299a.onDownloadProgress(i7);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadStart(Campaign campaign) {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            if (interfaceC0299a != null) {
                interfaceC0299a.onDownloadStart(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            if (interfaceC0299a != null) {
                interfaceC0299a.onFinishRedirection(campaign, str);
            }
            com.mbridge.msdk.video.signal.d dVar = this.f30290a;
            if (dVar != null) {
                dVar.f();
            }
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void onInitSuccess() {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            if (interfaceC0299a != null) {
                interfaceC0299a.onInitSuccess();
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public boolean onInterceptDefaultLoadingDialog() {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            return interfaceC0299a != null && interfaceC0299a.onInterceptDefaultLoadingDialog();
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            if (interfaceC0299a != null) {
                interfaceC0299a.onRedirectionFailed(campaign, str);
            }
            com.mbridge.msdk.video.signal.d dVar = this.f30290a;
            if (dVar != null) {
                dVar.f();
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onShowLoading(Campaign campaign) {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            if (interfaceC0299a != null) {
                interfaceC0299a.onShowLoading(campaign);
            }
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            if (interfaceC0299a != null) {
                interfaceC0299a.onStartRedirection(campaign, str);
            }
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void a(int i7, String str) {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            if (interfaceC0299a != null) {
                interfaceC0299a.a(i7, str);
            }
        }

        @Override // com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void a() {
            a.InterfaceC0299a interfaceC0299a = this.f30291b;
            if (interfaceC0299a != null) {
                interfaceC0299a.a();
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.a
    public int b() {
        return this.f30280g;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public String c() {
        p0.a("DefaultJSCommon", "init");
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public String e() {
        p0.a("DefaultJSCommon", "getNotchArea");
        return null;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public String g() {
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public boolean a() {
        return this.f30274a;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void b(boolean z3) {
        this.f30274a = z3;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public int d() {
        p0.a("DefaultJSCommon", "getAlertDialogRole " + this.f30281h);
        return this.f30281h;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void f() {
        p0.a("DefaultJSCommon", VideoEventOneOutSync.END_TYPE_FINISH);
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(a.InterfaceC0299a interfaceC0299a) {
        p0.a("DefaultJSCommon", "setTrackingListener:" + interfaceC0299a);
        this.f30284m = interfaceC0299a;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(int i7, String str) {
        p0.a("DefaultJSCommon", "statistics,type:" + i7 + ",json:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(int i7) {
        this.f30282i = i7;
    }

    @Override // com.mbridge.msdk.video.signal.a
    public void a(String str) {
        p0.a("DefaultJSCommon", "setNotchArea");
    }
}
