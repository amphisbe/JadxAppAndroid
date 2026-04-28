package com.mbridge.msdk.video.dynview.shape;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;

/* JADX INFO: loaded from: classes3.dex */
public class a extends ShapeDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f29434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f29435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f29436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f29437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f29438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f29439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f29440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f29441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f29442i;
    private Matrix j;

    public static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RectShape f29443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f29444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f29445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f29446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f29447e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f29448f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f29449g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f29450h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f29451i;

        private b() {
            this.f29448f = 100;
            this.f29449g = 10;
            this.f29443a = new RectShape();
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c a(Bitmap bitmap) {
            this.f29445c = bitmap;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c b(Bitmap bitmap) {
            this.f29444b = bitmap;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c a(boolean z3) {
            this.f29446d = z3;
            return this;
        }

        public c b(float f5) {
            this.f29450h = f5;
            return this;
        }

        public c a(int i7) {
            this.f29447e = i7;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c a(float f5) {
            this.f29451i = f5;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }

    public interface c {
        c a(float f5);

        c a(Bitmap bitmap);

        c a(boolean z3);

        c b(Bitmap bitmap);
    }

    private void a(Canvas canvas) {
        float f5 = this.f29435b / 2.0f;
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.0f, this.f29436c);
        path.lineTo((f5 - this.f29437d) - this.f29438e, this.f29436c);
        path.lineTo((this.f29437d + f5) - this.f29438e, 0.0f);
        if (this.f29441h) {
            try {
                a(canvas, path);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else {
            Bitmap bitmap = this.f29439f;
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    a(canvas, path, this.f29439f);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        Path path2 = new Path();
        path2.moveTo(this.f29437d + f5 + this.f29438e, 0.0f);
        path2.lineTo(this.f29435b, 0.0f);
        path2.lineTo(this.f29435b, this.f29436c);
        path2.lineTo((f5 - this.f29437d) + this.f29438e, this.f29436c);
        if (this.f29441h) {
            try {
                a(canvas, path2);
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        Bitmap bitmap2 = this.f29440g;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        try {
            a(canvas, path2, this.f29440g);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    private void b(Canvas canvas) {
        float f5 = this.f29436c / 2.0f;
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.0f, (this.f29437d + f5) - this.f29438e);
        path.lineTo(this.f29435b, (f5 - this.f29437d) - this.f29438e);
        path.lineTo(this.f29435b, 0.0f);
        if (this.f29441h) {
            try {
                a(canvas, path);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else {
            Bitmap bitmap = this.f29439f;
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    a(canvas, path, this.f29439f);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        Path path2 = new Path();
        path2.moveTo(0.0f, this.f29437d + f5 + this.f29438e);
        path2.lineTo(0.0f, this.f29436c);
        path2.lineTo(this.f29435b, this.f29436c);
        path2.lineTo(this.f29435b, (f5 - this.f29437d) + this.f29438e);
        if (this.f29441h) {
            try {
                a(canvas, path2);
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        Bitmap bitmap2 = this.f29440g;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        try {
            a(canvas, path2, this.f29440g);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f29434a == 1) {
            b(canvas);
        } else {
            a(canvas);
        }
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    private a(b bVar) {
        super(bVar.f29443a);
        this.f29441h = false;
        this.f29439f = bVar.f29444b;
        this.f29440g = bVar.f29445c;
        this.f29441h = bVar.f29446d;
        this.f29434a = bVar.f29447e;
        this.f29437d = bVar.f29448f;
        this.f29438e = bVar.f29449g;
        this.f29435b = bVar.f29450h;
        this.f29436c = bVar.f29451i;
        Paint paint = new Paint();
        this.f29442i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f29442i.setAntiAlias(true);
        this.j = new Matrix();
    }

    private void a(Canvas canvas, Path path, Bitmap bitmap) {
        if (canvas == null || path == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        if (bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            float fMax = Math.max(this.f29435b / bitmap.getWidth(), this.f29436c / bitmap.getHeight());
            if (this.j == null) {
                this.j = new Matrix();
            }
            this.j.reset();
            this.j.preScale(fMax, fMax);
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(this.j);
        this.f29442i.setShader(bitmapShader);
        canvas.drawPath(path, this.f29442i);
    }

    private void a(Canvas canvas, Path path) {
        this.f29442i.setColor(Color.parseColor("#40EAEAEA"));
        canvas.drawPath(path, this.f29442i);
    }

    public static b a() {
        return new b();
    }
}
