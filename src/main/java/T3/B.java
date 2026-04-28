package T3;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f7497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f7498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f7499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f7500e;

    public /* synthetic */ B(float f5, float f10, float f11, float f12, int i7) {
        this.f7496a = i7;
        this.f7497b = f5;
        this.f7498c = f10;
        this.f7499d = f11;
        this.f7500e = f12;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        float f5 = this.f7498c;
        float f10 = this.f7497b;
        float f11 = this.f7500e;
        float f12 = this.f7499d;
        switch (this.f7496a) {
            case 0:
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                try {
                    float width = view.getWidth();
                    float height = view.getHeight();
                    Path path = new Path();
                    path.addRect(0.0f, 0.0f, width, height, Path.Direction.CW);
                    path.addRoundRect(new RectF(0.0f, 0.0f, width, height), new float[]{f10, f10, f5, f5, f12, f12, f11, f11}, Path.Direction.CCW);
                    if (Build.VERSION.SDK_INT >= 30) {
                        outline.setPath(path);
                    } else {
                        outline.setConvexPath(path);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            default:
                if (view != null && outline != null) {
                    float[] fArr = {f10, f10, f5, f5, f12, f12, f11, f11};
                    RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
                    Path path2 = new Path();
                    path2.addRoundRect(rectF, fArr, Path.Direction.CW);
                    outline.setConvexPath(path2);
                    break;
                }
                break;
        }
    }
}
