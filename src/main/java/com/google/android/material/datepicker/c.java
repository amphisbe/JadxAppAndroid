package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.formal.shortsky.R;
import k6.AbstractC3777b;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N6.e f20204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N6.e f20205b;

    public c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC3777b.z(context, R.attr.materialCalendarStyle, l.class.getCanonicalName()).data, C5.a.f941r);
        N6.e.a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        N6.e.a(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        N6.e.a(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        N6.e.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        ColorStateList colorStateListL = AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 7);
        this.f20204a = N6.e.a(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        N6.e.a(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f20205b = N6.e.a(context, typedArrayObtainStyledAttributes.getResourceId(10, 0));
        new Paint().setColor(colorStateListL.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
