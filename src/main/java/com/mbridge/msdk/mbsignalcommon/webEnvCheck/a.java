package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbsignalcommon.base.b;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Boolean f26685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Handler f26686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f26687c;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.webEnvCheck.a$a, reason: collision with other inner class name */
    public class RunnableC0245a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f26688a;

        public RunnableC0245a(Context context) {
            this.f26688a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.f26685a == null) {
                try {
                    Boolean unused = a.f26685a = Boolean.valueOf(a.a(this.f26688a));
                } catch (Exception unused2) {
                    Boolean unused3 = a.f26685a = Boolean.FALSE;
                }
            }
        }
    }

    public static boolean b(Context context) {
        g gVarB;
        try {
            gVarB = h.b().b(c.m().b());
        } catch (Exception unused) {
            gVarB = null;
        }
        if (gVarB != null) {
            f26687c = Boolean.valueOf(gVarB.C0());
        } else {
            f26687c = Boolean.FALSE;
        }
        Boolean bool = f26687c;
        if (bool == null || !bool.booleanValue()) {
            return true;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f26685a == null) {
                try {
                    f26685a = Boolean.valueOf(a(context));
                } catch (Exception unused2) {
                    f26685a = Boolean.FALSE;
                }
            }
            if (f26685a == null) {
                f26685a = new Boolean(false);
            }
            return f26685a.booleanValue();
        }
        if (f26685a == null && f26686b == null) {
            f26686b = new Handler(Looper.getMainLooper());
            f26686b.post(new RunnableC0245a(context));
        }
        if (f26685a == null) {
            return true;
        }
        return f26685a.booleanValue();
    }

    public static boolean a(Context context) {
        WebView webView;
        try {
            webView = new WebView(context);
            webView.setWebViewClient(new b());
        } catch (Exception unused) {
            webView = null;
        }
        if (webView == null) {
            return false;
        }
        a(webView);
        return true;
    }

    private static void a(WebView webView) {
        try {
            webView.destroy();
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("MBWebViewChecker", "destroy webview error", e2);
            }
        }
    }
}
