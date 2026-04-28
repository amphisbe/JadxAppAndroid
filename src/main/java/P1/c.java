package P1;

import C1.p;
import android.os.Handler;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;

/* JADX INFO: loaded from: classes.dex */
public final class c implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f6277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f6278b;

    public c(Handler handler, p pVar) {
        this.f6277a = handler;
        this.f6278b = pVar;
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f6277a.removeCallbacks(this.f6278b);
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }
}
