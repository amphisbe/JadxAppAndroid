package h0;

import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: h0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3572k implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f32512a;

    public C3572k(AbstractC3574m abstractC3574m) {
        this.f32512a = new WeakReference(abstractC3574m);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        AbstractC3574m abstractC3574m = (AbstractC3574m) this.f32512a.get();
        if (abstractC3574m != null) {
            abstractC3574m.c();
        }
    }
}
