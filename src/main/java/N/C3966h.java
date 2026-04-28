package n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.formal.shortsky.R;
import m.C3877b;

/* JADX INFO: renamed from: n.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3966h extends AppCompatImageView implements InterfaceC3970j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ C3968i f34719v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3966h(C3968i c3968i, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f34719v = c3968i;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        o1.a(this, getContentDescription());
        setOnTouchListener(new C3877b(this, this));
    }

    @Override // n.InterfaceC3970j
    public final boolean g() {
        return false;
    }

    @Override // n.InterfaceC3970j
    public final boolean h() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f34719v.l();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i7, int i9, int i10, int i11) {
        boolean frame = super.setFrame(i7, i9, i10, i11);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            F.a.f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
