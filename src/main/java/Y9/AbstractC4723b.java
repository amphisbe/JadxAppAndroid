package y9;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.h;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4723b extends View implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public A9.a f39803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewPager f39804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewPager2 f39805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4722a f39806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4723b(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f39806d = new C4722a(this);
        this.f39803a = new A9.a();
    }

    public abstract void a();

    public final int getCheckedColor() {
        return this.f39803a.f258f;
    }

    public final float getCheckedSlideWidth() {
        return this.f39803a.j;
    }

    public final float getCheckedSliderWidth() {
        return this.f39803a.j;
    }

    public final int getCurrentPosition() {
        return this.f39803a.k;
    }

    public final float getIndicatorGap() {
        return this.f39803a.f259g;
    }

    public final A9.a getMIndicatorOptions() {
        return this.f39803a;
    }

    public final float getNormalSlideWidth() {
        return this.f39803a.f261i;
    }

    public final int getPageSize() {
        return this.f39803a.f256d;
    }

    public final int getSlideMode() {
        return this.f39803a.f255c;
    }

    public final float getSlideProgress() {
        return this.f39803a.f262l;
    }

    @Override // androidx.viewpager.widget.h
    public final void onPageScrollStateChanged(int i7) {
    }

    @Override // androidx.viewpager.widget.h
    public final void onPageScrolled(int i7, float f5, int i9) {
        if (getSlideMode() == 0 || getPageSize() <= 1) {
            return;
        }
        int i10 = this.f39803a.f255c;
        if (i10 == 4 || i10 == 5 || i7 % getPageSize() != getPageSize() - 1) {
            setCurrentPosition(i7);
            setSlideProgress(f5);
        } else if (f5 < 0.5d) {
            setCurrentPosition(i7);
            setSlideProgress(0.0f);
        } else {
            setCurrentPosition(0);
            setSlideProgress(0.0f);
        }
        invalidate();
    }

    @Override // androidx.viewpager.widget.h
    public final void onPageSelected(int i7) {
        if (getSlideMode() == 0) {
            setCurrentPosition(i7);
            setSlideProgress(0.0f);
            invalidate();
        }
    }

    public final void setCheckedColor(int i7) {
        this.f39803a.f258f = i7;
    }

    public final void setCheckedSlideWidth(float f5) {
        this.f39803a.j = f5;
    }

    public final void setCurrentPosition(int i7) {
        this.f39803a.k = i7;
    }

    public final void setIndicatorGap(float f5) {
        this.f39803a.f259g = f5;
    }

    public void setIndicatorOptions(A9.a options) {
        Intrinsics.checkParameterIsNotNull(options, "options");
        this.f39803a = options;
    }

    public final void setMIndicatorOptions(A9.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f39803a = aVar;
    }

    public final void setNormalColor(int i7) {
        this.f39803a.f257e = i7;
    }

    public final void setNormalSlideWidth(float f5) {
        this.f39803a.f261i = f5;
    }

    public final void setSlideProgress(float f5) {
        this.f39803a.f262l = f5;
    }

    public final void setupWithViewPager(ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "viewPager");
        this.f39804b = viewPager;
        a();
    }

    public final void setupWithViewPager(ViewPager2 viewPager2) {
        Intrinsics.checkParameterIsNotNull(viewPager2, "viewPager2");
        this.f39805c = viewPager2;
        a();
    }
}
