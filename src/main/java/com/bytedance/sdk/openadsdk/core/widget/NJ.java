package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class NJ extends View {
    private float HFI;
    private int JXf;
    private final Path ZAy;
    private final boolean ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Drawable f18598pc;
    private Drawable ys;

    public NJ(Context context) {
        this(context, false);
    }

    private void ZAy() {
        Context context = getContext();
        this.f18598pc = hjQ.JXf(context, this.ed ? "tt_star_thick_dark" : "tt_star_thick");
        this.ys = hjQ.JXf(context, "tt_star");
    }

    private void ed() {
        int width = getWidth();
        int height = getHeight();
        if (this.HFI <= 0.0f || width <= 0 || height <= 0) {
            return;
        }
        this.ZAy.reset();
        this.ZAy.addRect(new RectF(0.0f, 0.0f, width * this.HFI, height), Path.Direction.CCW);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.JXf <= 0) {
            return;
        }
        int iSave = canvas.save();
        for (int i7 = 0; i7 < 5; i7++) {
            this.f18598pc.draw(canvas);
            canvas.translate(this.JXf, 0.0f);
        }
        canvas.restoreToCount(iSave);
        canvas.clipPath(this.ZAy);
        for (int i9 = 0; i9 < 5; i9++) {
            this.ys.draw(canvas);
            canvas.translate(this.JXf, 0.0f);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.JXf * 5, 1073741824), View.MeasureSpec.makeMeasureSpec(this.JXf, 1073741824));
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        ed();
    }

    public NJ(Context context, boolean z3) {
        super(context);
        this.ZAy = new Path();
        this.ed = z3;
        ZAy();
    }

    public void ZAy(double d9, int i7) {
        int iZAy = (int) DZJ.ZAy(getContext(), i7, false);
        this.JXf = iZAy;
        this.f18598pc.setBounds(0, 0, iZAy, iZAy);
        Drawable drawable = this.ys;
        int i9 = this.JXf;
        drawable.setBounds(0, 0, i9, i9);
        this.HFI = ((float) d9) / 5.0f;
        ed();
        requestLayout();
    }
}
