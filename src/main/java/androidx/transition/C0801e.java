package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: androidx.transition.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0801e extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f10285a = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final U5.g f10286b = new U5.g("topLeft", 3, PointF.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final U5.g f10287c = new U5.g("bottomRight", 4, PointF.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final U5.g f10288d = new U5.g("bottomRight", 5, PointF.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final U5.g f10289e = new U5.g("topLeft", 6, PointF.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final U5.g f10290f = new U5.g("position", 7, PointF.class);

    public static void f(I i7) {
        View view = i7.f10247b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = i7.f10246a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", i7.f10247b.getParent());
    }

    @Override // androidx.transition.x
    public final void captureEndValues(I i7) {
        f(i7);
    }

    @Override // androidx.transition.x
    public final void captureStartValues(I i7) {
        f(i7);
    }

    @Override // androidx.transition.x
    public final Animator createAnimator(ViewGroup viewGroup, I i7, I i9) {
        int i10;
        Animator animatorA;
        if (i7 == null || i9 == null) {
            return null;
        }
        HashMap map = i7.f10246a;
        HashMap map2 = i9.f10246a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i11 = rect.left;
        int i12 = rect2.left;
        int i13 = rect.top;
        int i14 = rect2.top;
        int i15 = rect.right;
        int i16 = rect2.right;
        int i17 = rect.bottom;
        int i18 = rect2.bottom;
        int i19 = i15 - i11;
        int i20 = i17 - i13;
        int i21 = i16 - i12;
        int i22 = i18 - i14;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i19 == 0 || i20 == 0) && (i21 == 0 || i22 == 0)) {
            i10 = 0;
        } else {
            i10 = (i11 == i12 && i13 == i14) ? 0 : 1;
            if (i15 != i16 || i17 != i18) {
                i10++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i10++;
        }
        if (i10 <= 0) {
            return null;
        }
        View view = i9.f10247b;
        L.a(view, i11, i13, i15, i17);
        if (i10 != 2) {
            animatorA = (i11 == i12 && i13 == i14) ? AbstractC0809m.a(view, f10288d, getPathMotion().a(i15, i17, i16, i18)) : AbstractC0809m.a(view, f10289e, getPathMotion().a(i11, i13, i12, i14));
        } else if (i19 == i21 && i20 == i22) {
            animatorA = AbstractC0809m.a(view, f10290f, getPathMotion().a(i11, i13, i12, i14));
        } else {
            C0800d c0800d = new C0800d(view);
            ObjectAnimator objectAnimatorA = AbstractC0809m.a(c0800d, f10286b, getPathMotion().a(i11, i13, i12, i14));
            ObjectAnimator objectAnimatorA2 = AbstractC0809m.a(c0800d, f10287c, getPathMotion().a(i15, i17, i16, i18));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorA, objectAnimatorA2);
            animatorSet.addListener(new C0798b(c0800d));
            animatorA = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            AbstractC4550a.A(viewGroup4, true);
            getRootTransition().addListener(new C0799c(viewGroup4));
        }
        return animatorA;
    }

    @Override // androidx.transition.x
    public final String[] getTransitionProperties() {
        return f10285a;
    }

    @Override // androidx.transition.x
    public final boolean isSeekingSupported() {
        return true;
    }
}
