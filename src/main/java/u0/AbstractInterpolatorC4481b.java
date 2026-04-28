package u0;

import android.view.animation.Interpolator;
import m.AbstractC3879d;

/* JADX INFO: renamed from: u0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractInterpolatorC4481b implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f37714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f37715b;

    public AbstractInterpolatorC4481b(float[] fArr) {
        this.f37714a = fArr;
        this.f37715b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f5) {
        if (f5 >= 1.0f) {
            return 1.0f;
        }
        if (f5 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f37714a;
        int iMin = Math.min((int) ((fArr.length - 1) * f5), fArr.length - 2);
        float f10 = this.f37715b;
        float f11 = (f5 - (iMin * f10)) / f10;
        float f12 = fArr[iMin];
        return AbstractC3879d.e(fArr[iMin + 1], f12, f11, f12);
    }
}
