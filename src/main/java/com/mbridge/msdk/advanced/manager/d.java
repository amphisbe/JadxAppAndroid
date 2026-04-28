package com.mbridge.msdk.advanced.manager;

import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import t.AbstractC4428f;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f24310a = "ResManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f24311b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static e f24312c = e.a(g.a(com.mbridge.msdk.foundation.controller.c.m().d()));

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MBNativeAdvancedWebview f24318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24319b;

        public b(MBNativeAdvancedWebview mBNativeAdvancedWebview, String str) {
            this.f24318a = mBNativeAdvancedWebview;
            this.f24319b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f24318a.loadUrl(this.f24319b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.mbridge.msdk.foundation.entity.CampaignEx a(com.mbridge.msdk.advanced.view.MBNativeAdvancedView r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, int r24, boolean r25, boolean r26) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.manager.d.a(com.mbridge.msdk.advanced.view.MBNativeAdvancedView, java.lang.String, java.lang.String, java.lang.String, int, boolean, boolean):com.mbridge.msdk.foundation.entity.CampaignEx");
    }

    public static void b(String str) {
        if (f24312c == null) {
            f24312c = e.a(g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        }
        f24312c.a(str, 0, f24311b);
    }

    public class a extends com.mbridge.msdk.mbsignalcommon.listener.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CampaignEx f24315c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MBNativeAdvancedView f24316d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f24317e;

        public a(String str, String str2, CampaignEx campaignEx, MBNativeAdvancedView mBNativeAdvancedView, long j) {
            this.f24313a = str;
            this.f24314b = str2;
            this.f24315c = campaignEx;
            this.f24316d = mBNativeAdvancedView;
            this.f24317e = j;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7) {
            super.a(webView, i7);
            if (i7 != 1) {
                this.f24316d.setH5Ready(false);
                p0.a("WindVaneWebView", "======渲染失败");
                com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f24315c, this.f24314b, "readyState 2", this.f24317e, 3);
                return;
            }
            com.mbridge.msdk.advanced.common.c.a(this.f24313a + this.f24314b + this.f24315c.getRequestId(), true);
            this.f24316d.setH5Ready(true);
            p0.a("WindVaneWebView", "======渲染成功：ready");
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f24315c, this.f24314b, "", this.f24317e, 1);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7, String str, String str2) {
            super.a(webView, i7, str, str2);
            this.f24316d.setH5Ready(false);
            p0.a("WindVaneWebView", "======渲染失败");
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f24315c, this.f24314b, AbstractC4549a.e(i7, "error code:", str), this.f24317e, 3);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.a(webView, sslErrorHandler, sslError);
            this.f24316d.setH5Ready(false);
            p0.a("WindVaneWebView", "======渲染失败");
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f24315c, this.f24314b, "error url:" + sslError.getUrl(), this.f24317e, 3);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            super.a(webView, str);
            if (!this.f24315c.isHasMBTplMark()) {
                com.mbridge.msdk.advanced.common.c.a(this.f24313a + this.f24314b + this.f24315c.getRequestId(), true);
                this.f24316d.setH5Ready(true);
                p0.a("WindVaneWebView", "======渲染成功：finish");
                com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f24315c, this.f24314b, "", this.f24317e, 1);
            }
            com.mbridge.msdk.advanced.signal.a.a(webView);
        }
    }

    private static List<CampaignEx> a(String str, String str2) {
        if (f24312c == null) {
            f24312c = e.a(g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        }
        return f24312c.b(str, 0, 0, f24311b);
    }

    private static CampaignEx a(CampaignEx campaignEx) {
        if (TextUtils.isEmpty(campaignEx.getAdZip()) && (TextUtils.isEmpty(campaignEx.getAdHtml()) || !campaignEx.getAdHtml().contains("<MBTPLMARK>"))) {
            campaignEx.setHasMBTplMark(false);
            campaignEx.setIsMraid(true);
        } else {
            campaignEx.setHasMBTplMark(true);
            campaignEx.setIsMraid(false);
        }
        return campaignEx;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(com.mbridge.msdk.advanced.view.MBNativeAdvancedView r11, com.mbridge.msdk.foundation.entity.CampaignEx r12, java.lang.String r13, java.lang.String r14, int r15, boolean r16) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.manager.d.a(com.mbridge.msdk.advanced.view.MBNativeAdvancedView, com.mbridge.msdk.foundation.entity.CampaignEx, java.lang.String, java.lang.String, int, boolean):boolean");
    }

    private static void a(MBNativeAdvancedView mBNativeAdvancedView, String str, CampaignEx campaignEx, String str2, String str3, int i7) {
        if (mBNativeAdvancedView == null || mBNativeAdvancedView.getAdvancedNativeWebview() == null) {
            return;
        }
        com.mbridge.msdk.advanced.report.a.b(str3, campaignEx);
        com.mbridge.msdk.advanced.signal.b bVar = new com.mbridge.msdk.advanced.signal.b(mBNativeAdvancedView.getContext(), str2, str3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        bVar.a(arrayList);
        bVar.a(i7);
        mBNativeAdvancedView.setAdvancedNativeSignalCommunicationImpl(bVar);
        MBNativeAdvancedWebview advancedNativeWebview = mBNativeAdvancedView.getAdvancedNativeWebview();
        long jCurrentTimeMillis = System.currentTimeMillis();
        advancedNativeWebview.setWebViewListener(new a(str2, str3, campaignEx, mBNativeAdvancedView, jCurrentTimeMillis));
        if (!advancedNativeWebview.isDestoryed()) {
            p0.a(f24310a, "======开始渲染：" + str);
            new Handler(Looper.getMainLooper()).post(new b(advancedNativeWebview, str));
            return;
        }
        mBNativeAdvancedView.setH5Ready(false);
        com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, str3, "webview had destory", jCurrentTimeMillis, 3);
    }

    private static String a(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return "file:///" + file.getAbsolutePath();
            }
            return "";
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Exception e2) {
                e2.getMessage();
            }
        }
    }

    public static boolean a(MBNativeAdvancedView mBNativeAdvancedView, CampaignEx campaignEx, String str, String str2) {
        boolean zA;
        boolean z3 = false;
        if (mBNativeAdvancedView == null) {
            p0.b(f24310a, "mbAdvancedNativeView  is null");
            return false;
        }
        if (TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            zA = true;
        } else {
            zA = mBNativeAdvancedView.isVideoReady();
            p0.b(f24310a, "======isReady isVideoReady:" + zA);
        }
        if (zA && !TextUtils.isEmpty(campaignEx.getAdZip())) {
            StringBuilder sbC = AbstractC4428f.c(str, str2);
            sbC.append(campaignEx.getRequestId());
            zA = com.mbridge.msdk.advanced.common.c.a(sbC.toString());
            p0.b(f24310a, "======isReady getAdZip:" + zA);
        }
        if (zA && TextUtils.isEmpty(campaignEx.getAdZip()) && !TextUtils.isEmpty(campaignEx.getAdHtml())) {
            StringBuilder sbC2 = AbstractC4428f.c(str, str2);
            sbC2.append(campaignEx.getRequestId());
            zA = com.mbridge.msdk.advanced.common.c.a(sbC2.toString());
            p0.b(f24310a, "======isReady getAdHtml:" + zA);
        }
        if (TextUtils.isEmpty(campaignEx.getAdZip()) && TextUtils.isEmpty(campaignEx.getAdHtml())) {
            p0.b(f24310a, "======isReady getAdHtml  getAdZip all are empty");
        } else {
            z3 = zA;
        }
        if (!z3 || TextUtils.isEmpty(campaignEx.getendcard_url())) {
            return z3;
        }
        boolean zIsEndCardReady = mBNativeAdvancedView.isEndCardReady();
        p0.b(f24310a, "======isReady isEndCardReady:" + zIsEndCardReady);
        return zIsEndCardReady;
    }

    public static void a(CampaignEx campaignEx, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        if (f24312c == null) {
            f24312c = e.a(g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        }
        f24312c.a(arrayList, str);
    }

    public static void a(long j, String str) {
        if (f24312c == null) {
            f24312c = e.a(g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        }
        f24312c.a(j, str);
    }
}
