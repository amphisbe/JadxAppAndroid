package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.p0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AcquireRewardPopViewParameters {
    public AcquireRewardPopViewBehaviourListener behaviourListener;
    public String failTip;
    public String failTitle;
    public String language;
    public String placementId;
    public List<String> rightAnswerList;
    public String slideSuccessTitle;
    public String slideTip;
    public String slideTitle;
    public String successTip;
    public String successTitle;
    public String tips;
    public String title;
    public String unitId;
    public int viewType;
    public List<String> wrongAnswerList;
    public int autoDismissTime = 5;
    public int reduceTime = 0;
    public boolean canClickMaskArea = true;
    public int viewBackLayerTopColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFC27A;
    public int viewBackLayerBottomColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FF932B;
    public int viewForegroundTopColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBE2;
    public int viewForegroundBottomColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFE0B5;
    public int buttonBackgroundLightColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FF8B00;
    public int buttonBackgroundDarkColor = AcquireRewardPopViewConst.DEFAULT_COLOR_33EF7601;
    public int titleTextColor = AcquireRewardPopViewConst.DEFAULT_COLOR_E56F19;
    public int tipTextColor = AcquireRewardPopViewConst.DEFAULT_COLOR_89664C;
    public int buttonTextLightColor = -1;
    public int buttonTextDarkColor = AcquireRewardPopViewConst.DEFAULT_COLOR_D26700;
    public int successTipTextColor = -1;
    public int failTipTextColor = -1;
    public int containerBackgroundColor = AcquireRewardPopViewConst.DEFAULT_COLOR_50000000;
    public int successTitleGradientStartColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
    public int successTitleGradientEndColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
    public int successTitleShadowColor = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
    public int successTitleTextSize = 40;
    public float successTitleShadowRadius = 3.0f;
    public float successTitleShadowDx = 1.5f;
    public float successTitleShadowDy = 1.8f;
    public int failTitleGradientStartColor = -1;
    public int failTitleGradientEndColor = AcquireRewardPopViewConst.DEFAULT_COLOR_8B6B45;
    public int failTitleShadowColor = AcquireRewardPopViewConst.DEFAULT_COLOR_3B3127;
    public int failTitleTextSize = 40;
    public float failTitleShadowRadius = 3.0f;
    public float failTitleShadowDx = 1.5f;
    public float failTitleShadowDy = 1.8f;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AcquireRewardPopViewParameters f24809a;

        public Builder(String str, String str2, int i7, String str3) {
            AcquireRewardPopViewParameters acquireRewardPopViewParameters = new AcquireRewardPopViewParameters();
            this.f24809a = acquireRewardPopViewParameters;
            acquireRewardPopViewParameters.placementId = str;
            acquireRewardPopViewParameters.unitId = str2;
            acquireRewardPopViewParameters.viewType = i7;
            acquireRewardPopViewParameters.language = str3;
            a(str3);
        }

        /* JADX WARN: Removed duplicated region for block: B:4:0x000e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void a(java.lang.String r6) {
            /*
                Method dump skipped, instruction units count: 266
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters.Builder.a(java.lang.String):void");
        }

        public AcquireRewardPopViewParameters build() {
            return this.f24809a;
        }

        public Builder setAutoDismissTime(int i7) {
            this.f24809a.autoDismissTime = i7;
            return this;
        }

        public Builder setBehaviourListener(AcquireRewardPopViewBehaviourListener acquireRewardPopViewBehaviourListener) {
            this.f24809a.behaviourListener = acquireRewardPopViewBehaviourListener;
            return this;
        }

        public Builder setButtonBackgroundDarkColor(int i7) {
            this.f24809a.buttonBackgroundDarkColor = i7;
            return this;
        }

        public Builder setButtonBackgroundLightColor(int i7) {
            this.f24809a.buttonBackgroundLightColor = i7;
            return this;
        }

        public Builder setButtonTextDarkColor(int i7) {
            this.f24809a.buttonTextDarkColor = i7;
            return this;
        }

        public Builder setButtonTextLightColor(int i7) {
            this.f24809a.buttonTextLightColor = i7;
            return this;
        }

        public Builder setCanClickMaskArea(boolean z3) {
            this.f24809a.canClickMaskArea = z3;
            return this;
        }

        public Builder setContainerBackgroundColor(int i7) {
            this.f24809a.containerBackgroundColor = i7;
            return this;
        }

        public Builder setFailTip(String str) {
            this.f24809a.failTip = str;
            return this;
        }

        public Builder setFailTipTextColor(int i7) {
            this.f24809a.failTipTextColor = i7;
            return this;
        }

        public Builder setFailTitle(String str) {
            this.f24809a.failTitle = str;
            return this;
        }

        public Builder setFailTitleGradientEndColor(int i7) {
            this.f24809a.failTitleGradientEndColor = i7;
            return this;
        }

        public Builder setFailTitleGradientStartColor(int i7) {
            this.f24809a.failTitleGradientStartColor = i7;
            return this;
        }

        public Builder setFailTitleShadowColor(int i7) {
            this.f24809a.failTitleShadowColor = i7;
            return this;
        }

        public Builder setFailTitleShadowDx(float f5) {
            this.f24809a.failTitleShadowDx = f5;
            return this;
        }

        public Builder setFailTitleShadowDy(float f5) {
            this.f24809a.failTitleShadowDy = f5;
            return this;
        }

        public Builder setFailTitleShadowRadius(float f5) {
            this.f24809a.failTitleShadowRadius = f5;
            return this;
        }

        public Builder setFailTitleTextSize(int i7) {
            this.f24809a.failTitleTextSize = i7;
            return this;
        }

        public Builder setReduceTime(int i7) {
            this.f24809a.reduceTime = i7;
            return this;
        }

        public Builder setRightAnswerList(ArrayList<String> arrayList) {
            this.f24809a.rightAnswerList = arrayList;
            return this;
        }

        public Builder setSlideSuccessTitle(String str) {
            this.f24809a.slideSuccessTitle = str;
            return this;
        }

        public Builder setSlideTip(String str) {
            this.f24809a.slideTip = str;
            return this;
        }

        public Builder setSlideTitle(String str) {
            this.f24809a.slideTitle = str;
            return this;
        }

        public Builder setSuccessTip(String str) {
            this.f24809a.successTip = str;
            return this;
        }

        public Builder setSuccessTipTextColor(int i7) {
            this.f24809a.successTipTextColor = i7;
            return this;
        }

        public Builder setSuccessTitle(String str) {
            this.f24809a.successTitle = str;
            return this;
        }

        public Builder setSuccessTitleGradientEndColor(int i7) {
            this.f24809a.successTitleGradientEndColor = i7;
            return this;
        }

        public Builder setSuccessTitleGradientStartColor(int i7) {
            this.f24809a.successTitleGradientStartColor = i7;
            return this;
        }

        public Builder setSuccessTitleShadowColor(int i7) {
            this.f24809a.successTitleShadowColor = i7;
            return this;
        }

        public Builder setSuccessTitleShadowDx(float f5) {
            this.f24809a.successTitleShadowDx = f5;
            return this;
        }

        public Builder setSuccessTitleShadowDy(float f5) {
            this.f24809a.successTitleShadowDy = f5;
            return this;
        }

        public Builder setSuccessTitleShadowRadius(float f5) {
            this.f24809a.successTitleShadowRadius = f5;
            return this;
        }

        public Builder setSuccessTitleTextSize(int i7) {
            this.f24809a.successTitleTextSize = i7;
            return this;
        }

        public Builder setTipTextColor(int i7) {
            this.f24809a.tipTextColor = i7;
            return this;
        }

        public Builder setTips(String str) {
            this.f24809a.tips = str;
            return this;
        }

        public Builder setTitle(String str) {
            this.f24809a.title = str;
            return this;
        }

        public Builder setTitleTextColor(int i7) {
            this.f24809a.titleTextColor = i7;
            return this;
        }

        public Builder setViewBackLayerBottomColor(int i7) {
            this.f24809a.viewBackLayerBottomColor = i7;
            return this;
        }

        public Builder setViewBackLayerTopColor(int i7) {
            this.f24809a.viewBackLayerTopColor = i7;
            return this;
        }

        public Builder setViewForegroundBottomColor(int i7) {
            this.f24809a.viewForegroundBottomColor = i7;
            return this;
        }

        public Builder setViewForegroundTopColor(int i7) {
            this.f24809a.viewForegroundTopColor = i7;
            return this;
        }

        public Builder setWrongAnswerList(ArrayList<String> arrayList) {
            this.f24809a.wrongAnswerList = arrayList;
            return this;
        }
    }

    public static Builder builder(String str, String str2, int i7, String str3) {
        if (TextUtils.isEmpty(str2)) {
            p0.b("AcquireRewardPopViewParameters", "Unit id must not null.");
            return null;
        }
        if (i7 == 0) {
            i7 = 1;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "EN";
        }
        return new Builder(str, str2, i7, str3);
    }
}
