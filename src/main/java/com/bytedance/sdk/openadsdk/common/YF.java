package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.GEA;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class YF {
    private ImageView CjQ;
    private final hjQ HFI;
    private TextView JEb;
    private boolean QgL;
    GEA ZAy;
    private com.bytedance.sdk.openadsdk.core.ys.HFI cMH;
    TTAdDislikeToast ed;
    private final Context qQ;
    private final RelativeLayout ys;
    final AtomicBoolean JXf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    final AtomicBoolean f18388pc = new AtomicBoolean(false);
    private final int par = DZJ.ed(com.bytedance.sdk.openadsdk.core.uLe.ZAy(), 44.0f);

    public YF(Context context, RelativeLayout relativeLayout, hjQ hjq) {
        this.qQ = context;
        this.ys = relativeLayout;
        this.HFI = hjq;
        ys();
    }

    private void HFI() {
        try {
            if (this.ZAy == null) {
                GEA gea = new GEA(this.qQ, this.HFI);
                this.ZAy = gea;
                gea.setDislikeSource("landing_page");
                this.ZAy.setCallback(new GEA.ZAy() { // from class: com.bytedance.sdk.openadsdk.common.YF.6
                    @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                    public void ZAy(View view) {
                        YF.this.JXf.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                    public void ed(View view) {
                        YF.this.JXf.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                    public void ZAy(FilterWord filterWord) {
                        if (YF.this.f18388pc.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        YF.this.f18388pc.set(true);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) this.ys.getRootView().findViewById(R.id.content);
            frameLayout.addView(this.ZAy);
            if (this.ed == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.qQ);
                this.ed = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTTitleNewStyleManager", th);
        }
    }

    private void qQ() {
        this.ed.show(TTAdDislikeToast.getDislikeTip());
    }

    private void ys() {
        this.CjQ = (ImageView) this.ys.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.cA);
        this.JEb = (TextView) this.ys.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Re);
        ImageView imageView = (ImageView) this.ys.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.th);
        this.cMH = (com.bytedance.sdk.openadsdk.core.ys.HFI) this.ys.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.ju);
        hjQ hjq = this.HFI;
        if (hjq != null) {
            this.JEb.setText(TextUtils.isEmpty(hjq.BVN()) ? com.bytedance.sdk.component.utils.hjQ.ZAy(this.qQ, "tt_web_title_default") : this.HFI.BVN());
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.YF.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                YF.this.pc();
            }
        });
    }

    public ImageView JXf() {
        return this.CjQ;
    }

    public void ed() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ys.getLayoutParams();
            if (this.QgL || marginLayoutParams.topMargin != 0) {
                return;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, -this.par);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.YF.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    YF.this.ys.setLayoutParams(marginLayoutParams);
                }
            });
            valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.YF.5
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    YF.this.QgL = false;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    YF.this.QgL = true;
                }
            });
            valueAnimatorOfInt.start();
        } catch (Throwable unused) {
        }
    }

    public void pc() {
        if (this.f18388pc.get()) {
            qQ();
            return;
        }
        if (this.ZAy == null) {
            HFI();
        }
        GEA gea = this.ZAy;
        if (gea != null) {
            gea.ZAy();
        }
    }

    public void ZAy(int i7) {
        if (i7 == 100) {
            this.cMH.setVisibility(8);
        } else {
            this.cMH.setVisibility(0);
            this.cMH.setProgress(i7);
        }
    }

    public void ZAy() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ys.getLayoutParams();
            if (this.QgL) {
                return;
            }
            int i7 = marginLayoutParams.topMargin;
            int i9 = this.par;
            if (i7 == (-i9)) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-i9, 0);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.YF.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        YF.this.ys.setLayoutParams(marginLayoutParams);
                    }
                });
                valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.YF.3
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        YF.this.QgL = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        YF.this.QgL = true;
                    }
                });
                valueAnimatorOfInt.start();
            }
        } catch (Throwable unused) {
        }
    }
}
