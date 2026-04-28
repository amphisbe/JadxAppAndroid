package com.kwai.network.a;

import android.text.Layout;
import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class si {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ql f23255a;

    public si(@NonNull ql qlVar) {
        this.f23255a = qlVar;
    }

    public boolean a(MotionEvent motionEvent) {
        Spannable spannable;
        ql qlVar = this.f23255a;
        if (qlVar == null || (spannable = qlVar.getSpannable()) == null || motionEvent == null) {
            return false;
        }
        int x3 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        int totalPaddingLeft = x3 - qlVar.getTotalPaddingLeft();
        int totalPaddingTop = y10 - qlVar.getTotalPaddingTop();
        int scrollX = qlVar.getScrollX() + totalPaddingLeft;
        int scrollY = qlVar.getScrollY() + totalPaddingTop;
        Layout layout = qlVar.getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        if (clickableSpanArr.length == 0) {
            return false;
        }
        clickableSpanArr[0].onClick(qlVar);
        return true;
    }
}
