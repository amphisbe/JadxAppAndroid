package androidx.view;

import androidx.view.Lifecycle;
import qb.x;
import rb.c0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10195b;

    public /* synthetic */ c(Object obj, int i7) {
        this.f10194a = i7;
        this.f10195b = obj;
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        switch (this.f10194a) {
            case 0:
                LifecycleKt$eventFlow$1.invokeSuspend$lambda$0((x) this.f10195b, lifecycleOwner, event);
                break;
            default:
                Lifecycle._get_currentStateFlow_$lambda$0((c0) this.f10195b, lifecycleOwner, event);
                break;
        }
    }
}
