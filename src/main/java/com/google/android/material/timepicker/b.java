package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f20472a;

    public b(ClockFaceView clockFaceView) {
        this.f20472a = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f20472a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f20445d.f20461d) - clockFaceView.f20451l;
        if (height != clockFaceView.f20475b) {
            clockFaceView.f20475b = height;
            clockFaceView.i();
            int i7 = clockFaceView.f20475b;
            ClockHandView clockHandView = clockFaceView.f20445d;
            clockHandView.f20467l = i7;
            clockHandView.invalidate();
        }
        return true;
    }
}
