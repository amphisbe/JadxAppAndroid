package E4;

import android.animation.AnimatorSet;
import android.view.View;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0403a implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lifecycle f2224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f2225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AnimatorSet f2226c;

    public C0403a(Lifecycle lifecycle, View view, AnimatorSet animatorSet) {
        this.f2224a = lifecycle;
        this.f2225b = view;
        this.f2226c = animatorSet;
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (T3.e.f7517a[event.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
                return;
            case 6:
                this.f2224a.removeObserver(this);
                this.f2225b.clearAnimation();
                this.f2226c.cancel();
                return;
            default:
                throw new A0.f();
        }
    }
}
