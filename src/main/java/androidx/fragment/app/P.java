package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes.dex */
public final class P extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f9964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f9965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9968e;

    public P(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f9968e = true;
        this.f9964a = viewGroup;
        this.f9965b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.f9968e = true;
        if (this.f9966c) {
            return !this.f9967d;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f9966c = true;
            M.C.a(this.f9964a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3 = this.f9966c;
        ViewGroup viewGroup = this.f9964a;
        if (z3 || !this.f9968e) {
            viewGroup.endViewTransition(this.f9965b);
            this.f9967d = true;
        } else {
            this.f9968e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f5) {
        this.f9968e = true;
        if (this.f9966c) {
            return !this.f9967d;
        }
        if (!super.getTransformation(j, transformation, f5)) {
            this.f9966c = true;
            M.C.a(this.f9964a, this);
        }
        return true;
    }
}
