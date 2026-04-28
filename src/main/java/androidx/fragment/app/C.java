package androidx.fragment.app;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class C extends Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f9881a;

    public C(Fragment fragment) {
        this.f9881a = fragment;
    }

    @Override // androidx.fragment.app.Q
    public final View b(int i7) {
        Fragment fragment = this.f9881a;
        View view = fragment.mView;
        if (view != null) {
            return view.findViewById(i7);
        }
        throw new IllegalStateException("Fragment " + fragment + " does not have a view");
    }

    @Override // androidx.fragment.app.Q
    public final boolean c() {
        return this.f9881a.mView != null;
    }
}
