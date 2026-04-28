package com.bytedance.sdk.component.adexpress.HFI;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.bytedance.sdk.component.utils.uH;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends TextSwitcher implements ViewSwitcher.ViewFactory, uH.ZAy {
    private int CjQ;
    private TextView HFI;
    private float JEb;
    private int JXf;
    private int QgL;
    private int TH;
    Animation.AnimationListener ZAy;
    private Handler bzE;
    private int cMH;
    private List<String> ed;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final int f18168pc;
    private int qQ;
    private Context ys;

    public ZAy(Context context, int i7, float f5, int i9, int i10) {
        super(context);
        this.ed = new ArrayList();
        this.JXf = 0;
        this.f18168pc = 1;
        this.bzE = new uH(Looper.getMainLooper(), this);
        this.ZAy = new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.ZAy.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (ZAy.this.HFI != null) {
                    ZAy.this.HFI.setText("");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        };
        this.ys = context;
        this.CjQ = i7;
        this.JEb = f5;
        this.cMH = i9;
        this.TH = i10;
        JXf();
    }

    private void JXf() {
        setFactory(this);
    }

    public void ed() {
        List<String> list = this.ed;
        if (list == null || list.size() <= 0) {
            return;
        }
        int i7 = this.JXf;
        this.JXf = i7 + 1;
        this.par = i7;
        setText(this.ed.get(i7));
        if (this.JXf > this.ed.size() - 1) {
            this.JXf = 0;
        }
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(getContext());
        this.HFI = textView;
        textView.setTextColor(this.CjQ);
        this.HFI.setTextSize(this.JEb);
        this.HFI.setMaxLines(this.cMH);
        this.HFI.setTextAlignment(this.TH);
        return this.HFI;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.bzE.sendEmptyMessageDelayed(1, this.qQ);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.bzE.removeMessages(1);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        try {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(com.bytedance.sdk.component.adexpress.dynamic.ys.par.ed(this.ed.get(this.par), this.JEb, false)[0], 1073741824), i7);
        } catch (Exception unused) {
            super.onMeasure(i7, i9);
        }
    }

    public void setAnimationDuration(int i7) {
        this.qQ = i7;
    }

    public void setAnimationText(List<String> list) {
        this.ed = list;
    }

    public void setAnimationType(int i7) {
        this.QgL = i7;
    }

    public void setMaxLines(int i7) {
        this.cMH = i7;
    }

    public void setTextColor(int i7) {
        this.CjQ = i7;
    }

    public void setTextSize(float f5) {
        this.JEb = f5;
    }

    public void ZAy() {
        int i7 = this.QgL;
        if (i7 == 1) {
            setInAnimation(getContext(), com.bytedance.sdk.component.utils.hjQ.JEb(this.ys, "tt_text_animation_y_in"));
            setOutAnimation(getContext(), com.bytedance.sdk.component.utils.hjQ.JEb(this.ys, "tt_text_animation_y_out"));
        } else if (i7 == 0) {
            setInAnimation(getContext(), com.bytedance.sdk.component.utils.hjQ.JEb(this.ys, "tt_text_animation_x_in"));
            setOutAnimation(getContext(), com.bytedance.sdk.component.utils.hjQ.JEb(this.ys, "tt_text_animation_x_in"));
            getInAnimation().setInterpolator(new LinearInterpolator());
            getOutAnimation().setInterpolator(new LinearInterpolator());
            getInAnimation().setAnimationListener(this.ZAy);
            getOutAnimation().setAnimationListener(this.ZAy);
        }
        this.bzE.sendEmptyMessage(1);
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        if (message.what != 1) {
            return;
        }
        ed();
        this.bzE.sendEmptyMessageDelayed(1, this.qQ);
    }
}
