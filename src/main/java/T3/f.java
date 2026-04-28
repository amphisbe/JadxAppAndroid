package T3;

import androidx.view.Observer;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W9.l f7519b;

    public /* synthetic */ f(int i7, W9.l lVar) {
        this.f7518a = i7;
        this.f7519b = lVar;
    }

    @Override // androidx.view.Observer
    public final void onChanged(Object obj) {
        switch (this.f7518a) {
            case 0:
                this.f7519b.invoke(obj);
                break;
            case 1:
                this.f7519b.invoke(obj);
                break;
            case 2:
                this.f7519b.invoke(obj);
                break;
            default:
                ((y4.t) this.f7519b).invoke(obj);
                break;
        }
    }
}
