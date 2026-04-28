package com.google.android.material.snackbar;

import D5.a;
import M.AbstractC0561e0;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.formal.shortsky.R;
import java.util.WeakHashMap;
import k6.AbstractC3777b;

/* JADX INFO: loaded from: classes3.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f20318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Button f20319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeInterpolator f20320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20321d;

    public SnackbarContentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20320c = AbstractC3777b.y(context, R.attr.motionEasingEmphasizedInterpolator, a.f1466b);
    }

    public final boolean a(int i7, int i9, int i10) {
        boolean z3;
        if (i7 != getOrientation()) {
            setOrientation(i7);
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f20318a.getPaddingTop() == i9 && this.f20318a.getPaddingBottom() == i10) {
            return z3;
        }
        TextView textView = this.f20318a;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i9, textView.getPaddingEnd(), i10);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i9, textView.getPaddingRight(), i10);
        return true;
    }

    public Button getActionView() {
        return this.f20319b;
    }

    public TextView getMessageView() {
        return this.f20318a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f20318a = (TextView) findViewById(R.id.snackbar_text);
        this.f20319b = (Button) findViewById(R.id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        Layout layout = this.f20318a.getLayout();
        boolean z3 = layout != null && layout.getLineCount() > 1;
        if (!z3 || this.f20321d <= 0 || this.f20319b.getMeasuredWidth() <= this.f20321d) {
            if (!z3) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i7, i9);
    }

    public void setMaxInlineActionWidth(int i7) {
        this.f20321d = i7;
    }
}
