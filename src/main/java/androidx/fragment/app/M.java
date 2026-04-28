package androidx.fragment.app;

import M.InterfaceC0576m;
import M.InterfaceC0585s;
import android.view.View;
import android.view.Window;
import androidx.view.Lifecycle;
import androidx.view.ViewModelStore;
import androidx.view.ViewModelStoreOwner;
import d.InterfaceC3279A;

/* JADX INFO: loaded from: classes.dex */
public final class M extends T implements C.n, C.o, B.X, B.Y, ViewModelStoreOwner, InterfaceC3279A, f.j, F1.g, InterfaceC0776n0, InterfaceC0576m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N f9955e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(N n10) {
        super(n10);
        this.f9955e = n10;
    }

    @Override // androidx.fragment.app.InterfaceC0776n0
    public final void a(Fragment fragment) {
        this.f9955e.onAttachFragment(fragment);
    }

    @Override // M.InterfaceC0576m
    public final void addMenuProvider(InterfaceC0585s interfaceC0585s) {
        this.f9955e.addMenuProvider(interfaceC0585s);
    }

    @Override // C.n
    public final void addOnConfigurationChangedListener(L.a aVar) {
        this.f9955e.addOnConfigurationChangedListener(aVar);
    }

    @Override // B.X
    public final void addOnMultiWindowModeChangedListener(L.a aVar) {
        this.f9955e.addOnMultiWindowModeChangedListener(aVar);
    }

    @Override // B.Y
    public final void addOnPictureInPictureModeChangedListener(L.a aVar) {
        this.f9955e.addOnPictureInPictureModeChangedListener(aVar);
    }

    @Override // C.o
    public final void addOnTrimMemoryListener(L.a aVar) {
        this.f9955e.addOnTrimMemoryListener(aVar);
    }

    @Override // androidx.fragment.app.Q
    public final View b(int i7) {
        return this.f9955e.findViewById(i7);
    }

    @Override // androidx.fragment.app.Q
    public final boolean c() {
        Window window = this.f9955e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // f.j
    public final f.i getActivityResultRegistry() {
        return this.f9955e.getActivityResultRegistry();
    }

    @Override // androidx.view.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.f9955e.mFragmentLifecycleRegistry;
    }

    @Override // d.InterfaceC3279A
    public final d.z getOnBackPressedDispatcher() {
        return this.f9955e.getOnBackPressedDispatcher();
    }

    @Override // F1.g
    public final F1.e getSavedStateRegistry() {
        return this.f9955e.getSavedStateRegistry();
    }

    @Override // androidx.view.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return this.f9955e.getViewModelStore();
    }

    @Override // M.InterfaceC0576m
    public final void removeMenuProvider(InterfaceC0585s interfaceC0585s) {
        this.f9955e.removeMenuProvider(interfaceC0585s);
    }

    @Override // C.n
    public final void removeOnConfigurationChangedListener(L.a aVar) {
        this.f9955e.removeOnConfigurationChangedListener(aVar);
    }

    @Override // B.X
    public final void removeOnMultiWindowModeChangedListener(L.a aVar) {
        this.f9955e.removeOnMultiWindowModeChangedListener(aVar);
    }

    @Override // B.Y
    public final void removeOnPictureInPictureModeChangedListener(L.a aVar) {
        this.f9955e.removeOnPictureInPictureModeChangedListener(aVar);
    }

    @Override // C.o
    public final void removeOnTrimMemoryListener(L.a aVar) {
        this.f9955e.removeOnTrimMemoryListener(aVar);
    }
}
