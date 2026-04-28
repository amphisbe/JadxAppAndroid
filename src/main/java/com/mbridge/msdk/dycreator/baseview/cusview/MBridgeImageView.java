package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.p0;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Xfermode f24743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f24751i;
    private int j;
    private float[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float[] f24752l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private RectF f24753m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RectF f24754n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f24755o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f24756p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Path f24757q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Paint f24758r;

    public MBridgeImageView(Context context) {
        this(context, null);
    }

    private void a(Canvas canvas) {
        a(canvas, this.f24751i, this.j, this.f24754n, this.k);
    }

    private void b() {
        int i7;
        int i9;
        int i10;
        try {
            if (this.k == null || this.f24752l == null) {
                return;
            }
            int i11 = 0;
            while (true) {
                i7 = 2;
                if (i11 >= 2) {
                    break;
                }
                float[] fArr = this.k;
                float f5 = this.f24747e;
                fArr[i11] = f5;
                this.f24752l[i11] = f5 - (this.f24751i / 2.0f);
                i11++;
            }
            while (true) {
                i9 = 4;
                if (i7 >= 4) {
                    break;
                }
                float[] fArr2 = this.k;
                float f10 = this.f24748f;
                fArr2[i7] = f10;
                this.f24752l[i7] = f10 - (this.f24751i / 2.0f);
                i7++;
            }
            while (true) {
                if (i9 >= 6) {
                    break;
                }
                float[] fArr3 = this.k;
                float f11 = this.f24749g;
                fArr3[i9] = f11;
                this.f24752l[i9] = f11 - (this.f24751i / 2.0f);
                i9++;
            }
            for (i10 = 6; i10 < 8; i10++) {
                float[] fArr4 = this.k;
                float f12 = this.f24750h;
                fArr4[i10] = f12;
                this.f24752l[i10] = f12 - (this.f24751i / 2.0f);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void c() {
        RectF rectF = this.f24754n;
        if (rectF != null) {
            float f5 = this.f24751i / 2.0f;
            rectF.set(f5, f5, this.f24744b - f5, this.f24745c - f5);
        }
    }

    private void d() {
        RectF rectF = this.f24753m;
        if (rectF != null) {
            rectF.set(0.0f, 0.0f, this.f24744b, this.f24745c);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        try {
            canvas.saveLayer(this.f24753m, null, 31);
            int i7 = this.f24744b;
            int i9 = this.f24751i * 2;
            float f5 = (i7 - i9) * 1.0f;
            float f10 = i7;
            float f11 = this.f24745c;
            canvas.scale(f5 / f10, ((r5 - i9) * 1.0f) / f11, f10 / 2.0f, f11 / 2.0f);
            super.onDraw(canvas);
            Paint paint = this.f24758r;
            if (paint != null) {
                paint.reset();
                this.f24758r.setAntiAlias(true);
                this.f24758r.setStyle(Paint.Style.FILL);
                this.f24758r.setXfermode(this.f24743a);
            }
            Path path = this.f24757q;
            if (path != null) {
                path.reset();
                this.f24757q.addRoundRect(this.f24753m, this.f24752l, Path.Direction.CCW);
            }
            canvas.drawPath(this.f24757q, this.f24758r);
            Paint paint2 = this.f24758r;
            if (paint2 != null) {
                paint2.setXfermode(null);
            }
            canvas.restore();
            if (this.f24755o) {
                a(canvas);
            }
        } catch (Exception e2) {
            p0.a("MBridgeImageView", e2.getMessage());
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        this.f24744b = i7;
        this.f24745c = i9;
        if (this.f24756p) {
            b();
        } else {
            a();
        }
        c();
        d();
    }

    public void setBorder(int i7, int i9, int i10) {
        this.f24755o = true;
        this.f24751i = i9;
        this.j = i10;
        this.f24746d = i7;
    }

    public void setCornerRadius(int i7) {
        this.f24746d = i7;
    }

    public void setCustomBorder(int i7, int i9, int i10, int i11, int i12, int i13) {
        this.f24755o = true;
        this.f24756p = true;
        this.f24751i = i12;
        this.j = i13;
        this.f24747e = i7;
        this.f24749g = i10;
        this.f24748f = i9;
        this.f24750h = i11;
    }

    public MBridgeImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Canvas canvas, int i7, int i9, RectF rectF, float[] fArr) {
        try {
            a(i7, i9);
            Path path = this.f24757q;
            if (path != null) {
                path.addRoundRect(rectF, fArr, Path.Direction.CCW);
            }
            if (canvas != null) {
                canvas.drawPath(this.f24757q, this.f24758r);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public MBridgeImageView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24757q = new Path();
        this.f24758r = new Paint();
        this.k = new float[8];
        this.f24752l = new float[8];
        this.f24754n = new RectF();
        this.f24753m = new RectF();
        this.f24743a = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    private void a(int i7, int i9) {
        Path path = this.f24757q;
        if (path != null) {
            path.reset();
        }
        Paint paint = this.f24758r;
        if (paint != null) {
            paint.setStrokeWidth(i7);
            this.f24758r.setColor(i9);
            this.f24758r.setStyle(Paint.Style.STROKE);
        }
    }

    private void a() {
        if (this.k == null || this.f24752l == null) {
            return;
        }
        int i7 = 0;
        while (true) {
            try {
                float[] fArr = this.k;
                if (i7 >= fArr.length) {
                    return;
                }
                float f5 = this.f24746d;
                fArr[i7] = f5;
                this.f24752l[i7] = f5 - (this.f24751i / 2.0f);
                i7++;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
    }
}
