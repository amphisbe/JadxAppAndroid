package u2;

import J9.A;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import ob.C4155k;

/* JADX INFO: renamed from: u2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4491c implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4155k f37759a;

    public C4491c(C4155k c4155k) {
        this.f37759a = c4155k;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        this.f37759a.resumeWith(A.f4453a);
    }
}
