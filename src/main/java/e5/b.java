package E5;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import com.litao.slider.BaseSlider;
import com.litao.slider.anim.SliderValueAnimation;
import com.litao.slider.anim.ThumbValueAnimation;
import com.litao.slider.effect.AnimationEffect;
import com.litao.slider.effect.ChartEffect;
import d4.C3303a;
import i.C3646H;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2346c;

    public /* synthetic */ b(int i7, Object obj, Object obj2) {
        this.f2344a = i7;
        this.f2345b = obj;
        this.f2346c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f2346c;
        Object obj2 = this.f2345b;
        switch (this.f2344a) {
            case 0:
                int i7 = AppBarLayout.f20035z;
                AppBarLayout appBarLayout = (AppBarLayout) obj2;
                appBarLayout.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((Z5.g) obj).j(fFloatValue);
                Drawable drawable = appBarLayout.f20055v;
                if (drawable instanceof Z5.g) {
                    ((Z5.g) drawable).j(fFloatValue);
                }
                Iterator it = appBarLayout.f20051r.iterator();
                if (it.hasNext()) {
                    throw com.mbridge.msdk.video.bt.component.e.e(it);
                }
                return;
            case 1:
                ((View) ((C3646H) ((C3303a) obj2).f31009b).f32983e.getParent()).invalidate();
                return;
            case 2:
                BaseSlider.lambda$8$lambda$7((ThumbValueAnimation) obj2, (BaseSlider) obj, valueAnimator);
                return;
            case 3:
                BaseSlider.lambda$11$lambda$9((BaseSlider) obj2, (ValueAnimator) obj, valueAnimator);
                return;
            case 4:
                AnimationEffect.lambda$2$lambda$0((AnimationEffect) obj2, (SliderValueAnimation) obj, valueAnimator);
                return;
            default:
                ChartEffect.lambda$2$lambda$1((ChartEffect) obj2, (SliderValueAnimation) obj, valueAnimator);
                return;
        }
    }
}
