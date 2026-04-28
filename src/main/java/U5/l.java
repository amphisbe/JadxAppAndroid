package U5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f7822b;

    public /* synthetic */ l(m mVar, int i7) {
        this.f7821a = i7;
        this.f7822b = mVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f7821a) {
            case 1:
                super.onAnimationEnd(animator);
                m mVar = this.f7822b;
                super/*android.graphics.drawable.Drawable*/.setVisible(false, false);
                ArrayList arrayList = mVar.f7828f;
                if (arrayList != null && !mVar.f7829g) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).a(mVar);
                    }
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f7821a) {
            case 0:
                super.onAnimationStart(animator);
                m mVar = this.f7822b;
                ArrayList arrayList = mVar.f7828f;
                if (arrayList != null && !mVar.f7829g) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).b(mVar);
                    }
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
