package d6;

import M.AbstractC0561e0;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends ArrayAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f31136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f31137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f31138c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Context context, int i7, String[] strArr) {
        super(context, i7, strArr);
        this.f31138c = tVar;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        t tVar = this.f31138c;
        ColorStateList colorStateList2 = tVar.f31144l;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f31137b = colorStateList;
        if (tVar.k != 0 && tVar.f31144l != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{E.a.g(tVar.f31144l.getColorForState(iArr3, 0), tVar.k), E.a.g(tVar.f31144l.getColorForState(iArr2, 0), tVar.k), tVar.k});
        }
        this.f31136a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i7, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            t tVar = this.f31138c;
            Drawable rippleDrawable = null;
            if (tVar.getText().toString().contentEquals(textView.getText()) && tVar.k != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(tVar.k);
                if (this.f31137b != null) {
                    F.a.h(colorDrawable, this.f31136a);
                    rippleDrawable = new RippleDrawable(this.f31137b, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            textView.setBackground(rippleDrawable);
        }
        return view2;
    }
}
