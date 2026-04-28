package com.bytedance.sdk.openadsdk.JXf;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.sdk.openadsdk.core.ys.CjQ {
    private boolean JXf;
    private Paint ZAy;
    private float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18316pc;

    public ZAy(Context context) {
        super(context);
        ZAy();
    }

    private void ZAy() {
        this.ed = DZJ.ZAy(getContext(), 8.0f);
        this.ZAy = new Paint();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ZAy(getText().toString(), getWidth());
    }

    @Override // com.bytedance.sdk.openadsdk.core.ys.CjQ, android.widget.TextView, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        this.f18316pc = getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, this.f18316pc);
        } else {
            layoutParams.height = this.f18316pc;
        }
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ys.CjQ, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        int i7 = this.f18316pc;
        if (i7 == 0 || layoutParams == null) {
            return;
        }
        layoutParams.height = i7;
    }

    public void setMinTextSize(float f5) {
        if (f5 <= 0.0f) {
            return;
        }
        this.ed = f5;
    }

    private void ZAy(String str, int i7) {
        if (!this.JXf && i7 > 0) {
            float textSize = getTextSize();
            this.ZAy.set(getPaint());
            int paddingLeft = (i7 - getPaddingLeft()) - getPaddingRight();
            float fZAy = ZAy(textSize, str);
            while (fZAy > paddingLeft) {
                textSize -= 1.0f;
                this.ZAy.setTextSize(textSize);
                if (textSize <= this.ed) {
                    break;
                } else {
                    fZAy = ZAy(textSize, str);
                }
            }
            setTextSize(0, textSize);
            this.JXf = true;
        }
    }

    private float ZAy(float f5, String str) {
        this.ZAy.setTextSize(f5);
        return this.ZAy.measureText(str);
    }
}
