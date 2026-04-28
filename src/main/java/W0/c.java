package w0;

import androidx.view.MutableLiveData;
import androidx.view.Observer;

/* JADX INFO: loaded from: classes.dex */
public final class c extends MutableLiveData implements androidx.loader.content.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.loader.content.g f38438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f38439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f38440c;

    public c(androidx.loader.content.g gVar) {
        this.f38438a = gVar;
        gVar.registerListener(0, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.LifecycleOwner, java.lang.Object] */
    public final void a() {
        ?? r02 = this.f38439b;
        d dVar = this.f38440c;
        if (r02 == 0 || dVar == null) {
            return;
        }
        super.removeObserver(dVar);
        observe(r02, dVar);
    }

    @Override // androidx.view.LiveData
    public final void onActive() {
        this.f38438a.startLoading();
    }

    @Override // androidx.view.LiveData
    public final void onInactive() {
        this.f38438a.stopLoading();
    }

    @Override // androidx.view.LiveData
    public final void removeObserver(Observer observer) {
        super.removeObserver(observer);
        this.f38439b = null;
        this.f38440c = null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("LoaderInfo{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" #0 : ");
        L.f.a(sb2, this.f38438a);
        sb2.append("}}");
        return sb2.toString();
    }
}
