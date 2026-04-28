package com.applovin.impl.adview;

import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.v1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13659a;

    public /* synthetic */ q(int i7) {
        this.f13659a = i7;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f13659a) {
            case 0:
                return b.a(view, motionEvent);
            case 1:
                return v1.a(view, motionEvent);
            default:
                if (view.hasFocus()) {
                    return false;
                }
                view.requestFocus();
                return false;
        }
    }
}
