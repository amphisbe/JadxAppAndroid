package com.just.agentweb;

import android.webkit.WebView;
import com.just.agentweb.AgentWeb;
import r.e;

/* JADX INFO: loaded from: classes3.dex */
public class WebSecurityLogicImpl implements WebSecurityCheckLogic {
    private String TAG = getClass().getSimpleName();
    private int webviewType;

    public WebSecurityLogicImpl(int i7) {
        this.webviewType = i7;
    }

    public static WebSecurityLogicImpl getInstance(int i7) {
        return new WebSecurityLogicImpl(i7);
    }

    @Override // com.just.agentweb.WebSecurityCheckLogic
    public void dealHoneyComb(WebView webView) {
    }

    @Override // com.just.agentweb.WebSecurityCheckLogic
    public void dealJsInterface(e eVar, AgentWeb.SecurityType securityType) {
        AgentWeb.SecurityType securityType2 = AgentWeb.SecurityType.DEFAULT_CHECK;
    }
}
