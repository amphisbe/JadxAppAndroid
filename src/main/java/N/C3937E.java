package n;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.formal.shortsky.R;

/* JADX INFO: renamed from: n.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3937E extends RatingBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3935C f34569a;

    public C3937E(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.ratingBarStyle);
        d1.a(this, getContext());
        C3935C c3935c = new C3935C(this);
        this.f34569a = c3935c;
        c3935c.a(attributeSet, R.attr.ratingBarStyle);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        Bitmap bitmap = this.f34569a.f34568b;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i7, 0), getMeasuredHeight());
        }
    }
}
