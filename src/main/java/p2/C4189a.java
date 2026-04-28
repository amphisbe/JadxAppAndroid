package p2;

import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import ob.InterfaceC4150h0;

/* JADX INFO: renamed from: p2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4189a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lifecycle f35825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC4150h0 f35826b;

    public C4189a(Lifecycle lifecycle, InterfaceC4150h0 interfaceC4150h0) {
        this.f35825a = lifecycle;
        this.f35826b = interfaceC4150h0;
    }

    @Override // p2.n
    public final void h() {
        this.f35825a.removeObserver(this);
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        this.f35826b.a(null);
    }

    @Override // p2.n
    public final void start() {
        this.f35825a.addObserver(this);
    }
}
