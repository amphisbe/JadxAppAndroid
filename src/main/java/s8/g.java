package s8;

import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import t.AbstractC4428f;
import u0.C4480a;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f37278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f37279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f37280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f37281h;

    @Override // s8.b
    public final void a() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        if (this.f37268a) {
            return;
        }
        switch (AbstractC4428f.d(this.f37271d)) {
            case 9:
                this.f37278e = -this.f37269b.getRight();
                viewPropertyAnimatorTranslationX = this.f37269b.animate().translationX(this.f37278e);
                break;
            case 10:
                this.f37278e = ((View) this.f37269b.getParent()).getMeasuredWidth() - this.f37269b.getLeft();
                viewPropertyAnimatorTranslationX = this.f37269b.animate().translationX(this.f37278e);
                break;
            case 11:
                this.f37279f = -this.f37269b.getBottom();
                viewPropertyAnimatorTranslationX = this.f37269b.animate().translationY(this.f37279f);
                break;
            case 12:
                this.f37279f = ((View) this.f37269b.getParent()).getMeasuredHeight() - this.f37269b.getTop();
                viewPropertyAnimatorTranslationX = this.f37269b.animate().translationY(this.f37279f);
                break;
            default:
                viewPropertyAnimatorTranslationX = null;
                break;
        }
        if (viewPropertyAnimatorTranslationX != null) {
            ViewPropertyAnimator viewPropertyAnimatorWithLayer = viewPropertyAnimatorTranslationX.setInterpolator(new C4480a(1)).setDuration((long) (((double) this.f37270c) * 0.8d)).withLayer();
            viewPropertyAnimatorWithLayer.setListener(new a(this, 1));
            viewPropertyAnimatorWithLayer.start();
        }
    }

    @Override // s8.b
    public final void b() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        switch (AbstractC4428f.d(this.f37271d)) {
            case 9:
            case 10:
                viewPropertyAnimatorTranslationX = this.f37269b.animate().translationX(this.f37280g);
                break;
            case 11:
            case 12:
                viewPropertyAnimatorTranslationX = this.f37269b.animate().translationY(this.f37281h);
                break;
            default:
                viewPropertyAnimatorTranslationX = null;
                break;
        }
        if (viewPropertyAnimatorTranslationX != null) {
            viewPropertyAnimatorTranslationX.setInterpolator(new C4480a(1)).setDuration(this.f37270c).withLayer().start();
        }
        Log.e("part", "start: " + this.f37269b.getTranslationY() + "  endy: " + this.f37281h);
    }

    @Override // s8.b
    public final void c() {
        this.f37280g = this.f37269b.getTranslationX();
        this.f37281h = this.f37269b.getTranslationY();
        switch (AbstractC4428f.d(this.f37271d)) {
            case 9:
                this.f37269b.setTranslationX(this.f37269b.getTranslationX() + (-r0.getRight()));
                break;
            case 10:
                this.f37269b.setTranslationX(this.f37269b.getTranslationX() + (((View) r0.getParent()).getMeasuredWidth() - this.f37269b.getLeft()));
                break;
            case 11:
                this.f37269b.setTranslationY(this.f37269b.getTranslationY() + (-r0.getBottom()));
                break;
            case 12:
                this.f37269b.setTranslationY(this.f37269b.getTranslationY() + (((View) r0.getParent()).getMeasuredHeight() - this.f37269b.getTop()));
                break;
        }
        this.f37278e = this.f37269b.getTranslationX();
        this.f37279f = this.f37269b.getTranslationY();
    }
}
