package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.formal.shortsky.R;

/* JADX INFO: renamed from: androidx.transition.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0803g extends W {
    public C0803g(int i7) {
        setMode(i7);
    }

    public static float i(I i7, float f5) {
        Float f10;
        return (i7 == null || (f10 = (Float) i7.f10246a.get("android:fade:transitionAlpha")) == null) ? f5 : f10.floatValue();
    }

    @Override // androidx.transition.W, androidx.transition.x
    public final void captureStartValues(I i7) {
        super.captureStartValues(i7);
        Float fValueOf = (Float) i7.f10247b.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            View view = i7.f10247b;
            fValueOf = view.getVisibility() == 0 ? Float.valueOf(L.f10253a.t(view)) : Float.valueOf(0.0f);
        }
        i7.f10246a.put("android:fade:transitionAlpha", fValueOf);
    }

    public final ObjectAnimator h(View view, float f5, float f10) {
        if (f5 == f10) {
            return null;
        }
        L.f10253a.H(view, f5);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, L.f10254b, f10);
        C0802f c0802f = new C0802f(view);
        objectAnimatorOfFloat.addListener(c0802f);
        getRootTransition().addListener(c0802f);
        return objectAnimatorOfFloat;
    }

    @Override // androidx.transition.x
    public final boolean isSeekingSupported() {
        return true;
    }

    @Override // androidx.transition.W
    public final Animator onAppear(ViewGroup viewGroup, View view, I i7, I i9) {
        L.f10253a.getClass();
        return h(view, i(i7, 0.0f), 1.0f);
    }

    @Override // androidx.transition.W
    public final Animator onDisappear(ViewGroup viewGroup, View view, I i7, I i9) {
        Q q10 = L.f10253a;
        q10.getClass();
        ObjectAnimator objectAnimatorH = h(view, i(i7, 1.0f), 0.0f);
        if (objectAnimatorH == null) {
            q10.H(view, i(i9, 1.0f));
        }
        return objectAnimatorH;
    }
}
