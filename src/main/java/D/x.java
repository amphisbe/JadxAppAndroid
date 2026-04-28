package d;

import androidx.fragment.app.Z;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class x implements LifecycleEventObserver, InterfaceC3282c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lifecycle f30933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f30934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y f30935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f30936d;

    public x(z zVar, Lifecycle lifecycle, Z onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        this.f30936d = zVar;
        this.f30933a = lifecycle;
        this.f30934b = onBackPressedCallback;
        lifecycle.addObserver(this);
    }

    @Override // d.InterfaceC3282c
    public final void cancel() {
        this.f30933a.removeObserver(this);
        Z z3 = this.f30934b;
        z3.getClass();
        Intrinsics.checkNotNullParameter(this, "cancellable");
        z3.f9984b.remove(this);
        y yVar = this.f30935c;
        if (yVar != null) {
            yVar.cancel();
        }
        this.f30935c = null;
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != Lifecycle.Event.ON_START) {
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                y yVar = this.f30935c;
                if (yVar != null) {
                    yVar.cancel();
                    return;
                }
                return;
            }
        }
        z zVar = this.f30936d;
        Z onBackPressedCallback = this.f30934b;
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        zVar.f30940b.addLast(onBackPressedCallback);
        y cancellable = new y(zVar, onBackPressedCallback);
        onBackPressedCallback.getClass();
        Intrinsics.checkNotNullParameter(cancellable, "cancellable");
        onBackPressedCallback.f9984b.add(cancellable);
        zVar.d();
        onBackPressedCallback.f9985c = new Gb.k(zVar);
        this.f30935c = cancellable;
    }
}
