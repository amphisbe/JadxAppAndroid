package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.view.HasDefaultViewModelProviderFactory;
import androidx.view.Lifecycle;
import androidx.view.LifecycleRegistry;
import androidx.view.SavedStateHandleSupport;
import androidx.view.SavedStateViewModelFactory;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.ViewModelStoreOwner;
import androidx.view.viewmodel.CreationExtras;
import androidx.view.viewmodel.MutableCreationExtras;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class E0 implements HasDefaultViewModelProviderFactory, F1.g, ViewModelStoreOwner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f9890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewModelStore f9891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RunnableC0773m f9892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewModelProvider.Factory f9893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LifecycleRegistry f9894e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F1.f f9895f = null;

    public E0(Fragment fragment, ViewModelStore viewModelStore, RunnableC0773m runnableC0773m) {
        this.f9890a = fragment;
        this.f9891b = viewModelStore;
        this.f9892c = runnableC0773m;
    }

    public final void a(Lifecycle.Event event) {
        this.f9894e.handleLifecycleEvent(event);
    }

    public final void b() {
        if (this.f9894e == null) {
            this.f9894e = new LifecycleRegistry(this);
            Intrinsics.checkNotNullParameter(this, "owner");
            F1.f fVar = new F1.f(this);
            this.f9895f = fVar;
            fVar.a();
            this.f9892c.run();
        }
    }

    @Override // androidx.view.HasDefaultViewModelProviderFactory
    public final CreationExtras getDefaultViewModelCreationExtras() {
        Application application;
        Fragment fragment = this.f9890a;
        Context applicationContext = fragment.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras();
        if (application != null) {
            mutableCreationExtras.set(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY, application);
        }
        mutableCreationExtras.set(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, fragment);
        mutableCreationExtras.set(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, this);
        if (fragment.getArguments() != null) {
            mutableCreationExtras.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, fragment.getArguments());
        }
        return mutableCreationExtras;
    }

    @Override // androidx.view.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        Application application;
        Fragment fragment = this.f9890a;
        ViewModelProvider.Factory defaultViewModelProviderFactory = fragment.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(fragment.mDefaultFactory)) {
            this.f9893d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f9893d == null) {
            Context applicationContext = fragment.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.f9893d = new SavedStateViewModelFactory(application, fragment, fragment.getArguments());
        }
        return this.f9893d;
    }

    @Override // androidx.view.LifecycleOwner
    public final Lifecycle getLifecycle() {
        b();
        return this.f9894e;
    }

    @Override // F1.g
    public final F1.e getSavedStateRegistry() {
        b();
        return this.f9895f.f2900b;
    }

    @Override // androidx.view.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        b();
        return this.f9891b;
    }
}
