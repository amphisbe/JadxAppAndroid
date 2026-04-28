package com.google.android.material.theme;

import L5.b;
import R5.k;
import V5.a;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.formal.shortsky.R;
import com.google.android.material.button.MaterialButton;
import d6.t;
import e6.C3374a;
import f6.AbstractC3470a;
import i.z;
import k6.AbstractC3777b;
import n.C3936D;
import n.C3961e0;
import n.C3976m;
import n.C3980o;
import n.C3982p;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public class MaterialComponentsViewInflater extends z {
    @Override // i.z
    public final C3976m a(Context context, AttributeSet attributeSet) {
        return new t(context, attributeSet);
    }

    @Override // i.z
    public final C3980o b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // i.z
    public final C3982p c(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // i.z
    public final C3936D d(Context context, AttributeSet attributeSet) {
        a aVar = new a(AbstractC3470a.a(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet, R.attr.radioButtonStyle);
        Context context2 = aVar.getContext();
        TypedArray typedArrayG = k.g(context2, attributeSet, C5.a.f944u, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayG.hasValue(0)) {
            S.b.c(aVar, AbstractC4550a.l(context2, typedArrayG, 0));
        }
        aVar.f7945b = typedArrayG.getBoolean(1, false);
        typedArrayG.recycle();
        return aVar;
    }

    @Override // i.z
    public final C3961e0 e(Context context, AttributeSet attributeSet) {
        C3374a c3374a = new C3374a(AbstractC3470a.a(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = c3374a.getContext();
        if (AbstractC3777b.w(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = C5.a.f947x;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int[] iArr2 = {1, 2};
            int iN = -1;
            for (int i7 = 0; i7 < 2 && iN < 0; i7++) {
                iN = AbstractC4550a.n(context2, typedArrayObtainStyledAttributes, iArr2[i7], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iN == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, C5.a.f946w);
                    Context context3 = c3374a.getContext();
                    int[] iArr3 = {1, 2};
                    int iN2 = -1;
                    for (int i9 = 0; i9 < 2 && iN2 < 0; i9++) {
                        iN2 = AbstractC4550a.n(context3, typedArrayObtainStyledAttributes3, iArr3[i9], -1);
                    }
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iN2 >= 0) {
                        c3374a.setLineHeight(iN2);
                    }
                }
            }
        }
        return c3374a;
    }
}
