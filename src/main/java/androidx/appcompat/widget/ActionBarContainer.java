package androidx.appcompat.widget;

import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.formal.shortsky.R;
import java.util.WeakHashMap;
import n.C3952a;
import n.S0;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f9234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f9235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f9236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f9237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f9238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9241i;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C3952a c3952a = new C3952a(this);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        setBackground(c3952a);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.a.f32477a);
        boolean z3 = false;
        this.f9236d = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f9237e = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f9241i = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f9239g = true;
            this.f9238f = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f9239g ? !(this.f9236d != null || this.f9237e != null) : this.f9238f == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f9236d;
        if (drawable != null && drawable.isStateful()) {
            this.f9236d.setState(getDrawableState());
        }
        Drawable drawable2 = this.f9237e;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f9237e.setState(getDrawableState());
        }
        Drawable drawable3 = this.f9238f;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f9238f.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f9236d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f9237e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f9238f;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f9234b = findViewById(R.id.action_bar);
        this.f9235c = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f9233a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        boolean z7 = true;
        if (this.f9239g) {
            Drawable drawable = this.f9238f;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z7 = false;
            }
        } else {
            if (this.f9236d == null) {
                z7 = false;
            } else if (this.f9234b.getVisibility() == 0) {
                this.f9236d.setBounds(this.f9234b.getLeft(), this.f9234b.getTop(), this.f9234b.getRight(), this.f9234b.getBottom());
            } else {
                View view = this.f9235c;
                if (view == null || view.getVisibility() != 0) {
                    this.f9236d.setBounds(0, 0, 0, 0);
                } else {
                    this.f9236d.setBounds(this.f9235c.getLeft(), this.f9235c.getTop(), this.f9235c.getRight(), this.f9235c.getBottom());
                }
            }
            this.f9240h = false;
        }
        if (z7) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i9) {
        int i10;
        if (this.f9234b == null && View.MeasureSpec.getMode(i9) == Integer.MIN_VALUE && (i10 = this.f9241i) >= 0) {
            i9 = View.MeasureSpec.makeMeasureSpec(Math.min(i10, View.MeasureSpec.getSize(i9)), Integer.MIN_VALUE);
        }
        super.onMeasure(i7, i9);
        if (this.f9234b == null) {
            return;
        }
        View.MeasureSpec.getMode(i9);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f9236d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f9236d);
        }
        this.f9236d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f9234b;
            if (view != null) {
                this.f9236d.setBounds(view.getLeft(), this.f9234b.getTop(), this.f9234b.getRight(), this.f9234b.getBottom());
            }
        }
        boolean z3 = false;
        if (!this.f9239g ? !(this.f9236d != null || this.f9237e != null) : this.f9238f == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f9238f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f9238f);
        }
        this.f9238f = drawable;
        boolean z3 = this.f9239g;
        boolean z7 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z3 && (drawable2 = this.f9238f) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z3 ? !(this.f9236d != null || this.f9237e != null) : this.f9238f == null) {
            z7 = true;
        }
        setWillNotDraw(z7);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f9237e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f9237e);
        }
        this.f9237e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f9240h && this.f9237e != null) {
                throw null;
            }
        }
        boolean z3 = false;
        if (!this.f9239g ? !(this.f9236d != null || this.f9237e != null) : this.f9238f == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(S0 s02) {
    }

    public void setTransitioning(boolean z3) {
        this.f9233a = z3;
        setDescendantFocusability(z3 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        boolean z3 = i7 == 0;
        Drawable drawable = this.f9236d;
        if (drawable != null) {
            drawable.setVisible(z3, false);
        }
        Drawable drawable2 = this.f9237e;
        if (drawable2 != null) {
            drawable2.setVisible(z3, false);
        }
        Drawable drawable3 = this.f9238f;
        if (drawable3 != null) {
            drawable3.setVisible(z3, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f9236d;
        boolean z3 = this.f9239g;
        return (drawable == drawable2 && !z3) || (drawable == this.f9237e && this.f9240h) || ((drawable == this.f9238f && z3) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i7) {
        if (i7 != 0) {
            return super.startActionModeForChild(view, callback, i7);
        }
        return null;
    }
}
