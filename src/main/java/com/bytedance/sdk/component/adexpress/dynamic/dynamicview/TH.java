package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class TH extends HFI {
    public TH(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        TextView textView = new TextView(context);
        this.GEA = textView;
        textView.setTag(Integer.valueOf(getClickArea()));
        addView(this.GEA, getWidgetLayoutParams());
    }

    private boolean ZAy() {
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.QgL.ed) && this.QgL.ed.contains("adx:")) || com.bytedance.sdk.component.adexpress.dynamic.ys.par.ed();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public void HFI() {
        com.bytedance.sdk.component.adexpress.ed.TH renderRequest = this.bzE.getRenderRequest();
        if (renderRequest == null || !TextUtils.isEmpty(renderRequest.uH())) {
            super.HFI();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.qQ, this.CjQ);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0080  */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean JEb() {
        /*
            r4 = this;
            super.JEb()
            android.view.View r0 = r4.GEA
            com.bytedance.sdk.component.adexpress.dynamic.pc.qQ r1 = r4.QgL
            int r1 = r1.CjQ()
            r0.setTextAlignment(r1)
            android.view.View r0 = r4.GEA
            android.widget.TextView r0 = (android.widget.TextView) r0
            com.bytedance.sdk.component.adexpress.dynamic.pc.qQ r1 = r4.QgL
            int r1 = r1.qQ()
            r0.setTextColor(r1)
            android.view.View r0 = r4.GEA
            android.widget.TextView r0 = (android.widget.TextView) r0
            com.bytedance.sdk.component.adexpress.dynamic.pc.qQ r1 = r4.QgL
            float r1 = r1.ys()
            r0.setTextSize(r1)
            boolean r0 = com.bytedance.sdk.component.adexpress.pc.ed()
            if (r0 == 0) goto L8a
            android.view.View r0 = r4.GEA
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            r0.setIncludeFontPadding(r1)
            android.view.View r0 = r4.GEA
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.content.Context r2 = com.bytedance.sdk.component.adexpress.pc.ZAy()
            int r3 = r4.CjQ
            float r3 = (float) r3
            int r2 = com.bytedance.sdk.component.adexpress.pc.qQ.ed(r2, r3)
            com.bytedance.sdk.component.adexpress.dynamic.pc.qQ r3 = r4.QgL
            int r3 = r3.ed()
            int r2 = r2 - r3
            com.bytedance.sdk.component.adexpress.dynamic.pc.qQ r3 = r4.QgL
            int r3 = r3.ZAy()
            int r2 = r2 - r3
            float r2 = (float) r2
            r3 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 - r3
            com.bytedance.sdk.component.adexpress.dynamic.pc.qQ r3 = r4.QgL
            float r3 = r3.ys()
            float r2 = java.lang.Math.min(r2, r3)
            r0.setTextSize(r2)
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView r0 = r4.bzE
            if (r0 == 0) goto L80
            com.bytedance.sdk.component.adexpress.ed.TH r0 = r0.getRenderRequest()
            if (r0 == 0) goto L80
            java.lang.String r0 = r0.Ztl()
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L80
            android.view.View r2 = r4.GEA
            android.widget.TextView r2 = (android.widget.TextView) r2
            r2.setText(r0)
            goto L82
        L80:
            r1 = 8
        L82:
            android.view.View r0 = r4.GEA
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setVisibility(r1)
            goto Lc3
        L8a:
            boolean r0 = r4.ZAy()
            if (r0 == 0) goto Lb2
            boolean r0 = com.bytedance.sdk.component.adexpress.dynamic.ys.par.ed()
            if (r0 == 0) goto La2
            android.view.View r0 = r4.GEA
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = com.bytedance.sdk.component.adexpress.dynamic.ys.par.ZAy()
            r0.setText(r1)
            goto Lc3
        La2:
            android.view.View r0 = r4.GEA
            android.widget.TextView r0 = (android.widget.TextView) r0
            com.bytedance.sdk.component.adexpress.dynamic.pc.qQ r1 = r4.QgL
            java.lang.String r1 = r1.ed
            java.lang.String r1 = com.bytedance.sdk.component.adexpress.dynamic.ys.par.ZAy(r1)
            r0.setText(r1)
            goto Lc3
        Lb2:
            android.view.View r0 = r4.GEA
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "tt_logo_cn"
            int r1 = com.bytedance.sdk.component.utils.hjQ.ed(r1, r2)
            r0.setText(r1)
        Lc3:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.TH.JEb():boolean");
    }
}
