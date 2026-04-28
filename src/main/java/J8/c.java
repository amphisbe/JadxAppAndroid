package J8;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f4422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f4423b;

    public c(e eVar, d dVar) {
        this.f4423b = eVar;
        this.f4422a = dVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        d dVar = this.f4422a;
        dVar.k = dVar.f4427d;
        float f5 = dVar.f4428e;
        dVar.f4433l = f5;
        dVar.f4434m = dVar.f4429f;
        int i7 = dVar.j + 1;
        int[] iArr = dVar.f4432i;
        int length = i7 % iArr.length;
        dVar.j = length;
        dVar.f4441t = iArr[length];
        dVar.f4427d = f5;
        e eVar = this.f4423b;
        if (!eVar.f4451i) {
            eVar.f4448f = (eVar.f4448f + 1.0f) % 5.0f;
            return;
        }
        eVar.f4451i = false;
        animation.setDuration(1332L);
        eVar.a(false);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        this.f4423b.f4448f = 0.0f;
    }
}
