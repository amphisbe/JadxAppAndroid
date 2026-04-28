package E8;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2369b;

    public a(int i7) {
        this.f2368a = i7;
        switch (i7) {
            case 1:
                break;
            default:
                Paint paint = new Paint();
                this.f2369b = paint;
                paint.setStyle(Paint.Style.FILL);
                paint.setAntiAlias(true);
                paint.setColor(-5592406);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable != null) {
                    F.a.a(drawable, theme);
                }
                break;
            default:
                super.applyTheme(theme);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable == null) {
                    super.clearColorFilter();
                } else {
                    drawable.clearColorFilter();
                }
                break;
            default:
                super.clearColorFilter();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable == null) {
                }
                break;
        }
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable == null) {
                }
                break;
        }
        return super.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable == null) {
                }
                break;
        }
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable == null) {
                }
                break;
        }
        return super.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable == null) {
                }
                break;
        }
        return super.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable == null) {
                }
                break;
        }
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable != null) {
                    drawable.jumpToCurrentState();
                }
                break;
            default:
                super.jumpToCurrentState();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i7) {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable == null) {
                }
                break;
        }
        return super.onLevelChange(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        ((Paint) this.f2369b).setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i7) {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable == null) {
                    super.setChangingConfigurations(i7);
                } else {
                    drawable.setChangingConfigurations(i7);
                }
                break;
            default:
                super.setChangingConfigurations(i7);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        ((Paint) this.f2369b).setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z3) {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable != null) {
                    drawable.setFilterBitmap(z3);
                }
                break;
            default:
                super.setFilterBitmap(z3);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f5, float f10) {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable != null) {
                    F.a.e(drawable, f5, f10);
                }
                break;
            default:
                super.setHotspot(f5, f10);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i7, int i9, int i10, int i11) {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable != null) {
                    F.a.f(drawable, i7, i9, i10, i11);
                }
                break;
            default:
                super.setHotspotBounds(i7, i9, i10, i11);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable == null) {
                }
                break;
        }
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i7, PorterDuff.Mode mode) {
        switch (this.f2368a) {
            case 1:
                Drawable drawable = (Drawable) this.f2369b;
                if (drawable == null) {
                    super.setColorFilter(i7, mode);
                } else {
                    drawable.setColorFilter(i7, mode);
                }
                break;
            default:
                super.setColorFilter(i7, mode);
                break;
        }
    }
}
