package com.bytedance.sdk.component.adexpress.HFI;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class Vgq extends LinearLayout {
    private com.bytedance.adsdk.ed.HFI HFI;
    private TextView JXf;
    private TextView ZAy;
    private com.bytedance.sdk.component.utils.ycf ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ZAy f18166pc;
    private com.bytedance.sdk.component.adexpress.dynamic.pc.cMH qQ;
    private LinearLayout ys;

    public interface ZAy {
    }

    public Vgq(Context context, View view, com.bytedance.sdk.component.adexpress.dynamic.pc.cMH cmh) {
        super(context);
        this.qQ = cmh;
        ZAy(context, view);
    }

    public TextView getTopTextView() {
        return this.ZAy;
    }

    public LinearLayout getWriggleLayout() {
        return this.ys;
    }

    public View getWriggleProgressIv() {
        return this.HFI;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.ed == null) {
                this.ed = new com.bytedance.sdk.component.utils.ycf(getContext().getApplicationContext(), 2);
            }
            new Object() { // from class: com.bytedance.sdk.component.adexpress.HFI.Vgq.2
            };
            com.bytedance.sdk.component.adexpress.dynamic.pc.cMH cmh = this.qQ;
            if (cmh != null) {
                cmh.JXf();
                this.qQ.ys();
                this.qQ.HFI();
                this.qQ.CjQ();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            com.bytedance.adsdk.ed.HFI hfi = this.HFI;
            if (hfi != null) {
                hfi.ys();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
    }

    public void setOnShakeViewListener(ZAy zAy) {
        this.f18166pc = zAy;
    }

    public void setShakeText(String str) {
        this.JXf.setText(str);
    }

    private void ZAy(Context context, View view) {
        setClipChildren(false);
        addView(view);
        this.ys = (LinearLayout) findViewById(2097610722);
        this.ZAy = (TextView) findViewById(2097610719);
        this.JXf = (TextView) findViewById(2097610718);
        com.bytedance.adsdk.ed.HFI hfi = (com.bytedance.adsdk.ed.HFI) findViewById(2097610706);
        this.HFI = hfi;
        hfi.setAnimation("lottie_json/twist_multi_angle.json");
        this.HFI.setImageAssetsFolder("images/");
        this.HFI.ZAy(true);
    }

    public void ZAy() {
        postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.HFI.Vgq.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Vgq.this.HFI.ZAy();
                } catch (Throwable unused) {
                }
            }
        }, 500L);
    }
}
