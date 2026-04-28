package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes.dex */
public class ed extends GradientDrawable {
    protected Path ZAy;
    private final Paint ed;

    public ed() {
        this.ZAy = new Path();
        Paint paint = new Paint(1);
        this.ed = paint;
        paint.setColor(-1);
    }

    public void ZAy(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Path path = this.ZAy;
        if (path == null || path.isEmpty()) {
            ZAy(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.ed, 31);
        ZAy(canvas);
        this.ed.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawPath(this.ZAy, this.ed);
        this.ed.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }

    public void ZAy(int i7, int i9, int i10, int i11) {
        this.ZAy.addRect(i7, i9, i10, i11, Path.Direction.CW);
        invalidateSelf();
    }

    public ed(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.ZAy = new Path();
        Paint paint = new Paint(1);
        this.ed = paint;
        paint.setColor(-1);
    }
}
