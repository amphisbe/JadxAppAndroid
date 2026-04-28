package e6;

import android.content.Context;
import android.content.res.TypedArray;
import com.formal.shortsky.R;
import k6.AbstractC3777b;
import n.C3961e0;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: e6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3374a extends C3961e0 {
    @Override // n.C3961e0, android.widget.TextView
    public final void setTextAppearance(Context context, int i7) {
        super.setTextAppearance(context, i7);
        if (AbstractC3777b.w(context, R.attr.textAppearanceLineHeightEnabled, true)) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i7, C5.a.f946w);
            Context context2 = getContext();
            int[] iArr = {1, 2};
            int iN = -1;
            for (int i9 = 0; i9 < 2 && iN < 0; i9++) {
                iN = AbstractC4550a.n(context2, typedArrayObtainStyledAttributes, iArr[i9], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iN >= 0) {
                setLineHeight(iN);
            }
        }
    }
}
