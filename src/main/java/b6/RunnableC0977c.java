package b6;

import R5.k;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;

/* JADX INFO: renamed from: b6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC0977c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f11749b;

    public /* synthetic */ RunnableC0977c(f fVar, int i7) {
        this.f11748a = i7;
        this.f11749b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Rect rect;
        f fVar = this.f11749b;
        switch (this.f11748a) {
            case 0:
                if (fVar.f11775i != null && (context = fVar.f11774h) != null) {
                    int i7 = k.f7046d;
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (Build.VERSION.SDK_INT >= 30) {
                        rect = windowManager.getCurrentWindowMetrics().getBounds();
                    } else {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        rect = new Rect();
                        rect.right = point.x;
                        rect.bottom = point.y;
                    }
                    int iHeight = rect.height();
                    int[] iArr = new int[2];
                    AbstractC0979e abstractC0979e = fVar.f11775i;
                    abstractC0979e.getLocationInWindow(iArr);
                    int height = (iHeight - (abstractC0979e.getHeight() + iArr[1])) + ((int) fVar.f11775i.getTranslationY());
                    int i9 = fVar.f11780p;
                    if (height < i9) {
                        ViewGroup.LayoutParams layoutParams = fVar.f11775i.getLayoutParams();
                        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                            Log.w(f.f11766z, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                        } else {
                            int i10 = fVar.f11780p;
                            fVar.f11781q = i10;
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.bottomMargin = (i10 - height) + marginLayoutParams.bottomMargin;
                            fVar.f11775i.requestLayout();
                        }
                    } else {
                        fVar.f11781q = i9;
                    }
                    break;
                }
                break;
            case 1:
                fVar.b();
                break;
            default:
                AbstractC0979e abstractC0979e2 = fVar.f11775i;
                if (abstractC0979e2 != null) {
                    ViewParent parent = abstractC0979e2.getParent();
                    AbstractC0979e abstractC0979e3 = fVar.f11775i;
                    if (parent != null) {
                        abstractC0979e3.setVisibility(0);
                    }
                    if (abstractC0979e3.getAnimationMode() != 1) {
                        int height2 = abstractC0979e3.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = abstractC0979e3.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height2 += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        abstractC0979e3.setTranslationY(height2);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height2, 0);
                        valueAnimator.setInterpolator(fVar.f11771e);
                        valueAnimator.setDuration(fVar.f11769c);
                        valueAnimator.addListener(new C0975a(fVar, 1));
                        valueAnimator.addUpdateListener(new C0976b(fVar, height2));
                        valueAnimator.start();
                    } else {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setInterpolator(fVar.f11770d);
                        valueAnimatorOfFloat.addUpdateListener(new C0976b(fVar, 0, (byte) 0));
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                        valueAnimatorOfFloat2.setInterpolator(fVar.f11772f);
                        valueAnimatorOfFloat2.addUpdateListener(new C0976b(fVar, 1, (byte) 0));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        animatorSet.setDuration(fVar.f11767a);
                        animatorSet.addListener(new C0975a(fVar, 3));
                        animatorSet.start();
                    }
                    break;
                }
                break;
        }
    }
}
