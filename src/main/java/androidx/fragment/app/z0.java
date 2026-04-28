package androidx.fragment.app;

import android.transition.Transition;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z0 implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f10186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B0 f10190e;

    public z0(B0 b02, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f10190e = b02;
        this.f10186a = obj;
        this.f10187b = arrayList;
        this.f10188c = obj2;
        this.f10189d = arrayList2;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        B0 b02 = this.f10190e;
        Object obj = this.f10186a;
        if (obj != null) {
            b02.A(obj, this.f10187b, null);
        }
        Object obj2 = this.f10188c;
        if (obj2 != null) {
            b02.A(obj2, this.f10189d, null);
        }
    }
}
