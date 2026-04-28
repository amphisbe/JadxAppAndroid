package h0;

import androidx.view.LifecycleOwner;
import androidx.view.LiveData;
import androidx.view.Observer;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: h0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3571j implements Observer, InterfaceC3568g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3575n f32510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f32511b = null;

    public C3571j(AbstractC3574m abstractC3574m, int i7, ReferenceQueue referenceQueue) {
        this.f32510a = new C3575n(abstractC3574m, i7, this, referenceQueue);
    }

    @Override // h0.InterfaceC3568g
    public final void a(LifecycleOwner lifecycleOwner) {
        WeakReference weakReference = this.f32511b;
        LifecycleOwner lifecycleOwner2 = weakReference == null ? null : (LifecycleOwner) weakReference.get();
        LiveData liveData = (LiveData) this.f32510a.f32531c;
        if (liveData != null) {
            if (lifecycleOwner2 != null) {
                liveData.removeObserver(this);
            }
            if (lifecycleOwner != null) {
                liveData.observe(lifecycleOwner, this);
            }
        }
        if (lifecycleOwner != null) {
            this.f32511b = new WeakReference(lifecycleOwner);
        }
    }

    @Override // h0.InterfaceC3568g
    public final void b(Object obj) {
        ((LiveData) obj).removeObserver(this);
    }

    @Override // h0.InterfaceC3568g
    public final void c(Object obj) {
        LiveData liveData = (LiveData) obj;
        WeakReference weakReference = this.f32511b;
        LifecycleOwner lifecycleOwner = weakReference == null ? null : (LifecycleOwner) weakReference.get();
        if (lifecycleOwner != null) {
            liveData.observe(lifecycleOwner, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.view.Observer
    public final void onChanged(Object obj) {
        C3575n c3575n = this.f32510a;
        AbstractC3574m abstractC3574m = (AbstractC3574m) c3575n.get();
        if (abstractC3574m == null) {
            c3575n.a();
        }
        if (abstractC3574m != null) {
            Object obj2 = c3575n.f32531c;
            if (abstractC3574m.k || !abstractC3574m.g(c3575n.f32530b, 0, obj2)) {
                return;
            }
            abstractC3574m.i();
        }
    }
}
