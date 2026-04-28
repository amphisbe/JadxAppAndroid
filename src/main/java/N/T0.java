package n;

import androidx.appcompat.widget.SearchView;
import d0.AbstractC3296a;

/* JADX INFO: loaded from: classes.dex */
public final class T0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchView f34653b;

    public /* synthetic */ T0(SearchView searchView, int i7) {
        this.f34652a = i7;
        this.f34653b = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f34652a) {
            case 0:
                this.f34653b.u();
                break;
            default:
                AbstractC3296a abstractC3296a = this.f34653b.f9338P;
                if (abstractC3296a instanceof c1) {
                    abstractC3296a.b(null);
                }
                break;
        }
    }
}
