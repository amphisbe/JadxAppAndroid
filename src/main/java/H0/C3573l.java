package h0;

import androidx.view.LifecycleOwner;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: renamed from: h0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3573l extends AbstractC3567f implements InterfaceC3568g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3575n f32513a;

    public C3573l(AbstractC3574m abstractC3574m, int i7, ReferenceQueue referenceQueue) {
        this.f32513a = new C3575n(abstractC3574m, i7, this, referenceQueue);
    }

    @Override // h0.InterfaceC3568g
    public final void a(LifecycleOwner lifecycleOwner) {
    }

    @Override // h0.InterfaceC3568g
    public final void b(Object obj) {
        ((AbstractC3562a) obj).removeOnPropertyChangedCallback(this);
    }

    @Override // h0.InterfaceC3568g
    public final void c(Object obj) {
        ((AbstractC3562a) obj).addOnPropertyChangedCallback(this);
    }
}
