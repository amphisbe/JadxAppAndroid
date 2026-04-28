package d6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import n.C3961e0;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f31103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f31104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f31105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f31106e;

    public o(q qVar, int i7, TextView textView, int i9, TextView textView2) {
        this.f31106e = qVar;
        this.f31102a = i7;
        this.f31103b = textView;
        this.f31104c = i9;
        this.f31105d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C3961e0 c3961e0;
        int i7 = this.f31102a;
        q qVar = this.f31106e;
        qVar.f31121n = i7;
        qVar.f31119l = null;
        TextView textView = this.f31103b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f31104c == 1 && (c3961e0 = qVar.f31125r) != null) {
                c3961e0.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f31105d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f31105d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}
