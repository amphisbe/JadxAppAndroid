package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.NJ;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends View implements ZAy<JXf> {
    private ZAy<JXf> ZAy;

    public JXf(Context context) {
        this(context, null);
    }

    public JXf ZAy(hjQ hjq) {
        if (this.ZAy != null) {
            return this;
        }
        TopLayoutDislike2 topLayoutDislike2Load = new TopLayoutDislike2(getContext()).load(hjq);
        this.ZAy = topLayoutDislike2Load;
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ZAy(topLayoutDislike2Load, (ViewGroup) parent);
        }
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void clickSkip() {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.clickSkip();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void clickSound(String str) {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.clickSound(str);
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public View getCloseButton() {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            return zAy.getCloseButton();
        }
        return null;
    }

    public View getITopLayout() {
        Object obj = this.ZAy;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        setMeasuredDimension(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setListener(ed edVar) {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.setListener(edVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setShowDislike(boolean z3) {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.setShowDislike(z3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setShowEndCardNextAd(boolean z3, hjQ hjq) {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.setShowEndCardNextAd(z3, hjq);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setShowPlayableNextAd(boolean z3, hjQ hjq) {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.setShowPlayableNextAd(z3, hjq);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setShowSkip(boolean z3) {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.setShowSkip(z3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setShowSound(boolean z3) {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.setShowSound(z3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setSkipEnable(boolean z3) {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.setSkipEnable(z3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setSkipInvisiable() {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.setSkipInvisiable();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setSkipText(CharSequence charSequence) {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.setSkipText(charSequence);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setSoundMute(boolean z3) {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.setSoundMute(z3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.setTime(charSequence, charSequence2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void showCloseButton() {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.showCloseButton();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void showCountDownText() {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.showCountDownText();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void showSkipButton() {
        ZAy<JXf> zAy = this.ZAy;
        if (zAy != null) {
            zAy.showSkipButton();
        }
    }

    public JXf(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public JXf(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void ZAy(View view, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
        if (view != null) {
            view.setId(NJ.ufH);
        }
    }
}
