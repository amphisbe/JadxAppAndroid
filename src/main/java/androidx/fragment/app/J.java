package androidx.fragment.app;

import android.os.Bundle;
import androidx.view.Lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements F1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9941b;

    public /* synthetic */ J(Object obj, int i7) {
        this.f9940a = i7;
        this.f9941b = obj;
    }

    @Override // F1.d
    public final Bundle saveState() {
        switch (this.f9940a) {
            case 0:
                N n10 = (N) this.f9941b;
                n10.markFragmentsCreated();
                n10.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
                return new Bundle();
            default:
                return ((AbstractC0766i0) this.f9941b).Z();
        }
    }
}
