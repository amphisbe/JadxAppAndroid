package c6;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import r6.C4350b;

/* JADX INFO: renamed from: c6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1072a extends C4350b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12140c;

    public /* synthetic */ C1072a(int i7) {
        this.f12140c = i7;
    }

    @Override // r6.C4350b
    public final void y(TabLayout tabLayout, View view, View view2, float f5, Drawable drawable) {
        float fCos;
        float fCos2;
        switch (this.f12140c) {
            case 0:
                RectF rectFN = C4350b.n(tabLayout, view);
                RectF rectFN2 = C4350b.n(tabLayout, view2);
                if (rectFN.left < rectFN2.left) {
                    double d9 = (((double) f5) * 3.141592653589793d) / 2.0d;
                    fCos2 = (float) (1.0d - Math.cos(d9));
                    fCos = (float) Math.sin(d9);
                } else {
                    double d10 = (((double) f5) * 3.141592653589793d) / 2.0d;
                    float fSin = (float) Math.sin(d10);
                    fCos = (float) (1.0d - Math.cos(d10));
                    fCos2 = fSin;
                }
                drawable.setBounds(D5.a.c(fCos2, (int) rectFN.left, (int) rectFN2.left), drawable.getBounds().top, D5.a.c(fCos, (int) rectFN.right, (int) rectFN2.right), drawable.getBounds().bottom);
                break;
            default:
                if (f5 >= 0.5f) {
                    view = view2;
                }
                RectF rectFN3 = C4350b.n(tabLayout, view);
                float fB = f5 < 0.5f ? D5.a.b(1.0f, 0.0f, 0.0f, 0.5f, f5) : D5.a.b(0.0f, 1.0f, 0.5f, 1.0f, f5);
                drawable.setBounds((int) rectFN3.left, drawable.getBounds().top, (int) rectFN3.right, drawable.getBounds().bottom);
                drawable.setAlpha((int) (fB * 255.0f));
                break;
        }
    }
}
