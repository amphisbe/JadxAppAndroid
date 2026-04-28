package com.kwai.network.a;

import android.animation.Animator;
import android.text.TextUtils;
import android.view.View;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class sm extends rm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xh f23266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float[] f23267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f23268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f23269d;

    public sm(xh xhVar, float[] fArr, String str, int i7) {
        this.f23266a = xhVar;
        this.f23267b = fArr;
        this.f23268c = str;
        this.f23269d = i7;
    }

    @Override // com.kwai.network.a.rm, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        float[] fArr;
        if (animator != null) {
            animator.removeAllListeners();
        }
        xh xhVar = this.f23266a;
        if (xhVar == null || xhVar.f23706b == null || (fArr = this.f23267b) == null || fArr.length <= 0 || !TextUtils.equals(View.ALPHA.getName(), this.f23268c)) {
            return;
        }
        g2 g2Var = new g2();
        l2 l2Var = new l2();
        g2Var.f22112a = l2Var;
        l2Var.f22570g = new p2();
        g2Var.f22112a.f22570g.f22975a = this.f23267b[r1.length - 1];
        this.f23266a.f23706b.a("attribute", Collections.singletonList(Integer.valueOf(this.f23269d)), g2Var);
    }
}
