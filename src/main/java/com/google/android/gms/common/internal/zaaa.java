package com.google.android.gms.common.internal;

import F.a;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.DeviceProperties;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zaaa extends Button {
    public zaaa(Context context, @Nullable AttributeSet attributeSet) {
        super(context, null, R.attr.buttonStyle);
    }

    private static final int zab(int i7, int i9, int i10, int i11) {
        if (i7 == 0) {
            return i9;
        }
        if (i7 == 1) {
            return i10;
        }
        if (i7 == 2) {
            return i11;
        }
        throw new IllegalStateException(AbstractC3879d.k(i7, "Unknown color scheme: "));
    }

    public final void zaa(Resources resources, int i7, int i9) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int i10 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(i10);
        setMinWidth(i10);
        int i11 = com.google.android.gms.base.R.drawable.common_google_signin_btn_icon_dark;
        int i12 = com.google.android.gms.base.R.drawable.common_google_signin_btn_icon_light;
        int iZab = zab(i9, i11, i12, i12);
        int i13 = com.google.android.gms.base.R.drawable.common_google_signin_btn_text_dark;
        int i14 = com.google.android.gms.base.R.drawable.common_google_signin_btn_text_light;
        int iZab2 = zab(i9, i13, i14, i14);
        if (i7 == 0 || i7 == 1) {
            iZab = iZab2;
        } else if (i7 != 2) {
            throw new IllegalStateException(AbstractC3879d.k(i7, "Unknown button size: "));
        }
        Drawable drawable = resources.getDrawable(iZab);
        a.h(drawable, resources.getColorStateList(com.google.android.gms.base.R.color.common_google_signin_btn_tint));
        a.i(drawable, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(drawable);
        int i15 = com.google.android.gms.base.R.color.common_google_signin_btn_text_dark;
        int i16 = com.google.android.gms.base.R.color.common_google_signin_btn_text_light;
        setTextColor((ColorStateList) Preconditions.checkNotNull(resources.getColorStateList(zab(i9, i15, i16, i16))));
        if (i7 == 0) {
            setText(resources.getString(com.google.android.gms.base.R.string.common_signin_button_text));
        } else if (i7 == 1) {
            setText(resources.getString(com.google.android.gms.base.R.string.common_signin_button_text_long));
        } else {
            if (i7 != 2) {
                throw new IllegalStateException(AbstractC3879d.k(i7, "Unknown button size: "));
            }
            setText((CharSequence) null);
        }
        setTransformationMethod(null);
        if (DeviceProperties.isWearable(getContext())) {
            setGravity(19);
        }
    }
}
