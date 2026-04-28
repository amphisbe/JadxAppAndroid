package L1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends E8.a implements Animatable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f5246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f5247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public G5.a f5248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f5249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f5250g;

    public f(Context context) {
        super(1);
        this.f5248e = null;
        this.f5249f = null;
        this.f5250g = new c(this);
        this.f5247d = context;
        this.f5246c = new d();
    }

    @Override // E8.a, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            F.a.a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            return F.a.b(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        d dVar = this.f5246c;
        dVar.f5240a.draw(canvas);
        if (dVar.f5241b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.getAlpha() : this.f5246c.f5240a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f5246c.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? F.a.c(drawable) : this.f5246c.f5240a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (((Drawable) this.f2369b) != null) {
            return new e(((Drawable) this.f2369b).getConstantState(), 0);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f5246c.f5240a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f5246c.f5240a.getIntrinsicWidth();
    }

    @Override // E8.a, android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.getOpacity() : this.f5246c.f5240a.getOpacity();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ce, code lost:
    
        if (r3.f5241b != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
    
        r3.f5241b = new android.animation.AnimatorSet();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d7, code lost:
    
        r3.f5241b.playTogether(r3.f5242c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00de, code lost:
    
        return;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void inflate(android.content.res.Resources r10, org.xmlpull.v1.XmlPullParser r11, android.util.AttributeSet r12, android.content.res.Resources.Theme r13) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L1.f.inflate(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.isAutoMirrored() : this.f5246c.f5240a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f5246c.f5241b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.isStateful() : this.f5246c.f5240a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f5246c.f5240a.setBounds(rect);
        }
    }

    @Override // E8.a, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i7) {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.setLevel(i7) : this.f5246c.f5240a.setLevel(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.setState(iArr) : this.f5246c.f5240a.setState(iArr);
    }

    @Override // E8.a, android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.setAlpha(i7);
        } else {
            this.f5246c.f5240a.setAlpha(i7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z3) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.setAutoMirrored(z3);
        } else {
            this.f5246c.f5240a.setAutoMirrored(z3);
        }
    }

    @Override // E8.a, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f5246c.f5240a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i7) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            C8.a.z(drawable, i7);
        } else {
            this.f5246c.f5240a.setTint(i7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            F.a.h(drawable, colorStateList);
        } else {
            this.f5246c.f5240a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            F.a.i(drawable, mode);
        } else {
            this.f5246c.f5240a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z7) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            return drawable.setVisible(z3, z7);
        }
        this.f5246c.f5240a.setVisible(z3, z7);
        return super.setVisible(z3, z7);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        d dVar = this.f5246c;
        if (dVar.f5241b.isStarted()) {
            return;
        }
        dVar.f5241b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f5246c.f5241b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
