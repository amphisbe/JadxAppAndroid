package com.bytedance.sdk.openadsdk.bzE;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uLe;

/* JADX INFO: loaded from: classes.dex */
public abstract class cMH extends com.bytedance.sdk.openadsdk.core.ys.JXf {
    protected com.bytedance.sdk.openadsdk.core.ys.CjQ HFI;
    protected uLe JXf;
    protected com.bytedance.sdk.openadsdk.core.ys.JXf ZAy;
    protected com.bytedance.sdk.openadsdk.core.ys.pc ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected com.bytedance.sdk.openadsdk.core.ys.CjQ f18383pc;
    protected com.bytedance.sdk.openadsdk.core.ys.CjQ ys;

    public cMH(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        ZAy(context);
    }

    public PAGLogoView CjQ(Context context) {
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        pAGLogoView.setId(520093739);
        return pAGLogoView;
    }

    public com.bytedance.sdk.openadsdk.core.ys.pc HFI(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        pcVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return pcVar;
    }

    public com.bytedance.sdk.openadsdk.core.ys.CjQ JXf(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ.setEllipsize(TextUtils.TruncateAt.END);
        cjQ.setMaxLines(1);
        cjQ.setSingleLine();
        cjQ.setTextColor(Color.parseColor("#FF999999"));
        cjQ.setTextSize(2, 12.0f);
        return cjQ;
    }

    public abstract void ZAy(Context context);

    public com.bytedance.sdk.openadsdk.core.ys.CjQ ed(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ.setEllipsize(TextUtils.TruncateAt.END);
        cjQ.setMaxLines(1);
        cjQ.setTextColor(Color.parseColor("#FF999999"));
        cjQ.setTextSize(2, 16.0f);
        return cjQ;
    }

    public FrameLayout getTtAdContainer() {
        return this.ZAy;
    }

    public TextView getTtFullAdAppName() {
        return this.f18383pc;
    }

    public TextView getTtFullAdDesc() {
        return this.ys;
    }

    public TextView getTtFullAdDownload() {
        return this.HFI;
    }

    public uLe getTtFullAdIcon() {
        return this.JXf;
    }

    public ImageView getTtFullImg() {
        return this.ed;
    }

    public com.bytedance.sdk.openadsdk.core.ys.CjQ pc(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_backup_btn_1"));
        cjQ.setGravity(17);
        cjQ.setText(hjQ.ZAy(context, "tt_video_download_apk"));
        cjQ.setTextColor(-1);
        cjQ.setTextSize(2, 14.0f);
        return cjQ;
    }

    public uLe qQ(Context context) {
        uLe ule = new uLe(context);
        ule.setScaleType(ImageView.ScaleType.FIT_XY);
        ule.setBackgroundColor(0);
        return ule;
    }

    public com.bytedance.sdk.openadsdk.core.ys.JXf ys(Context context) {
        return new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
    }
}
