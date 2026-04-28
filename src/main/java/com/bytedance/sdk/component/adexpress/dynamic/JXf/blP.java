package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.HFI.Vgq;
import com.bytedance.sdk.component.utils.hjQ;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class blP implements qQ<Vgq> {
    private com.bytedance.sdk.component.adexpress.dynamic.pc.cMH HFI;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys JXf;
    private Vgq ZAy;
    private Context ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.pc.qQ f18199pc;
    private String ys;

    public blP(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar, String str, com.bytedance.sdk.component.adexpress.dynamic.pc.cMH cmh) {
        this.ed = context;
        this.JXf = ysVar;
        this.f18199pc = qQVar;
        this.ys = str;
        this.HFI = cmh;
        ys();
    }

    private void ys() {
        int iYZ = this.f18199pc.yZ();
        final com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy dynamicClickListener = this.JXf.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 2);
        } catch (Throwable unused) {
        }
        if ("18".equals(this.ys)) {
            Context context = this.ed;
            Vgq vgq = new Vgq(context, com.bytedance.sdk.component.adexpress.JXf.ZAy.JEb(context), this.HFI);
            this.ZAy = vgq;
            if (vgq.getWriggleLayout() != null) {
                this.ZAy.getWriggleLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
            if (this.ZAy.getTopTextView() != null) {
                if (TextUtils.isEmpty(this.f18199pc.Re())) {
                    this.ZAy.getTopTextView().setText(hjQ.ed(this.ed, "tt_splash_wriggle_top_text_style_17"));
                } else {
                    this.ZAy.getTopTextView().setText(this.f18199pc.Re());
                }
            }
        } else {
            Context context2 = this.ed;
            this.ZAy = new Vgq(context2, com.bytedance.sdk.component.adexpress.JXf.ZAy.JEb(context2), this.HFI);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        this.ZAy.setTranslationY(-((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ed, iYZ)));
        this.ZAy.setLayoutParams(layoutParams);
        this.ZAy.setShakeText(this.f18199pc.Al());
        this.ZAy.setClipChildren(false);
        final View wriggleProgressIv = this.ZAy.getWriggleProgressIv();
        this.ZAy.setOnShakeViewListener(new Vgq.ZAy() { // from class: com.bytedance.sdk.component.adexpress.dynamic.JXf.blP.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ZAy() {
        this.ZAy.ZAy();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ed() {
        this.ZAy.clearAnimation();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    /* JADX INFO: renamed from: pc, reason: merged with bridge method [inline-methods] */
    public Vgq JXf() {
        return this.ZAy;
    }
}
