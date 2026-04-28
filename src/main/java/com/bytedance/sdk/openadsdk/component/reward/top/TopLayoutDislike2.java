package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.HFI;
import com.bytedance.sdk.openadsdk.core.ys.CjQ;
import com.bytedance.sdk.openadsdk.core.ys.pc;
import com.bytedance.sdk.openadsdk.core.ys.ys;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.par;
import com.kuaishou.weapon.p0.t;

/* JADX INFO: loaded from: classes.dex */
public class TopLayoutDislike2 extends ys implements ZAy<TopLayoutDislike2> {
    private boolean hasCutDown;
    private boolean hasShowClose;
    private boolean isVast;
    private pc mCloseBtn;
    private View mImgDislike;
    private ImageView mImgSound;
    private boolean mIsSoundMute;
    private TextView mNextAdTextTv;
    private ys mPlayableNextAd;
    private CharSequence mProgressStr;
    private ImageView mSkipIV;
    private TextView mTextViewCountDown;
    private ed mTopListener;
    private boolean shouldShowSkipTime;
    private int skipTime;
    private int videoDuration;

    public TopLayoutDislike2(Context context) {
        this(context, null);
    }

    private ImageView getCommonRingBGImageView() {
        pc pcVar = new pc(getContext());
        int iEd = DZJ.ed(getContext(), 5.0f);
        pcVar.setPadding(iEd, iEd, iEd, iEd);
        pcVar.setScaleType(ImageView.ScaleType.CENTER);
        pcVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.pc.ZAy());
        return pcVar;
    }

    private void initListener() {
        View view = this.mImgDislike;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.ed(view2);
                    }
                }
            });
        }
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TopLayoutDislike2.this.mIsSoundMute = !r0.mIsSoundMute;
                    TopLayoutDislike2.this.mImgSound.setImageDrawable(TopLayoutDislike2.this.mSkipIV != null ? TopLayoutDislike2.this.mIsSoundMute ? hjQ.JXf(TopLayoutDislike2.this.getContext(), "tt_reward_full_mute") : hjQ.JXf(TopLayoutDislike2.this.getContext(), "tt_reward_full_unmute") : TopLayoutDislike2.this.mIsSoundMute ? par.ZAy(TopLayoutDislike2.this.getContext(), "tt_mute_wrapper") : par.ZAy(TopLayoutDislike2.this.getContext(), "tt_unmute_wrapper"));
                    if (TopLayoutDislike2.this.mImgSound.getDrawable() != null) {
                        TopLayoutDislike2.this.mImgSound.getDrawable().setAutoMirrored(true);
                    }
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        Object tag = TopLayoutDislike2.this.mImgSound.getTag(TopLayoutDislike2.this.mImgSound.getId());
                        TopLayoutDislike2.this.mTopListener.ZAy(view2, tag instanceof String ? tag.toString() : "nativeClick");
                    }
                    TopLayoutDislike2.this.mImgSound.setTag(TopLayoutDislike2.this.mImgSound.getId(), null);
                }
            });
        }
        ImageView imageView2 = this.mSkipIV;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.ZAy(view2);
                    }
                }
            });
        } else {
            TextView textView = this.mTextViewCountDown;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TopLayoutDislike2.this.mTopListener != null) {
                            TopLayoutDislike2.this.mTopListener.ZAy(view2);
                        }
                    }
                });
            }
        }
        pc pcVar = this.mCloseBtn;
        if (pcVar != null) {
            pcVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.JXf(view2);
                    }
                }
            });
        }
        ys ysVar = this.mPlayableNextAd;
        if (ysVar != null) {
            ysVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.pc(view2);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void initView(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        int iEd = DZJ.ed(getContext(), 16.0f);
        int iEd2 = DZJ.ed(getContext(), 20.0f);
        int iEd3 = DZJ.ed(getContext(), 28.0f);
        this.mImgSound = getCommonRingBGImageView();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iEd3, iEd3);
        layoutParams.leftMargin = iEd;
        layoutParams.topMargin = iEd2;
        this.mImgSound.setId(NJ.Xn);
        this.mImgSound.setLayoutParams(layoutParams);
        ImageView commonRingBGImageView = getCommonRingBGImageView();
        this.mImgDislike = commonRingBGImageView;
        commonRingBGImageView.setId(520093713);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iEd3, iEd3);
        layoutParams2.topMargin = iEd2;
        layoutParams2.leftMargin = iEd;
        this.mImgDislike.setLayoutParams(layoutParams2);
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        view.setLayoutParams(layoutParams3);
        CjQ cjQ = new CjQ(getContext());
        this.mTextViewCountDown = cjQ;
        cjQ.setBackground(com.bytedance.sdk.openadsdk.core.widget.pc.ed());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, DZJ.ed(getContext(), 28.0f));
        layoutParams4.topMargin = DZJ.ed(getContext(), 20.0f);
        int iEd4 = DZJ.ed(getContext(), 16.0f);
        layoutParams2.rightMargin = iEd4;
        layoutParams4.rightMargin = iEd4;
        int iEd5 = DZJ.ed(getContext(), 12.0f);
        DZJ.ed(getContext(), 5.0f);
        this.mTextViewCountDown.setPadding(iEd5, 0, iEd5, 0);
        this.mTextViewCountDown.setLayoutParams(layoutParams4);
        this.mTextViewCountDown.setGravity(17);
        this.mTextViewCountDown.setTextColor(-1);
        this.mTextViewCountDown.setTextSize(14.0f);
        this.mTextViewCountDown.setVisibility(8);
        ys ysVar = new ys(getContext());
        this.mPlayableNextAd = ysVar;
        ysVar.setOrientation(0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, iEd3);
        layoutParams5.topMargin = DZJ.ed(getContext(), 20.0f);
        layoutParams5.rightMargin = DZJ.ed(getContext(), 16.0f);
        this.mPlayableNextAd.setLayoutParams(layoutParams5);
        this.mPlayableNextAd.setBackground(com.bytedance.sdk.openadsdk.core.widget.pc.ed());
        this.mPlayableNextAd.setVisibility(8);
        this.mNextAdTextTv = new CjQ(getContext());
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, DZJ.ed(getContext(), 28.0f));
        layoutParams6.gravity = 16;
        this.mNextAdTextTv.setLayoutParams(layoutParams6);
        this.mNextAdTextTv.setPadding(iEd5, 0, 0, 0);
        String strYcf = Ztl.ycf(hjq);
        if (TextUtils.isEmpty(strYcf)) {
            this.mNextAdTextTv.setText(hjQ.ed(getContext(), "tt_multiple_playable_next_ad_tips"));
        } else {
            this.mNextAdTextTv.setText(strYcf);
        }
        this.mNextAdTextTv.setGravity(17);
        this.mNextAdTextTv.setTextColor(-1);
        this.mNextAdTextTv.setTextSize(14.0f);
        pc pcVar = new pc(getContext());
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(iEd5, iEd5);
        layoutParams7.rightMargin = iEd5;
        pcVar.setScaleType(ImageView.ScaleType.CENTER);
        layoutParams7.gravity = 16;
        pcVar.setLayoutParams(layoutParams7);
        pcVar.setImageResource(hjQ.pc(uLe.ZAy(), "tt_ad_arrow_right"));
        this.mPlayableNextAd.addView(this.mNextAdTextTv);
        this.mPlayableNextAd.addView(pcVar);
        ImageView commonRingBGImageView2 = getCommonRingBGImageView();
        this.mSkipIV = commonRingBGImageView2;
        commonRingBGImageView2.setId(520093714);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(iEd3, iEd3);
        layoutParams8.topMargin = iEd2;
        layoutParams8.rightMargin = iEd;
        this.mSkipIV.setLayoutParams(layoutParams8);
        this.mSkipIV.setScaleType(ImageView.ScaleType.CENTER_CROP);
        pc pcVarEd = HFI.ed(getContext());
        this.mCloseBtn = pcVarEd;
        pcVarEd.setId(520093708);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams9.gravity = 8388661;
        layoutParams9.topMargin = DZJ.ed(getContext(), 20.0f);
        layoutParams9.rightMargin = DZJ.ed(getContext(), 24.0f);
        this.mCloseBtn.setLayoutParams(layoutParams9);
        this.mCloseBtn.setContentDescription(hjQ.ZAy(getContext(), "tt_ad_close_text"));
        this.mCloseBtn.setVisibility(8);
        addView(this.mImgSound);
        addView(this.mImgDislike);
        addView(view);
        addView(this.mTextViewCountDown);
        addView(this.mPlayableNextAd);
        addView(this.mSkipIV);
        addView(this.mCloseBtn);
    }

    private void updateTime(boolean z3) {
        if (this.hasShowClose) {
            return;
        }
        if (this.shouldShowSkipTime) {
            this.mSkipIV.setVisibility(8);
            this.mTextViewCountDown.setVisibility(0);
        } else if (z3) {
            this.mTextViewCountDown.setVisibility(0);
            this.mSkipIV.setVisibility(8);
        } else {
            this.mTextViewCountDown.setVisibility(8);
            this.mSkipIV.setVisibility(0);
        }
    }

    public void clickDislike() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void clickSkip() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.performClick();
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void clickSound(String str) {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setTag(imageView.getId(), str);
            this.mImgSound.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public View getCloseButton() {
        return this.mCloseBtn;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setListener(ed edVar) {
        this.mTopListener = edVar;
    }

    public void setShouldShowSkipTime(boolean z3) {
        this.shouldShowSkipTime = z3;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setShowDislike(boolean z3) {
        View view = this.mImgDislike;
        if (view == null || this.isVast) {
            return;
        }
        view.setVisibility(z3 ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setShowEndCardNextAd(boolean z3, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        ys ysVar = this.mPlayableNextAd;
        if (ysVar != null) {
            ysVar.setVisibility(z3 ? 0 : 8);
            if (this.mNextAdTextTv == null || !z3 || hjq == null || hjq.gA() == null) {
                return;
            }
            String strEd = hjq.gA().ed();
            if (TextUtils.isEmpty(strEd)) {
                return;
            }
            this.mNextAdTextTv.setText(strEd);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setShowPlayableNextAd(boolean z3, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        ys ysVar = this.mPlayableNextAd;
        if (ysVar != null) {
            ysVar.setVisibility(z3 ? 0 : 8);
            if (this.mNextAdTextTv == null || !z3) {
                return;
            }
            String strYcf = Ztl.ycf(hjq);
            if (TextUtils.isEmpty(strYcf)) {
                this.mNextAdTextTv.setText(hjQ.ed(getContext(), "tt_multiple_playable_next_ad_tips"));
            } else {
                this.mNextAdTextTv.setText(strYcf);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setShowSkip(boolean z3) {
        TextView textView = this.mTextViewCountDown;
        if (textView == null) {
            return;
        }
        if (!z3) {
            textView.setText("");
        }
        if (this.mSkipIV.getVisibility() == 4) {
            return;
        }
        this.hasShowClose = !z3;
        this.mSkipIV.setVisibility((z3 && this.hasCutDown) ? 0 : 8);
        this.mTextViewCountDown.setVisibility(z3 & (TextUtils.isEmpty(this.mTextViewCountDown.getText()) ^ true) ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setShowSound(boolean z3) {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setVisibility(z3 ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setSkipEnable(boolean z3) {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setEnabled(z3);
            this.mSkipIV.setClickable(z3);
            return;
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.setEnabled(z3);
            this.mTextViewCountDown.setClickable(z3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setSkipInvisiable() {
        this.mTextViewCountDown.setWidth(20);
        this.mTextViewCountDown.setVisibility(4);
        this.mSkipIV.setVisibility(4);
        this.hasShowClose = true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setSkipText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.mTextViewCountDown.setVisibility(8);
            return;
        }
        this.mTextViewCountDown.setText(charSequence);
        if (this.mTextViewCountDown.getVisibility() != 0) {
            this.mTextViewCountDown.setVisibility(0);
        }
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setSoundMute(boolean z3) {
        this.mIsSoundMute = z3;
        this.mImgSound.setImageDrawable(this.mSkipIV != null ? z3 ? hjQ.JXf(getContext(), "tt_reward_full_mute") : hjQ.JXf(getContext(), "tt_reward_full_unmute") : z3 ? par.ZAy(getContext(), "tt_mute_wrapper") : par.ZAy(getContext(), "tt_unmute_wrapper"));
        if (this.mImgSound.getDrawable() != null) {
            this.mImgSound.getDrawable().setAutoMirrored(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.mProgressStr = charSequence;
        }
        if (this.mSkipIV == null) {
            return;
        }
        this.hasCutDown = true;
        if (this.shouldShowSkipTime) {
            this.mTextViewCountDown.setText(((Object) this.mProgressStr) + t.f21490g);
            updateTime(false);
            return;
        }
        String str = (String) this.mProgressStr;
        try {
            int i7 = this.skipTime;
            int i9 = i7 == 0 ? Integer.parseInt(str) : i7 - (this.videoDuration - Integer.parseInt(str));
            if (i9 <= 0) {
                this.mTextViewCountDown.setText(((Object) this.mProgressStr) + t.f21490g);
                updateTime(false);
                return;
            }
            if (this.skipTime == 0) {
                updateTime(false);
                return;
            }
            this.mTextViewCountDown.setText(i9 + t.f21490g);
            updateTime(true);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void showCloseButton() {
        setSkipInvisiable();
        this.mSkipIV.setVisibility(8);
        this.mCloseBtn.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void showCountDownText() {
        this.mTextViewCountDown.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.ZAy
    public void showSkipButton() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.mTextViewCountDown.setVisibility(8);
    }

    public TopLayoutDislike2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopLayoutDislike2 load(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        initView(hjq);
        this.mImgDislike.setVisibility(0);
        ((ImageView) this.mImgDislike).setImageResource(hjQ.pc(uLe.ZAy(), "tt_reward_full_feedback"));
        if (!TH.JA().TH(String.valueOf(hjq.mwh())) || hjq.iXK() == 5 || hjq.iXK() == 6) {
            this.mSkipIV.setImageResource(hjQ.pc(uLe.ZAy(), "tt_close_btn"));
        } else {
            this.mSkipIV.setImageResource(hjQ.pc(uLe.ZAy(), "tt_skip_btn"));
        }
        if (this.mSkipIV.getDrawable() != null) {
            this.mSkipIV.getDrawable().setAutoMirrored(true);
        }
        this.mSkipIV.setVisibility(8);
        this.videoDuration = hjq.JA() == null ? 0 : hjq.JA().lw() * ((int) hjq.JA().HFI());
        if (VN.pc(hjq) && hjq.blP() != null) {
            this.videoDuration = (int) hjq.blP().ed();
        } else if (VN.ys(hjq) && hjq.blP() != null) {
            this.videoDuration = (int) hjq.blP().pc();
        }
        if (this.videoDuration <= 0) {
            this.videoDuration = 10;
        }
        if (hjq.GQ() != 8 || hjq.qzz() == null) {
            this.skipTime = hjq.Tkq();
        } else {
            this.skipTime = hjq.Dr();
        }
        if (Ztl.JXf(hjq)) {
            this.skipTime = uLe.pc().ZAy(String.valueOf(hjq.mwh()), hjq.Cxj());
            this.videoDuration = hjq.QTp();
        }
        int i7 = this.skipTime;
        this.shouldShowSkipTime = i7 == -1 || i7 >= this.videoDuration;
        if (hjq.EuA()) {
            this.mImgDislike.setVisibility(8);
            this.isVast = true;
        }
        this.mTextViewCountDown.setVisibility(4);
        this.mTextViewCountDown.setText("");
        this.mTextViewCountDown.setEnabled(false);
        this.mTextViewCountDown.setClickable(false);
        initListener();
        return this;
    }

    public TopLayoutDislike2(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mProgressStr = "";
        setOrientation(0);
    }
}
