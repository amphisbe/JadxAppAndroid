package L1;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5245b;

    public /* synthetic */ e(Object obj, int i7) {
        this.f5244a = i7;
        this.f5245b = obj;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.f5244a) {
            case 0:
                return ((Drawable.ConstantState) this.f5245b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f5244a) {
            case 0:
                return ((Drawable.ConstantState) this.f5245b).getChangingConfigurations();
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.f5244a) {
            case 0:
                f fVar = new f(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f5245b).newDrawable();
                fVar.f2369b = drawableNewDrawable;
                drawableNewDrawable.setCallback(fVar.f5250g);
                return fVar;
            default:
                return new O2.b(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        switch (this.f5244a) {
            case 0:
                f fVar = new f(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f5245b).newDrawable(resources);
                fVar.f2369b = drawableNewDrawable;
                drawableNewDrawable.setCallback(fVar.f5250g);
                return fVar;
            default:
                return new O2.b(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f5244a) {
            case 0:
                f fVar = new f(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f5245b).newDrawable(resources, theme);
                fVar.f2369b = drawableNewDrawable;
                drawableNewDrawable.setCallback(fVar.f5250g);
                return fVar;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
