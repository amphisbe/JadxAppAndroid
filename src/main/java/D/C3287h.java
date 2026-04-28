package d;

import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3287h implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC3295p f30906a;

    public C3287h(AbstractActivityC3295p abstractActivityC3295p) {
        this.f30906a = abstractActivityC3295p;
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractActivityC3295p abstractActivityC3295p = this.f30906a;
        AbstractActivityC3295p.access$ensureViewModelStore(abstractActivityC3295p);
        abstractActivityC3295p.getLifecycle().removeObserver(this);
    }
}
