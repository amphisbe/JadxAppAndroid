package androidx.fragment.app;

import android.os.Bundle;
import androidx.view.SavedStateHandleSupport;

/* JADX INFO: loaded from: classes.dex */
public final class B extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f9880a;

    public B(Fragment fragment) {
        this.f9880a = fragment;
    }

    @Override // androidx.fragment.app.H
    public final void a() {
        Fragment fragment = this.f9880a;
        fragment.mSavedStateRegistryController.a();
        SavedStateHandleSupport.enableSavedStateHandles(fragment);
        Bundle bundle = fragment.mSavedFragmentState;
        fragment.mSavedStateRegistryController.b(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
