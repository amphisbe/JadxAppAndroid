package com.bytedance.sdk.openadsdk.core.CjQ;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private static volatile pc JXf;
    private static int ed;
    private final List<ys> ZAy = new ArrayList();

    public static pc ZAy() {
        if (JXf == null) {
            synchronized (pc.class) {
                try {
                    if (JXf == null) {
                        JXf = new pc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return JXf;
    }

    public int JXf() {
        return this.ZAy.size();
    }

    public ys ed() {
        ys ysVarRemove;
        if (JXf() > 0 && (ysVarRemove = this.ZAy.remove(0)) != null) {
            return ysVarRemove;
        }
        return null;
    }

    public void JXf(ys ysVar) {
        if (ysVar == null || ysVar.getWebView() == null) {
            return;
        }
        if (ysVar.getParent() != null) {
            ((ViewGroup) ysVar.getParent()).removeView(ysVar);
        }
        try {
            ysVar.removeAllViews();
            ysVar.qQ();
            ysVar.setWebChromeClient(null);
            ysVar.setWebViewClient(null);
            ysVar.setDownloadListener(null);
            ysVar.setDefaultTextEncodingName("UTF-8");
            ysVar.setAllowFileAccess(false);
            ysVar.setJavaScriptEnabled(true);
            ysVar.setCacheMode(-1);
            ysVar.setDatabaseEnabled(true);
            ysVar.setSupportZoom(false);
            ysVar.getWebView().setLayerType(0, null);
            ysVar.setBackgroundColor(0);
            ysVar.getWebView().setHorizontalScrollBarEnabled(false);
            ysVar.getWebView().setHorizontalScrollbarOverlay(false);
            ysVar.getWebView().setVerticalScrollBarEnabled(false);
            ysVar.getWebView().setVerticalScrollbarOverlay(false);
            com.bytedance.sdk.openadsdk.core.widget.ZAy.JXf.ZAy(ysVar);
            ysVar.bzE();
            ysVar.setMixedContentMode(0);
        } catch (Exception unused) {
        }
    }

    public void ed(ys ysVar) {
        if (ysVar != null) {
            if (this.ZAy.size() >= ed) {
                ysVar.NJ();
            } else {
                if (this.ZAy.contains(ysVar)) {
                    return;
                }
                JXf(ysVar);
                this.ZAy.add(ysVar);
            }
        }
    }

    public void ZAy(ys ysVar) {
        if (ysVar != null) {
            ed(ysVar);
        }
    }
}
