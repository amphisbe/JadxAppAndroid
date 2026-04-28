package n;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.formal.shortsky.R;

/* JADX INFO: renamed from: n.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3939G extends SeekBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3940H f34573a;

    public C3939G(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        d1.a(this, getContext());
        C3940H c3940h = new C3940H(this);
        this.f34573a = c3940h;
        c3940h.a(attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C3940H c3940h = this.f34573a;
        Drawable drawable = c3940h.f34576e;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        C3939G c3939g = c3940h.f34575d;
        if (drawable.setState(c3939g.getDrawableState())) {
            c3939g.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f34573a.f34576e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f34573a.d(canvas);
    }
}
