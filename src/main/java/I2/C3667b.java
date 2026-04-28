package i2;

import I4.d;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: renamed from: i2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3667b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Movie f33178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap.Config f33179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33180c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Canvas f33185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f33186i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f33187l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f33188m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f33189n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f33190o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f33191p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Picture f33193r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f33195t;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f33181d = new Paint(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f33182e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f33183f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f33184g = new Rect();
    public float j = 1.0f;
    public float k = 1.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f33192q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f33194s = 1;

    public C3667b(Movie movie, Bitmap.Config config, int i7) {
        this.f33178a = movie;
        this.f33179b = config;
        this.f33180c = i7;
        if (config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Bitmap config must not be hardware.");
        }
    }

    public final void a(Canvas canvas) {
        Canvas canvas2 = this.f33185h;
        Bitmap bitmap = this.f33186i;
        if (canvas2 == null || bitmap == null) {
            return;
        }
        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        int iSave = canvas2.save();
        try {
            float f5 = this.j;
            canvas2.scale(f5, f5);
            Movie movie = this.f33178a;
            Paint paint = this.f33181d;
            movie.draw(canvas2, 0.0f, 0.0f, paint);
            Picture picture = this.f33193r;
            if (picture != null) {
                picture.draw(canvas2);
            }
            canvas2.restoreToCount(iSave);
            int iSave2 = canvas.save();
            try {
                canvas.translate(this.f33187l, this.f33188m);
                float f10 = this.k;
                canvas.scale(f10, f10);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            } finally {
                canvas.restoreToCount(iSave2);
            }
        } catch (Throwable th) {
            canvas2.restoreToCount(iSave);
            throw th;
        }
    }

    public final void b(Rect rect) {
        Rect rect2 = this.f33183f;
        if (Intrinsics.areEqual(rect2, rect)) {
            return;
        }
        rect2.set(rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        Movie movie = this.f33178a;
        int iWidth2 = movie.width();
        int iHeight2 = movie.height();
        if (iWidth2 <= 0 || iHeight2 <= 0) {
            return;
        }
        int i7 = this.f33180c;
        double dB = d.b(iWidth2, iHeight2, iWidth, iHeight, i7);
        if (!this.f33195t && dB > 1.0d) {
            dB = 1.0d;
        }
        float f5 = (float) dB;
        this.j = f5;
        int i9 = (int) (iWidth2 * f5);
        int i10 = (int) (f5 * iHeight2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i9, i10, this.f33179b);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        Bitmap bitmap = this.f33186i;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f33186i = bitmapCreateBitmap;
        this.f33185h = new Canvas(bitmapCreateBitmap);
        if (this.f33195t) {
            this.k = 1.0f;
            this.f33187l = 0.0f;
            this.f33188m = 0.0f;
            return;
        }
        float fB = (float) d.b(i9, i10, iWidth, iHeight, i7);
        this.k = fB;
        float f10 = iWidth - (i9 * fB);
        float f11 = 2;
        this.f33187l = (f10 / f11) + rect.left;
        this.f33188m = ((iHeight - (fB * i10)) / f11) + rect.top;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z3;
        Movie movie = this.f33178a;
        int iDuration = movie.duration();
        if (iDuration == 0) {
            iDuration = 0;
            z3 = false;
        } else {
            if (this.f33189n) {
                this.f33191p = SystemClock.uptimeMillis();
            }
            int i7 = (int) (this.f33191p - this.f33190o);
            int i9 = i7 / iDuration;
            int i10 = this.f33192q;
            z3 = i10 == -1 || i9 <= i10;
            if (z3) {
                iDuration = i7 - (i9 * iDuration);
            }
        }
        movie.setTime(iDuration);
        if (this.f33195t) {
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            Rect rect = this.f33184g;
            rect.set(0, 0, width, height);
            b(rect);
            int iSave = canvas.save();
            try {
                float f5 = 1 / this.j;
                canvas.scale(f5, f5);
                a(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        } else {
            b(getBounds());
            a(canvas);
        }
        if (this.f33189n && z3) {
            invalidateSelf();
        } else {
            stop();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f33178a.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f33178a.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int i7;
        return (this.f33181d.getAlpha() == 255 && ((i7 = this.f33194s) == 3 || (i7 == 1 && this.f33178a.isOpaque()))) ? -1 : -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f33189n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        if (i7 < 0 || i7 >= 256) {
            throw new IllegalArgumentException(AbstractC3879d.k(i7, "Invalid alpha: ").toString());
        }
        this.f33181d.setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f33181d.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.f33189n) {
            return;
        }
        this.f33189n = true;
        this.f33190o = SystemClock.uptimeMillis();
        ArrayList arrayList = this.f33182e;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((U5.c) arrayList.get(i7)).b(this);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.f33189n) {
            this.f33189n = false;
            ArrayList arrayList = this.f33182e;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((U5.c) arrayList.get(i7)).a(this);
            }
        }
    }
}
