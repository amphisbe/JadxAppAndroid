package com.google.android.material.internal;

import I5.i;
import M.AbstractC0561e0;
import R5.a;
import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import n.C4000y;

/* JADX INFO: loaded from: classes3.dex */
public class CheckableImageButton extends C4000y implements Checkable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f20278g = {R.attr.state_checked};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20281f;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.formal.shortsky.R.attr.imageButtonStyle);
        this.f20280e = true;
        this.f20281f = true;
        AbstractC0561e0.p(this, new i(this, 2));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f20279d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        return this.f20279d ? View.mergeDrawableStates(super.onCreateDrawableState(i7 + 1), f20278g) : super.onCreateDrawableState(i7);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        setChecked(aVar.f6963a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f6963a = this.f20279d;
        return aVar;
    }

    public void setCheckable(boolean z3) {
        if (this.f20280e != z3) {
            this.f20280e = z3;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z3) {
        if (!this.f20280e || this.f20279d == z3) {
            return;
        }
        this.f20279d = z3;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z3) {
        this.f20281f = z3;
    }

    @Override // android.view.View
    public void setPressed(boolean z3) {
        if (this.f20281f) {
            super.setPressed(z3);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f20279d);
    }
}
