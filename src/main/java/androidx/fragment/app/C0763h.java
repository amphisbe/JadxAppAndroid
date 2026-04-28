package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.fragment.app.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0763h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f10024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f10025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f10026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I0 f10027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0765i f10028e;

    public C0763h(ViewGroup viewGroup, View view, boolean z3, I0 i02, C0765i c0765i) {
        this.f10024a = viewGroup;
        this.f10025b = view;
        this.f10026c = z3;
        this.f10027d = i02;
        this.f10028e = c0765i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        ViewGroup viewGroup = this.f10024a;
        View viewToAnimate = this.f10025b;
        viewGroup.endViewTransition(viewToAnimate);
        boolean z3 = this.f10026c;
        I0 i02 = this.f10027d;
        if (z3) {
            K0 k02 = i02.f9930a;
            Intrinsics.checkNotNullExpressionValue(viewToAnimate, "viewToAnimate");
            k02.a(viewToAnimate, viewGroup);
        }
        C0765i c0765i = this.f10028e;
        c0765i.f10030c.f10081a.c(c0765i);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animator from operation " + i02 + " has ended.");
        }
    }
}
