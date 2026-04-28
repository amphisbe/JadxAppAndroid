package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.AbstractC1104k0;
import com.applovin.impl.l4;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinTouchToClickListener implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f13548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ClickRecognitionState f13551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f13552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PointF f13553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f13555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final OnClickListener f13556i;

    public enum ClickRecognitionState {
        DISABLED,
        ACTION_DOWN,
        ACTION_POINTER_UP,
        ACTION_UP
    }

    public interface OnClickListener {
        void onClick(View view, MotionEvent motionEvent);
    }

    public AppLovinTouchToClickListener(com.applovin.impl.sdk.k kVar, l4 l4Var, Context context, OnClickListener onClickListener) {
        this.f13548a = ((Long) kVar.a(l4.f14483g0)).longValue();
        this.f13549b = ((Integer) kVar.a(l4.f14491h0)).intValue();
        this.f13550c = AppLovinSdkUtils.dpToPx(context, ((Integer) kVar.a(l4.l0)).intValue());
        this.f13551d = ClickRecognitionState.values()[((Integer) kVar.a(l4Var)).intValue()];
        this.f13555h = context;
        this.f13556i = onClickListener;
    }

    private void a(View view, MotionEvent motionEvent) {
        this.f13556i.onClick(view, motionEvent);
        this.f13554g = true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i7;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 6 && !this.f13554g && this.f13551d == ClickRecognitionState.ACTION_POINTER_UP) {
                    a(view, motionEvent);
                }
            } else if (!this.f13554g && this.f13551d == ClickRecognitionState.ACTION_UP) {
                a(view, motionEvent);
            } else if (this.f13551d == ClickRecognitionState.DISABLED) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f13552e;
                float fA = a(this.f13553f, new PointF(motionEvent.getX(), motionEvent.getY()));
                if (!this.f13554g) {
                    long j = this.f13548a;
                    if ((j < 0 || jElapsedRealtime < j) && ((i7 = this.f13549b) < 0 || fA < i7)) {
                        a(view, motionEvent);
                    }
                }
            }
        } else if (this.f13551d != ClickRecognitionState.ACTION_DOWN) {
            this.f13552e = SystemClock.elapsedRealtime();
            this.f13553f = new PointF(motionEvent.getX(), motionEvent.getY());
            this.f13554g = false;
        } else if (a(motionEvent)) {
            a(view, motionEvent);
        }
        return true;
    }

    private float a(PointF pointF, PointF pointF2) {
        float f5 = pointF.x - pointF2.x;
        float f10 = pointF.y - pointF2.y;
        return a((float) Math.sqrt((f10 * f10) + (f5 * f5)));
    }

    private float a(float f5) {
        return f5 / this.f13555h.getResources().getDisplayMetrics().density;
    }

    private boolean a(MotionEvent motionEvent) {
        if (this.f13550c <= 0) {
            return true;
        }
        Point pointB = AbstractC1104k0.b(this.f13555h);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i7 = this.f13550c;
        float f5 = i7;
        return rawX >= f5 && rawY >= f5 && rawX <= ((float) (pointB.x - i7)) && rawY <= ((float) (pointB.y - i7));
    }
}
