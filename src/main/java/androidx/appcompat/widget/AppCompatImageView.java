package androidx.appcompat.widget;

import I.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import n.AbstractC3985q0;
import n.C3978n;
import n.C4002z;
import n.d1;
import n.e1;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    private final C3978n mBackgroundTintHelper;
    private boolean mHasLevel;
    private final C4002z mImageHelper;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.a();
        }
        C4002z c4002z = this.mImageHelper;
        if (c4002z != null) {
            c4002z.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            return c3978n.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            return c3978n.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        e eVar;
        C4002z c4002z = this.mImageHelper;
        if (c4002z == null || (eVar = c4002z.f34845b) == null) {
            return null;
        }
        return (ColorStateList) eVar.f3871c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        e eVar;
        C4002z c4002z = this.mImageHelper;
        if (c4002z == null || (eVar = c4002z.f34845b) == null) {
            return null;
        }
        return (PorterDuff.Mode) eVar.f3872d;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return !(this.mImageHelper.f34844a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.f(i7);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C4002z c4002z = this.mImageHelper;
        if (c4002z != null) {
            c4002z.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C4002z c4002z = this.mImageHelper;
        if (c4002z != null && drawable != null && !this.mHasLevel) {
            c4002z.f34846c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        C4002z c4002z2 = this.mImageHelper;
        if (c4002z2 != null) {
            c4002z2.a();
            if (this.mHasLevel) {
                return;
            }
            C4002z c4002z3 = this.mImageHelper;
            ImageView imageView = c4002z3.f34844a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c4002z3.f34846c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i7) {
        super.setImageLevel(i7);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i7) {
        C4002z c4002z = this.mImageHelper;
        if (c4002z != null) {
            ImageView imageView = c4002z.f34844a;
            if (i7 != 0) {
                Drawable drawableO = AbstractC4550a.o(imageView.getContext(), i7);
                if (drawableO != null) {
                    AbstractC3985q0.a(drawableO);
                }
                imageView.setImageDrawable(drawableO);
            } else {
                imageView.setImageDrawable(null);
            }
            c4002z.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C4002z c4002z = this.mImageHelper;
        if (c4002z != null) {
            c4002z.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C4002z c4002z = this.mImageHelper;
        if (c4002z != null) {
            if (c4002z.f34845b == null) {
                c4002z.f34845b = new e();
            }
            e eVar = c4002z.f34845b;
            eVar.f3871c = colorStateList;
            eVar.f3870b = true;
            c4002z.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C4002z c4002z = this.mImageHelper;
        if (c4002z != null) {
            if (c4002z.f34845b == null) {
                c4002z.f34845b = new e();
            }
            e eVar = c4002z.f34845b;
            eVar.f3872d = mode;
            eVar.f3869a = true;
            c4002z.a();
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        e1.a(context);
        this.mHasLevel = false;
        d1.a(this, getContext());
        C3978n c3978n = new C3978n(this);
        this.mBackgroundTintHelper = c3978n;
        c3978n.d(attributeSet, i7);
        C4002z c4002z = new C4002z(this);
        this.mImageHelper = c4002z;
        c4002z.b(attributeSet, i7);
    }
}
