package b6;

import android.animation.ValueAnimator;
import u0.C4480a;

/* JADX INFO: renamed from: b6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0976b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f11747b;

    public /* synthetic */ C0976b(f fVar, int i7, byte b8) {
        this.f11746a = i7;
        this.f11747b = fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        f fVar = this.f11747b;
        switch (this.f11746a) {
            case 0:
                fVar.f11775i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fVar.f11775i.setScaleX(fFloatValue);
                fVar.f11775i.setScaleY(fFloatValue);
                break;
            case 2:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                C4480a c4480a = f.f11761u;
                fVar.f11775i.setTranslationY(iIntValue);
                break;
            default:
                int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                C4480a c4480a2 = f.f11761u;
                fVar.f11775i.setTranslationY(iIntValue2);
                break;
        }
    }

    public C0976b(f fVar, int i7) {
        this.f11746a = 2;
        this.f11747b = fVar;
    }
}
