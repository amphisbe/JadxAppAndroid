package I5;

import android.animation.ValueAnimator;
import com.drake.brv.PageRefreshLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4034b;

    public /* synthetic */ b(Object obj, int i7) {
        this.f4033a = i7;
        this.f4034b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        switch (this.f4033a) {
            case 0:
                float fFloatValue = ((Float) animation.getAnimatedValue()).floatValue();
                Z5.g gVar = ((BottomSheetBehavior) this.f4034b).f20133i;
                if (gVar != null) {
                    Z5.f fVar = gVar.f8783a;
                    if (fVar.f8776i != fFloatValue) {
                        fVar.f8776i = fFloatValue;
                        gVar.f8787e = true;
                        gVar.invalidateSelf();
                    }
                }
                break;
            case 1:
                ((K8.h) this.f4034b).f4853z0.C(((Integer) animation.getAnimatedValue()).intValue(), false);
                break;
            case 2:
                PageRefreshLayout pageRefreshLayout = ((K8.d) this.f4034b).f4755c;
                if (pageRefreshLayout.f4792K0 != null && pageRefreshLayout.f4843u0 != null) {
                    pageRefreshLayout.f4853z0.C(((Integer) animation.getAnimatedValue()).intValue(), true);
                    break;
                }
                break;
            case 3:
                ((TabLayout) this.f4034b).scrollTo(((Integer) animation.getAnimatedValue()).intValue(), 0);
                break;
            case 4:
                ((TextInputLayout) this.f4034b).f20434v0.k(((Float) animation.getAnimatedValue()).floatValue());
                break;
            default:
                Intrinsics.checkExpressionValueIsNotNull(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                if (!(animatedValue instanceof Float)) {
                    animatedValue = null;
                }
                Float f5 = (Float) animatedValue;
                if (f5 != null) {
                    float fFloatValue2 = f5.floatValue();
                    CircularProgressBar circularProgressBar = (CircularProgressBar) this.f4034b;
                    if (circularProgressBar.getIndeterminateMode()) {
                        circularProgressBar.setProgressIndeterminateMode(fFloatValue2);
                    } else {
                        circularProgressBar.setProgress(fFloatValue2);
                    }
                    if (circularProgressBar.getIndeterminateMode()) {
                        float f10 = (fFloatValue2 * 360) / 100;
                        if (!CircularProgressBar.e(circularProgressBar.progressDirectionIndeterminateMode)) {
                            f10 = -f10;
                        }
                        circularProgressBar.setStartAngleIndeterminateMode(f10 + 270.0f);
                    }
                }
                break;
        }
    }
}
