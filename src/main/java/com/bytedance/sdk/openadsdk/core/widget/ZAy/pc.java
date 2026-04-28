package com.bytedance.sdk.openadsdk.core.widget.ZAy;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.pc.QgL;
import com.bytedance.sdk.openadsdk.utils.blP;

/* JADX INFO: loaded from: classes.dex */
public class pc extends WebChromeClient {
    private static final String ZAy = "WebChromeClient";
    private QgL JXf;
    private final ms ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.common.pc f18603pc;

    public pc(ms msVar) {
        this.ed = msVar;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i7, String str2) {
        if (!TextUtils.isEmpty(str)) {
            ZAy(str);
        }
        super.onConsoleMessage(str, i7, str2);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i7) {
        super.onProgressChanged(webView, i7);
        QgL qgL = this.JXf;
        if (qgL != null) {
            qgL.ZAy(webView, i7);
        }
        com.bytedance.sdk.openadsdk.common.pc pcVar = this.f18603pc;
        if (pcVar != null) {
            pcVar.ZAy(webView, i7);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }

    private boolean ZAy(final String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (str.regionMatches(true, 0, "bytedance:", 0, 10)) {
                bzE.JXf().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.ZAy.pc.1
                    @Override // java.lang.Runnable
                    public void run() {
                        blP.ZAy(Uri.parse(str), pc.this.ed);
                    }
                });
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public pc(ms msVar, QgL qgL, com.bytedance.sdk.openadsdk.common.pc pcVar) {
        this(msVar, qgL);
        this.f18603pc = pcVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage == null || TextUtils.isEmpty(consoleMessage.message()) || !ZAy(consoleMessage.message())) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    public pc(ms msVar, QgL qgL) {
        this.ed = msVar;
        this.JXf = qgL;
    }
}
