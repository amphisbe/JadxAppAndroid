package O5;

import A0.o;
import C.h;
import M.AbstractC0561e0;
import M.S;
import R5.k;
import Z5.g;
import Z5.j;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.Window;
import com.chuckerteam.chucker.internal.ui.MainActivity;
import com.formal.shortsky.R;
import f6.AbstractC3470a;
import i.C3650d;
import i.DialogInterfaceC3653g;
import java.util.WeakHashMap;
import k6.AbstractC3777b;
import l.C3836e;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f6159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f6160e;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(MainActivity mainActivity) {
        TypedValue typedValueV = AbstractC3777b.v(mainActivity, R.attr.materialAlertDialogTheme);
        int i7 = typedValueV == null ? 0 : typedValueV.data;
        Context contextA = AbstractC3470a.a(mainActivity, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        contextA = i7 != 0 ? new C3836e(contextA, i7) : contextA;
        TypedValue typedValueV2 = AbstractC3777b.v(mainActivity, R.attr.materialAlertDialogTheme);
        super(contextA, typedValueV2 == null ? 0 : typedValueV2.data);
        ContextThemeWrapper contextThemeWrapper = ((C3650d) this.f53c).f33004a;
        Resources.Theme theme = contextThemeWrapper.getTheme();
        int[] iArr = C5.a.f937n;
        k.a(contextThemeWrapper, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        k.b(contextThemeWrapper, null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_bottom));
        typedArrayObtainStyledAttributes.recycle();
        if (contextThemeWrapper.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        this.f6160e = new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        TypedValue typedValueZ = AbstractC3777b.z(contextThemeWrapper, R.attr.colorSurface, b.class.getCanonicalName());
        int i9 = typedValueZ.resourceId;
        int color = i9 != 0 ? h.getColor(contextThemeWrapper, i9) : typedValueZ.data;
        TypedArray typedArrayObtainStyledAttributes2 = contextThemeWrapper.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int color2 = typedArrayObtainStyledAttributes2.getColor(4, color);
        typedArrayObtainStyledAttributes2.recycle();
        g gVar = new g(contextThemeWrapper, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        gVar.i(contextThemeWrapper);
        gVar.k(ColorStateList.valueOf(color2));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(android.R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(((C3650d) this.f53c).f33004a.getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                j jVarE = gVar.f8783a.f8768a.e();
                jVarE.f8809e = new Z5.a(dimension);
                jVarE.f8810f = new Z5.a(dimension);
                jVarE.f8811g = new Z5.a(dimension);
                jVarE.f8812h = new Z5.a(dimension);
                gVar.setShapeAppearanceModel(jVarE.a());
            }
        }
        this.f6159d = gVar;
    }

    @Override // A0.o
    public final DialogInterfaceC3653g i() {
        DialogInterfaceC3653g dialogInterfaceC3653gI = super.i();
        Window window = dialogInterfaceC3653gI.getWindow();
        View decorView = window.getDecorView();
        g gVar = this.f6159d;
        if (gVar != null) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            gVar.j(S.i(decorView));
        }
        Rect rect = this.f6160e;
        window.setBackgroundDrawable(new InsetDrawable((Drawable) gVar, rect.left, rect.top, rect.right, rect.bottom));
        decorView.setOnTouchListener(new a(dialogInterfaceC3653gI, rect));
        return dialogInterfaceC3653gI;
    }

    @Override // A0.o
    public final o s(int i7, DialogInterface.OnClickListener onClickListener) {
        throw null;
    }
}
