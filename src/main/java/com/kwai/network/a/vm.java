package com.kwai.network.a;

import android.animation.TypeEvaluator;
import android.graphics.PointF;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class vm implements TypeEvaluator<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final PointF f23525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PointF f23526b = new PointF();

    public vm(@NonNull PointF pointF) {
        this.f23525a = pointF;
    }

    @Override // android.animation.TypeEvaluator
    public PointF evaluate(float f5, PointF pointF, PointF pointF2) {
        PointF pointF3 = pointF;
        PointF pointF4 = pointF2;
        PointF pointF5 = this.f23526b;
        float f10 = 1.0f - f5;
        float f11 = f10 * f10;
        float f12 = pointF3.x * f11;
        float f13 = 2.0f * f5 * f10;
        PointF pointF6 = this.f23525a;
        float f14 = f5 * f5;
        pointF5.x = (pointF4.x * f14) + (pointF6.x * f13) + f12;
        pointF5.y = (f14 * pointF4.y) + (f13 * pointF6.y) + (f11 * pointF3.y);
        return pointF5;
    }
}
