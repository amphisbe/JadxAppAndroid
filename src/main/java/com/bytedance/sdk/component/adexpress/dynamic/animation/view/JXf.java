package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.par;
import com.bytedance.sdk.component.adexpress.dynamic.pc.qQ;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private int HFI;
    Paint ZAy;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18205pc;
    private int ys;
    Path ed = new Path();
    Path JXf = new Path();

    public JXf() {
        Paint paint = new Paint();
        this.ZAy = paint;
        paint.setAntiAlias(true);
    }

    public void ZAy(Canvas canvas, IAnimation iAnimation, View view) {
        int iIntValue;
        String str;
        float[] fArrEd;
        int iIntValue2 = 0;
        if (iAnimation.getRippleValue() != 0.0f) {
            if (com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf() != null) {
                try {
                    str = (String) view.getTag(2097610712);
                } catch (Exception unused) {
                    str = "";
                }
                try {
                    fArrEd = qQ.ed(str);
                } catch (Exception unused2) {
                    fArrEd = null;
                }
                if (str.startsWith("#")) {
                    this.ZAy.setColor(Color.parseColor(str));
                    this.ZAy.setAlpha(90);
                } else if (fArrEd != null) {
                    this.ZAy.setColor(com.bytedance.sdk.component.adexpress.pc.qQ.ZAy((1.0f - iAnimation.getRippleValue()) * fArrEd[3], fArrEd[0] / 256.0f, fArrEd[1] / 256.0f, fArrEd[2] / 256.0f));
                }
            }
            ((ViewGroup) view.getParent()).setClipChildren(true);
            canvas.drawCircle(this.f18205pc, this.ys, iAnimation.getRippleValue() * Math.min(r1, r4) * 2, this.ZAy);
        }
        if (iAnimation.getShineValue() != 0.0f) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).setClipChildren(true);
            }
            if (view.getParent().getParent() != null) {
                ((ViewGroup) view.getParent().getParent()).setClipChildren(true);
            }
            this.ed.reset();
            try {
                iIntValue = ((Integer) view.getTag(2097610711)).intValue();
            } catch (Exception unused3) {
                iIntValue = 0;
            }
            if (iIntValue >= 0) {
                int shineValue = ((int) (iAnimation.getShineValue() * ((this.ys * 2) + ((iIntValue * 2) + (this.f18205pc * 4))))) - ((this.ys * 2) + iIntValue);
                float f5 = shineValue;
                int i7 = this.ys;
                this.ZAy.setShader(new LinearGradient(f5, 0.0f, ((iIntValue + i7) / 2) + shineValue, i7 / 2, new int[]{Color.parseColor("#20ffffff"), Color.parseColor("#60ffffff"), Color.parseColor("#65ffffff")}, (float[]) null, Shader.TileMode.MIRROR));
                this.ZAy.setStrokeWidth(this.f18205pc * 2);
                Path path = this.JXf;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                int i9 = shineValue + iIntValue;
                canvas.drawLine(f5, 0.0f, i9 + r1, this.ys, this.ZAy);
            }
        }
        if (iAnimation.getMarqueeValue() != 0.0f) {
            try {
                iIntValue2 = ((Integer) view.getTag(2097610709)).intValue();
            } catch (Exception unused4) {
            }
            if (iIntValue2 >= 0) {
                this.ed.reset();
                this.ed.moveTo(0.0f, 0.0f);
                this.ed.lineTo(this.f18205pc * 2, 0.0f);
                this.ed.lineTo(this.f18205pc * 2, this.ys * 2);
                this.ed.lineTo(0.0f, this.ys * 2);
                this.ed.lineTo(0.0f, 0.0f);
                this.ZAy.setShader(new LinearGradient(0.0f, 0.0f, this.f18205pc * 2, this.ys * 2, new int[]{(int) (iAnimation.getMarqueeValue() * (-65536.0f)), (int) ((1.0f - iAnimation.getMarqueeValue()) * (-65536.0f))}, (float[]) null, Shader.TileMode.CLAMP));
                this.ZAy.setColor(-65536);
                this.ZAy.setStyle(Paint.Style.STROKE);
                this.ZAy.setStrokeWidth(iIntValue2);
                canvas.drawPath(this.ed, this.ZAy);
            }
        }
    }

    public void ZAy(View view, float f5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) (this.HFI * f5);
        view.setTranslationX((r1 - r6) / 2);
        if (view instanceof par) {
            int i7 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i7 >= viewGroup.getChildCount()) {
                    break;
                }
                viewGroup.getChildAt(i7).setTranslationX((-(this.HFI - layoutParams.width)) / 2);
                i7++;
            }
        }
        view.setLayoutParams(layoutParams);
    }

    public void ZAy(View view, int i7, int i9) {
        String str;
        this.f18205pc = i7 / 2;
        this.ys = i9 / 2;
        if (this.HFI == 0 && view.getLayoutParams().width > 0) {
            this.HFI = view.getLayoutParams().width;
        }
        try {
            str = (String) view.getTag(2097610710);
            try {
                this.JXf.addRoundRect(new RectF(0.0f, 0.0f, i7, i9), i9 / 2, i9 / 2, Path.Direction.CW);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = "";
        }
        if (TtmlNode.RIGHT.equals(str)) {
            view.setPivotX(this.f18205pc * 2);
            view.setPivotY(this.ys);
        } else if (TtmlNode.LEFT.equals(str)) {
            view.setPivotX(0.0f);
            view.setPivotY(this.ys);
        } else {
            view.setPivotX(this.f18205pc);
            view.setPivotY(this.ys);
        }
    }
}
