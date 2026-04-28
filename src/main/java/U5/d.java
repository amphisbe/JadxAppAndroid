package U5;

import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.formal.shortsky.R;
import f6.AbstractC3470a;
import java.util.ArrayList;
import java.util.Arrays;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d extends ProgressBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f7778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f7782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f7785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f7786i;
    public final c j;
    public final c k;

    public d(Context context, AttributeSet attributeSet) {
        super(AbstractC3470a.a(context, attributeSet, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_ProgressIndicator), attributeSet, R.attr.circularProgressIndicatorStyle);
        this.f7783f = false;
        this.f7784g = 4;
        this.f7785h = new b(this, 0);
        this.f7786i = new b(this, 1);
        this.j = new c(0, this);
        this.k = new c(1, this);
        Context context2 = getContext();
        i iVar = new i();
        iVar.f7808c = new int[0];
        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        int[] iArr = C5.a.f929d;
        R5.k.a(context2, attributeSet, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        R5.k.b(context2, attributeSet, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        iVar.f7806a = AbstractC4550a.n(context2, typedArrayObtainStyledAttributes, 9, dimensionPixelSize);
        iVar.f7807b = Math.min(AbstractC4550a.n(context2, typedArrayObtainStyledAttributes, 8, 0), iVar.f7806a / 2);
        iVar.f7810e = typedArrayObtainStyledAttributes.getInt(5, 0);
        iVar.f7811f = typedArrayObtainStyledAttributes.getInt(1, 0);
        iVar.f7812g = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(2)) {
            iVar.f7808c = new int[]{com.facebook.appevents.g.q(context2, R.attr.colorPrimary, -1)};
        } else if (typedArrayObtainStyledAttributes.peekValue(2).type != 1) {
            iVar.f7808c = new int[]{typedArrayObtainStyledAttributes.getColor(2, -1)};
        } else {
            int[] intArray = context2.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(2, -1));
            iVar.f7808c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            iVar.f7809d = typedArrayObtainStyledAttributes.getColor(7, -1);
        } else {
            iVar.f7809d = iVar.f7808c[0];
            TypedArray typedArrayObtainStyledAttributes2 = context2.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f5 = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            iVar.f7809d = com.facebook.appevents.g.c(iVar.f7809d, (int) (f5 * 255.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
        int dimensionPixelSize2 = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize3 = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_inset_medium);
        int[] iArr2 = C5.a.f933h;
        R5.k.a(context2, attributeSet, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        R5.k.b(context2, attributeSet, iArr2, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr2, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        iVar.f7813h = Math.max(AbstractC4550a.n(context2, typedArrayObtainStyledAttributes3, 2, dimensionPixelSize2), iVar.f7806a * 2);
        iVar.f7814i = AbstractC4550a.n(context2, typedArrayObtainStyledAttributes3, 1, dimensionPixelSize3);
        iVar.j = typedArrayObtainStyledAttributes3.getInt(0, 0);
        typedArrayObtainStyledAttributes3.recycle();
        iVar.a();
        this.f7778a = iVar;
        R5.k.a(context2, attributeSet, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        R5.k.b(context2, attributeSet, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes4 = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        typedArrayObtainStyledAttributes4.getInt(6, -1);
        this.f7781d = Math.min(typedArrayObtainStyledAttributes4.getInt(4, -1), 1000);
        typedArrayObtainStyledAttributes4.recycle();
        this.f7782e = new a();
        this.f7780c = true;
    }

    @Nullable
    private o getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().f7836l;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().f7816l;
    }

    public final void a(int i7) {
        if (!isIndeterminate()) {
            super.setProgress(i7);
            if (getProgressDrawable() != null) {
                getProgressDrawable().jumpToCurrentState();
                return;
            }
            return;
        }
        if (getProgressDrawable() != null) {
            this.f7779b = i7;
            this.f7783f = true;
            if (getIndeterminateDrawable().isVisible()) {
                a aVar = this.f7782e;
                ContentResolver contentResolver = getContext().getContentResolver();
                aVar.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    h hVar = getIndeterminateDrawable().f7837m;
                    ObjectAnimator objectAnimator = hVar.f7800d;
                    if (objectAnimator == null || objectAnimator.isRunning()) {
                        return;
                    }
                    if (((p) hVar.f3896a).isVisible()) {
                        hVar.f7800d.start();
                        return;
                    }
                    ObjectAnimator objectAnimator2 = hVar.f7799c;
                    if (objectAnimator2 != null) {
                        objectAnimator2.cancel();
                        return;
                    }
                    return;
                }
            }
            this.j.a(getIndeterminateDrawable());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b() {
        /*
            r2 = this;
            java.util.WeakHashMap r0 = M.AbstractC0561e0.f5514a
            boolean r0 = r2.isAttachedToWindow()
            if (r0 == 0) goto L2c
            int r0 = r2.getWindowVisibility()
            if (r0 != 0) goto L2c
            r0 = r2
        Lf:
            int r1 = r0.getVisibility()
            if (r1 == 0) goto L16
            goto L2c
        L16:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L23
            int r0 = r2.getWindowVisibility()
            if (r0 != 0) goto L2c
            goto L27
        L23:
            boolean r1 = r0 instanceof android.view.View
            if (r1 != 0) goto L29
        L27:
            r0 = 1
            goto L2d
        L29:
            android.view.View r0 = (android.view.View) r0
            goto Lf
        L2c:
            r0 = 0
        L2d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: U5.d.b():boolean");
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f7778a.f7811f;
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.f7778a.f7808c;
    }

    public int getIndicatorTrackGapSize() {
        return this.f7778a.f7812g;
    }

    public int getShowAnimationBehavior() {
        return this.f7778a.f7810e;
    }

    public int getTrackColor() {
        return this.f7778a.f7809d;
    }

    public int getTrackCornerRadius() {
        return this.f7778a.f7807b;
    }

    public int getTrackThickness() {
        return this.f7778a.f7806a;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f7837m.j = this.j;
        }
        k progressDrawable = getProgressDrawable();
        c cVar = this.k;
        if (progressDrawable != null) {
            k progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.f7828f == null) {
                progressDrawable2.f7828f = new ArrayList();
            }
            if (!progressDrawable2.f7828f.contains(cVar)) {
                progressDrawable2.f7828f.add(cVar);
            }
        }
        if (getIndeterminateDrawable() != null) {
            p indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.f7828f == null) {
                indeterminateDrawable.f7828f = new ArrayList();
            }
            if (!indeterminateDrawable.f7828f.contains(cVar)) {
                indeterminateDrawable.f7828f.add(cVar);
            }
        }
        if (b()) {
            if (this.f7781d > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f7786i);
        removeCallbacks(this.f7785h);
        ((m) getCurrentDrawable()).c(false, false, false);
        p indeterminateDrawable = getIndeterminateDrawable();
        c cVar = this.k;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().e(cVar);
            getIndeterminateDrawable().f7837m.j = null;
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().e(cVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i7, int i9) {
        try {
            o currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(((e) currentDrawingDelegate).d() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i7) : ((e) currentDrawingDelegate).d() + getPaddingLeft() + getPaddingRight(), ((e) currentDrawingDelegate).d() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i9) : ((e) currentDrawingDelegate).d() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        boolean z3 = i7 == 0;
        if (this.f7780c) {
            ((m) getCurrentDrawable()).c(b(), false, z3);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        if (this.f7780c) {
            ((m) getCurrentDrawable()).c(b(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(@NonNull a aVar) {
        this.f7782e = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f7825c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f7825c = aVar;
        }
    }

    public void setHideAnimationBehavior(int i7) {
        this.f7778a.f7811f = i7;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z3) {
        try {
            if (z3 == isIndeterminate()) {
                return;
            }
            m mVar = (m) getCurrentDrawable();
            if (mVar != null) {
                mVar.c(false, false, false);
            }
            super.setIndeterminate(z3);
            m mVar2 = (m) getCurrentDrawable();
            if (mVar2 != null) {
                mVar2.c(b(), false, false);
            }
            if ((mVar2 instanceof p) && b()) {
                ((p) mVar2).f7837m.n();
            }
            this.f7783f = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof p)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((m) drawable).c(false, false, false);
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{com.facebook.appevents.g.q(getContext(), R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f7778a.f7808c = iArr;
        h hVar = getIndeterminateDrawable().f7837m;
        hVar.f7803g = 0;
        ((n) ((ArrayList) hVar.f3897b).get(0)).f7834c = hVar.f7802f.f7808c[0];
        hVar.f7805i = 0.0f;
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i7) {
        i iVar = this.f7778a;
        if (iVar.f7812g != i7) {
            iVar.f7812g = i7;
            iVar.a();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i7) {
        if (isIndeterminate()) {
            return;
        }
        a(i7);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof k)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            k kVar = (k) drawable;
            kVar.c(false, false, false);
            super.setProgressDrawable(kVar);
            kVar.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        }
    }

    public void setShowAnimationBehavior(int i7) {
        this.f7778a.f7810e = i7;
        invalidate();
    }

    public void setTrackColor(int i7) {
        i iVar = this.f7778a;
        if (iVar.f7809d != i7) {
            iVar.f7809d = i7;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i7) {
        i iVar = this.f7778a;
        if (iVar.f7807b != i7) {
            iVar.f7807b = Math.min(i7, iVar.f7806a / 2);
            invalidate();
        }
    }

    public void setTrackThickness(int i7) {
        i iVar = this.f7778a;
        if (iVar.f7806a != i7) {
            iVar.f7806a = i7;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i7) {
        if (i7 != 0 && i7 != 4 && i7 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f7784g = i7;
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public p getIndeterminateDrawable() {
        return (p) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public k getProgressDrawable() {
        return (k) super.getProgressDrawable();
    }
}
