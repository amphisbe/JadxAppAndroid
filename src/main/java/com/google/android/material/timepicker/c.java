package com.google.android.material.timepicker;

import M.C0554b;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends C0554b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f20473a;

    public c(ClockFaceView clockFaceView) {
        this.f20473a = clockFaceView;
    }

    @Override // M.C0554b
    public final void onInitializeAccessibilityNodeInfo(View view, N.i iVar) {
        super.onInitializeAccessibilityNodeInfo(view, iVar);
        int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        AccessibilityNodeInfo accessibilityNodeInfo = iVar.f5843a;
        if (iIntValue > 0) {
            accessibilityNodeInfo.setTraversalAfter((View) this.f20473a.f20449h.get(iIntValue - 1));
        }
        iVar.j(N.h.a(0, 1, iIntValue, 1, view.isSelected()));
        accessibilityNodeInfo.setClickable(true);
        iVar.b(N.d.f5832e);
    }

    @Override // M.C0554b
    public final boolean performAccessibilityAction(View view, int i7, Bundle bundle) {
        if (i7 != 16) {
            return super.performAccessibilityAction(view, i7, bundle);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.f20473a;
        view.getHitRect(clockFaceView.f20446e);
        float fCenterX = clockFaceView.f20446e.centerX();
        float fCenterY = clockFaceView.f20446e.centerY();
        clockFaceView.f20445d.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
        clockFaceView.f20445d.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
        return true;
    }
}
