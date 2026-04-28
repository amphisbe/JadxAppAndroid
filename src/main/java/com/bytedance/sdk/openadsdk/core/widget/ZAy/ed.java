package com.bytedance.sdk.openadsdk.core.widget.ZAy;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.blP;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ed implements ZAy {
    private final AtomicInteger JXf;
    ms ZAy;
    private com.bytedance.sdk.component.JEb.HFI ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final MessageQueue f18602pc;
    private final boolean ys;

    public ed(int i7, boolean z3, MessageQueue messageQueue) {
        this.JXf = new AtomicInteger(i7);
        this.ys = z3;
        this.f18602pc = messageQueue;
    }

    private void ZAy(com.bytedance.sdk.component.JEb.HFI hfi) {
        if (hfi == null || hfi.getWebView() == null) {
            return;
        }
        try {
            JXf.ZAy(uLe.ZAy()).ZAy(false).ZAy(hfi.getWebView());
            hfi.setVerticalScrollBarEnabled(false);
            hfi.setHorizontalScrollBarEnabled(false);
            JXf.ZAy(hfi);
            hfi.bzE();
            hfi.setUserAgentString(blP.ZAy(hfi.getWebView(), 7502));
            hfi.setMixedContentMode(0);
            hfi.setJavaScriptEnabled(true);
            hfi.setJavaScriptCanOpenWindowsAutomatically(true);
            hfi.setDomStorageEnabled(true);
            hfi.setDatabaseEnabled(true);
            hfi.setCacheMode(-1);
            hfi.setAllowFileAccess(false);
            hfi.setSupportZoom(true);
            hfi.setBuiltInZoomControls(true);
            hfi.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            hfi.setUseWideViewPort(true);
        } catch (Throwable th) {
            VN.JXf("WebViewPool", th.toString());
        }
    }

    public void ed() {
        if (this.JXf.get() <= 0) {
            return;
        }
        Objects.toString(this.JXf);
        String strPc = com.bytedance.sdk.component.adexpress.ZAy.ed.ed.pc(null);
        if (this.ys) {
            String strPc2 = com.bytedance.sdk.component.adexpress.ZAy.ed.ed.pc("v3");
            if (strPc != null && strPc.equals(strPc2)) {
                return;
            } else {
                strPc = strPc2;
            }
        }
        if (TextUtils.isEmpty(strPc)) {
            return;
        }
        try {
            com.bytedance.sdk.component.JEb.HFI hfi = new com.bytedance.sdk.component.JEb.HFI(new MutableContextWrapper(uLe.ZAy()));
            this.ed = hfi;
            if (hfi.getWebView() == null) {
                return;
            }
            this.ed.setWebViewClient(new WebViewClient() { // from class: com.bytedance.sdk.openadsdk.core.widget.ZAy.ed.1
                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return true;
                }
            });
            ZAy(this.ed);
            Uri uriBuild = Uri.parse(strPc).buildUpon().appendQueryParameter("isPreLoad", "1").build();
            ms msVar = new ms(this.ed.getContext());
            this.ZAy = msVar;
            msVar.ed(this.ed).ZAy(this).ZAy(this.ed);
            com.bytedance.sdk.component.adexpress.ys.ys.ZAy().ZAy(this.ed, this.ZAy);
            this.ed.a_(uriBuild.toString());
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ZAy
    public void ZAy() {
        MessageQueue messageQueue;
        if (this.ys) {
            com.bytedance.sdk.component.adexpress.ys.ys.ZAy().ed(this.ed);
        } else {
            com.bytedance.sdk.component.adexpress.ys.ys.ZAy().JXf(this.ed);
        }
        try {
            this.JXf.get();
            this.JXf.decrementAndGet();
            if (this.JXf.get() <= 0 || (messageQueue = this.f18602pc) == null) {
                return;
            }
            messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.widget.ZAy.ed.2
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    new ed(ed.this.JXf.get(), ed.this.ys, ed.this.f18602pc).ed();
                    return false;
                }
            });
        } catch (Exception e2) {
            e2.getMessage();
        }
    }
}
