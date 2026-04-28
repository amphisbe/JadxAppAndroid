package com.bytedance.sdk.component.ZAy;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.ZAy.par;
import com.ss.texturerender.TextureRenderKeys;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class cMH {
    boolean CjQ;
    boolean GEA;
    boolean HFI;
    TH JEb;
    par.ZAy NJ;
    WebView ZAy;
    boolean bzE;
    bzE cMH;
    ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    CjQ f18155pc;
    boolean qQ;
    Context ys;
    String JXf = "IESJSBridge";
    String par = TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST;
    final Set<String> QgL = new LinkedHashSet();
    final Set<String> TH = new LinkedHashSet();

    public cMH(WebView webView) {
        this.ZAy = webView;
    }

    private void JXf() {
        if ((this.ZAy == null && !this.bzE && this.ed == null) || ((TextUtils.isEmpty(this.JXf) && this.ZAy != null) || this.f18155pc == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
    }

    public cMH ZAy(ZAy zAy) {
        this.ed = zAy;
        return this;
    }

    public cMH ed(boolean z3) {
        this.qQ = z3;
        return this;
    }

    public cMH ZAy(String str) {
        this.JXf = str;
        return this;
    }

    public uLe ed() {
        JXf();
        return new uLe(this);
    }

    public cMH ZAy(QgL qgL) {
        this.f18155pc = CjQ.ZAy(qgL);
        return this;
    }

    public cMH ZAy(boolean z3) {
        this.HFI = z3;
        return this;
    }

    public cMH ZAy() {
        this.GEA = true;
        return this;
    }

    public cMH() {
    }
}
