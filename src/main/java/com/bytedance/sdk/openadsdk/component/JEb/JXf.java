package com.bytedance.sdk.openadsdk.component.JEb;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.widget.NJ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uLe;

/* JADX INFO: loaded from: classes.dex */
public abstract class JXf extends com.bytedance.sdk.openadsdk.core.ys.qQ {
    final qQ CjQ;
    uLe HFI;
    uLe JEb;
    com.bytedance.sdk.openadsdk.core.ys.pc JXf;
    com.bytedance.sdk.openadsdk.core.widget.JXf QgL;
    com.bytedance.sdk.openadsdk.core.ys.pc ZAy;
    com.bytedance.sdk.openadsdk.core.ys.CjQ cMH;
    com.bytedance.sdk.openadsdk.core.ys.JXf ed;
    com.bytedance.sdk.openadsdk.core.ys.CjQ par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    PAGLogoView f18404pc;
    com.bytedance.sdk.openadsdk.core.ys.CjQ qQ;
    com.bytedance.sdk.openadsdk.core.ys.CjQ ys;

    public JXf(Context context) {
        super(context);
        this.CjQ = new qQ(context);
    }

    public abstract com.bytedance.sdk.openadsdk.core.ys.pc getAdIconView();

    public PAGLogoView getAdLogo() {
        return this.f18404pc;
    }

    public abstract com.bytedance.sdk.openadsdk.core.ys.CjQ getAdTitleTextView();

    public com.bytedance.sdk.openadsdk.core.ys.pc getBackImage() {
        return this.ZAy;
    }

    public com.bytedance.sdk.openadsdk.core.ys.CjQ getClickButton() {
        return this.ys;
    }

    public com.bytedance.sdk.openadsdk.core.ys.CjQ getContent() {
        return this.par;
    }

    public com.bytedance.sdk.openadsdk.core.widget.JXf getDspAdChoice() {
        return this.QgL;
    }

    public uLe getHostAppIcon() {
        return this.HFI;
    }

    public com.bytedance.sdk.openadsdk.core.ys.CjQ getHostAppName() {
        return this.qQ;
    }

    public uLe getIconOnlyView() {
        return this.JEb;
    }

    public com.bytedance.sdk.openadsdk.core.ys.pc getImageView() {
        return this.JXf;
    }

    public com.bytedance.sdk.openadsdk.core.ys.ys getOverlayLayout() {
        return null;
    }

    public abstract NJ getScoreBar();

    public com.bytedance.sdk.openadsdk.core.ys.CjQ getTitle() {
        return this.cMH;
    }

    public com.bytedance.sdk.openadsdk.core.ys.CjQ getTopCountDown() {
        qQ qQVar = this.CjQ;
        if (qQVar != null) {
            return qQVar.getTopCountDown();
        }
        return null;
    }

    public View getTopDisLike() {
        qQ qQVar = this.CjQ;
        if (qQVar != null) {
            return qQVar.getTopDislike();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.ys.pc getTopSkip() {
        qQ qQVar = this.CjQ;
        if (qQVar != null) {
            return qQVar.getTopSkip();
        }
        return null;
    }

    public abstract View getUserInfo();

    public com.bytedance.sdk.openadsdk.core.ys.JXf getVideoContainer() {
        return this.ed;
    }
}
