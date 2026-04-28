package androidx.fragment.app;

import androidx.arch.core.util.Function;

/* JADX INFO: loaded from: classes.dex */
public final class E implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9889b;

    public /* synthetic */ E(Object obj, int i7) {
        this.f9888a = i7;
        this.f9889b = obj;
    }

    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        switch (this.f9888a) {
            case 0:
                Fragment fragment = (Fragment) this.f9889b;
                Object obj2 = fragment.mHost;
                return obj2 instanceof f.j ? ((f.j) obj2).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
            default:
                return (f.i) this.f9889b;
        }
    }
}
