package com.kwai.network.a;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class yg<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final nc f23840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final T f23841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final T f23842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Interpolator f23843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Float f23845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f23846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f23847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PointF f23848i;
    public PointF j;

    public yg(nc ncVar, @Nullable T t10, @Nullable T t11, @Nullable Interpolator interpolator, float f5, @Nullable Float f10) {
        this.f23846g = Float.MIN_VALUE;
        this.f23847h = Float.MIN_VALUE;
        this.f23848i = null;
        this.j = null;
        this.f23840a = ncVar;
        this.f23841b = t10;
        this.f23842c = t11;
        this.f23843d = interpolator;
        this.f23844e = f5;
        this.f23845f = f10;
    }

    public float a() {
        float fFloatValue = 1.0f;
        if (this.f23840a == null) {
            return 1.0f;
        }
        if (this.f23847h == Float.MIN_VALUE) {
            if (this.f23845f != null) {
                fFloatValue = ((this.f23845f.floatValue() - this.f23844e) / this.f23840a.b()) + b();
            }
            this.f23847h = fFloatValue;
        }
        return this.f23847h;
    }

    public float b() {
        nc ncVar = this.f23840a;
        if (ncVar == null) {
            return 0.0f;
        }
        if (this.f23846g == Float.MIN_VALUE) {
            this.f23846g = (this.f23844e - ncVar.j) / ncVar.b();
        }
        return this.f23846g;
    }

    public boolean c() {
        return this.f23843d == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f23841b + ", endValue=" + this.f23842c + ", startFrame=" + this.f23844e + ", endFrame=" + this.f23845f + ", interpolator=" + this.f23843d + '}';
    }

    public yg(T t10) {
        this.f23846g = Float.MIN_VALUE;
        this.f23847h = Float.MIN_VALUE;
        this.f23848i = null;
        this.j = null;
        this.f23840a = null;
        this.f23841b = t10;
        this.f23842c = t10;
        this.f23843d = null;
        this.f23844e = Float.MIN_VALUE;
        this.f23845f = Float.valueOf(Float.MAX_VALUE);
    }
}
