package M;

import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;

/* JADX INFO: renamed from: M.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0582p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lifecycle f5547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LifecycleEventObserver f5548b;

    public C0582p(Lifecycle lifecycle, LifecycleEventObserver lifecycleEventObserver) {
        this.f5547a = lifecycle;
        this.f5548b = lifecycleEventObserver;
        lifecycle.addObserver(lifecycleEventObserver);
    }
}
