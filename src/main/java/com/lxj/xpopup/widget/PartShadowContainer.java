package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import t8.f;
import v8.InterfaceC4531a;
import w8.a;

/* JADX INFO: loaded from: classes3.dex */
public class PartShadowContainer extends FrameLayout {
    private InterfaceC4531a listener;
    public ArrayList<Rect> notDismissArea;
    public f popupView;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f24178x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f24179y;

    public PartShadowContainer(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ArrayList<Rect> arrayList;
        View childAt = getChildAt(0);
        int[] iArr = new int[2];
        childAt.getLocationInWindow(iArr);
        int i7 = iArr[0];
        if (!a.g(motionEvent.getRawX(), motionEvent.getRawY(), new Rect(i7, iArr[1], childAt.getMeasuredWidth() + i7, childAt.getMeasuredHeight() + iArr[1]))) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f24178x = motionEvent.getX();
                this.f24179y = motionEvent.getY();
            } else if (action == 1 || action == 2 || action == 3) {
                if (((float) Math.sqrt(Math.pow(motionEvent.getY() - this.f24179y, 2.0d) + Math.pow(motionEvent.getX() - this.f24178x, 2.0d))) < ViewConfiguration.get(getContext()).getScaledTouchSlop() && (arrayList = this.notDismissArea) != null && !arrayList.isEmpty()) {
                    Iterator<Rect> it = this.notDismissArea.iterator();
                    while (it.hasNext()) {
                        if (a.g(motionEvent.getRawX(), motionEvent.getRawY(), it.next())) {
                            break;
                        }
                    }
                }
                this.f24178x = 0.0f;
                this.f24179y = 0.0f;
            }
        }
        return true;
    }

    public void setOnClickOutsideListener(InterfaceC4531a interfaceC4531a) {
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
