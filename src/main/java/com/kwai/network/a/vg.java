package com.kwai.network.a;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.Choreographer;
import androidx.annotation.Nullable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class vg extends ug implements Choreographer.FrameCallback {

    @Nullable
    public nc j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f23502c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23503d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f23504e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f23505f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23506g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f23507h = -2.14748365E9f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f23508i = 2.14748365E9f;
    public boolean k = false;

    public float a() {
        nc ncVar = this.j;
        if (ncVar == null) {
            return 0.0f;
        }
        float f5 = this.f23505f;
        float f10 = ncVar.j;
        return (f5 - f10) / (ncVar.k - f10);
    }

    public float b() {
        nc ncVar = this.j;
        if (ncVar == null) {
            return 0.0f;
        }
        float f5 = this.f23508i;
        return f5 == 2.14748365E9f ? ncVar.k : f5;
    }

    public float c() {
        nc ncVar = this.j;
        if (ncVar == null) {
            return 0.0f;
        }
        float f5 = this.f23507h;
        return f5 == -2.14748365E9f ? ncVar.j : f5;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        Iterator<Animator.AnimatorListener> it = this.f23403b.iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(this);
        }
        e();
    }

    public final boolean d() {
        return this.f23502c < 0.0f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        if (this.k) {
            Choreographer.getInstance().removeFrameCallback(this);
            Choreographer.getInstance().postFrameCallback(this);
        }
        if (this.j == null || !this.k) {
            return;
        }
        long jNanoTime = System.nanoTime();
        long j9 = jNanoTime - this.f23504e;
        nc ncVar = this.j;
        float fAbs = j9 / (ncVar == null ? Float.MAX_VALUE : (1.0E9f / ncVar.f22842l) / Math.abs(this.f23502c));
        float f5 = this.f23505f;
        if (d()) {
            fAbs = -fAbs;
        }
        float f10 = f5 + fAbs;
        this.f23505f = f10;
        boolean z3 = f10 >= c() && f10 <= b();
        this.f23505f = Math.max(c(), Math.min(b(), this.f23505f));
        this.f23504e = jNanoTime;
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.f23402a.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
        if (!z3) {
            if (getRepeatCount() == -1 || this.f23506g < getRepeatCount()) {
                Iterator<Animator.AnimatorListener> it2 = this.f23403b.iterator();
                while (it2.hasNext()) {
                    it2.next().onAnimationRepeat(this);
                }
                this.f23506g++;
                if (getRepeatMode() == 2) {
                    this.f23503d = !this.f23503d;
                    this.f23502c = -this.f23502c;
                } else {
                    this.f23505f = d() ? b() : c();
                }
                this.f23504e = jNanoTime;
            } else {
                this.f23505f = b();
                e();
                a(d());
            }
        }
        if (this.j == null) {
            return;
        }
        float f11 = this.f23505f;
        if (f11 < this.f23507h || f11 > this.f23508i) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f23507h), Float.valueOf(this.f23508i), Float.valueOf(this.f23505f)));
        }
    }

    public void e() {
        Choreographer.getInstance().removeFrameCallback(this);
        this.k = false;
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fB;
        float fC;
        if (this.j == null) {
            return 0.0f;
        }
        if (d()) {
            fB = b();
            fC = this.f23505f;
        } else {
            fB = this.f23505f;
            fC = c();
        }
        return (fB - fC) / (b() - c());
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(a());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        nc ncVar = this.j;
        if (ncVar == null) {
            return 0L;
        }
        return (long) ncVar.a();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.k;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i7) {
        super.setRepeatMode(i7);
        if (i7 == 2 || !this.f23503d) {
            return;
        }
        this.f23503d = false;
        this.f23502c = -this.f23502c;
    }

    public void a(int i7) {
        float f5 = i7;
        if (this.f23505f == f5) {
            return;
        }
        this.f23505f = Math.max(c(), Math.min(b(), f5));
        this.f23504e = System.nanoTime();
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.f23402a.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
    }

    public void a(int i7, int i9) {
        nc ncVar = this.j;
        float f5 = ncVar == null ? -3.4028235E38f : ncVar.j;
        float f10 = ncVar == null ? Float.MAX_VALUE : ncVar.k;
        float f11 = i7;
        this.f23507h = Math.max(f5, Math.min(f10, f11));
        float f12 = i9;
        this.f23508i = Math.max(f5, Math.min(f10, f12));
        a((int) Math.max(f11, Math.min(f12, this.f23505f)));
    }
}
