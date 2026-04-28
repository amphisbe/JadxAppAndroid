package P1;

import android.widget.FrameLayout;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;

/* JADX INFO: loaded from: classes.dex */
public final class a implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f6272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f6273b;

    public a(j jVar, k kVar) {
        this.f6273b = jVar;
        this.f6272a = kVar;
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        j jVar = this.f6273b;
        if (jVar.j.O()) {
            return;
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
        k kVar = this.f6272a;
        if (((FrameLayout) kVar.itemView).isAttachedToWindow()) {
            jVar.f(kVar);
        }
    }
}
