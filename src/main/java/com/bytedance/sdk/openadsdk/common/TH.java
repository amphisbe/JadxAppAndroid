package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI;

/* JADX INFO: loaded from: classes.dex */
public class TH {
    private NJ CjQ;
    private final String HFI;
    private final Context JXf;
    private final hjQ ZAy;
    private RelativeLayout ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.JEb.HFI f18387pc;
    private YF qQ;
    private ImageView ys;

    public TH(Context context, hjQ hjq, String str) {
        this.JXf = context;
        this.ZAy = hjq;
        this.HFI = str;
        HFI();
    }

    private void HFI() {
        RelativeLayout relativeLayoutZAy = ZAy(this.JXf);
        this.ed = relativeLayoutZAy;
        this.f18387pc = (com.bytedance.sdk.component.JEb.HFI) relativeLayoutZAy.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Zv);
        YF yf = new YF(this.JXf, (RelativeLayout) this.ed.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.nEt), this.ZAy);
        this.qQ = yf;
        this.ys = yf.JXf();
        this.CjQ = new NJ(this.JXf, (LinearLayout) this.ed.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.jPh), this.f18387pc, this.ZAy, this.HFI);
    }

    private static RelativeLayout ZAy(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.addView(new JEb(context));
        com.bytedance.sdk.component.JEb.HFI hfi = new com.bytedance.sdk.component.JEb.HFI(context);
        hfi.setId(com.bytedance.sdk.openadsdk.utils.NJ.Zv);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        layoutParams.addRule(3, com.bytedance.sdk.openadsdk.utils.NJ.nEt);
        relativeLayout.addView(hfi, layoutParams);
        CjQ cjQ = new CjQ(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(cjQ.getLayoutParams());
        layoutParams2.addRule(12);
        relativeLayout.addView(cjQ, layoutParams2);
        return relativeLayout;
    }

    public ImageView JXf() {
        return this.ys;
    }

    public void ed() {
        YF yf = this.qQ;
        if (yf != null) {
            yf.ed();
        }
        NJ nj = this.CjQ;
        if (nj != null) {
            nj.ed();
        }
    }

    public com.bytedance.sdk.component.JEb.HFI pc() {
        return this.f18387pc;
    }

    public View ys() {
        return this.ed;
    }

    public void ZAy() {
        YF yf = this.qQ;
        if (yf != null) {
            yf.ZAy();
        }
        NJ nj = this.CjQ;
        if (nj != null) {
            nj.ZAy();
        }
    }

    public void ZAy(WebView webView, int i7, HFI.ZAy zAy) {
        YF yf = this.qQ;
        if (yf != null) {
            yf.ZAy(i7);
        }
        NJ nj = this.CjQ;
        if (nj != null) {
            nj.ZAy(webView, zAy);
        }
    }
}
