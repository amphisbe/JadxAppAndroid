package y3;

import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lifecycle.Event f39302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f39303b;

    public b(Lifecycle.Event event, f fVar) {
        this.f39302a = event;
        this.f39303b = fVar;
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f39302a == event) {
            this.f39303b.d();
        }
    }
}
