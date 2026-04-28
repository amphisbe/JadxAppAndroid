package T3;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7502b;

    public C(float f5, int i7) {
        this.f7501a = i7;
        switch (i7) {
            case 1:
                this.f7502b = f5;
                break;
            default:
                this.f7502b = f5;
                break;
        }
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f7501a) {
            case 0:
                if (view != null && outline != null) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f7502b);
                }
                break;
            default:
                outline.setRoundRect(new Rect(0, 0, view.getWidth(), view.getHeight()), this.f7502b);
                break;
        }
    }
}
