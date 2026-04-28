package U5;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public L1.b f7775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f7777c;

    public /* synthetic */ c(int i7, View view) {
        this.f7776b = i7;
        this.f7777c = view;
    }

    public final void a(Drawable drawable) {
        switch (this.f7776b) {
            case 0:
                d dVar = (d) this.f7777c;
                dVar.setIndeterminate(false);
                dVar.a(dVar.f7779b);
                break;
            case 1:
                d dVar2 = (d) this.f7777c;
                if (!dVar2.f7783f) {
                    dVar2.setVisibility(dVar2.f7784g);
                }
                break;
            default:
                ColorStateList colorStateList = ((L5.b) this.f7777c).k;
                if (colorStateList != null) {
                    F.a.h(drawable, colorStateList);
                }
                break;
        }
    }

    public void b(Drawable drawable) {
        switch (this.f7776b) {
            case 2:
                L5.b bVar = (L5.b) this.f7777c;
                ColorStateList colorStateList = bVar.k;
                if (colorStateList != null) {
                    F.a.g(drawable, colorStateList.getColorForState(bVar.f5334o, colorStateList.getDefaultColor()));
                }
                break;
        }
    }

    public final void c(Drawable drawable) {
    }
}
