package com.just.agentweb;

import android.webkit.WebView;
import com.just.agentweb.AgentWeb;
import r.e;

/* JADX INFO: loaded from: classes3.dex */
public class WebSecurityControllerImpl implements WebSecurityController<WebSecurityCheckLogic> {
    private e mMap;
    private AgentWeb.SecurityType mSecurityType;
    private WebView mWebView;

    public WebSecurityControllerImpl(WebView webView, e eVar, AgentWeb.SecurityType securityType) {
        this.mWebView = webView;
        this.mMap = eVar;
        this.mSecurityType = securityType;
    }

    @Override // com.just.agentweb.WebSecurityController
    public void check(WebSecurityCheckLogic webSecurityCheckLogic) {
        webSecurityCheckLogic.dealHoneyComb(this.mWebView);
        e eVar = this.mMap;
        if (eVar == null || this.mSecurityType != AgentWeb.SecurityType.STRICT_CHECK || eVar.isEmpty()) {
            return;
        }
        webSecurityCheckLogic.dealJsInterface(this.mMap, this.mSecurityType);
    }
}
