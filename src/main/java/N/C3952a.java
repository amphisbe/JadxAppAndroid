package n;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3952a extends Drawable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f34661c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34662a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34663b;

    public C3952a(int i7, int i9, int i10) {
        Paint paint = new Paint();
        int i11 = i10 * 2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i11, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.eraseColor(i7);
        paint.setColor(i9);
        paint.setStyle(Paint.Style.FILL);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(i10, 0, i11, i10);
        canvas.drawRect(rect, paint);
        rect.offsetTo(0, i10);
        canvas.drawRect(rect, paint);
        paint.reset();
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        this.f34663b = paint;
    }

    private final void a(int i7) {
    }

    private final void b(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        switch (this.f34662a) {
            case 0:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.f34663b;
                if (actionBarContainer.f9239g) {
                    Drawable drawable = actionBarContainer.f9238f;
                    if (drawable != null) {
                        drawable.draw(canvas);
                    }
                    break;
                } else {
                    Drawable drawable2 = actionBarContainer.f9236d;
                    if (drawable2 != null) {
                        drawable2.draw(canvas);
                    }
                    Drawable drawable3 = actionBarContainer.f9237e;
                    if (drawable3 != null && actionBarContainer.f9240h) {
                        drawable3.draw(canvas);
                        break;
                    }
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                canvas.drawPaint((Paint) this.f34663b);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.f34662a) {
            case 0:
                return 0;
            default:
                return ((Paint) this.f34663b).getColorFilter() == null ? -1 : -3;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        switch (this.f34662a) {
            case 0:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.f34663b;
                if (!actionBarContainer.f9239g) {
                    Drawable drawable = actionBarContainer.f9236d;
                    if (drawable != null) {
                        drawable.getOutline(outline);
                    }
                } else if (actionBarContainer.f9238f != null) {
                    actionBarContainer.f9236d.getOutline(outline);
                }
                break;
            default:
                super.getOutline(outline);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        switch (this.f34662a) {
            case 0:
                break;
            default:
                ((Paint) this.f34663b).setAlpha(i7);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.f34662a) {
            case 0:
                break;
            default:
                ((Paint) this.f34663b).setColorFilter(colorFilter);
                break;
        }
    }

    public C3952a(ActionBarContainer actionBarContainer) {
        this.f34663b = actionBarContainer;
    }
}
