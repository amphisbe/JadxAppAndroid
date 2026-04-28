package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends ed {
    private final Bitmap JXf;
    private final Rect ed = new Rect();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Paint f18208pc = new Paint(1);

    public ZAy(Bitmap bitmap, ed edVar) {
        this.JXf = bitmap;
        if (edVar != null) {
            this.ZAy = edVar.ZAy;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ed
    public void ZAy(Canvas canvas) {
        canvas.drawBitmap(this.JXf, this.ed, getBounds(), this.f18208pc);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int iHeight = rect.height();
        int iWidth = rect.width();
        int width = this.JXf.getWidth();
        int height = this.JXf.getHeight();
        this.ed.set(0, 0, width, height);
        if (height >= iHeight && width >= iWidth) {
            if (width > iWidth) {
                Rect rect2 = this.ed;
                int i7 = (width - iWidth) / 2;
                rect2.left = i7;
                rect2.right = i7 + iWidth;
            }
            if (height > iHeight) {
                Rect rect3 = this.ed;
                int i9 = (height - iHeight) / 2;
                rect3.top = i9;
                rect3.bottom = i9 + iHeight;
                return;
            }
            return;
        }
        float f5 = iHeight;
        float f10 = f5 * 1.0f;
        float f11 = height;
        float f12 = f10 / f11;
        float f13 = iWidth;
        float f14 = 1.0f * f13;
        float f15 = width;
        if (Math.max(f12, f14 / f15) > f12) {
            int i10 = (int) ((f10 / f13) * f15);
            Rect rect4 = this.ed;
            int i11 = (height - i10) / 2;
            rect4.top = i11;
            rect4.bottom = i11 + i10;
            return;
        }
        int i12 = (int) ((f14 / f5) * f11);
        Rect rect5 = this.ed;
        int i13 = (width - i12) / 2;
        rect5.left = i13;
        rect5.right = i13 + i12;
    }
}
