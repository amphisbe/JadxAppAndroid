package com.kwai.network.a;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class um {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final n0 f23427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f23428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Context f23430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23431e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23432f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f23433g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f23434h = -1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f23435i = -1.0f;
    public float j = -1.0f;

    @Nullable
    public ValueAnimator k = null;

    public um(@NonNull Context context, @NonNull n0 n0Var, @NonNull View view, long j) {
        this.f23430d = context;
        this.f23427a = n0Var;
        this.f23428b = view;
        this.f23429c = j;
    }

    public void b(float f5, float f10, float f11, float f12) {
        this.f23431e = true;
        this.f23433g = f5;
        this.f23434h = f10;
        a();
    }

    public final void a() {
        n0 n0Var;
        z2 z2Var;
        TypeEvaluator vmVar;
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.f23431e && this.f23432f && (z2Var = (n0Var = this.f23427a).f22773c) != null) {
            z2 z2Var2 = n0Var.f22774d;
            if (z2Var2 != null && n0Var.f22775e != null) {
                PointF pointF = new PointF();
                float f5 = this.f23433g;
                z2 z2Var3 = this.f23427a.f22774d;
                pointF.set(f5 + z2Var3.f23863a, this.f23434h + z2Var3.f23864b);
                float f10 = this.f23435i;
                n0 n0Var2 = this.f23427a;
                z2 z2Var4 = n0Var2.f22775e;
                float f11 = f10 + z2Var4.f23863a;
                z2 z2Var5 = n0Var2.f22773c;
                vmVar = new wm(pointF, new PointF(f11 + z2Var5.f23863a, this.j + z2Var4.f23864b + z2Var5.f23864b));
            } else if (z2Var2 != null) {
                PointF pointF2 = new PointF();
                float f12 = this.f23433g;
                z2 z2Var6 = this.f23427a.f22774d;
                pointF2.set(f12 + z2Var6.f23863a, this.f23434h + z2Var6.f23864b);
                vmVar = new vm(pointF2);
            } else if (n0Var.f22775e != null) {
                PointF pointF3 = new PointF();
                float f13 = this.f23435i;
                n0 n0Var3 = this.f23427a;
                z2 z2Var7 = n0Var3.f22775e;
                float f14 = f13 + z2Var7.f23863a;
                z2 z2Var8 = n0Var3.f22773c;
                pointF3.set(f14 + z2Var8.f23863a, this.j + z2Var7.f23864b + z2Var8.f23864b);
                vmVar = new vm(pointF3);
            } else {
                vmVar = null;
            }
            if (vmVar == null) {
                return;
            }
            PointF pointF4 = new PointF();
            pointF4.set(this.f23433g, this.f23434h);
            PointF pointF5 = new PointF();
            pointF5.set(this.f23435i + u8.a(this.f23430d, z2Var.f23863a), this.j + u8.a(this.f23430d, z2Var.f23864b));
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(vmVar, pointF4, pointF5);
            this.k = valueAnimatorOfObject;
            valueAnimatorOfObject.setDuration(this.f23429c);
            this.k.addUpdateListener(new H(this, 0));
            this.k.start();
        }
    }

    public void a(float f5, float f10, float f11, float f12) {
        this.f23432f = true;
        this.f23435i = f5;
        this.j = f10;
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        PointF pointF = (PointF) valueAnimator.getAnimatedValue();
        this.f23428b.setX((int) pointF.x);
        this.f23428b.setY((int) pointF.y);
    }
}
