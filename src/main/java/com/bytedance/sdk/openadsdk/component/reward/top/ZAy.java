package com.bytedance.sdk.openadsdk.component.reward.top;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.hjQ;

/* JADX INFO: loaded from: classes.dex */
public interface ZAy<T extends View> {
    void clickSkip();

    void clickSound(String str);

    View getCloseButton();

    void setListener(ed edVar);

    void setShowDislike(boolean z3);

    void setShowEndCardNextAd(boolean z3, hjQ hjq);

    void setShowPlayableNextAd(boolean z3, hjQ hjq);

    void setShowSkip(boolean z3);

    void setShowSound(boolean z3);

    void setSkipEnable(boolean z3);

    void setSkipInvisiable();

    void setSkipText(CharSequence charSequence);

    void setSoundMute(boolean z3);

    void setTime(CharSequence charSequence, CharSequence charSequence2);

    void showCloseButton();

    void showCountDownText();

    void showSkipButton();
}
