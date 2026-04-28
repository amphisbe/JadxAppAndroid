package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class cMH extends pc {
    private float HFI;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ZAy f18203pc;
    private float ys;

    public class ZAy {
        private View ed;

        public ZAy(View view) {
            this.ed = view;
        }

        public void ZAy(int i7) {
            if (!"top".equals(cMH.this.ed.ZAy())) {
                ViewGroup.LayoutParams layoutParams = this.ed.getLayoutParams();
                layoutParams.height = i7;
                this.ed.setLayoutParams(layoutParams);
                this.ed.requestLayout();
                return;
            }
            if (cMH.this.JXf instanceof ViewGroup) {
                for (int i9 = 0; i9 < ((ViewGroup) cMH.this.JXf).getChildCount(); i9++) {
                    ((ViewGroup) cMH.this.JXf).getChildAt(i9).setTranslationY(i7 - cMH.this.ys);
                }
            }
            cMH cmh = cMH.this;
            cmh.JXf.setTranslationY(cmh.ys - i7);
        }
    }

    public cMH(View view, com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy zAy) {
        super(view, zAy);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc
    public List<ObjectAnimator> ZAy() {
        int i7;
        String str;
        View view = this.JXf;
        if ((view instanceof ImageView) && (view.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys)) {
            this.JXf = (View) this.JXf.getParent();
        }
        this.JXf.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.JXf, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f).setDuration((int) (this.ed.cMH() * 1000.0d));
        this.f18203pc = new ZAy(this.JXf);
        final int i9 = this.JXf.getLayoutParams().height;
        this.ys = i9;
        this.HFI = this.JXf.getLayoutParams().width;
        if (TtmlNode.LEFT.equals(this.ed.ZAy()) || TtmlNode.RIGHT.equals(this.ed.ZAy())) {
            i7 = (int) this.HFI;
            str = "width";
        } else {
            str = "height";
            i7 = i9;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.f18203pc, str, 0, i7).setDuration((int) (this.ed.cMH() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(ZAy(duration));
        arrayList.add(ZAy(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.cMH.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z3) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                cMH.this.f18203pc.ZAy(i9);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z3) {
            }
        });
        return arrayList;
    }
}
