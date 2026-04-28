package F8;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends E8.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f3011e;

    public a() {
        super(0);
        this.f3009c = 0;
        this.f3010d = 0;
        this.f3011e = new Path();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int i7 = this.f3009c;
        Path path = this.f3011e;
        if (i7 != iWidth || this.f3010d != iHeight) {
            path.reset();
            float f5 = (iWidth * 30) / 225;
            float f10 = f5 * 0.70710677f;
            float f11 = f5 / 0.70710677f;
            float f12 = iWidth;
            float f13 = f12 / 2.0f;
            float f14 = iHeight;
            path.moveTo(f13, f14);
            float f15 = f14 / 2.0f;
            path.lineTo(0.0f, f15);
            float f16 = f15 - f10;
            path.lineTo(f10, f16);
            float f17 = f5 / 2.0f;
            float f18 = f13 - f17;
            float f19 = (f14 - f11) - f17;
            path.lineTo(f18, f19);
            path.lineTo(f18, 0.0f);
            float f20 = f13 + f17;
            path.lineTo(f20, 0.0f);
            path.lineTo(f20, f19);
            path.lineTo(f12 - f10, f16);
            path.lineTo(f12, f15);
            path.close();
            this.f3009c = iWidth;
            this.f3010d = iHeight;
        }
        canvas.drawPath(path, (Paint) this.f2369b);
    }
}
